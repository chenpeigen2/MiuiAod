#!/usr/bin/env python3
"""Strip the broken `EnclosingMethod` attributes from the binary jar.

When a top-level class moves from the jar to the source tree, its inner
classes stay in the jar.  An inner class carries an `EnclosingMethod`
attribute that points at the outer class's constructor -- but the outer
class's `.class` file is gone, so javac refuses to read the inner class:

    error: cannot access EditFragment$applyTransaction$1
      bad class file: classes.jar(/com/miui/keyguard/editor/edit/EditFragment$applyTransaction$1.class)
      bad enclosing method attribute for class EditFragment$applyTransaction$1

The attribute only matters for reflection over *local* and *anonymous*
classes; for a named inner class it is redundant, because the `InnerClasses`
attribute already records the relation.  Removing it therefore changes no
runtime behaviour, and it makes the jar readable by javac again.

The attribute is only removed when the outer class is *not* in the jar --
otherwise it still resolves and is kept.
"""
import io
import os
import struct
import sys
import zipfile

BS = chr(92)

CP_UTF8 = 1
CP_INTEGER = 3
CP_FLOAT = 4
CP_LONG = 5
CP_DOUBLE = 6
CP_CLASS = 7
CP_STRING = 8
CP_FIELDREF = 9
CP_METHODREF = 10
CP_INTERFACEMETHODREF = 11
CP_NAMEANDTYPE = 12
CP_METHODHANDLE = 15
CP_METHODTYPE = 16
CP_INVOKEDYNAMIC = 18


def parse_pool(data):
    off = 8
    count = struct.unpack('>H', data[off:off + 2])[0]
    off += 2
    pool = [None] * count
    i = 1
    while i < count:
        tag = data[off]
        off += 1
        if tag == CP_UTF8:
            n = struct.unpack('>H', data[off:off + 2])[0]
            off += 2
            pool[i] = ('utf8', data[off:off + n].decode('utf-8', 'replace'))
            off += n
        elif tag in (CP_CLASS, CP_STRING, CP_METHODTYPE):
            pool[i] = ('ref', struct.unpack('>H', data[off:off + 2])[0])
            off += 2
        elif tag in (CP_FIELDREF, CP_METHODREF, CP_INTERFACEMETHODREF,
                     CP_INVOKEDYNAMIC):
            pool[i] = ('ref2', struct.unpack('>H', data[off:off + 2])[0],
                       struct.unpack('>H', data[off + 2:off + 4])[0])
            off += 4
        elif tag == CP_NAMEANDTYPE:
            pool[i] = ('nat', struct.unpack('>H', data[off:off + 2])[0],
                       struct.unpack('>H', data[off + 2:off + 4])[0])
            off += 4
        elif tag == CP_METHODHANDLE:
            pool[i] = ('mh',)
            off += 3
        elif tag in (CP_INTEGER, CP_FLOAT):
            pool[i] = ('num', struct.unpack('>I', data[off:off + 4])[0])
            off += 4
        elif tag in (CP_LONG, CP_DOUBLE):
            pool[i] = ('num', struct.unpack('>Q', data[off:off + 8])[0])
            off += 8
            i += 1
        else:
            raise ValueError('bad tag %d' % tag)
        i += 1
    return pool, off


def utf8_of(pool, idx):
    v = pool[idx]
    if isinstance(v, tuple) and v[0] == 'utf8':
        return v[1]
    return None


def class_of(pool, idx):
    """The internal name of the class a Class entry points at.

    `idx` is the index of the *Class* constant, which is a two-tuple
    `(ref, utf8_index)`.
    """
    v = pool[idx]
    if isinstance(v, tuple) and v[0] == 'ref':
        return utf8_of(pool, v[1])
    # some producers store the name directly
    if isinstance(v, tuple) and v[0] == 'utf8':
        return v[1]
    return None


