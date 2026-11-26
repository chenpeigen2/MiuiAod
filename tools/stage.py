#!/usr/bin/env python3
"""Stage the decompiler output of the classes that still live only in the jar.

For every top-level class the three decompilers are staged -- jadx, CFR and
Vineflower -- together with **all** of the class's inner classes (`Foo$*`).
An inner class is part of its top-level class: moving the outer one without
them leaves dangling references.
"""
import glob
import io
import os
import shutil
import sys

BS = chr(92)
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))

SOURCES = [('jadx', '_depwork/miui_src'),
           ('cfr', '_depwork/cfr_src'),
           ('vf', '_depwork/vf_src')]

FAIL = ('Unable to decompile class',)


def main():
    base = sys.argv[1]
    tops_file = sys.argv[2]
    tops = [l.strip() for l in io.open(tops_file, encoding='utf-8') if l.strip()]
    shutil.rmtree(base, ignore_errors=True)
    n = 0
    for top in tops:
        simple = top.rsplit('/', 1)[-1]
        for tag, src in SOURCES:
            src = os.path.join(ROOT, src)
            for p in glob.glob(os.path.join(src, *top.split('/')) + '*.java'):
                rel = os.path.relpath(p, src).replace(BS, '/')
                base_name = rel[:-5].rsplit('/', 1)[-1]
                if rel[:-5] != top and not base_name.startswith(simple + '$'):
                    continue
                s = io.open(p, encoding='utf-8', errors='replace').read()
                if any(m in s for m in FAIL) or len(s.strip()) < 200:
                    continue
                d = os.path.join(base, tag, *rel.split('/'))
                os.makedirs(os.path.dirname(d), exist_ok=True)
                if not os.path.exists(d):
                    shutil.copy2(p, d)
                    n += 1
    print('staged %d file(s) under %s' % (n, base))
    for tag, _ in SOURCES:
        print('  %-5s %d' % (tag, len(glob.glob(
            os.path.join(base, tag, '**', '*.java'), recursive=True))))


if __name__ == '__main__':
    main()
