#!/usr/bin/env python3
"""Check that a decompiled top-level class is *complete* before sourcing it.

A top-level class may only leave the binary jar when the source tree can
provide everything the jar used to provide -- including its inner classes.

The decompilers disagree here:

  * jadx inlines R8's `Foo$$ExternalSyntheticLambdaN` companions as anonymous
    classes and then *drops* the class, leaving a dangling reference to a
    class that only exists in the jar;
  * CFR and Vineflower keep them as separate sources.

So a candidate is rejected when it references a class of its own family that
the candidate itself does not define.  The class then stays in the jar, which
is exactly the behaviour we want: the jar and the source tree must never both
be missing the same class.
"""
import glob
import io
import os
import re
import sys

BS = chr(92)

# a reference to a sibling *class*: `new Foo$$ExternalSyntheticLambda0(...)`,
# `extends Foo$Bar`, `Foo$Bar.staticCall()`.  A static field of the same class
# (`Foo.TAG`) is not a class reference, so it must not be reported.
SIBLING = re.compile(
    r'(?:\bnew\s+|\bextends\s+|\bimplements\s+|\binstanceof\s+|'
    r'\bcatch\s*\(\s*|\(\s*)([A-Z][\w$]*?)'
    r'(\$\$ExternalSyntheticLambda\d+|\$[A-Z][\w$]*)\b')
# a *static call* on a sibling class
STATIC_CALL = re.compile(
    r'\b([A-Z][\w$]*?)(\$\$ExternalSyntheticLambda\d+|\$[A-Z][\w$]*)\s*\.\s*\w+\s*\(')


def defined_types(text):
    """The nested types the file declares."""
    out = set()
    for m in re.finditer(r'\b(?:class|interface|enum)\s+([A-Za-z_$][\w$]*)', text):
        out.add(m.group(1))
    return out


def main():
    src = sys.argv[1]
    bad = []
    for r, _, fs in os.walk(src):
        for f in fs:
            if not f.endswith('.java'):
                continue
            p = os.path.join(r, f)
            s = io.open(p, encoding='utf-8', errors='replace').read()
            # strip comments so a mention in a comment is not a reference
            s2 = re.sub(r'/\*.*?\*/', ' ', s, flags=re.S)
            s2 = re.sub(r'//[^\n]*', ' ', s2)
            declared = defined_types(s)
            top = f[:-5]
            refs = list(SIBLING.finditer(s2)) + list(STATIC_CALL.finditer(s2))
            for m in refs:
                owner, suffix = m.group(1), m.group(2)
                if owner != top:
                    continue
                name = owner + suffix
                if name in declared:
                    continue
                bad.append((p, name))
    for p, name in bad:
        print('%s: missing companion %s' % (os.path.relpath(p, src), name))
    print('%d missing companion(s)' % len(bad))


if __name__ == '__main__':
    main()
