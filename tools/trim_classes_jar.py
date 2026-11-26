#!/usr/bin/env python3
"""从原 APK dex 合并出的 classes.jar 中裁掉已改为 Maven 依赖的包。

原 jar 由 dex2jar 从原始 APK 的 dex 生成（20801 条），其中一部分第三方库
可以精确还原为 Maven 坐标。本脚本把这些包删掉，只保留无法从 Maven 获取、
或带资源会与本地 res 冲突的类。

用法：
    python tools/trim_classes_jar.py <原 classes.jar> <输出 classes.jar>

裁剪结果必须仍能通过 `assembleDebug` 与 `tools/verify_apk.py`，否则说明
被删掉的包里还有只存在于 jar 的类。
"""

import argparse
import glob
import io
import os
import re
import sys
import zipfile

REPO_ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
JAVA_SOURCE_ROOT = os.path.join(REPO_ROOT, "app", "src", "main", "java")

# 已改为 Maven 依赖、且版本经类集合逐版本比对确认过的包。
MAVEN_PACKAGES = [
    "io/reactivex/rxjava3/",     # io.reactivex.rxjava3:rxjava:3.1.12 / rxandroid:3.0.2
    "com/google/gson/",          # com.google.code.gson:gson:2.11.0
    "org/greenrobot/eventbus/",  # org.greenrobot:eventbus:3.3.1
    "org/greenrobot/greendao/",  # org.greenrobot:greendao:3.3.0
    # kotlinx/coroutines/guava is excluded from this prefix on purpose: the Maven
    # artifact kotlinx-coroutines-guava:1.9.0 needs Guava core (Futures,
    # internal.InternalFutures, ...), and Guava is deliberately absent from the
    # original APK.  The jar keeps the R8-shrunk copy instead, which reproduces the
    # original APK's reference graph exactly.  See KEEP_FROM_JAR below.
    "kotlinx/coroutines/",       # org.jetbrains.kotlinx:kotlinx-coroutines-*:1.9.0
    "_COROUTINE/",               # 同上，coroutines 内部调试包
    "okio/",                     # com.squareup.okio:okio:1.17.4
    "org/reactivestreams/",      # rxjava3 的传递依赖
]

# 故意保留、不 Maven 化的包，改由 build.gradle.kts 里 exclude 传递依赖：
#   androidx/*、com.google.android.material  -> 带 res 与固定 public id，会与原包冲突
#   com/bumptech/glide、com/airbnb/lottie     -> AAR 带 res/values，同上
#   kotlin/*、org/jetbrains/*、org/intellij/*、com/google/errorprone/*
#                                            -> 原包已打进 dex，排除传递依赖即可


# Packages that must come from the original jar even though a Maven artifact with the
# same prefix is declared.  The jar copy is R8-shrunk against the original APK's exact
# dependency set, so swapping in the full Maven artifact would introduce references to
# libraries the original APK never had (see kotlinx/coroutines/guava + Guava core).
KEEP_FROM_JAR = [
    "kotlinx/coroutines/guava/",
]


def is_maven_provided(name):
    if any(name.startswith(p) for p in KEEP_FROM_JAR):
        return False
    return any(name.startswith(p) for p in MAVEN_PACKAGES)


def source_class_names():
    """The set of class names the source tree provides.

    The list is taken from the *compiled* project, not from the source text:
    javac also generates classes that never appear in the source -- the
    anonymous `Foo$1`, the `DefaultImpls` holder of a Kotlin interface, the
    `access$NNN` bridges -- and a source-text scan cannot see them.  Deciding
    from the source alone leaves those classes in the jar as well, and the dex
    then holds them twice.

    When the project has not been compiled the list falls back to the source
    text, which is good enough for a first trim.
    """
    compiled = os.path.join(os.path.dirname(os.path.abspath(__file__)),
                            "..", "app", "build", "intermediates", "javac",
                            "debug", "compileDebugJavaWithJavac", "classes")
    compiled = os.path.normpath(compiled)
    if os.path.isdir(compiled):
        names = set()
        for path in glob.glob(os.path.join(compiled, "**", "*.class"),
                              recursive=True):
            rel = os.path.relpath(path, compiled).replace(os.sep, "/")
            names.add(rel[:-len(".class")])
        if names:
            return names

    prefixes = set()
    for path in glob.glob(os.path.join(JAVA_SOURCE_ROOT, "**", "*.java"), recursive=True):
        rel = os.path.relpath(path, JAVA_SOURCE_ROOT)
        stem = rel[:-len(".java")].replace(os.sep, "/")
        prefixes.add(stem)
        try:
            text = io.open(path, encoding="utf-8", errors="replace").read()
        except OSError:
            continue
        names = set(re.findall(
            r"\b(?:class|interface|enum)\s+([A-Za-z_$][A-Za-z0-9_$]*)", text))
        simple = stem.rsplit("/", 1)[-1]
        for n in names:
            if n == simple:
                continue
            prefixes.add(stem + "$" + n)
    return prefixes



