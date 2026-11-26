#!/usr/bin/env python3
"""Align a class's method signatures with the ones it overrides.

javac refuses a class whose method has the same *erasure* as an inherited
method but a different signature:

    error: name clash: setClockPalette(int,boolean,Map<String,Integer>,boolean)
           in MiuiGalleryBaseClock and setClockPalette(int,boolean,Map,boolean)
           in IClockView have the same erasure, yet neither overrides the other

This happens because Kotlin emits the interface method with the *raw* type
(`java.util.Map`) while jadx prints the implementing method with the
parameterised type (`java.util.Map<java.lang.String, java.lang.Integer>`).

The bytecode has only one method, with the raw descriptor, so the raw
signature is the correct one -- and it is also the only signature that
overrides the interface's.  This tool therefore rewrites the decompiled
signature to match the descriptor that the original class file actually
declares -- read straight out of the class file, not guessed.

Only the *signature* changes; the body is untouched, and the parameter names
are preserved, so the method's behaviour is identical.
"""
import io
import os
import re
import struct
import subprocess
import sys
import zipfile


def workspace(*parts):
    """A path inside the analysis workspace.

    The workspace holds the artefacts the repair tools work on: the original
    `classes-original.jar` (the dex2jar output of the original APK), the
    decompiler output and the intermediate analyses.  It lives next to the
    project by default and can be pointed elsewhere with `MIUI_WORKSPACE`.
    """
    base = os.environ.get('MIUI_WORKSPACE')
    if not base:
        here = os.path.dirname(os.path.abspath(__file__))
        # <project>/tools -> <project> -> <workspace>
        candidate = os.path.normpath(os.path.join(here, '..', '..', '_depwork'))
        base = candidate if os.path.isdir(candidate) else os.path.join(here, '..')
    return os.path.join(base, *parts)


ORIG_JAR = workspace('classes-original.jar')

BS = chr(92)
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
ORIG_JAR = workspace('classes-original.jar')

CP_UTF8 = 1
CP_CLASS = 7
CP_STRING = 8
CP_FIELDREF = 9
CP_METHODREF = 10
CP_INTERFACEMETHODREF = 11
CP_NAMEANDTYPE = 12
CP_METHODHANDLE = 15
CP_METHODTYPE = 16
CP_INVOKEDYNAMIC = 18
CP_INTEGER = 3
CP_FLOAT = 4
CP_LONG = 5
CP_DOUBLE = 6


class ClassFile(object):
    def __init__(self, data):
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
            elif tag in (CP_FIELDREF, CP_METHODREF, CP_INTERFACEMETHODREF,
                         CP_INVOKEDYNAMIC):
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
            else:
                raise ValueError('bad tag %d' % tag)
            i += 1
        (self.access, self.this_class, self.super_class,
         self.iface_count) = struct.unpack('>HHHH', data[self.off:self.off + 8])
        self.off += 8
        for _ in range(self.iface_count):
            self.off += 2
        self.fields = self._members()
        self.methods = self._members()

    def utf8(self, i):
        v = self.pool[i]
        return v if isinstance(v, str) else None

    def _members(self):
        n = struct.unpack('>H', self.data[self.off:self.off + 2])[0]
        self.off += 2
        out = []
        for _ in range(n):
            acc, ni, di, ac = struct.unpack(
                '>HHHH', self.data[self.off:self.off + 8])
            self.off += 8
            attrs = []
            for _ in range(ac):
                an, al = struct.unpack('>HI', self.data[self.off:self.off + 6])
                self.off += 6
                attrs.append((an, self.data[self.off:self.off + al]))
                self.off += al
            out.append({'access': acc, 'name': self.utf8(ni), 'desc': self.utf8(di)})
        return out


def read_class(z, fqn):
    data = z.read(fqn.replace('.', '/') + '.class')
    cf = ClassFile.__new__(ClassFile)
    cf.data = data
    ClassFile.__init__(cf, data)
    return cf


def java_type(desc):
    d = desc.replace('.', '/')
    if d.startswith('['):
        return java_type(d[1:]) + '[]'
    prim = {'I': 'int', 'J': 'long', 'F': 'float', 'D': 'double',
            'B': 'byte', 'C': 'char', 'S': 'short', 'Z': 'boolean',
            'V': 'void'}
    if d in prim:
        return prim[d]
    if d.startswith('L') and d.endswith(';'):
        return d[1:-1].rsplit('/', 1)[-1].replace('$', '.')
    return '?'


