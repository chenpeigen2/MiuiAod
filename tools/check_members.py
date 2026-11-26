#!/usr/bin/env python3
"""Check that a source class provides every member the binary class had.

A class may only leave the binary jar when the source tree can provide
*everything* the jar provided.  javac only checks the members the sources
actually use, so a class whose source is missing a method still compiles --
and then the callers of that method fail to link, because the jar's copy is
gone as well.

This tool compares the members of the compiled source class with the members
of the original binary class and reports the ones the source is missing.
"""
import io
import os
import re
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
CLASSDIR = os.path.join(ROOT, 'MiuiAod', 'app', 'build', 'intermediates',
                         'javac', 'debug', 'compileDebugJavaWithJavac', 'classes')

MEMBER = re.compile(r'\b(\w[\w$<>,\[\]. ]*)\s+(\w+)\s*\(([^)]*)\)')


def members(classpath, cls):
    r = subprocess.run(['javap', '-p', '-cp', classpath, cls],
                       capture_output=True, text=True,
                       encoding='utf-8', errors='replace')
    out = set()
    for line in r.stdout.splitlines():
        line = line.strip()
        if not line or line.startswith('Compiled') or line in ('{', '}'):
            continue
        if '(' not in line:
            continue
        # normalise the whitespace so the two spellings compare
        out.add(re.sub(r'\s+', ' ', line))
    return out


def main():
    tops = [l.strip() for l in io.open(
        workspace('ok_tops.txt'), encoding='utf-8') if l.strip()]
    cp_new = CLASSDIR + os.pathsep + ORIG_JAR
    bad = []
    for top in tops:
        cls = top.replace('/', '.')
        if not os.path.exists(os.path.join(CLASSDIR, *top.split('/')) + '.class'):
            continue
        new = members(cp_new, cls)
        old = members(ORIG_JAR, cls)
        missing = sorted(old - new)
        if missing:
            bad.append((top, missing))
    print('classes with missing members: %d' % len(bad))
    ok = [t for t in tops if t not in {b[0] for b in bad}]
    with io.open(workspace('complete_tops.txt'), 'w',
                 encoding='utf-8') as fh:
        fh.write('\n'.join(ok))
    for top, missing in bad[:10]:
        print('  %s: %d missing (e.g. %s)'
              % (top, len(missing), missing[0][:80]))
    return 0


if __name__ == '__main__':
    sys.exit(main())
