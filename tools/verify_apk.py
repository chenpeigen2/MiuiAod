#!/usr/bin/env python3
"""校验重建产物的完整性与依赖拆分等价性。

用法：
    python tools/verify_apk.py app/build/outputs/apk/debug/app-debug.apk
    python tools/verify_apk.py <apk> --stubs app/libs/hiddenapi-stubs.jar
    python tools/verify_apk.py <apk> --reference <上一次成功产物.apk|classes.jar>
    python tools/verify_apk.py <apk> --resource-ids app/resource-ids/stable-ids.txt

--reference 按“语义类”口径比对：忽略 R/BuildConfig、D8 生成的
$$ExternalSyntheticLambda/$$Lambda$，以及 package_info/package-info 命名差异。

--resource-ids 校验 resources.arsc 里的 资源 ID → 名字 映射是否与期望表一致。
原包 arsc 有 menu(0x0f)/transition(0x14) 两个空类型槽位，缺失时 aapt2 会把后续
类型整体前移，dex 里 R8 折叠的硬编码 ID 就会指向错误资源；只比 arsc 字节或
res 文件 SHA-1 发现不了这类错位，必须逐个 ID 比名字。

注意：不要拿商店原始 APK 当 --reference。原始 dex 经 R8 树摇与内联，类集合
本就不与重建产物一一对应（原始包缺 BR/DataBinderMapperImpl 等生成的类，
重建产物则保留未裁剪的库类），比对结果没有判定意义。
--stubs 用于确认编译期隐藏 API 桩没有被打进 dex。
"""

import argparse
import io
import re
import struct
import sys
import zipfile


RES_TABLE_TYPE = 0x0002
RES_TABLE_PACKAGE_TYPE = 0x0200
RES_TABLE_TYPE_TYPE = 0x0201
RES_TABLE_TYPE_SPEC_TYPE = 0x0202
FLAG_SPARSE = 0x01
FLAG_OFFSET16 = 0x02
ENTRY_FLAG_COMPLEX = 0x0001
NO_ENTRY = 0xFFFFFFFF


def _string_pool(data, start):
    """解析 ResStringPool，返回按 index 排列的字符串列表。"""
    header_size, size = struct.unpack_from("<HI", data, start + 2)
    count, _style_count, flags, strings_start, _styles_start = struct.unpack_from("<IIIII", data, start + 8)
    utf8 = bool(flags & 0x100)
    offsets = [struct.unpack_from("<I", data, start + header_size + i * 4)[0] for i in range(count)]
    out = []
    for offset in offsets:
        pos = start + strings_start + offset
        if utf8:
            # utf16 length (varint) then utf8 length (varint)
            for _ in range(2):
                while data[pos] & 0x80:
                    pos += 1
                pos += 1
            end = data.index(b"\x00", pos)
            out.append(data[pos:end].decode("utf-8", "replace"))
        else:
            length = struct.unpack_from("<H", data, pos)[0]
            pos += 2
            if length & 0x8000:
                low = length & 0x7FFF
                high = struct.unpack_from("<H", data, pos)[0]
                pos += 2
                length = (high << 16) | low
            out.append(data[pos:pos + length * 2].decode("utf-16-le", "replace"))
    return out


