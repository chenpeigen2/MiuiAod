#!/usr/bin/env python3
"""Move an anonymous class's `super(...)` call into the `new` expression.

jadx emits an anonymous class as

    public final OnBackPressedCallback onBackCallback = new OnBackPressedCallback() {
        /* JADX WARN: 'super' call moved to the top of the method ... */
        super(true);
        ...
    };

Java has no such thing: an anonymous class cannot declare a constructor, and
the `super(...)` call in the class body is not valid either --

    error: 'super' call must be first statement in constructor
    error: anonymous class must implement the abstract method ...

The bytecode has the call in the anonymous class's constructor, which receives
the arguments the `new` expression passes on.  The repair is therefore to move
the arguments into the `new` expression and drop the `super` statement:

    public final OnBackPressedCallback onBackCallback = new OnBackPressedCallback(true) {
        ...
    };
"""
import io
import os
import re
import sys

BS = chr(92)

SUPER_CALL = re.compile(r'^\s*super\s*\((.*)\)\s*;\s*$')
NEW_EXPR = re.compile(r'new\s+([\w.$]+)\s*\(([^)]*)\)')


def main():
    total = files = 0
    for root in sys.argv[1:]:
        for r, _, fs in os.walk(root):
            for f in fs:
                if not f.endswith('.java'):
                    continue
                p = os.path.join(r, f)
                s = io.open(p, encoding='utf-8', errors='replace').read()
                lines = s.split('\n')
                changed = False
                i = 0
                while i < len(lines):
                    m = SUPER_CALL.match(lines[i])
                    if not m:
                        i += 1
                        continue
                    args = m.group(1).strip()
                    # the block that holds the super call
                    k = i - 1
                    while k >= 0 and not lines[k].strip():
                        k -= 1
                    if k < 0 or not lines[k].strip().endswith('{'):
                        i += 1
                        continue
                    # the `new X(...)` expression this anonymous class
                    # belongs to
                    head = None
                    for j in range(k, -1, -1):
                        nm = NEW_EXPR.search(lines[j])
                        if nm:
                            head = (j, nm)
                            break
                    if head is None:
                        i += 1
                        continue
                    j, nm = head
                    if '{' not in lines[j][nm.end(2):]:
                        i += 1
                        continue
                    # the block must be the first thing in the class body
                    ok = True
                    for x in range(j + 1, k):
                        t = lines[x].strip()
                        if t and not t.startswith('//') and not t.startswith('*'):
                            ok = False
                            break
                    if not ok:
                        i += 1
                        continue
                    # the end of the super-call block
                    depth = 0
                    e = i
                    while e < len(lines):
                        depth += lines[e].count('{') - lines[e].count('}')
                        if depth <= 0 and e > i:
                            break
                        e += 1
                    if e >= len(lines):
                        i += 1
                        continue
                    # move the arguments into the `new` expression
                    old = nm.group(2).strip()
                    new = (old + ', ' + args) if old else args
                    lines[j] = (lines[j][:nm.start(2)] + new +
                                lines[j][nm.end(2):])
                    # drop the block that held the super call
                    del lines[k:e + 1]
                    changed = True
                    total += 1
                    i = k
                if changed:
                    io.open(p, 'w', encoding='utf-8').write('\n'.join(lines))
                    files += 1
    print('moved %d super() call(s) in %d file(s)' % (total, files))


if __name__ == '__main__':
    main()
