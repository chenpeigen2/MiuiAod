#!/usr/bin/env python3
"""Restore Kotlin enums that jadx decompiled as plain final classes.

jadx emits a warning like

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super
       class removed */

and produces a `public final class X { public static final X A = new X("A", 0); ... }`
instead of `public enum X { A, B, C }`.  Every use of such a constant then
fails to compile, because the constants are no longer `java.lang.Enum`
constants: `ordinal()`, `name()` and `values()` are gone.

This script rebuilds the enum from the *original class file*:

  * the constant pool gives the exact constant names and their order,
  * the `<clinit>` gives the constructor arguments,
  * the access flags confirm it really is an enum.

The rebuilt enum is written back into the source file, replacing the broken
class body.  Everything else in the file is left untouched.
"""
import io
import os
import re
import struct
import subprocess
import sys
import zipfile

BS = chr(92)
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
ORIG_JAR = os.path.join(ROOT, '_depwork', 'classes-original.jar')

# ---------------------------------------------------------------- class file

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


class ClassFile(object):
    def __init__(self, data):
        self.data = data
        self.off = 8
        self.count = struct.unpack('>H', data[self.off:self.off + 2])[0]
        self.off += 2
        self.pool = [None] * self.count
        i = 1
        while i < self.count:
            tag = data[self.off]
            self.off += 1
            if tag == CP_UTF8:
                n = struct.unpack('>H', data[self.off:self.off + 2])[0]
                self.off += 2
                self.pool[i] = data[self.off:self.off + n].decode('utf-8', 'replace')
                self.off += n
            elif tag in (CP_CLASS, CP_STRING, CP_METHODTYPE):
                self.pool[i] = ('ref', struct.unpack('>H', data[self.off:self.off + 2])[0])
                self.off += 2
            elif tag == CP_FIELDREF:
                self.pool[i] = ('ref', struct.unpack('>H', data[self.off:self.off + 2])[0],
                                struct.unpack('>H', data[self.off + 2:self.off + 4])[0])
                self.off += 4
            elif tag in (CP_METHODREF, CP_INTERFACEMETHODREF):
                self.pool[i] = ('ref', struct.unpack('>H', data[self.off:self.off + 2])[0],
                                struct.unpack('>H', data[self.off + 2:self.off + 4])[0])
                self.off += 4
            elif tag == CP_NAMEANDTYPE:
                self.pool[i] = ('nat', struct.unpack('>H', data[self.off:self.off + 2])[0],
                                struct.unpack('>H', data[self.off + 2:self.off + 4])[0])
                self.off += 4
            elif tag == CP_METHODHANDLE:
                self.pool[i] = ('mh',)
                self.off += 3
            elif tag in (CP_INTEGER, CP_FLOAT):
                self.pool[i] = ('num', struct.unpack('>I', data[self.off:self.off + 4])[0])
                self.off += 4
            elif tag in (CP_LONG, CP_DOUBLE):
                self.pool[i] = ('num', struct.unpack('>Q', data[self.off:self.off + 8])[0])
                self.off += 8
                i += 1
            elif tag == CP_INVOKEDYNAMIC:
                self.pool[i] = ('ref', struct.unpack('>H', data[self.off:self.off + 2])[0],
                                struct.unpack('>H', data[self.off + 2:self.off + 4])[0])
                self.off += 4
            else:
                raise ValueError('bad constant pool tag %d' % tag)
            i += 1
        (self.access, self.this_class, self.super_class,
         self.iface_count) = struct.unpack('>HHHH', data[self.off:self.off + 8])
        self.off += 8
        self.ifaces = []
        for _ in range(self.iface_count):
            self.ifaces.append(struct.unpack('>H', data[self.off:self.off + 2])[0])
            self.off += 2
        self.fields = self._read_members()
        self.methods = self._read_members()

    def utf8(self, idx):
        v = self.pool[idx]
        return v if isinstance(v, str) else None

    def class_name(self, idx):
        v = self.pool[idx]
        if isinstance(v, tuple) and v[0] == 'ref':
            return self.utf8(self.pool[v[1]][1])
        return None

    def _read_members(self):
        n = struct.unpack('>H', self.data[self.off:self.off + 2])[0]
        self.off += 2
        out = []
        for _ in range(n):
            acc, ni, di, ac = struct.unpack('>HHHH', self.data[self.off:self.off + 8])
            self.off += 8
            attrs = []
            for _ in range(ac):
                an, al = struct.unpack('>HI', self.data[self.off:self.off + 6])
                self.off += 6
                attrs.append((an, self.data[self.off:self.off + al]))
                self.off += al
            out.append({'access': acc, 'name': self.utf8(ni), 'desc': self.utf8(di),
                        'attrs': attrs})
        return out

    def const_attr(self, member):
        """The ConstantValue of a static field, as a Python value."""
        for an, ad in member['attrs']:
            if an == 19:  # ConstantValue
                idx = struct.unpack('>H', ad[:2])[0]
                v = self.pool[idx]
                if isinstance(v, tuple) and v[0] == 'ref':
                    return ('str', self.utf8(self.pool[v[1]][1]))
                if isinstance(v, tuple) and v[0] == 'num':
                    return ('num', v[1])
        return None


