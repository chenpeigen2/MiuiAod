#!/usr/bin/env python3
"""Drop the duplicated simple name in a qualified type reference.

jadx sometimes prints a type as `miuix.androidbasewidget.widget.SeekBar.SeekBar`
-- the package path followed by the class name twice.  That happens when the
class is an inner class of a same-named outer class in the *framework*, and
jadx resolves the wrong one.  javac rejects it:

    error: cannot find symbol
      public miuix.androidbasewidget.widget.SeekBar.SeekBar seekBar;
        symbol:   class SeekBar
        location: class SeekBar

The fix is to drop the repeated suffix, but only when the class actually
exists in that shortened form -- the classpath decides, not a guess.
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

# `a.b.C.C` -- the same simple name twice
DOUBLE = re.compile(r'\b((?:[\w$]+\.)*[\w$]+)\.([\w$]+)\.\2\b')


def available():
    """The set of fully qualified names on the compile classpath."""
    out = set()
    for jar in [workspace('classes-original.jar'),
                os.path.join(ROOT, 'MiuiAod', 'app', 'libs', 'hiddenapi-stubs.jar'),
                os.path.join(ROOT, 'MiuiAod', 'app', 'libs', 'pag-stubs.jar'),
                r'C:\Users\peigen1.chen\AppData\Local\Android\Sdk\platforms'
                r'\android-36\android.jar']:
        if not os.path.exists(jar):
            continue
        z = zipfile.ZipFile(jar)
        for n in z.namelist():
            if n.endswith('.class'):
                out.add(n[:-6].replace('/', '.'))
    return out


def main():
    avail = available()
    total = files = 0
    for root in sys.argv[1:]:
        for r, _, fs in os.walk(root):
            for f in fs:
                if not f.endswith('.java'):
                    continue
                p = os.path.join(r, f)
                s = io.open(p, encoding='utf-8', errors='replace').read()

                def repl(m):
                    nonlocal total
                    prefix, simple = m.group(1), m.group(2)
                    # `a.b.C.C` -> `a.b.C`
                    short = prefix + '.' + simple
                    if short in avail:
                        total += 1
                        return short
                    return m.group(0)

                t = DOUBLE.sub(repl, s)
                if t != s:
                    io.open(p, 'w', encoding='utf-8').write(t)
                    files += 1
    print('shortened %d duplicated type name(s) in %d file(s)' % (total, files))


if __name__ == '__main__':
    main()
