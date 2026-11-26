#!/usr/bin/env python3
"""Repair the qualified names jadx writes for nested classes.

jadx resolves a nested class through its outer class and prints the full
path:

    import miuix.androidbasewidget.widget.SeekBar.ProgressBar;

while the class in the APK is

    miuix/androidbasewidget/widget/ProgressBar.class

The same happens for a class whose name repeats:

    miuix.androidbasewidget.widget.SeekBar.SeekBar   ->  miuix.androidbasewidget.widget.SeekBar

The repair drops the outer class from the path -- but only when the shortened
name actually exists on the classpath, so a genuine nested class is left
alone.
"""
import io
import os
import re
import sys
import zipfile

BS = chr(92)

# `a.b.C.C` or `a.b.C.D` -- a qualified name with a class that repeats
DOUBLE = re.compile(
    r'\b((?:[\w$]+\.)*[\w$]+)\.([\w$]+)(?:\.([\w$]+))?\b')


def available():
    out = set()
    jars = [os.path.join(os.path.dirname(os.path.dirname(
        os.path.abspath(__file__))), '_depwork', 'classes-original.jar'),
        os.path.join(os.path.dirname(os.path.dirname(
            os.path.abspath(__file__))), 'MiuiAod', 'app', 'libs',
            'hiddenapi-stubs.jar'),
        os.path.join(os.path.dirname(os.path.dirname(
            os.path.abspath(__file__))), 'MiuiAod', 'app', 'libs',
            'pag-stubs.jar'),
        r'C:\Users\peigen1.chen\AppData\Local\Android\Sdk\platforms'
        r'\android-36\android.jar']
    for jar in jars:
        if not os.path.exists(jar):
            continue
        z = zipfile.ZipFile(jar)
        for n in z.namelist():
            if n.endswith('.class'):
                out.add(n[:-6].replace('/', '.'))
    return out


def candidates(full):
    """The shorter names the qualified name could stand for."""
    parts = full.split('.')
    out = []
    # drop the outer class: a.b.C.D -> a.b.D
    for i in range(len(parts) - 1, 0, -1):
        cand = '.'.join(parts[:i - 1] + parts[i:])
        if cand and cand != full:
            out.append(cand)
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
                t = s
                for m in DOUBLE.finditer(s):
                    full = m.group(0)
                    if full in avail:
                        continue          # already correct
                    for cand in candidates(full):
                        if cand in avail:
                            t = re.sub(r'(?<![\w.])' + re.escape(full) +
                                       r'(?![\w$])', cand, t)
                            total += 1
                            break
                if t != s:
                    io.open(p, 'w', encoding='utf-8').write(t)
                    files += 1
    print('shortened %d qualified name(s) in %d file(s)' % (total, files))


if __name__ == '__main__':
    main()
