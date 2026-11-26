#!/usr/bin/env python3
"""Choose, per top-level class, the decompiler output that is most likely to
compile, and lay it out for the repair passes.

The candidates come from three decompilers (jadx, CFR, Vineflower) that
decompile the same bytecode differently and therefore fail differently:

  * jadx keeps the structure but sometimes drops a local variable's
    declaration, leaving a raw register name (`r58`) behind;
  * CFR rebuilds the control flow but emits `** GOTO lbl` markers and
    `Unable to resugar constructor` fragments that do not parse;
  * Vineflower sometimes emits *Kotlin* instead of Java and gives up on some
    classes entirely.

Every candidate family is therefore compiled **in isolation** -- its
dependencies resolved from the original jar -- and the one with the fewest
errors wins.  A batch compile would be wrong: javac stops at the first parse
error and never attributes anything after it, so one broken file makes all
the files after it look clean.

Usage:
    python pick_best3.py <base-dir> <tops-file> [<out-dir>]
"""
import glob
import io
import json
import os
import re
import shutil
import subprocess
import sys
from concurrent.futures import ThreadPoolExecutor

BS = chr(92)
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))

FAIL_MARKERS = (
    'Unable to decompile class',
    'Please report this to the',
    '$VF: Could not be decompiled',
    'Could not be decompiled',
    'Decompilation failed',
    'Unable to fully decompile',
    '** GOTO lbl',
    '** continue',
    '** while (true)',
    '** Unable to resugar',
    'Unable to resugar constructor',
    '$VF: Unable to resugar',
)
KOTLIN_SYNTAX = re.compile(
    r'^\s*(?:fun\s+\w+\s*\(|val\s+\w+\s*[:=]|var\s+\w+\s*:\s*\w+|'
    r'private\s+(?:val|var)\s+\w+\s*:|'
    r'import\s+\w+\.\w+\s*$)', re.M)
LAMBDA = re.compile(r'm\d+\$r8\$lambda\$[\w$]+')
REGISTER = re.compile(r'\br\d+\b')


def read(path):
    return io.open(path, encoding='utf-8', errors='replace').read()


def usable(path):
    s = read(path)
    if len(s.strip()) < 200:
        return False
    if any(m in s for m in FAIL_MARKERS):
        return False
    if KOTLIN_SYNTAX.search(s):
        return False
    if REGISTER.search(LAMBDA.sub('L', s)):
        return False
    return True


def classpath():
    cp = read(os.path.join(ROOT, '_depwork', 'cp2.txt')).strip().replace(BS, '/')
    jar = os.path.join(ROOT, '_depwork', 'classes-fixed.jar')
    if not os.path.exists(jar):
        orig = os.path.join(ROOT, '_depwork', 'classes-original.jar')
        shutil.copy2(orig, jar)
        subprocess.run([sys.executable, os.path.join(
            ROOT, 'MiuiAod', 'tools', 'strip_enclosing_method.py'), jar],
            capture_output=True)
    return ('D:/code/MiuiAod/MiuiAod/app/libs/pag-stubs.jar;' +
            jar.replace(BS, '/') + ';' + cp)


def files_of(src, top):
    simple = top.rsplit('/', 1)[-1]
    out = []
    for p in glob.glob(os.path.join(src, *top.split('/')) + '*.java'):
        rel = os.path.relpath(p, src).replace(BS, '/')[:-5]
        base = rel.rsplit('/', 1)[-1]
        if rel == top or base.startswith(simple + '$'):
            out.append(p)
    return sorted(out)


def compile_family(args):
    src, top, cp, idx, work = args
    files = files_of(src, top)
    if not files:
        return (src, top, 10 ** 6)
    out = os.path.join(work, 'out', str(idx))
    shutil.rmtree(out, ignore_errors=True)
    os.makedirs(out, exist_ok=True)
    af = os.path.join(work, 'args', '%d.txt' % idx)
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
    n = len([l for l in (r.stdout + r.stderr).splitlines()
             if re.search(r':\d+: error:', l)])
    return (src, top, n)


def main():
    base = sys.argv[1]
    tops_file = sys.argv[2]
    out_dir = sys.argv[3] if len(sys.argv) > 3 else os.path.join(base, 'work')
    tops = [l.strip() for l in io.open(tops_file, encoding='utf-8') if l.strip()]
    work = os.path.join(base, 'pick_work')
    shutil.rmtree(work, ignore_errors=True)
    os.makedirs(work, exist_ok=True)
    cp = classpath()

    cand = {}
    for top in tops:
        for tag in ('jadx', 'cfr', 'vf'):
            src = os.path.join(base, tag)
            f = os.path.join(src, *top.split('/')) + '.java'
            if os.path.exists(f) and usable(f):
                cand.setdefault(top, []).append((tag, src))

    tasks = []
    for top, lst in cand.items():
        for tag, src in lst:
            tasks.append((src, top, cp, len(tasks), work))
    scores = {}
    with ThreadPoolExecutor(max_workers=12) as ex:
        for n, (src, top, errs) in enumerate(ex.map(compile_family, tasks), 1):
            scores[(src, top)] = errs
            if n % 100 == 0:
                print('  compiled %d/%d' % (n, len(tasks)), flush=True)

    shutil.rmtree(out_dir, ignore_errors=True)
    best = {}
    for top, lst in cand.items():
        ranked = sorted(lst, key=lambda tf: (scores[(tf[1], top)], tf[0]))
        best[top] = ranked[0]
    for top, (tag, src) in best.items():
        for p in files_of(src, top):
            if not usable(p):
                continue
            rel = os.path.relpath(p, src).replace(BS, '/')
            d = os.path.join(out_dir, *rel.split('/'))
            os.makedirs(os.path.dirname(d), exist_ok=True)
            if not os.path.exists(d):
                shutil.copy2(p, d)

    with io.open(os.path.join(base, 'scores.json'), 'w', encoding='utf-8') as fh:
        json.dump({top: scores[(best[top][1], top)] for top in best}, fh,
                  indent=1, sort_keys=True)
    clean = [t for t in best if scores[(best[t][1], t)] == 0]
    print('candidates: %d, clean: %d -> %s' % (len(best), len(clean), out_dir))


if __name__ == '__main__':
    main()
