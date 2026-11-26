#!/usr/bin/env python3
"""Inline Kotlin's value-class (`-impl`) accessors, for any owner class.

Kotlin compiles a value class (here `kotlin.Result` and
`kotlinx.coroutines.channels.ChannelResult`) to a class whose *underlying*
value travels as `Object`, with the real API exposed through static
`...-impl` accessors.  Those names contain a `-`, which is not a legal Java
identifier, so `javac` can neither declare nor call them.

jadx works around that by renaming them to `m<hash><name>` -- but the jar
holds no such member, so the call is broken either way.  The fix is to
inline the accessor, using the semantics read from the original bytecode:

    <Owner>.constructor-impl(Object)      -> identity
    <Owner>.exceptionOrNull-impl(Object)  -> (v instanceof Failure)
                                               ? ((Failure) v).exception
                                               : null
    <Owner>.isFailure-impl(Object)         -> v instanceof Failure
    <Owner>.isSuccess-impl(Object)         -> !(v instanceof Failed)

The `instanceof` target is the owner's own nested "failure" class, which is
a public class in the APK's jar, so the inlined expression compiles and
behaves identically.
"""
import io
import os
import re
import sys
import zipfile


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
ORIG_JAR = workspace('classes-original.jar')

CALL = re.compile(r'\b([A-Z][\w$]*)\s*\.\s*m(\d+)(\w+)\s*\(')
IDENT = re.compile(r'[A-Za-z_$][\w$]*')

# accessor base name -> (owner simple name, nested failure class or None)
ACCESSORS = {
    'constructorimpl': ('Result', None),
    'exceptionOrNullimpl': ('Result', 'Failure'),
    'isFailureimpl': ('Result', 'Failure'),
    'isSuccessimpl': ('ChannelResult', 'Failed'),
}


def split_args(text, start):
    """Split the argument list that starts right after '('. Returns (args, end)."""
    depth = 0
    args = []
    cur = []
    i = start
    n = len(text)
    ternary = 0
    in_str = None
    while i < n:
        ch = text[i]
        if in_str:
            cur.append(ch)
            if ch == '\\' and i + 1 < n:
                cur.append(text[i + 1])
                i += 2
                continue
            if ch == in_str:
                in_str = None
            i += 1
            continue
        if ch in '"\'':
            in_str = ch
            cur.append(ch)
            i += 1
            continue
        if ch in '([{':
            depth += 1
        elif ch in ')]}':
            if ch == ')' and depth == 0:
                args.append(''.join(cur).strip())
                return args, i
            depth -= 1
        elif ch == ',' and depth == 0 and ternary == 0:
            args.append(''.join(cur).strip())
            cur = []
            i += 1
            continue
        elif ch == '?' and depth == 0:
            ternary += 1
        elif ch == ':' and depth == 0 and ternary > 0:
            ternary -= 1
        cur.append(ch)
        i += 1
    raise ValueError('unbalanced')


def owner_fqn(simple):
    """Resolve a simple owner name to its FQN using the original jar."""
    z = zipfile.ZipFile(ORIG_JAR)
    hits = []
    for n in z.namelist():
        if not n.endswith('.class'):
            continue
        fqn = n[:-6].replace('/', '.')
        if fqn.rsplit('$', 1)[-1].rsplit('.', 1)[-1] == simple:
            hits.append(fqn)
    return hits


def resolve_owner(simple, fail):
    """The FQN of the owner class, preferring the one that has the nested
    failure class (`kotlin.Result$Failure`, `ChannelResult$Failed`)."""
    z = zipfile.ZipFile(ORIG_JAR)
    names = set(n[:-6].replace('/', '.') for n in z.namelist() if n.endswith('.class'))
    hits = [f for f in names if f.rsplit('$', 1)[-1].rsplit('.', 1)[-1] == simple]
    if fail:
        # the nested failure class is `<simple>$<fail>`
        exact = [f for f in names if f.endswith('.' + simple + '$' + fail)
                 or f == simple + '$' + fail]
        if exact:
            # prefer the shortest package, then the shortest name
            return sorted(exact, key=lambda f: (f.count('.'), len(f)))[0]
    if hits:
        return sorted(hits, key=lambda f: (f.count('.'), len(f)))[0]
    return simple


