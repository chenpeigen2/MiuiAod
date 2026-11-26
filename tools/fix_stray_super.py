#!/usr/bin/env python3
"""Move an anonymous class's stray `super(...)` call into the `new` expression.

jadx sometimes emits the *superclass* constructor call of an anonymous class
as a statement inside the class body:

    recyclerView.setAdapter(new DrawableSelectorAdapter(indexOf, drawableList, this) {
        /* JADX WARN: 'super' call moved to the top of the method ... */
        super(drawableList);
        { this.this$0 = this; ... }
    });

Java has no such thing: an anonymous class cannot have a `super` call, and
the file does not even parse:

    error: illegal start of type
                    super(drawableList);

The bytecode shows what the superclass constructor really receives, so the
repair is to move the arguments into the `new` expression and drop the
`super` statement:

    new DrawableSelectorAdapter(drawableList) { ... }

The `new` expression's own arguments are the *anonymous class*'s constructor
parameters, which jadx prints in the same list; they are removed, because
javac passes them to the anonymous class' constructor implicitly.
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
                for i, l in enumerate(lines):
                    m = SUPER_CALL.match(l)
                    if not m:
                        continue
                    args = m.group(1).strip()
                    # the `new X(...)` this anonymous class belongs to
                    head = None
                    for j in range(i, -1, -1):
                        nm = NEW_EXPR.search(lines[j])
                        if nm:
                            head = (j, nm)
                            break
                    if head is None:
                        continue
                    j, nm = head
                    old = nm.group(2).strip()
                    old_parts = [x.strip() for x in old.split(',')] if old else []
                    arg_parts = [x.strip() for x in args.split(',')] if args else []
                    # The `new` expression lists the *anonymous class*'
                    # constructor parameters; the `super` call carries the
                    # *superclass*'s constructor parameters.  The superclass
                    # parameters are the trailing ones that the super call
                    # repeats, so they are removed from the `new` list.
                    new_parts = [x for x in old_parts if x not in arg_parts]
                    if not new_parts and not old_parts:
                        # the superclass constructor takes no arguments (the
                        # `0` is a leftover of the decompiler), so the
                        # statement goes away entirely
                        new_parts = []
                    lines[j] = (lines[j][:nm.start(2)] + ', '.join(new_parts) +
                                lines[j][nm.end(2):])
                    # drop the super statement
                    lines[i] = None
                    changed = True
                    total += 1
                    break
                if changed:
                    io.open(p, 'w', encoding='utf-8').write(
                        '\n'.join(x for x in lines if x is not None))
                    files += 1
    print('moved %d stray super() call(s) in %d file(s)' % (total, files))


if __name__ == '__main__':
    main()