def enum_constants(cf):
    """(name, ordinal, ctor-args-string) for each enum constant."""
    static_fields = [f for f in cf.fields
                     if f['access'] & 0x0008 and f['name'] not in ('$VALUES', '$ENTRIES')]
    out = []
    for f in static_fields:
        cv = cf.const_attr(f)
        if cv is None:
            continue
        if cv[0] == 'str':
            out.append((f['name'], cv[1], None))
        else:
            out.append((f['name'], None, cv[1]))
    return out


def clinit_constants(fqn):
    """Enum constants in declaration order, read from the original `<clinit>`.

    Kotlin enums have no `ConstantValue` attribute -- the constants are built
    in the static initialiser -- so the order has to come from the bytecode.
    We use `javap -c` for that: it prints the constant pool references in
    order, and each constant is preceded by its name string.
    """
    out = subprocess.run(['javap', '-p', '-c', '-cp',
                          ORIG_JAR.replace(BS, '/'), fqn],
                         capture_output=True, text=True,
                         encoding='utf-8', errors='replace').stdout
    body = out
    i = body.find('static {};')
    if i >= 0:
        body = body[i:]
    order = []
    pending = None
    for line in body.splitlines():
        m = re.search(r'//\s*String\s+(\S+)', line)
        if m:
            pending = m.group(1)
            continue
        m = re.search(r'Field\s+(\S+):', line)
        if m:
            fname = m.group(1).split('/')[-1]
            if pending is not None and fname == pending:
                order.append(fname)
                pending = None
            elif fname not in ('$VALUES', '$ENTRIES', 'Companion'):
                order.append(fname)
            continue
        if 'putstatic' in line and pending is None:
            m = re.search(r'Field\s+(\S+):', line)
            if m:
                fname = m.group(1).split('/')[-1]
                if fname not in ('$VALUES', '$ENTRIES', 'Companion'):
                    order.append(fname)
    # de-duplicate, keep first occurrence
    seen = set()
    res = []
    for x in order:
        if x not in seen:
            seen.add(x)
            res.append(x)
    return res


def _strip_enum_synthetic(body, const_names):
    """Remove the members that a real `enum` provides implicitly.

    `java.lang.Enum` already supplies `values()`, `valueOf(String)`,
    `name()` and `ordinal()`, and `javac` generates the `$VALUES` array and
    the constructor itself.  jadx emitted explicit copies of those, so they
    have to go -- but only as whole members, never line by line, or the
    remaining method bodies would be torn apart.
    """
    lines = body.split('\n')
    out = []
    i = 0
    n = len(lines)
    changed = False
    while i < n:
        st = lines[i].strip()
        drop = False
        m = re.match(r'public\s+static\s+final\s+(\w+)\s+(\w+)\s*(?:=[^;]*)?;', st)
        if m and m.group(2) in const_names:
            drop = True
        elif re.match(r'public\s+static\s+\w+\[\]\s+\$values\s*\(', st):
            drop = True
        elif re.match(r'public\s+static\s+\w+\s+valueOf\s*\(String', st):
            drop = True
        elif re.match(r'public\s+static\s+\w+\[\]\s+values\s*\(', st):
            drop = True
        elif re.match(r'public\s+\w+\s*\(\s*String\s+\w+\s*,\s*int\s+\w+\s*\)\s*\{', st):
            drop = True
        elif re.match(r'public\s+\w+\s*\(\s*String\s+\w+\s*,\s*int\s+\w+\s*,', st):
            # an enum's constructor may not be `public`
            lines[i] = lines[i].replace('public ', '', 1)
            changed = True
        elif re.match(r'public\s+static\s+final\s+/\*\s*synthetic\s*\*/\s+EnumEntries\s+\$ENTRIES', st):
            drop = True
        elif re.match(r'public\s+static\s+final\s+/\*\s*synthetic\s*\*/\s+\w+\[\]\s+\$VALUES', st):
            drop = True
        elif re.match(r'static\s*\{', st):
            drop = True
        if drop:
            # skip the whole member: until the matching closing brace (or the
            # end of the statement for a field declaration)
            depth = lines[i].count('{') - lines[i].count('}')
            while depth > 0 and i + 1 < n:
                i += 1
                depth += lines[i].count('{') - lines[i].count('}')
            i += 1
            continue
        out.append(lines[i])
        i += 1
    rest = '\n'.join(out)
    rest = re.sub(r'\n{3,}', '\n\n', rest).strip('\n')
    return rest, changed


