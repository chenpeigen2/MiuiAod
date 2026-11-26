#!/usr/bin/env python3
"""Per-top-level-class isolated compile probe.

Compiling all candidates at once is misleading: one broken file stops javac
before attribution, so *other* files look clean when they are not, and files
that only reference broken classes get spurious errors.

This probe compiles each candidate top-level class **alone**, with every
dependency resolved from the original jars (so nothing cascades).  A class is
`clean` only if it compiles with zero errors on its own.

Usage:
    python _depwork/probe_one.py <srcdir> <out-json>
"""
import glob
import io
import json
import os
import re
import shutil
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
from concurrent.futures import ThreadPoolExecutor

BS = chr(92)
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
ORIG_JAR = workspace('classes-original.jar')
WORK = workspace('probe_one')


def classpath():
    cp = io.open(workspace('cp2.txt'), encoding='utf-8',
                 errors='replace').read().strip().replace(BS, '/')
    # the jar holds *every* class under test, so dependencies never cascade.
    # It is the copy with the broken `EnclosingMethod` attributes removed:
    # an inner class whose outer class is under test would otherwise be
    # unreadable for javac.
    jar = workspace('classes-fixed.jar')
    if not os.path.exists(jar):
        shutil.copy2(ORIG_JAR, jar)
        subprocess.run([sys.executable,
                        os.path.join(ROOT, 'MiuiAod', 'tools',
                                     'strip_enclosing_method.py'), jar],
                       capture_output=True)
    return 'D:/code/MiuiAod/MiuiAod/app/libs/pag-stubs.jar;' + \
        jar.replace(BS, '/') + ';' + cp


def tops_of(srcdir):
    tops = []
    for p in glob.glob(os.path.join(srcdir, '**', '*.java'), recursive=True):
        rel = os.path.relpath(p, srcdir).replace(BS, '/')[:-5]
        if '$' in rel.rsplit('/', 1)[-1]:
            continue
        tops.append(rel)
    return sorted(tops)


def files_of(srcdir, top):
    stem = os.path.join(srcdir, top.replace('/', os.sep))
    simple = top.rsplit('/', 1)[-1]
    out = []
    for p in glob.glob(stem + '*.java'):
        rel = os.path.relpath(p, srcdir).replace(BS, '/')[:-5]
        base = rel.rsplit('/', 1)[-1]
        if rel == top or base.startswith(simple + '$'):
            out.append(p)
    return sorted(out)


def probe(args):
    srcdir, top, cp, idx = args
    files = files_of(srcdir, top)
    out = os.path.join(WORK, 'out', str(idx))
    shutil.rmtree(out, ignore_errors=True)
    os.makedirs(out, exist_ok=True)
    af = os.path.join(WORK, 'args', '%d.txt' % idx)
    os.makedirs(os.path.dirname(af), exist_ok=True)
    with io.open(af, 'w', encoding='utf-8') as fh:
        fh.write('-encoding UTF-8\n-nowarn\n-proc:none\n-Xmaxerrs 10000\n'
                 '-source 17\n-target 17\n')
        fh.write('-d "%s"\n' % out.replace(BS, '/'))
        fh.write('-cp "%s"\n' % cp)
        for f in files:
            fh.write('"%s"\n' % os.path.abspath(f).replace(BS, '/'))
    r = subprocess.run(['javac', '-J-Duser.language=en', '-J-Duser.country=US',
                        '@' + af], capture_output=True, text=True,
                       encoding='utf-8', errors='replace')
    text = r.stdout + r.stderr
    errs = [l for l in text.splitlines() if re.search(r':\d+: error:', l)]
    return top, len(errs), errs[:6]


def main():
    srcdir = sys.argv[1]
    outjson = sys.argv[2]
    shutil.rmtree(WORK, ignore_errors=True)
    cp = classpath()
    tops = tops_of(srcdir)
    print('probing %d top(s) from %s' % (len(tops), srcdir))
    tasks = [(srcdir, t, cp, i) for i, t in enumerate(tops)]
    res = {}
    with ThreadPoolExecutor(max_workers=12) as ex:
        for n, (top, count, errs) in enumerate(ex.map(probe, tasks), 1):
            res[top] = {'errors': count, 'sample': errs}
            if n % 50 == 0:
                print('  %d/%d' % (n, len(tops)))
    clean = sorted(t for t, v in res.items() if v['errors'] == 0)
    print('clean: %d / %d' % (len(clean), len(tops)))
    with io.open(outjson, 'w', encoding='utf-8') as fh:
        json.dump(res, fh, indent=1, sort_keys=True)
    with io.open(outjson.replace('.json', '.clean.txt'), 'w',
                 encoding='utf-8') as fh:
        fh.write('\n'.join(clean))


if __name__ == '__main__':
    main()
