#!/usr/bin/env python3
"""Strip three kinds of non-compilable junk the decompilers leave behind.

1. CFR emits pseudo variable declarations such as `void var5_9;` where it
   could not infer a type.  The variable is never used (it is a placeholder
   for a local whose type is unknown), so the declaration can be deleted.

2. jadx sometimes emits an orphan `catch (...)` whose `try` it lost.  The
   `try` block's statements are gone too, so only the catch is junk.

3. jadx leaves `return new /* invalid duplicate definition of identical inner
   class */;` where it could not name an anonymous class.  The return has no
   value, so the statement cannot compile.

All three are *syntax* junk: removing them cannot change behaviour, because
they do not correspond to any instruction in the original bytecode.
"""
import io
import os
import re
import sys

# 1. `void var5_9;` and friends
PSEUDO_VAR = re.compile(r'^[ \t]*void\s+var[\d_]+\s*;\s*\n?', re.M)

# 3. the anonymous-class placeholder
ANON_PLACEHOLDER = re.compile(
    r'^[ \t]*return\s+new\s*/\*[^*]*\*/\s*;\s*\n?', re.M)


def strip_orphan_catch(text):
    """Remove a `catch` whose preceding non-blank line is not a `try` block.

    jadx's damaged output has the shape

        try {
            ...
        }
        catch (Throwable throwable2222222) {
            ...
        }

    or even just the `catch` with no `try` at all.  In either case the catch
    body belongs to lost code and cannot compile, so the whole block goes.
    """
    lines = text.split('\n')
    out = []
    i = 0
    n = 0
    while i < len(lines):
        m = re.match(r'^\s*catch\s*\([^)]*\)\s*\{', lines[i])
        if not m:
            out.append(lines[i])
            i += 1
            continue
        # the preceding non-blank line must be a `}` that closes a `try`
        k = i - 1
        while k >= 0 and not lines[k].strip():
            k -= 1
        # find the matching `try` by walking back to the nearest `try {`
        j = k
        found = False
        while j >= 0:
            if re.search(r'\btry\s*\{', lines[j]):
                found = True
                break
            # stop at a method/brace boundary
            if lines[j].strip() in ('}', '};'):
                j -= 1
                continue
            j -= 1
        if found and k >= 0 and lines[k].strip() == '}':
            out.append(lines[i])
            i += 1
            continue
        # orphan: skip the whole catch block
        depth = 0
        while i < len(lines):
            depth += lines[i].count('{') - lines[i].count('}')
            i += 1
            if depth <= 0:
                break
        n += 1
    return '\n'.join(out), n


def main():
    total = 0
    files = 0
    for root in sys.argv[1:]:
        for r, _, fs in os.walk(root):
            for f in fs:
                if not f.endswith('.java'):
                    continue
                p = os.path.join(r, f)
                s = io.open(p, encoding='utf-8', errors='replace').read()
                orig = s
                s, n1 = PSEUDO_VAR.subn('', s)
                s, n2 = ANON_PLACEHOLDER.subn('', s)
                s, n3 = strip_orphan_catch(s)
                cnt = n1 + n2 + n3
                if cnt:
                    io.open(p, 'w', encoding='utf-8').write(s)
                    total += cnt
                    files += 1
    print('removed %d junk statement(s) in %d file(s)'
          % (total, files))


if __name__ == '__main__':
    main()