def read_arsc_ids(data):
    """解析 resources.arsc，返回 {0x7fxxxxxx: 'type/name'}。"""
    chunk_type, header_size, total = struct.unpack_from("<HHI", data, 0)
    if chunk_type != RES_TABLE_TYPE:
        raise SystemExit("not a resources.arsc (bad chunk type)")
    package_count = struct.unpack_from("<I", data, 8)[0]
    out = {}
    offset = header_size
    packages_seen = 0
    while offset < total and packages_seen < package_count:
        ctype, chdr, csize = struct.unpack_from("<HHI", data, offset)
        if ctype != RES_TABLE_PACKAGE_TYPE:
            offset += csize
            continue
        packages_seen += 1
        pkg_id = struct.unpack_from("<I", data, offset + 8)[0]
        type_strings_off, _last_type, key_strings_off, _last_key = struct.unpack_from("<IIII", data, offset + 12 + 256)
        type_id_offset = struct.unpack_from("<I", data, offset + 284)[0] if chdr >= 288 else 0
        type_names = _string_pool(data, offset + type_strings_off)
        key_names = _string_pool(data, offset + key_strings_off)

        pos = offset + chdr
        while pos < offset + csize:
            ttype, thdr, tsize = struct.unpack_from("<HHI", data, pos)
            if tsize == 0:
                break
            if ttype == RES_TABLE_TYPE_SPEC_TYPE:
                pos += tsize
                continue
            if ttype != RES_TABLE_TYPE_TYPE:
                pos += tsize
                continue
            type_id = data[pos + 8] + type_id_offset
            flags = data[pos + 9]
            entry_count, entries_start = struct.unpack_from("<II", data, pos + 12)
            base = pos + thdr
            entries = []
            if flags & FLAG_SPARSE:
                for i in range(entry_count):
                    idx, off = struct.unpack_from("<HH", data, base + i * 4)
                    entries.append((idx, off * 4))
            elif flags & FLAG_OFFSET16:
                for i in range(entry_count):
                    off = struct.unpack_from("<H", data, base + i * 2)[0]
                    if off != 0xFFFF:
                        entries.append((i, off * 4))
            else:
                for i in range(entry_count):
                    off = struct.unpack_from("<I", data, base + i * 4)[0]
                    if off != NO_ENTRY:
                        entries.append((i, off))
            for entry_index, entry_off in entries:
                entry_pos = pos + entries_start + entry_off
                entry_size, entry_flags, key_index = struct.unpack_from("<HHI", data, entry_pos)
                if entry_size < 8:
                    continue
                name = key_names[key_index]
                type_name = type_names[type_id - 1] if type_id - 1 < len(type_names) else f"type{type_id}"
                res_id = 0x7F000000 | (type_id << 16) | entry_index
                out[res_id] = f"{type_name}/{name}"
            pos += tsize
        offset += csize
    return out


def load_expected_ids(path):
    """支持 aapt2 dump 的 'resource 0x7f010000 anim/x' 与 stable-ids 的 'pkg:type/name = 0x7f010000'。"""
    dump_line = re.compile(r"^resource (0x7f[0-9a-f]{6}) (\w+)/(\S+)$")
    stable_line = re.compile(r"^[\w.]+:(\w+)/(\S+)\s*=\s*(0x7f[0-9a-f]{6})$")
    out = {}
    for raw in open(path, encoding="utf-8", errors="replace"):
        line = raw.strip()
        if not line:
            continue
        m = dump_line.match(line)
        if m:
            out[int(m.group(1), 16)] = f"{m.group(2)}/{m.group(3)}"
            continue
        m = stable_line.match(line)
        if m:
            out[int(m.group(3), 16)] = f"{m.group(1)}/{m.group(2)}"
            continue
        raise SystemExit(f"unrecognized resource id line: {line}")
    return out


def read_dex_class_names(data):
    """从 dex 头部解析 class_defs，返回 'Lpkg/Name;' 形式的类型描述符集合。"""
    if data[:4] != b"dex\n":
        return set()
    string_ids_size, string_ids_off, type_ids_size, type_ids_off = struct.unpack_from("<IIII", data, 56)
    class_defs_size, class_defs_off = struct.unpack_from("<II", data, 96)
    names = set()
    for index in range(class_defs_size):
        class_idx = struct.unpack_from("<I", data, class_defs_off + index * 32)[0]
        type_idx = struct.unpack_from("<I", data, type_ids_off + class_idx * 4)[0]
        offset = struct.unpack_from("<I", data, string_ids_off + type_idx * 4)[0]
        while data[offset] & 0x80:
            offset += 1
        offset += 1
        end = data.index(b"\x00", offset)
        names.add(data[offset:end].decode("utf-8", "replace"))
    return names


