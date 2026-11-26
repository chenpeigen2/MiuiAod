#!/usr/bin/env python3
"""Resolve jadx's `<unrepresentable>` placeholders.

After R8 rewrites an enum `switch` into a lookup table, the table lives in a
synthetic holder class (`ClassicClockView$1`) and the switch becomes

    int var2 = <unrepresentable>.$SwitchMap$com$miui$clock$module$ClockViewType[var1.ordinal()];

jadx cannot name the holder -- it is an anonymous class -- and writes
`<unrepresentable>` instead.  The placeholder is not valid Java, so the file
does not even parse, and javac stops before it can attribute any of the
*other* errors in the same file.

The holder's real name is in the bytecode: the `getstatic` instruction names
it.  This tool therefore
  * disassembles the class with `javap -c` and collects every
    `getstatic ...$SwitchMap$...` reference together with its owner, and
  * replaces `<unrepresentable>` with that owner's simple name.

Only the placeholder is replaced; the surrounding expression is untouched.
"""
import io
import os
import re
import subprocess
import sys
import zipfile

BS = chr(92)
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
ORIG_JAR = os.path.join(ROOT, '_depwork', 'classes-original.jar')

PLACEHOLDER = re.compile(r'<unrepresentable>')
GETSTATIC = re.compile(
    r'getstatic\s+#\d+\s+//\s+Field\s+([\w/$]+)\.(\$?[\w$]*?SwitchMap\$[\w$]+):')


def build_map():
    """-> {(owner class, switch-map field): holder class}

    Every class that uses an enum switch gets its *own* copy of the lookup
    table, in a synthetic holder (`ClassicClockView$1`).  The table's name
    is therefore not unique, and the holder has to be resolved per using
    class.
    """
    z = zipfile.ZipFile(ORIG_JAR)
    out = {}
    users = [n for n in z.namelist()
             if n.endswith('.class') and b'SwitchMap$' in z.read(n)]
    for n in users:
        fqn = n[:-6].replace('/', '.')
        r = subprocess.run(['javap', '-p', '-c', '-cp',
                            ORIG_JAR.replace(BS, '/'), fqn],
                           capture_output=True, text=True,
                           encoding='utf-8', errors='replace')
        for m in GETSTATIC.finditer(r.stdout):
            out[(fqn, m.group(2))] = m.group(1).rsplit('/', 1)[-1]
    return out


def main():
    src = sys.argv[1]
    smap = build_map()
    print('switch-map holders: %d' % len(smap))

    fixed = 0
    for r, _, fs in os.walk(src):
        for f in fs:
            if not f.endswith('.java'):
                continue
            p = os.path.join(r, f)
            s = io.open(p, encoding='utf-8', errors='replace').read()
            if '<unrepresentable>' not in s and 'SwitchMap$' not in s:
                continue
            # the file's own class, plus the inner classes it declares
            pkg = re.search(r'^package\s+([\w.]+);', s, re.M)
            pkg = pkg.group(1) if pkg else ''
            own = pkg + '.' + f[:-5] if pkg else f[:-5]

            def repl(m):
                nonlocal fixed
                tail = s[m.end():m.end() + 160]
                fm = re.match(r'\.\s*(\$?[\w$]*?SwitchMap\$[\w$]+)', tail)
                if not fm:
                    return m.group(0)
                field = fm.group(1)
                # the holder is the one that belongs to *this* class
                holder = None
                for (owner, fld), h in smap.items():
                    if fld != field:
                        continue
                    if owner == own or owner.startswith(own + '$'):
                        holder = h
                        break
                if holder is None:
                    return m.group(0)
                fixed += 1
                return holder

            t = PLACEHOLDER.sub(repl, s)
            # jadx sometimes writes the anonymous holder as the literal `1`
            # (the index of the anonymous class) instead of a name:
            #     int n = 1.$SwitchMap$com$miui$clock$module$ClockViewType[...];
            def repl2(m):
                nonlocal fixed
                field = m.group(1)
                holder = None
                for (owner, fld), h in smap.items():
                    if fld != field:
                        continue
                    if owner == own or owner.startswith(own + '$'):
                        holder = h
                        break
                if holder is None:
                    # fall back to the unique holder of that field
                    cands = set(h for (o, fld), h in smap.items()
                                if fld == field)
                    if len(cands) == 1:
                        holder = list(cands)[0]
                if holder is None:
                    return m.group(0)
                fixed += 1
                return holder

            t = re.sub(r'\b\d+\s*\.\s*(\$?[\w$]*?SwitchMap\$[\w$]+)',
                       repl2, t)
            if t != s:
                io.open(p, 'w', encoding='utf-8').write(t)
    print('resolved %d placeholder(s)' % fixed)


if __name__ == '__main__':
    main()
