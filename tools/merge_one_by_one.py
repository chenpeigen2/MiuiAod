#!/usr/bin/env python3
"""Merge the candidates into the project, one at a time.

A batch merge fails for a reason that is easy to miss: two candidates may
each compile on their own and still conflict, because one of them expects a
*different* version of a shared dependency than the other.  Merging them
together then produces errors that neither of them is responsible for, and
the whole batch is lost.

So every candidate is copied in, compiled, and rolled back if it does not
compile.  The build is forced to re-run, because the incremental compiler
keeps the classes of the files that were just removed -- a rolled-back class
would otherwise stay on the classpath and make the next candidate look
broken.
"""
import glob
import io
import os
import re
import shutil
import subprocess
import sys

BS = chr(92)
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
PROJECT = os.path.join(ROOT, 'MiuiAod', 'app', 'src', 'main', 'java')
TOOLS = os.path.join(ROOT, 'MiuiAod', 'tools')
ORIG = os.path.join(ROOT, '_depwork', 'classes-original.jar')
JAR = os.path.join(ROOT, 'MiuiAod', 'app', 'libs', 'classes.jar')
GRADLE = os.path.join(ROOT, 'MiuiAod', 'gradlew.bat')
CLASSDIR = os.path.join(ROOT, 'MiuiAod', 'app', 'build', 'intermediates',
                         'javac', 'debug', 'compileDebugJavaWithJavac', 'classes')

ERR = chr(0x9519) + chr(0x8BEF)          # the Chinese word for "error"


def load(p):
    with io.open(p, encoding='utf-8') as fh:
        return [l.strip() for l in fh if l.strip()]


def build(force=False):
    # An incremental build is the right model here: `--rerun-tasks` rebuilds
    # everything, and a single failing class then keeps the *other* classes
    # from being emitted, so the next candidate is judged against a half-built
    # project.  The rolled-back class's own `.class` file is removed by
    # `wipe()`, which is enough to keep the incremental state honest.
    cmd = [GRADLE, ':app:compileDebugJavaWithJavac']
    log = os.path.join(ROOT, '_depwork', 'build.log')
    with io.open(log, 'w', encoding='utf-8', errors='replace') as fh:
        r = subprocess.run(cmd, cwd=os.path.join(ROOT, 'MiuiAod'),
                           stdout=fh, stderr=subprocess.STDOUT, text=True,
                           encoding='utf-8', errors='replace')
    out = io.open(log, encoding='utf-8', errors='replace').read()
    errs = [l for l in out.splitlines()
            if '.java:' in l and (': error: ' in l or ': ' + ERR + ': ' in l)]
    return errs, out


def family(work, top):
    simple = top.rsplit('/', 1)[-1]
    out = []
    for p in glob.glob(os.path.join(work, *top.split('/')) + '*.java'):
        rel = os.path.relpath(p, work).replace(BS, '/')
        base = rel[:-5].rsplit('/', 1)[-1]
        if rel[:-5] != top and not base.startswith(simple + '$'):
            continue
        out.append((p, rel))
    return out


def put(work, top):
    n = 0
    for p, rel in family(work, top):
        d = os.path.join(PROJECT, *rel.split('/'))
        if os.path.exists(d):
            continue
        os.makedirs(os.path.dirname(d), exist_ok=True)
        shutil.copy2(p, d)
        n += 1
    return n


def wipe(top):
    """Remove the class's sources *and* the classes they compiled to."""
    simple = top.rsplit('/', 1)[-1]
    n = 0
    for p in glob.glob(os.path.join(PROJECT, *top.split('/')) + '*.java'):
        rel = os.path.relpath(p, PROJECT).replace(BS, '/')[:-5]
        base = rel.rsplit('/', 1)[-1]
        if rel != top and not base.startswith(simple + '$'):
            continue
        os.remove(p)
        n += 1
    for p in glob.glob(os.path.join(CLASSDIR, *top.split('/')) + '*.class'):
        os.remove(p)
    return n


def retrim():
    subprocess.run([sys.executable, os.path.join(TOOLS, 'trim_classes_jar.py'),
                    ORIG, JAR], capture_output=True)
    subprocess.run([sys.executable, os.path.join(TOOLS,
                                                'strip_enclosing_method.py'),
                    JAR], capture_output=True)


def main():
    work = sys.argv[1]
    tops = load(sys.argv[2])

    # start from a build that is known to be clean
    errs, out = build(force=True)
    if errs:
        print('the project does not compile before the merge:')
        print('\n'.join(errs[:10]))
        return 1

    kept = []
    failed = []
    for t in tops:
        simple = t.rsplit('/', 1)[-1]
        if simple in ('R', 'BuildConfig') or t.endswith('-IA'):
            continue
        if not family(work, t):
            continue
        put(work, t)
        errs, out = build(force=True)
        if errs:
            print('%-62s FAIL (%d)' % (t, len(errs)))
            for l in errs[:4]:
                print('      ' + l[:150])
            failed.append(t)
            wipe(t)
            build(force=True)
            continue
        print('%-62s OK' % t)
        kept.append(t)

    print('== trim the jar against the new compile output')
    retrim()
    errs, _ = build(force=True)
    print('== final build: %d error(s)' % len(errs))
    if errs:
        print('\n'.join(errs[:20]))
        return 1
    print('merged %d, failed %d' % (len(kept), len(failed)))
    with io.open(os.path.join(ROOT, '_depwork', 'merged_ok.txt'), 'w',
                 encoding='utf-8') as fh:
        fh.write('\n'.join(kept))
    with io.open(os.path.join(ROOT, '_depwork', 'merge_failed.txt'), 'w',
                 encoding='utf-8') as fh:
        fh.write('\n'.join(failed))
    return 0


if __name__ == '__main__':
    sys.exit(main())