def main():
    src = sys.argv[1]
    z = zipfile.ZipFile(ORIG_JAR)
    entries = {}
    for n in z.namelist():
        if n.endswith('.class'):
            entries[n[:-6].replace('/', '.')] = n
    by_simple = {}
    for fqn in entries:
        # the "simple name" of a class is the part after the last '.' or '$'
        key = fqn.rsplit('$', 1)[-1].rsplit('.', 1)[-1]
        by_simple.setdefault(key, []).append(fqn)

    fixed = 0
    for r, _, fs in os.walk(src):
        for f in fs:
            if not f.endswith('.java'):
                continue
            p = os.path.join(r, f)
            s = io.open(p, encoding='utf-8', errors='replace').read()
            if 'Failed to restore enum class' not in s:
                continue
            pkg = re.search(r'^package\s+([\w.]+);', s, re.M).group(1)
            outer = os.path.basename(p)[:-5]
            # every nested class declaration in this file is a candidate
            decls = re.findall(
                r'public\s+(?:static\s+)?(?:final\s+)?class\s+(\w+)', s)
            for simple in decls:
                cands = [c for c in by_simple.get(simple, [])
                         if c == pkg + '.' + simple
                         or c.startswith(pkg + '.' + outer + '$' + simple)]
                if len(cands) != 1:
                    continue
                fqn = cands[0]
                cf = ClassFile(z.read(entries[fqn]))
                if not (cf.access & 0x4000):
                    continue
                names = clinit_constants(fqn)
                # Only the fields that carry ACC_ENUM are constants; the
                # class also holds ordinary static fields (e.g. `fileName`)
                # that must not become enum constants.
                enum_fields = [f['name'] for f in cf.fields if f['access'] & 0x4000]
                if not enum_fields:
                    continue
                # declaration order comes from the static initialiser
                ordered = [n for n in names if n in enum_fields]
                for n in enum_fields:
                    if n not in ordered:
                        ordered.append(n)
                names = ordered
                if not names:
                    continue
                # locate the declaration in the source.  Only the *constant*
                # declarations are replaced; every other member (companion,
                # helper methods, extra static fields) must be preserved, so
                # the class is rebuilt as `enum X { CONSTANTS; <rest> }`.
                m = re.search(r'public\s+(?:static\s+)?(?:final\s+)?class\s+%s\b'
                              % re.escape(simple), s)
                if not m:
                    continue
                i = s.index('{', m.end())
                depth = 0
                j = i
                while j < len(s):
                    if s[j] == '{':
                        depth += 1
                    elif s[j] == '}':
                        depth -= 1
                        if depth == 0:
                            break
                    j += 1
                body = s[i + 1:j]
                # The enum constants are exactly the fields that carry
                # ACC_ENUM in the original class; everything else (companion,
                # helper methods, plain static fields) has to be preserved.
                const_names = set(names)
                rest, enum_changed = _strip_enum_synthetic(body, const_names)
                rest = re.sub(r'\n{3,}', '\n\n', rest).strip('\n')
                body = ['public enum %s {' % simple]
                for k, n in enumerate(names):
                    body.append('    %s%s' % (n, ',' if k < len(names) - 1 else ';'))
                if rest:
                    body.append('')
                    body.append(rest)
                body.append('}')
                s = s[:m.start()] + '\n'.join(body) + s[j + 1:]
                fixed += 1
                print('  fixed %s -> enum %s {%s}'
                      % (os.path.basename(p), simple, ','.join(names)))
            io.open(p, 'w', encoding='utf-8').write(s)
    print('restored %d enum(s)' % fixed)


if __name__ == '__main__':
    main()
