#!/usr/bin/env python3
"""Pick, per top-level class, the decompiler output that compiles best.

Three decompilers are available for the same bytecode: jadx, CFR 0.152 and
Vineflower 1.10.1.  They fail in different ways:

  * jadx keeps the overall structure but sometimes drops a local variable's
    declaration, leaving a raw register name (`r58`) in the source, and it
    cannot name the anonymous holder of an R8 switch-map table;
  * CFR reconstructs the control flow but emits `** GOTO lbl` markers and
    `Unable to resugar constructor` fragments that do not parse at all;
  * Vineflower produces readable code but sometimes emits *Kotlin* instead of
    Java, and gives up on some classes entirely.

So every candidate is **compiled in isolation** -- its dependencies resolved
from the original jar -- and the one with the fewest errors wins.  A batch
compile would be wrong: javac stops at the first parse error and never
attributes anything after it, so one broken file makes all the files after it
look clean.

Candidates that cannot possibly work are rejected up front:

  * a file that does not parse (checked with javac's parser only),
  * a file with a leaked register (`r58`), which means a local variable was
    lost and cannot be recovered mechanically,
  * a file with `<unrepresentable>`, whose switch-map holder only exists in
    the jar and would become unreadable once the enclosing class moves to the
    source tree.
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

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import syntax_check

CANDIDATES = {
    'jadx': workspace('miui_src'),
    'cfr': workspace('cfr_src'),
    'vf': workspace('vf_src'),
}
OUT = workspace('work_src')
WORK = workspace('pick_work')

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
    'Unable to decompile',
    # CFR emits pseudo local variables (`void var5_9;`) and jadx leaves a
    # placeholder where an anonymous class could not be named
    'invalid duplicate definition of identical inner class',
    # CFR marks the statements it could not place with `**`
    '** break;',
    '** continue;',
    '** return;',
)
# Vineflower sometimes emits *Kotlin* instead of Java (`fun f(var0: Int): Pair {`).
# That is not valid Java and cannot be compiled, so such a file is unusable.
KOTLIN_SYNTAX = re.compile(
    r'^\s*(?:fun\s+\w+\s*\(|val\s+\w+\s*[:=]|var\s+\w+\s*:\s*\w+|'
    r'private\s+(?:val|var)\s+\w+\s*:|'
    r'import\s+\w+\.\w+\s*$)', re.M)
# a lambda body whose name jadx had to rename is not a register leak
LAMBDA = re.compile(r'm\d+\$r8\$lambda\$[\w$]+')
REGISTER = re.compile(r'\br\d+\b')


def load_tops():
    p = workspace('rem2_tops.txt')
    with io.open(p, encoding='utf-8') as fh:
        return [l.strip() for l in fh if l.strip()]


def read(path):
    return io.open(path, encoding='utf-8', errors='replace').read()


def usable(path):
    """-> True when the file could in principle be compiled."""
    s = read(path)
    if len(s.strip()) < 200:
        return False
    if any(m in s for m in FAIL_MARKERS):
        return False
    if KOTLIN_SYNTAX.search(s):
        return False
    if REGISTER.search(LAMBDA.sub('L', s)):
        return False
    if '<unrepresentable>' in s:
        return False
    # CFR's pseudo local variable declarations are not valid Java
    if re.search(r'^\s*void\s+\w+;\s*$', s, re.M):
        return False
    # jadx sometimes loses the `try` a `catch` belongs to, or emits the
    # `catch` *before* the `try` it belongs to
    catches = [m.start() for m in re.finditer(r'^\s*catch\s*\(', s, re.M)]
    if catches:
        tries = [m.start() for m in re.finditer(r'^\s*try\s*[\{(:]', s, re.M)]
        if len(catches) > len(tries):
            return False
        # a `catch` must be preceded by a `try` -- not merely somewhere in
        # the file.  jadx sometimes emits the `catch` first, which is not
        # valid Java and cannot be repaired mechanically.
        for c in catches:
            if not any(t < c for t in tries):
                return False
            # the closest preceding `try` must not be separated from the
            # `catch` by another `catch`
            prev = [t for t in tries if t < c]
            if prev:
                between = s[max(prev):c]
                if re.search(r'^\s*catch\s*\(', between, re.M):
                    return False
    return True


def classpath():
    cp = io.open(workspace('cp2.txt'), encoding='utf-8',
                 errors='replace').read().strip().replace(BS, '/')
    return ('D:/code/MiuiAod/MiuiAod/app/libs/pag-stubs.jar;' +
            ORIG_JAR.replace(BS, '/') + ';' + cp)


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
    """Compile one candidate family in isolation; returns the error count."""
    src, top, cp, idx = args
    files = files_of(src, top)
    if not files:
        return (src, top, 10 ** 6)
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
    n = len([l for l in (r.stdout + r.stderr).splitlines()
             if re.search(r':\d+: error:', l)])
    return (src, top, n)


def main():
    tops = load_tops()
    cp = classpath()
    shutil.rmtree(WORK, ignore_errors=True)
    os.makedirs(WORK, exist_ok=True)

    # the candidates that could work at all
    cand = {}
    for top in tops:
        for tag in ('jadx', 'cfr', 'vf'):
            src = CANDIDATES[tag]
            f = os.path.join(src, *top.split('/')) + '.java'
            if not os.path.exists(f):
                continue
            files = files_of(src, top)
            if not files:
                continue
            # a single unusable file in the family makes the whole family
            # unusable: the missing member would be in neither the jar nor
            # the source tree
            if any(not usable(p) for p in files):
                continue
            cand.setdefault(top, []).append((tag, f))
    print('candidates: %d top(s)' % len(cand))

    # compile every candidate family in isolation
    tasks = []
    for top, lst in cand.items():
        for tag, f in lst:
            tasks.append((CANDIDATES[tag], top, cp, len(tasks)))
    scores = {}
    with ThreadPoolExecutor(max_workers=12) as ex:
        for n, (src, top, errs) in enumerate(
                ex.map(compile_family, tasks), 1):
            scores[(src, top)] = errs
            if n % 100 == 0:
                print('  compiled %d/%d' % (n, len(tasks)), flush=True)

    # pick the best per top
    best = {}
    for top, lst in cand.items():
        ranked = sorted(lst, key=lambda tf: (scores[(CANDIDATES[tf[0]], top)],
                                                 tf[0]))
        best[top] = ranked[0][0]

    # copy the chosen candidate into the working tree
    shutil.rmtree(OUT, ignore_errors=True)
    for top, tag in best.items():
        src = CANDIDATES[tag]
        simple = top.rsplit('/', 1)[-1]
        files = files_of(src, top)
        # a single unusable file in the family makes the whole family
        # unusable: the missing member would be in neither the jar nor the
        # source tree
        if any(not usable(p) for p in files):
            continue
        for p in files:
            rel = os.path.relpath(p, src).replace(BS, '/')
            d = os.path.join(OUT, *rel.split('/'))
            os.makedirs(os.path.dirname(d), exist_ok=True)
            if not os.path.exists(d):
                shutil.copy2(p, d)

    with io.open(workspace('pick_scores.json'), 'w',
                 encoding='utf-8') as fh:
        json.dump({top: scores[(CANDIDATES[tag], top)] for top, tag in best.items()},
                  fh, indent=1, sort_keys=True)
    zero = sum(1 for top, tag in best.items()
               if scores[(CANDIDATES[tag], top)] == 0)
    print('chosen: %d top(s), %d already clean' % (len(best), zero))


if __name__ == '__main__':
    main()
