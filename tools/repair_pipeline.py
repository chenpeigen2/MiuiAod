#!/usr/bin/env python3
"""The deterministic source-repair pipeline for the jar-only classes.

Steps, in order:

  1. fix_imports.py      -- jadx resolved a class to the wrong package
  2. restore_enums.py    -- jadx could not restore Kotlin enums
  3. inline_valueclass.py-- Kotlin value-class (`-impl`) accessors
  4. inline_defaults.py  -- Kotlin `$default` static bridges
  5. inline_ctors.py     -- Kotlin `DefaultConstructorMarker` constructor bridges
  6. R$nested -> R.nested -- jadx's `R$string.foo` spelling
  7. align_signatures.py -- align a method's signature with the one it overrides

Every step is idempotent: running the pipeline twice yields the same result,
so it can be re-applied after a source tree is refreshed from `miui_src`.
"""
import io
import os
import re
import subprocess
import sys

BS = chr(92)
HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)


def run(script, *args):
    cmd = [sys.executable, os.path.join(HERE, script)] + list(args)
    r = subprocess.run(cmd, capture_output=True, text=True,
                       encoding='utf-8', errors='replace')
    for l in r.stdout.splitlines():
        if l.strip():
            print('   ' + l)
    if r.returncode:
        print(r.stderr[-1500:])


R_SUB = re.compile(r'\b(?:com\.miui\.[\w.]*?\.)?R\$(\w+)\.')


def fix_r_nested(root):
    files = 0
    for r, _, fs in os.walk(root):
        for f in fs:
            if not f.endswith('.java'):
                continue
            p = os.path.join(r, f)
            s = io.open(p, encoding='utf-8', errors='replace').read()
            t = R_SUB.sub(r'R.\1.', s)
            if t != s:
                io.open(p, 'w', encoding='utf-8').write(t)
                files += 1
    print('   R$nested -> R.nested: %d file(s)' % files)


def main():
    root = sys.argv[1]
    print('== fix wrong package in imports')
    run('fix_imports.py', root)
    print('== restore Kotlin enums')
    run('restore_enums.py', root)
    print('== align overridden signatures')
    run('align_signatures.py', root)
    print('== parameterise raw generic constructions')
    run('fix_raw_types.py', root)
    print('== resolve switch-map holders')
    run('fix_unrepresentable.py', root)
    print('== move anonymous super() calls')
    run('fix_super_call.py', root)
    print('== resolve simple-name import clashes')
    run('fix_import_clash.py', root)
    print('== add FunctionN invoke() bridges')
    run('fix_function_arity.py', root)
    print('== remove duplicated @Override annotations')
    run('fix_dup_override.py', root)
    print('== shorten duplicated qualified type names')
    run('fix_double_names.py', root)
    print('== inline value-class accessors')
    run('inline_valueclass.py', root)
    print('== inline $default bridges')
    run('inline_defaults.py', root)
    print('== inline constructor bridges')
    run('inline_ctors.py', os.path.join(HERE, 'dc_javap.txt'), root)
    print('== R$nested -> R.nested')
    fix_r_nested(root)


if __name__ == '__main__':
    main()