def apk_dex_names(path):
    with zipfile.ZipFile(path) as apk:
        dex_names = [n for n in apk.namelist() if n.startswith("classes") and n.endswith(".dex")]
        names = set()
        for name in dex_names:
            names |= read_dex_class_names(apk.read(name))
        return names, len(dex_names)


def jar_class_names(path):
    with zipfile.ZipFile(path) as archive:
        entries = archive.namelist()
        if any(n.startswith("classes") and n.endswith(".dex") for n in entries):
            names = set()
            for name in entries:
                if name.startswith("classes") and name.endswith(".dex"):
                    names |= read_dex_class_names(archive.read(name))
            return names
        if "classes.jar" in entries:
            inner = zipfile.ZipFile(io.BytesIO(archive.read("classes.jar")))
            return {"L" + n[:-6] + ";" for n in inner.namelist() if n.endswith(".class")}
        return {"L" + n[:-6] + ";" for n in entries if n.endswith(".class")}


# Anonymous classes, lambdas and R8/D8 synthetics all fold to the same marker:
# the original APK (D8) spells a lambda body `Foo$$ExternalSyntheticLambda0` where
# R8 spells it `Foo$1`, and neither spelling is a source-level identity.
SYNTHETIC_NAME = re.compile(
    r"(?:\$\$ExternalSynthetic\w*|\$\$Lambda\$\d+|\$AnonymousClass\d+|\$\d+)")


def semantic(names):
    """Drop compiler/D8/R8 synthetics and normalise anonymous-class numbering.

    Anonymous classes carry no source-level identity.  The original APK was built
    with D8 (`Foo$1`) while this project dexes with R8, which may spell the same
    class `Foo$AnonymousClass1`.  Folding both to `$#` keeps the comparison about
    real classes only.
    """
    kept = set()
    for name in names:
        if "/R$" in name or name.endswith("/R;"):
            continue
        if name.endswith("/BuildConfig;"):
            continue
        kept.add(SYNTHETIC_NAME.sub("$#", name))
    return kept


def as_package_info_neutral(names):
    return {n.replace("package_info;", "package-info;") for n in names}


# Classes deliberately absent from the dex.  `AodAnnotationProcessor` is a
# compile-time annotation processor excluded via `tasks.withType<JavaCompile>`;
# the original APK shipped it, but it is dead code at runtime.
EXPECTED_ABSENT = {
    "Lcom/miui/aod/aodannotation/AodAnnotationProcessor;",
}


def owner(name):
    """Top-level class of a descriptor: `LFoo$1;` -> `LFoo;`.

    Class names may legitimately start with `$` (Kotlin appfunction metadata is
    named `$AodStateManager_AppFunctionInvoker`), so only a `$` *after* the
    package separator starts an inner class.
    """
    stem = name[:-1] if name.endswith(";") else name
    slash = stem.rfind("/")
    head, tail = stem[: slash + 1], stem[slash + 1 :]
    return head + tail.split("$")[0] + ";"


def accessor_owner(name):
    """R8 `Foo-IA` instant accessors belong to `Foo`."""
    if not name.endswith("-IA;"):
        return None
    return name[:-len("-IA;")] + ";"


