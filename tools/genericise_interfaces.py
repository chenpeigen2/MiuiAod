#!/usr/bin/env python3
"""Give an interface's method the same generic signature as its overrides.

Kotlin emits an interface method with the *raw* type

    default void setClockPalette(int, boolean, Map, boolean)

while the implementing class carries the parameterised type

    public void setClockPalette(int, boolean, Map<String, Integer>, boolean)

javac does not consider the latter an override of the former -- the
erasures match but the signatures do not -- and reports

    name clash: setClockPalette(int,boolean,Map<String,Integer>,boolean) in
    MiuiGalleryBaseClock and setClockPalette(int,boolean,Map,boolean) in
    IClockView have the same erasure, yet neither overrides the other

The bytecode agrees with the source here: the interface method has no
`Signature` attribute, the implementing method has one.  So the interface is
the side that lost the type argument, and the repair is to put it back.

This tool therefore
  * reads the `Signature` attribute of every method in the original jar, and
  * rewrites the *interface* declarations whose parameterised type is
    missing, using the signature of the class that implements them.

Only the declaration's type arguments change; the body and the parameter
names are untouched.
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

SIG_ATTR = 'Signature'


def javap_signatures(fqn):
    """-> {method name: [parameterised java parameter types]} for the class.

    `javap -v` prints the *generic* signature in the method's declaration
    line (`setClockPalette(int, boolean, Map<String, Integer>, boolean)`)
    while the `descriptor:` line holds the erased one.  The declaration line
    is what the source has to match, so that is what we parse.
    """
    r = subprocess.run(['javap', '-p', '-cp',
                        ORIG_JAR.replace(BS, '/'), fqn],
                       capture_output=True, text=True,
                       encoding='utf-8', errors='replace')
    out = {}
    for line in r.stdout.splitlines():
        m = re.match(
            r'^\s+(?:(?:public|protected|private|static|final|abstract|'
            r'default|synchronized|native)\s+)*'
            r'([\w.$<>\[\], ?]+?)\s+(\w+)\s*\((.*)\)\s*(?:throws.*)?;', line)
        if not m:
            continue
        name = m.group(2)
        params = m.group(3).strip()
        if not params:
            out.setdefault(name, []).append([])
            continue
        types = []
        for prm in split_top_level(params):
            prm = prm.strip()
            if not prm:
                continue
            mm = re.match(r'([\w.$]+(?:<.*>)?(?:\[\])?)\s+\w+$', prm)
            types.append(mm.group(1) if mm else prm)
        out.setdefault(name, []).append(types)
    return out


def split_top_level(text):
    """Split on commas that are not inside a generic argument list."""
    out = []
    depth = 0
    cur = []
    for ch in text:
        if ch == '<':
            depth += 1
        elif ch == '>':
            depth -= 1
        if ch == ',' and depth == 0:
            out.append(''.join(cur))
            cur = []
            continue
        cur.append(ch)
    if cur:
        out.append(''.join(cur))
    return out


def sig_to_java_params(sig):
    """`(Ljava/util/Map<Ljava/lang/String;Ljava/lang/Integer;>;Z)V` -> the
    parameterised Java types."""
    inner = sig[sig.index('(') + 1:sig.rindex(')')]
    out = []
    i = 0
    while i < len(inner):
        c = inner[i]
        if c == 'L':
            j = inner.index(';', i)
            out.append(_java(inner[i:j + 1]))
            i = j + 1
        elif c == '[':
            j = i
            while inner[j] == '[':
                j += 1
            if inner[j] == 'L':
                j = inner.index(';', j)
            out.append(_java(inner[i:j + 1]) + '[]')
            i = j + 1
        else:
            prim = {'I': 'int', 'J': 'long', 'F': 'float', 'D': 'double',
                    'B': 'byte', 'C': 'char', 'S': 'short', 'Z': 'boolean'}
            out.append(prim.get(c, '?'))
            i += 1
    return out


def _java(desc):
    d = desc.replace('.', '/')
    if d.startswith('['):
        return _java(d[1:]) + '[]'
    prim = {'I': 'int', 'J': 'long', 'F': 'float', 'D': 'double',
            'B': 'byte', 'C': 'char', 'S': 'short', 'Z': 'boolean',
            'V': 'void'}
    if d in prim:
        return prim[d]
    if d.startswith('L') and d.endswith(';'):
        cn = d[1:-1]
        # generic arguments -> Java source form
        if '<' in cn:
            raw, _, rest = cn.partition('<')
            args = _split_args(rest[:-1])
            simple = raw.rsplit('/', 1)[-1].replace('$', '.')
            return '%s<%s>' % (simple, ', '.join(_java(a) for a in args))
        return cn.rsplit('/', 1)[-1].replace('$', '.')
    return '?'


def _split_args(text):
    out = []
    depth = 0
    cur = []
    for ch in text:
        if ch == '<':
            depth += 1
        elif ch == '>':
            depth -= 1
        if ch == ';' and depth == 0:
            out.append(''.join(cur) + ';')
            cur = []
            continue
        cur.append(ch)
    if cur:
        out.append(''.join(cur))
    return out


def main():
    src = sys.argv[1]
    z = zipfile.ZipFile(ORIG_JAR)
    names = set(n[:-6].replace('/', '.')
                for n in z.namelist() if n.endswith('.class'))
    # the generic signature of a method is carried by the *implementing*
    # class; the interface method itself has no Signature attribute when
    # Kotlin erased the type argument, so the signatures are collected from
    # the classes that live in the same package as the interface -- that is
    # where the implementations are.
    impl_sigs = {}
    for fqn in sorted(names):
        if '.MiuiClockController$IClockView' in fqn:
            continue
        if not fqn.startswith('com.miui.clock.'):
            continue
        try:
            sigs = javap_signatures(fqn)
        except Exception:
            continue
        for k, v in sigs.items():
            impl_sigs.setdefault(k, []).extend(v)

    fixed = 0
    for r, _, fs in os.walk(src):
        for f in fs:
            if not f.endswith('.java'):
                continue
            p = os.path.join(r, f)
            s = io.open(p, encoding='utf-8', errors='replace').read()
            if 'interface ' not in s:
                continue
            t = s
            # Collect the edits first: rewriting the text inside the loop
            # would invalidate the offsets of the matches still to come.
            edits = []
            for m in re.finditer(
                    r'^(\s*)((?:default\s+)?)([\w.$<>\[\]]+)\s+(\w+)\s*\(([^)]*)\)'
                    r'\s*(?:;|\{)', t, re.M):
                name = m.group(4)
                if name not in impl_sigs:
                    continue
                params = [x.strip() for x in m.group(5).split(',') if x.strip()]
                best = None
                for gp in impl_sigs[name]:
                    if len(gp) != len(params):
                        continue
                    if best is None or sum(1 for x in gp if '<' in x) > \
                            sum(1 for x in best if '<' in x):
                        best = gp
                if best is None:
                    continue
                gp = best
                new_params = []
                changed = False
                for prm, g in zip(params, gp):
                    if '<' in prm:
                        new_params.append(prm)
                        continue
                    mname = re.search(r'([A-Za-z_$][\w$]*)\s*$', prm)
                    if not mname:
                        new_params.append(prm)
                        continue
                    pname = mname.group(1)
                    ptype = prm[:mname.start()].strip()
                    gbase = g.split('<')[0].rsplit('.', 1)[-1]
                    if '<' in g and ptype.rsplit('.', 1)[-1] == gbase:
                        # keep the fully qualified type argument list
                        new_params.append(g + ' ' + pname)
                        changed = True
                    else:
                        new_params.append(prm)
                if changed:
                    edits.append((m.start(5), m.end(5), ', '.join(new_params)))
            for start, end, rep in reversed(edits):
                t = t[:start] + rep + t[end:]
            if t != s:
                io.open(p, 'w', encoding='utf-8').write(t)
                fixed += 1
                print('  genericised %s' % f)
    print('genericised %d interface(s)' % fixed)


if __name__ == '__main__':
    main()
