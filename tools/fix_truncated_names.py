#!/usr/bin/env python3
"""Restore the class name that a truncated qualified name lost.

An early version of the name repair dropped the *class* part of a qualified
name, so `miuix.recyclerview.widget.RecyclerView` became
`miuix.recyclerview.widget` -- a package, not a type:

    error: cannot find symbol
      public abstract miuix.recyclerview.widget createItemList();
        symbol:   class widget

The repair restores the class name.  A truncated name is recognised by the
fact that it names a *package* rather than a class; the class is then the one
the package holds -- or, when the package holds several, the one whose name
the file mentions elsewhere.
"""
import collections
import io
import os
import re
import sys
import zipfile

BS = chr(92)

# a qualified name used as a type: `a.b.C name`
QUALIFIED_TYPE = re.compile(
    r'\b((?:[a-z][\w$]*\.){1,8}[a-z][\w$]*)\s+([A-Za-z_$][\w$]*)\s*([=;)])')

CLASS_INDEX = os.path.join(
    os.path.dirname(os.path.dirname(os.path.abspath(__file__))),
    '_depwork', 'classes-original.jar')


def indexes():
    """-> (classes, packages)"""
    classes = set()
    packages = set()
    jars = [CLASS_INDEX,
            os.path.join(os.path.dirname(os.path.dirname(
                os.path.abspath(__file__))), 'MiuiAod', 'app', 'libs',
                'hiddenapi-stubs.jar'),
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
            classes.add(fq)
            pkg, _, cls = fq.rpartition('.')
            packages.add(pkg)
            parts = pkg.split('.')
            for i in range(len(parts) - 1, 0, -1):
                packages.add('.'.join(parts[:i]))
    return classes, packages


def main():
    classes, packages = indexes()
    # the classes a package holds, directly or through its sub-packages
    by_pkg = collections.defaultdict(set)
    for fq in classes:
        pkg, _, cls = fq.rpartition('.')
        by_pkg[pkg].add(cls.split('$')[0])
        parts = pkg.split('.')
        for i in range(len(parts) - 1, 0, -1):
            by_pkg['.'.join(parts[:i])].add(cls.split('$')[0])

    total = files = 0
    for root in sys.argv[1:]:
        for r, _, fs in os.walk(root):
            for f in fs:
                if not f.endswith('.java'):
                    continue
                p = os.path.join(r, f)
                s = io.open(p, encoding='utf-8', errors='replace').read()
                t = s
                for m in QUALIFIED_TYPE.finditer(s):
                    pkg = m.group(1)
                    if pkg not in packages:
                        continue          # it is a class after all
                    cands = sorted(by_pkg.get(pkg, ()))
                    if not cands:
                        continue
                    # prefer the class the file mentions by its simple name
                    pick = None
                    for c in cands:
                        if re.search(r'\b%s\b' % re.escape(c), s):
                            pick = c
                            break
                    if pick is None:
                        if len(cands) != 1:
                            continue
                        pick = cands[0]
                    # never extend a name that already ends in the class
                    if pkg.endswith('.' + pick):
                        continue
                    t = re.sub(r'(?<![\w.])' + re.escape(pkg) + r'(?![\w$])',
                               pkg + '.' + pick, t)
                    total += 1
                if t != s:
                    io.open(p, 'w', encoding='utf-8').write(t)
                    files += 1
    print('restored %d truncated name(s) in %d file(s)' % (total, files))


if __name__ == '__main__':
    main()
