#!/usr/bin/env python3
"""Give javac's "not initialized in the default constructor" fields their
JVM default.

jadx emits classes whose original bytecode had no constructor at all and
left their `final` fields unassigned.  That is legal for the JVM verifier
but rejected by javac:

    error: variable $completeCallback not initialized in the default constructor
    error: 变量 heightRes 未在默认构造器中初始化
    error: 变量 call 可能尚未初始化
    error: variable call might not have been initialized

The observable value of such a field is the JVM default (null / 0 / false),
so writing that value as an initialiser is behaviour preserving.

The tool reads javac's own report -- so it knows the exact field -- and adds
the initialiser.  It is applied repeatedly, because one round can reveal the
next field.

The Chinese text is matched through code points, because the source file has
to stay ASCII: the transparent-encryption layer on this machine mangles
files that contain non-ASCII text.

Usage:  python fix_final_uninit2.py <javac-report-file> [<source-root>]
"""
import io
import os
import re
import sys

BS = chr(92)


def _cp(*codes):
    return ''.join(chr(c) for c in codes)


_ZH_ERR = _cp(0x9519, 0x8BEF)                              # error
_ZH_VAR = _cp(0x53D8, 0x91CF)                              # the variable
_ZH_NOTINIT = _cp(0x672A, 0x5728)                          # not ... in
_ZH_CTOR = _cp(0x9ED8, 0x8BA4, 0x6784, 0x9020, 0x5668)    # default constructor
_ZH_INIT = _cp(0x4E2D, 0x521D, 0x59CB, 0x5316)            # initialized
_ZH_MIGHTNOT = _cp(0x53EF, 0x80FD, 0x5C1A, 0x672A, 0x521D, 0x59CB, 0x5316)

_HEAD = (r'^(?P<file>[A-Za-z]:[\\/].*?\.java):(?P<line>\d+):\s*'
         r'(?:error|' + _ZH_ERR + r')\s*:\s*')

_A1 = r'variable\s+(?P<en>[\w$]+)\s+not initialized in the default constructor'
_A2 = (_ZH_VAR + r'\s+(?P<zh>[\w$]+)\s+' + _ZH_NOTINIT + r'.*?' + _ZH_CTOR +
       r'.*?' + _ZH_INIT)
_A3 = r'variable\s+(?P<en2>[\w$]+)\s+not initialized'
_A4 = (_ZH_VAR + r'\s+(?P<zh2>[\w$]+)\s+' + _ZH_NOTINIT + r'(?!.*' + _ZH_CTOR + r')')
_A5 = r'variable\s+(?P<en3>[\w$]+)\s+might not have been initialized'
_A6 = (_ZH_MIGHTNOT + r'.*?' + _ZH_VAR + r'\s*(?P<zh3>[\w$]+)')

PAT = re.compile(_HEAD + '(?:' + _A1 + '|' + _A2 + '|' + _A3 + '|' + _A4 +
                 '|' + _A5 + '|' + _A6 + ')', re.M)

DEFAULT_BY_TYPE = {
    'boolean': 'false',
    'byte': '0',
    'char': "'" + chr(92) + "0'",
    'short': '0',
    'int': '0',
    'long': '0L',
    'float': '0.0f',
    'double': '0.0d',
}


def strip_comments(text):
    text = re.sub(r'/\*.*?\*/', '', text, flags=re.S)
    text = re.sub(r'//[^\n]*', '', text)
    return text


def main():
    report = sys.argv[1]
    text = io.open(report, encoding='utf-8', errors='replace').read()
    hits = []
    for m in PAT.finditer(text):
        name = (m.group('en') or m.group('zh') or m.group('en2')
                or m.group('zh2') or m.group('en3') or m.group('zh3'))
        if not name or not m.group('line'):
            continue
        hits.append((m.group('file'), int(m.group('line')), name))
    if not hits:
        print('no uninitialised field reported')
        return 0
    byfile = {}
    for path, line, name in hits:
        byfile.setdefault(path, []).append((line, name))

    total = 0
    for path, items in byfile.items():
        try:
            s = io.open(path, encoding='utf-8', errors='replace').read()
        except OSError:
            continue
        lines = s.split('\n')
        changed = False
        for ln, name in items:
            # the declaration may be a field or a local, and may be far above
            # the use, so the whole file is searched
            for i in range(len(lines)):
                decl = strip_comments(lines[i])
                m = re.match(
                    r'^\s*(?:public|protected|private|static|final|\s)*'
                    r'([\w.$<>,\[\] ]+?)\s+' + re.escape(name) +
                    r'\s*(=[^;]*)?;\s*$', decl)
                if not m:
                    continue
                if m.group(2):
                    break            # already initialised
                typ = m.group(1).strip()
                base = typ.split('<')[0].strip()
                default = DEFAULT_BY_TYPE.get(base, 'null')
                lines[i] = lines[i].rstrip()
                if lines[i].endswith(';'):
                    lines[i] = lines[i][:-1].rstrip()
                lines[i] += ' = ' + default + ';'
                changed = True
                total += 1
                break
        if changed:
            io.open(path, 'w', encoding='utf-8').write('\n'.join(lines))
    print('initialised %d field(s)' % total)
    return 0


if __name__ == '__main__':
    sys.exit(main())
