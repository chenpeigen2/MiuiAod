#!/usr/bin/env python3
"""List the classes the project source tree actually produces.

The binary jar may only keep the classes the source tree does *not* provide.
Deciding that from the source text alone is unreliable: javac also generates
anonymous classes (`Foo$1`), bridge methods and the `DefaultImpls` holders of
a Kotlin interface, none of which appear in the source as a declaration.

So the decision is made on the *compiled* result: the project's classes are
compiled, the produced `.class` files are listed, and the jar drops exactly
those.
"""
import glob
import io
import json
import os
import subprocess
import sys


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
PROJECT = os.path.join(ROOT, 'MiuiAod', 'app', 'src', 'main', 'java')
CLASSDIR = os.path.join(ROOT, 'MiuiAod', 'app', 'build', 'intermediates',
                         'javac', 'debug', 'compileDebugJavaWithJavac', 'classes')
OUT = workspace('source_classes.json')


def main():
    if not os.path.isdir(CLASSDIR):
        print('the project has not been compiled yet')
        return 1
    names = []
    for p in glob.glob(os.path.join(CLASSDIR, '**', '*.class'), recursive=True):
        rel = os.path.relpath(p, CLASSDIR).replace(os.sep, '/')
        names.append(rel[:-len('.class')])
    with io.open(OUT, 'w', encoding='utf-8') as fh:
        json.dump(sorted(names), fh, indent=1)
    print('%d class(es) produced by the source tree -> %s'
          % (len(names), OUT))
    return 0


if __name__ == '__main__':
    sys.exit(main())