def split_params(desc):
    args = desc[desc.index('(') + 1:desc.rindex(')')]
    out = []
    i = 0
    while i < len(args):
        if args[i] == 'L':
            j = args.index(';', i)
            out.append(args[i:j + 1])
            i = j + 1
        elif args[i] == '[':
            j = i
            while args[j] == '[':
                j += 1
            if args[j] == 'L':
                j = args.index(';', j)
            out.append(args[i:j + 1])
            i = j + 1
        else:
            out.append(args[i])
            i += 1
    return out


def split_java_params(text):
    """Split a parameter list on top-level commas.

    `Map<String, Integer> map` contains a comma inside the generic type, so
    a naive split would tear the parameter in half.
    """
    out = []
    depth = 0
    cur = []
    for ch in text:
        if ch in '<([':
            depth += 1
        elif ch in '>)]':
            depth -= 1
        if ch == ',' and depth == 0:
            out.append(''.join(cur).strip())
            cur = []
            continue
        cur.append(ch)
    if ''.join(cur).strip():
        out.append(''.join(cur).strip())
    return out


def main():
    src = sys.argv[1]
    z = zipfile.ZipFile(ORIG_JAR)
    names = set(n[:-6].replace('/', '.') for n in z.namelist() if n.endswith('.class'))
    by_simple = {}
    for fqn in names:
        key = fqn.rsplit('$', 1)[-1].rsplit('.', 1)[-1]
        by_simple.setdefault(key, []).append(fqn)

    fixed = 0
    for r, _, fs in os.walk(src):
        for f in fs:
            if not f.endswith('.java'):
                continue
            p = os.path.join(r, f)
            s = io.open(p, encoding='utf-8', errors='replace').read()
            pkg = re.search(r'^package\s+([\w.]+);', s, re.M)
            if not pkg:
                continue
            pkg = pkg.group(1)
            outer = f[:-5]
            cands = [c for c in by_simple.get(outer, [])
                     if c == pkg + '.' + outer or c.startswith(pkg + '.' + outer + '$')]
            if len(cands) != 1:
                continue
            try:
                cf = read_class(z, cands[0])
            except Exception:
                continue
            real = {}
            for m in cf.methods:
                if m['name'] in ('<init>', '<clinit>'):
                    continue
                real.setdefault(m['name'], []).append(m['desc'])
            if not real:
                continue
            t = s
            # Collect the edits first: rewriting the text inside the loop
            # would invalidate the offsets of the matches that are still to
            # come.
            edits = []
            for m in re.finditer(
                    r'^(\s*)(public|protected|private)?\s*(static\s+)?'
                    r'([\w.$<>\[\]]+)\s+(\w+)\s*\(([^)]*)\)\s*\{', t, re.M):
                name = m.group(5)
                if name not in real:
                    continue
                descs = real[name]
                if len(descs) != 1:
                    continue
                params = split_java_params(m.group(6))
                dparams = split_params(descs[0])
                if len(params) != len(dparams):
                    continue
                new_params = []
                changed = False
                for prm, dp in zip(params, dparams):
                    mname = re.search(r'([A-Za-z_$][\w$]*)\s*$', prm)
                    if not mname:
                        new_params.append(prm)
                        continue
                    pname = mname.group(1)
                    ptype = prm[:mname.start()].strip()
                    jtype = java_type(dp)
                    pbase = ptype.split('<')[0].strip().rsplit('.', 1)[-1]
                    jbase = jtype.rsplit('.', 1)[-1]
                    if '<' in ptype and pbase == jbase:
                        # the class file declares the *raw* type, so the
                        # parameterised source has to become raw as well --
                        # otherwise it does not override the interface method
                        new_params.append(jtype + ' ' + pname)
                        changed = True
                    elif pbase == jbase:
                        # same type, but written differently (a qualified name)
                        new_params.append(prm)
                    else:
                        # the parameter does not match the descriptor: the
                        # signature is not the one we think it is, so leave the
                        # whole method alone
                        new_params = None
                        break
                if new_params is None:
                    continue
                if changed:
                    edits.append((m.start(6), m.end(6), ', '.join(new_params)))
            for start, end, rep in reversed(edits):
                t = t[:start] + rep + t[end:]
            if t != s:
                io.open(p, 'w', encoding='utf-8').write(t)
                fixed += 1
    print('aligned %d file(s)' % fixed)


if __name__ == '__main__':
    main()
