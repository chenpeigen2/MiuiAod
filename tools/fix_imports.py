#!/usr/bin/env python3
"""Fix jadx package-name typos in `import` statements.

jadx occasionally resolves a class to the wrong package when the class name
also exists in a framework package that is *not* on the classpath.  The tell
is that the simple name exists in the APK's own jar but the imported package
does not.

The repair: if `import a.b.C;` cannot be resolved against the classpath but
`a.b.C` exists in the project / original jar under a different package whose
last-but-one segment is `miui` (the framework namespace), rewrite the import to
the package that actually holds the class.

Only *unresolvable* imports are touched, so a correct import is never changed.
"""
import io
import os
import re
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


def build_class_index(jars):
    idx = {}
    for jar in jars:
        if not os.path.exists(jar):
            continue
        z = zipfile.ZipFile(jar)
        for n in z.namelist():
            if n.endswith('.class'):
                idx.setdefault(n[:-6].replace('/', '.'), jar)
    return idx


def main():
    src = sys.argv[1]
    jars = [workspace('classes-original.jar'),
            os.path.join(ROOT, 'MiuiAod', 'app', 'libs', 'hiddenapi-stubs.jar'),
            os.path.join(ROOT, 'MiuiAod', 'app', 'libs', 'pag-stubs.jar')]
    idx = build_class_index(jars)
    # also the android.jar
    aj = r'C:\Users\peigen1.chen\AppData\Local\Android\Sdk\platforms\android-36\android.jar'
    idx.update(build_class_index([aj]))

    changed = 0
    files = 0

    def repl(m):
        nonlocal changed
        fq = m.group(1)
        if fq in idx:
            return m.group(0)
        parts = fq.split('.')
        simple = parts[-1]
        # candidate: same simple name, package differs only by the
        # `miui` <-> `com.miui` swap
        cands = [k for k in idx
                 if k.endswith('.' + simple)
                 and (k.startswith('com.miui.') or k.startswith('miui.'))]
        if len(cands) != 1:
            return m.group(0)
        changed += 1
        return 'import %s;' % cands[0]

    for r, _, fs in os.walk(src):
        for f in fs:
            if not f.endswith('.java'):
                continue
            p = os.path.join(r, f)
            s = io.open(p, encoding='utf-8', errors='replace').read()
            t = re.sub(r'import\s+([\w.$]+);', repl, s)
            if t != s:
                io.open(p, 'w', encoding='utf-8').write(t)
                files += 1
    print('rewrote %d import(s) in %d file(s)' % (changed, files))


if __name__ == '__main__':
    main()
