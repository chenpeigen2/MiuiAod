#!/usr/bin/env python3
"""Build a merged source tree for the jar-only top-level classes.

For every candidate top-level class we have up to three decompiler outputs
(jadx / CFR / Vineflower).  Each output is a *different* decompilation of the
same bytecode, so a defect in one is usually absent in another.

This script picks, per top-level class, the decompiler output that produced
the fewest javac errors (measured by probe_one.py), and lays the chosen files
out under `_depwork/work_src` so the repair passes can iterate on them.

Files are taken whole (top-level class + its `$` inner classes) so that the
inner/outer relationship stays consistent.
"""
import glob
import io
import json
import os
import shutil
import sys

BS = chr(92)
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))


def WORKSPACE(*parts):
    """Path inside the analysis workspace (`_depwork/` next to the project)."""
    return os.path.join(WORKSPACE_ROOT, *parts)


WORKSPACE_ROOT = os.environ.get(
    'MIUI_WORKSPACE',
    os.path.join(os.path.dirname(os.path.dirname(os.path.dirname(
        os.path.abspath(__file__)))), '_depwork'))
ORIG_JAR = os.path.join(WORKSPACE_ROOT, 'classes-original.jar')


CANDIDATES = {
    'jadx': WORKSPACE('miui_src'),
    'cfr': WORKSPACE('cfr_src'),
    'vf': WORKSPACE('vf_src'),
}
PROBE = {
    'jadx': WORKSPACE('probe_jadx.json'),
    'cfr': WORKSPACE('probe_cfr.json'),
    'vf': WORKSPACE('probe_vf.json'),
}
OUT = WORKSPACE('work_src')
PICK = WORKSPACE('picked.txt')

SYNTAX_KEYS = [
    'expected', 'illegal start', 'not a statement', 'invalid method declaration',
    'without \'try\'', 'without \'if\'', 'reached end of file',
    'class, interface, or enum', 'unclosed', 'malformed',
]

# Markers a decompiler leaves behind when it gives up on a class.  Such a file
# contains no source at all, so it must never be selected.
FAIL_MARKERS = (
    'Unable to decompile class',
    'Please report this to the',
    '$VF: Could not be decompiled',
    'Could not be decompiled',
    'java.lang.NullPointerException',
    'Decompilation failed',
    'Unable to fully decompile',
)


def is_syntax(err):
    return any(k in err for k in SYNTAX_KEYS)


def is_failed_output(path):
    """True when the decompiler gave up and left only an error dump."""
    try:
        s = io.open(path, encoding='utf-8', errors='replace').read()
    except OSError:
        return True
    if len(s.strip()) < 200:
        return True
    return any(m in s for m in FAIL_MARKERS)


def main():
    tops = [l.strip() for l in io.open(
        WORKSPACE('jaronly_tops.txt'), encoding='utf-8')
        if l.strip()]

    probes = {k: json.load(io.open(v, encoding='utf-8')) for k, v in PROBE.items()}

    # A decompiler output with *syntax* errors is unusable: javac stops at the
    # first parse error, so nothing after it is attributed and the class can
    # never be repaired mechanically.  Syntax health therefore dominates the
    # choice; the semantic error count only breaks ties.
    def score(tag, top):
        v = probes[tag].get(top, {})
        errs = v.get('errors', 10 ** 6)
        syn = sum(1 for e in v.get('sample', []) if is_syntax(e))
        return (syn, errs)

    def usable(tag, top):
        src = CANDIDATES[tag]
        f = os.path.join(src, top + '.java')
        if not os.path.exists(f):
            return False
        if is_failed_output(f):
            return False
        return True

    shutil.rmtree(OUT, ignore_errors=True)
    picked = []
    stats = {}
    for top in tops:
        best = None
        for tag in ('jadx', 'cfr', 'vf'):
            if not usable(tag, top):
                continue
            sc = score(tag, top)
            if best is None or sc < best[0]:
                best = (sc, tag)
        if best is None:
            print('NO USABLE SOURCE for', top)
            continue
        (syn, errs), tag = best
        stats[tag] = stats.get(tag, 0) + 1
        src = CANDIDATES[tag]
        simple = top.rsplit('/', 1)[-1]
        n = 0
        for p in glob.glob(os.path.join(src, top + '*.java')):
            # normalise to forward slashes: `top` uses '/', glob result uses os.sep
            rel = os.path.relpath(p, src).replace(BS, '/')
            base = rel[:-5].rsplit('/', 1)[-1]
            if rel[:-5] != top and not base.startswith(simple + '$'):
                continue
            dst = os.path.join(OUT, *rel.split('/'))
            os.makedirs(os.path.dirname(dst), exist_ok=True)
            shutil.copy2(p, dst)
            n += 1
        picked.append('%s\t%s\t%d\t%d' % (top, tag, errs, n))

    io.open(PICK, 'w', encoding='utf-8').write('\n'.join(picked))
    print('picked %d top(s): %s' % (len(picked), stats))
    for line in picked:
        top, tag, errs, n = line.split('\t')
        if int(errs) == 0:
            print('  CLEAN %-70s %s' % (top, tag))


if __name__ == '__main__':
    main()