def split_synthetic(missing, extra, ref_all, new_all):
    """Partition class-name differences into real vs compiler-synthetic.

    A difference is synthetic when the owning top-level class exists on *both*
    sides: the two builds then merely disagree about which anonymous, lambda or
    `-IA` accessor companions the compiler happened to emit.  Anything else is a
    genuinely missing / surplus class.
    """
    real_missing = []
    for name in missing:
        base = accessor_owner(name) or owner(name)
        if base in EXPECTED_ABSENT:
            continue
        if base not in new_all:
            real_missing.append(name)
    real_extra = []
    for name in extra:
        base = accessor_owner(name) or owner(name)
        if base in EXPECTED_ABSENT:
            continue
        if base not in ref_all:
            real_extra.append(name)
    return sorted(real_missing), sorted(real_extra)


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("apk")
    parser.add_argument("--reference", help="基线 APK 或原始 classes.jar")
    parser.add_argument("--stubs", help="编译期桩 jar，确认未进入 dex")
    parser.add_argument(
        "--resource-ids",
        help="期望的资源 ID 表：aapt2 dump 输出或 stable-ids.txt",
    )
    args = parser.parse_args()

    names, dex_count = apk_dex_names(args.apk)
    with zipfile.ZipFile(args.apk) as apk:
        entries = apk.namelist()
        size = sum(i.file_size for i in apk.infolist() if i.filename == "resources.arsc")
        arsc = len([n for n in entries if n.endswith(".arsc")])
        res = len([n for n in entries if n.startswith("res/")])
        assets = len([n for n in entries if n.startswith("assets/")])
        sos = sorted(n for n in entries if n.endswith(".so"))
        apk_bytes = apk.fp.seek(0, 2) if hasattr(apk.fp, "seek") else 0
        arsc_bytes = apk.read("resources.arsc") if "resources.arsc" in entries else b""

    print(f"APK                : {args.apk}")
    print(f"APK bytes          : {apk_bytes}")
    print(f"dex files          : {dex_count}")
    print(f"dex class defs     : {len(names)}")
    print(f"res entries        : {res}")
    print(f"assets entries     : {assets}")
    print(f"native libs        : {len(sos)}")
    print(f"resources.arsc     : {arsc} ({size} bytes)")

    ok = True
    if args.stubs:
        stubs = jar_class_names(args.stubs)
        leaked = sorted(stubs & names)
        print(f"stub classes       : {len(stubs)}, defined in dex: {len(leaked)}")
        for name in leaked[:10]:
            print(f"  LEAK {name}")
        ok = ok and not leaked

    if args.reference:
        ref = jar_class_names(args.reference)
        new_sem = semantic(names)
        ref_sem = semantic(ref)
        missing = sorted(as_package_info_neutral(ref_sem) - as_package_info_neutral(new_sem))
        extra = sorted(as_package_info_neutral(new_sem) - as_package_info_neutral(ref_sem))
        print(f"reference classes  : {len(ref_sem)}")
        print(f"semantic classes   : {len(new_sem)}")
        real_missing, real_extra = split_synthetic(missing, extra, ref, names)
        print(f"missing vs ref     : {len(missing)} ({len(real_missing)} real, "
              f"{len(missing) - len(real_missing)} synthetic)")
        print(f"extra vs ref       : {len(extra)} ({len(real_extra)} real, "
              f"{len(extra) - len(real_extra)} synthetic)")
        for name in real_missing[:15]:
            print(f"  MISSING {name}")
        for name in real_extra[:15]:
            print(f"  EXTRA   {name}")
        # Synthetic churn (anonymous-class numbering, `-IA` accessors) is a
        # compiler artefact, not a class-set regression.
        ok = ok and not real_missing and not real_extra

    if args.resource_ids:
        expected = load_expected_ids(args.resource_ids)
        actual = read_arsc_ids(arsc_bytes) if arsc_bytes else {}
        norm = lambda n: n.replace("$", "")
        mismatch = [
            (rid, name, actual.get(rid))
            for rid, name in expected.items()
            if rid in actual and norm(actual[rid]) != norm(name)
        ]
        missing = sorted(rid for rid in expected if rid not in actual)
        extra = sorted(rid for rid in actual if rid not in expected)
        print(f"resource ids       : expected {len(expected)}, actual {len(actual)}")
        print(f"id mismatches      : {len(mismatch)}")
        print(f"ids missing        : {len(missing)}")
        print(f"ids extra          : {len(extra)}")
        for rid, want, got in mismatch[:15]:
            print(f"  MISMATCH 0x{rid:08x} want {want} got {got}")
        for rid in missing[:15]:
            print(f"  MISSING 0x{rid:08x} {expected[rid]}")
        for rid in extra[:15]:
            print(f"  EXTRA   0x{rid:08x} {actual[rid]}")
        ok = ok and not mismatch and not missing and not extra

    print("RESULT             :", "OK" if ok else "FAIL")
    return 0 if ok else 1


if __name__ == "__main__":
    sys.exit(main())