def inline_expr(base, arg, owner_fq):
    """The Java expression equivalent to the value-class accessor.

    `owner_fq` is the FQN of the nested failure class (`kotlin.Result$Failure`).
    """
    owner, fail = ACCESSORS[base]
    if fail is None:
        return arg
    fail_fq = owner_fq
    # `fail_fq` is the *binary* name (`kotlin.Result$Failure`); in Java
    # source a nested class is named with a dot.
    src_fq = fail_fq.replace('$', '.')
    if base == 'exceptionOrNullimpl':
        return ('((%s) instanceof %s ? ((%s) (%s)).exception : null)'
                % (arg, src_fq, src_fq, arg))
    if base == 'isFailureimpl':
        return '((%s) instanceof %s)' % (arg, src_fq)
    if base == 'isSuccessimpl':
        return '(!((%s) instanceof %s))' % (arg, src_fq)
    return None


def _end_of_statement(src, end):
    """The index just after the statement that ends at `end`."""
    i = end + 1
    while i < len(src) and src[i] in ' \t':
        i += 1
    if i < len(src) and src[i] == ';':
        i += 1
    return i


def _is_standalone_statement(src, start):
    """True when the call starting at `start` is a statement of its own.

    Kotlin's value classes are often used to *carry* a value that the caller
    ignores (`Result.constructor-impl(x)` as a statement).  In that case the
    identity call can be dropped entirely.
    """
    line_start = src.rfind('\n', 0, start) + 1
    if src[line_start:start].strip():
        return False
    # find the end of the call
    depth = 0
    i = start
    n = len(src)
    while i < n:
        c = src[i]
        if c == '(':
            depth += 1
        elif c == ')':
            depth -= 1
            if depth == 0:
                break
        i += 1
    line_end = src.find('\n', i)
    if line_end < 0:
        line_end = n
    return src[i + 1:line_end].strip() in ('', ';')


def _declare_tmp(src, pos, name, expr):
    """Bind `expr` to `name` on its own line above the current statement."""
    line_start = src.rfind('\n', 0, pos) + 1
    prefix = src[line_start:pos]
    if prefix.strip():
        return None
    indent = re.match(r'[ \t]*', prefix).group(0)
    return ('\n' + indent + 'Object ' + name + ' = (' + expr + ');\n' + indent)


def rewrite(path, owners):
    src = io.open(path, encoding='utf-8', errors='replace').read()
    out = []
    pos = 0
    n = 0
    for m in CALL.finditer(src):
        if m.start() < pos:
            continue
        owner_simple = m.group(1)
        base = m.group(3)
        spec = ACCESSORS.get(base)
        if spec is None or spec[0] != owner_simple:
            continue
        owner_fq = owners.get(owner_simple)
        if owner_fq is None:
            continue
        try:
            args, end = split_args(src, m.end())
        except ValueError:
            continue
        if len(args) != 1:
            continue
        arg = args[0]
        simple = bool(re.fullmatch(r'[\w.]+', arg)) or arg.startswith('(')
        decl = ''
        if base == 'constructorimpl':
            # `constructor-impl` is the identity function.  When the call is
            # a statement on its own -- which is how Kotlin's `Result` is used
            # to carry a value that is immediately discarded -- the whole
            # expression can go.  Otherwise the argument is the value.
            if _is_standalone_statement(src, m.start()):
                out.append(src[pos:m.start()])
                pos = _end_of_statement(src, end)
                n += 1
                continue
            real = '(' + arg + ')'
        elif simple:
            real = inline_expr(base, arg, owner_fq)
        else:
            tmp = '_vc_' + base
            real = inline_expr(base, tmp, owner_fq)
            if real is None:
                continue
            decl = _declare_tmp(src, m.start(), tmp, arg)
            if decl is None:
                continue
        if real is None:
            continue
        out.append(src[pos:m.start()])
        out.append(decl)
        out.append(real)
        pos = end + 1
        n += 1
    if not n:
        return 0
    out.append(src[pos:])
    io.open(path, 'w', encoding='utf-8').write(''.join(out))
    return n


def main():
    owners = {}
    for base, (owner, fail) in ACCESSORS.items():
        owners[owner] = resolve_owner(owner, fail)
    print('value-class owners: %s' % owners)
    total = files = 0
    for root in sys.argv[1:]:
        for r, _, fs in os.walk(root):
            for f in fs:
                if not f.endswith('.java'):
                    continue
                p = os.path.join(r, f)
                k = rewrite(p, owners)
                if k:
                    total += k
                    files += 1
    print('inlined %d value-class accessor call(s) in %d file(s)' % (total, files))


if __name__ == '__main__':
    main()