def is_source_provided(name, prefixes):
    if not name.endswith(".class"):
        return False
    stem = name[:-len(".class")]
    # R8 synthesises `Foo-IA` ("instant accessor") companions next to a class Foo.
    # When Foo itself is rebuilt from source, D8 regenerates the accessor from the
    # fresh bytecode, so the jar's stale copy would collide with it.  Drop it with
    # its owner rather than keeping a duplicate definition in the APK.
    # AGP generates the `R` and `BuildConfig` classes of the *app* module;
    # the jar's copies were compiled against a different resource table and
    # would shadow the generated ones.  The other packages' `R` classes
    # come from the jar and have to stay.
    if stem.startswith('com/miui/aod/'):
        simple = stem.rsplit('/', 1)[-1]
        if simple == 'R' or simple.startswith('R$') or simple == 'BuildConfig':
            return True
    if stem.endswith("-IA") and stem[:-3] in prefixes:
        return True
    # exact match: the source declares the nested types it really has, and
    # the jar keeps the ones it does not
    if stem in prefixes:
        return True
    idx = stem.rfind('$')
    if idx > 0:
        outer = stem[:idx]
        simple = stem[idx + 1:]
        if outer in prefixes:
            # The source rebuilds the outer class, so javac regenerates its
            # anonymous classes -- `Foo$1`, `Foo$2`, ... -- and the jar's
            # copies have to go, or the dex holds the class twice.
            if simple.isdigit():
                return True
            # `Foo$$ExternalSyntheticLambdaN` companions are recreated by the
            # compiler from the source's anonymous classes
            if simple.startswith('$$ExternalSyntheticLambda'):
                return True
            # a named nested class the source does not declare stays in the
            # jar -- it is the only copy
            return False
    return False


def unmangle_source_jar(source, dex_names_path):
    """Return a path to a copy of `source` with dex2jar's name mangling undone.

    d2j-dex2jar rewrites class names that Java source cannot express (a `-` as in
    R8's `Foo-IA` instant accessors, or a leading `$`) by substituting `_` in the
    *entry name and this_class only*, while every referencing class keeps the
    original spelling.  The jar then disagrees with itself and the rebuilt APK
    ends up with a dangling reference.  See tools/fix_mangled_class_names.py.
    """
    sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
    from fix_mangled_class_names import patch_class

    with zipfile.ZipFile(source) as src:
        infos = src.infolist()
        payloads = {i.filename: src.read(i.filename) for i in infos}

    known = None
    if dex_names_path and os.path.exists(dex_names_path):
        with open(dex_names_path, encoding="utf-8") as fh:
            known = {line.strip() for line in fh if line.strip()}

    renames = {}
    for name in payloads:
        if not name.endswith(".class"):
            continue
        stem = name[:-len(".class")]
        if "_" not in stem:
            continue
        candidate = stem.replace("_", "-")
        if known is not None and candidate not in known:
            continue
        renames[name] = candidate + ".class"

    if not renames:
        return source

    out_path = source + ".unmangled.jar"
    with zipfile.ZipFile(out_path, "w", zipfile.ZIP_DEFLATED, compresslevel=6) as out:
        for info in infos:
            name = info.filename
            blob = payloads[name]
            if name in renames:
                blob, _ = patch_class(blob, name[:-len(".class")], renames[name][:-len(".class")])
                name = renames[name]
            entry = zipfile.ZipInfo(name, date_time=info.date_time)
            entry.compress_type = zipfile.ZIP_DEFLATED
            entry.external_attr = info.external_attr
            out.writestr(entry, blob)

    print(f"unmangled      : {len(renames)} entries (dex2jar '_' for '-')")
    return out_path


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("source", help="原始 classes.jar（含全部依赖）")
    parser.add_argument("target", help="输出 classes.jar")
    parser.add_argument(
        "--dex-names",
        default=os.path.join(REPO_ROOT, "app", "resource-ids", "dex-class-names.txt"),
        help="原 APK DEX 的类名清单，用于还原 dex2jar 对非法类名的改写",
    )
    args = parser.parse_args()

    source = unmangle_source_jar(args.source, args.dex_names)
    prefixes = source_class_names()

    with zipfile.ZipFile(source) as src:
        names = src.namelist()
        kept = [
            n
            for n in names
            if not is_maven_provided(n)
            and not is_source_provided(n, prefixes)
        ]
        with zipfile.ZipFile(args.target, "w", zipfile.ZIP_DEFLATED, compresslevel=6) as out:
            for name in kept:
                info = src.getinfo(name)
                entry = zipfile.ZipInfo(name, date_time=info.date_time)
                entry.compress_type = zipfile.ZIP_DEFLATED
                entry.external_attr = info.external_attr
                out.writestr(entry, b"" if name.endswith("/") else src.read(name))

    dropped_src = sum(1 for n in names if is_source_provided(n, prefixes))
    print(f"source entries : {len(names)}")
    print(f"java sources   : {len(prefixes)}")
    print(f"kept entries   : {len(kept)}")
    print(f"dropped        : {len(names) - len(kept)}")
    print(f"  maven        : {sum(1 for n in names if is_maven_provided(n))}")
    print(f"  source       : {dropped_src}")
    print(f"output bytes   : {os.path.getsize(args.target)}")


if __name__ == "__main__":
    main()