#!/usr/bin/env python3
"""Make an enum's constructor package-private.

javac rejects the constructor jadx emitted for a Kotlin enum:

    error: modifier public not allowed here
            public TemplateFileType(String str, int i, String str2) {

An enum's constructor is implicitly private, so the modifier has to go.  The
bytecode has the same shape -- the constructor is private -- so removing the
modifier matches the original.

The repair is applied to every enum in the file, whether or not jadx managed
to restore the enum itself.
"""
import io
import os
import re
import sys

BS = chr(92)

# an enum's constructor: `public Name(String, int, ...)`
ENUM_CTOR = re.compile(
    r'^([ \t]*)public\s+([A-Z]\w*)(\s*\(\s*String\s+\w+\s*,\s*int\s+\w+\s*'
    r'(?:,[^)]*)?\))(\s*\{)', re.M)


def main():
    total = files = 0
    for root in sys.argv[1:]:
        for r, _, fs in os.walk(root):
            for f in fs:
                if not f.endswith('.java'):
                    continue
                p = os.path.join(r, f)
                s = io.open(p, encoding='utf-8', errors='replace').read()
                if 'enum ' not in s:
                    continue
                t, n = ENUM_CTOR.subn(r'\1\2\3\4', s)
                if n:
                    io.open(p, 'w', encoding='utf-8').write(t)
                    total += n
                    files += 1
    print('made %d enum constructor(s) package-private in %d file(s)'
          % (total, files))


if __name__ == '__main__':
    main()
