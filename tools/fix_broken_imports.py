#!/usr/bin/env python3
"""Repair the qualified names javac reports as missing, in any locale.

The decompiler sometimes prints a type through its outer class:

    import miuix.androidbasewidget.widget.SeekBar.ProgressBar;

while the class in the APK is

    miuix/androidbasewidget/widget/ProgressBar.class

javac reports the missing class and the package it was looked for in -- in
the JDK's language, which may be Chinese.  This tool reads both the English
and the Chinese wording, looks the missing simple name up in the classpath
under the reported package, and rewrites the reference.

Only a name that resolves to exactly one class in that package is rewritten,
so a genuine nested class is left alone.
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


def _cp(*codes):
    return ''.join(chr(c) for c in codes)


# "symbol:   class X"  /  "符号:   类 X"
SYMBOL_CLASS = re.compile(
    r'(?:symbol:\s+class|' + _cp(0x7B26, 0x53F7) + r':\s*' +
    _cp(0x7C7B, 0x7C7B) + r')\s*([\w$]+)')
# "location: package a.b"  /  "位置: 包 a.b"
LOCATION_PKG = re.compile(
    r'(?:location:\s+package|' + _cp(0x4F4D, 0x7F6E) + r':\s*' +
    _cp(0x5305, 0x0020) + r')\s*([\w.]+)')


def build_index():
    out = {}
    jars = [workspace('classes-original.jar'),
            os.path.join(ROOT, 'MiuiAod', 'app', 'libs', 'hiddenapi-stubs.jar'),
            os.path.join(ROOT, 'MiuiAod', 'app', 'libs', 'pag-stubs.jar'),
            r'C:\Users\peigen1.chen\AppData\Local\Android\Sdk\platforms'
            r'\android-36\android.jar']
    for jar in jars:
        if not os.path.exists(jar):
            continue
        z = zipfile.ZipFile(jar)
        for n in z.namelist():
            if not n.endswith('.class'):
                continue
            fq = n[:-6].replace('/', '.')
            simple = fq.rsplit('.', 1)[-1].split('$')[0]
            out.setdefault(simple, set()).add(fq)
    return out


def main():
    report = sys.argv[1]
    root = sys.argv[2]
    idx = build_index()
    text = io.open(report, encoding='utf-8', errors='replace').read()
    lines = text.splitlines()

    broken = {}
    for i, l in enumerate(lines):
        if ': error: ' not in l and ': ' + _cp(0x9519, 0x8BEF) + ': ' not in l:
            continue
        simple = None
        pkg = None
        for j in range(i, min(i + 6, len(lines))):
            m = SYMBOL_CLASS.search(lines[j])
            if m:
                simple = m.group(1)
            m = LOCATION_PKG.search(lines[j])
            if m:
                pkg = m.group(1)
            if simple and pkg:
                break
        if not simple or not pkg:
            continue
        cands = [fq for fq in idx.get(simple, ())
                 if fq.rsplit('.', 1)[0] == pkg]
        if len(cands) != 1:
            continue
        broken.setdefault(pkg + '.' + simple, cands[0])

    if not broken:
        print('no broken name found')
        return 0
    total = 0
    for r, _, fs in os.walk(root):
        for f in fs:
            if not f.endswith('.java'):
                continue
            p = os.path.join(r, f)
            s = io.open(p, encoding='utf-8', errors='replace').read()
            t = s
            for bad, good in broken.items():
                t = re.sub(r'(?<![\w.])' + re.escape(bad) + r'(?![\w$])', good, t)
            if t != s:
                io.open(p, 'w', encoding='utf-8').write(t)
                total += 1
    print('repaired %d file(s) for %d broken name(s)' % (total, len(broken)))
    for bad, good in list(broken.items())[:12]:
        print('   %s -> %s' % (bad, good))
    return 0


if __name__ == '__main__':
    sys.exit(main())