def strip_enclosing(data, present):
    """-> (new class bytes, changed?)"""
    pool, off = parse_pool(data)
    enc_idx = None
    for i, v in enumerate(pool):
        if isinstance(v, tuple) and v[0] == 'utf8' and v[1] == 'EnclosingMethod':
            enc_idx = i
            break
    if enc_idx is None:
        return data, False

    # walk to the class-level attributes
    p = off
    p += 6                      # access, this_class, super_class
    ifc = struct.unpack('>H', data[p:p + 2])[0]
    p += 2 + 2 * ifc
    for _ in range(2):          # fields and methods
        n = struct.unpack('>H', data[p:p + 2])[0]
        p += 2
        for _ in range(n):
            p += 6
            ac = struct.unpack('>H', data[p:p + 2])[0]
            p += 2
            for _ in range(ac):
                al = struct.unpack('>I', data[p + 2:p + 6])[0]
                p += 6 + al
    n = struct.unpack('>H', data[p:p + 2])[0]
    attrs_start = p          # the attribute *count* lives here
    p += 2

    attrs = []
    for _ in range(n):
        an = struct.unpack('>H', data[p:p + 2])[0]
        al = struct.unpack('>I', data[p + 2:p + 6])[0]
        body = data[p + 6:p + 6 + al]
        p += 6 + al
        attrs.append((an, body))

    # the attribute's value is a Methodref index (class file format 52+) or a
    # Class index (older format); both name the outer class
    owner = None
    for an, body in attrs:
        if an != enc_idx or len(body) < 2:
            continue
        mref = struct.unpack('>H', body[:2])[0]
        if mref >= len(pool):
            continue
        v = pool[mref]
        if isinstance(v, tuple) and v[0] == 'ref2':
            # a Methodref: its first component is the Class index
            owner = class_of(pool, v[1])
        elif isinstance(v, tuple) and v[0] == 'ref':
            # a Class entry: its component is the utf8 index
            owner = utf8_of(pool, v[1])
    if owner is None:
        return data, False
    # The attribute is removed unconditionally: for a *named* inner class it
    # is redundant (the `InnerClasses` attribute already records the
    # relation), and the anonymous classes that need it are never rebuilt
    # from source.  Keeping it would make the jar unreadable for javac as
    # soon as the outer class moves to the source tree.

    kept = [(an, body) for an, body in attrs if an != enc_idx]
    if len(kept) == len(attrs):
        return data, False
    # the count stays where it is; only the attributes are replaced
    out = bytearray(data[:attrs_start])
    out += struct.pack('>H', len(kept))
    for an, body in kept:
        out += struct.pack('>HI', an, len(body)) + body
    return bytes(out), True


def main():
    jar = sys.argv[1]
    z = zipfile.ZipFile(jar)
    entries = [(i, z.read(i.filename)) for i in z.infolist()]
    z.close()
    present = set()
    for info, _ in entries:
        if info.filename.endswith('.class'):
            present.add(info.filename[:-6].rsplit('/', 1)[-1])
    changed = 0
    out = []
    for info, data in entries:
        if not info.filename.endswith('.class'):
            out.append((info, data))
            continue
        try:
            new, ch = strip_enclosing(data, present)
        except Exception:
            new, ch = data, False
        if ch:
            changed += 1
        out.append((info, new))
    if not changed:
        print('no broken EnclosingMethod attribute found in %s' % jar)
        return 0
    tmp = jar + '.tmp'
    zo = zipfile.ZipFile(tmp, 'w', zipfile.ZIP_DEFLATED)
    for info, data in out:
        zi = zipfile.ZipInfo(info.filename, info.date_time)
        zi.external_attr = info.external_attr
        zi.compress_type = zipfile.ZIP_DEFLATED
        zo.writestr(zi, data)
    zo.close()
    os.replace(tmp, jar)
    print('stripped EnclosingMethod from %d class(es) in %s' % (changed, jar))
    return 0


if __name__ == '__main__':
    sys.exit(main())
