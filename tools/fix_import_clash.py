#!/usr/bin/env python3
"""Resolve two imports that bring in the same simple name.

`android.widget.SeekBar` and `miuix.androidbasewidget.widget.SeekBar` are
different classes; jadx imports both, and javac then rejects every use of the
name:

    error: reference to SeekBar is ambiguous
    error: a type with the same simple name is already defined by the
           single-type-import of SeekBar

The bytecode says which one the code means -- the field's descriptor, for
instance -- so the repair is to drop the import that is *not* used and fully
qualify the name that is.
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


def load_index():
    """-> {simple name: {fully qualified name}}"""
    out = {}
    z = zipfile.ZipFile(ORIG_JAR)
    for n in z.namelist():
        if not n.endswith('.class'):
            continue
        fq = n[:-6].replace('/', '.')
        simple = fq.rsplit('.', 1)[-1].split('$')[0]
        out.setdefault(simple, set()).add(fq)
    return out


def main():
    src = sys.argv[1]
    idx = load_index()
    total = files = 0
    for r, _, fs in os.walk(src):
        for f in fs:
            if not f.endswith('.java'):
                continue
            p = os.path.join(r, f)
            s = io.open(p, encoding='utf-8', errors='replace').read()
            imports = re.findall(r'^import\s+([\w.]+)\s*;', s, re.M)
            by_simple = {}
            for fq in imports:
                by_simple.setdefault(fq.rsplit('.', 1)[-1], []).append(fq)
            clashes = {k: v for k, v in by_simple.items() if len(v) > 1}
            if not clashes:
                continue
            changed = False
            for simple, fqs in clashes.items():
                # the class the bytecode mentions
                cands = idx.get(simple, set())
                keep = None
                for fq in fqs:
                    if fq in cands:
                        keep = fq
                        break
                if keep is None:
                    continue
                for fq in fqs:
                    if fq == keep:
                        continue
                    # drop the import and qualify the uses
                    s = re.sub(r'^import\s+%s\s*;\s*$' % re.escape(fq), '',
                               s, flags=re.M)
                    s = re.sub(r'(?<![\w.])%s(?![\w$])' % re.escape(simple),
                               keep + '.' + simple, s)
                    changed = True
                    total += 1
            if changed:
                io.open(p, 'w', encoding='utf-8').write(s)
                files += 1
    print('resolved %d import clash(es) in %d file(s)' % (total, files))


if __name__ == '__main__':
    main()
