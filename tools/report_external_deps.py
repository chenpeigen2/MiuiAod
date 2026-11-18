#!/usr/bin/env python3
"""统计 APK 引用但自身未定义的外部框架类，用于判断运行期对宿主框架的依赖。

用法：
    python tools/report_external_deps.py app/build/outputs/apk/debug/app-debug.apk
    python tools/report_external_deps.py <apk> --prefix miui/

原理：dex 的 class_defs 给出“本包定义了哪些类”，整个 dex 的字符串池给出
“引用了哪些类型描述符”。两者之差就是必须由运行环境（framework.jar、
厂商 framework、共享库）提供的类。

这不是编译期依赖检查：`compileOnly` 的桩不会出现在 dex 里，所以不会误报。
"""

import argparse
import re
import struct
import sys
import zipfile
from collections import Counter

# dex 字符串池里既有真实类型描述符，也有泛型 Signature 文本
# （例如 Lcom/miui/aod/Foo<TT;>;）。只有纯 ASCII 标识符的才是真类名。
PLAIN_DESC = re.compile(r"L[A-Za-z0-9/$_]+;")


def _uleb128(data, offset):
    result = 0
    shift = 0
    while True:
        byte = data[offset]
        offset += 1
        result |= (byte & 0x7F) << shift
        if not byte & 0x80:
            return result, offset
        shift += 7


def _string_at(data, string_ids_off, index):
    offset = struct.unpack_from("<I", data, string_ids_off + index * 4)[0]
    _, offset = _uleb128(data, offset)
    end = data.index(b"\x00", offset)
    return data[offset:end].decode("utf-8", "replace")


def defined_classes(data):
    string_ids_size, string_ids_off, _, type_ids_off = struct.unpack_from("<IIII", data, 56)
    class_defs_size, class_defs_off = struct.unpack_from("<II", data, 96)
    names = set()
    for index in range(class_defs_size):
        class_idx = struct.unpack_from("<I", data, class_defs_off + index * 32)[0]
        type_idx = struct.unpack_from("<I", data, type_ids_off + class_idx * 4)[0]
        names.add(_string_at(data, string_ids_off, type_idx))
    return names


def string_pool(data):
    string_ids_size, string_ids_off = struct.unpack_from("<II", data, 56)
    return (_string_at(data, string_ids_off, i) for i in range(string_ids_size))


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("apk")
    parser.add_argument("--prefix", action="append", default=None,
                        help="只统计这些前缀（默认 miui/ 与 com/miui/ 之外的厂商类不统计）")
    parser.add_argument("--top", type=int, default=15)
    args = parser.parse_args()

    prefixes = args.prefix or ["miui/", "com/miui/", "com/xiaomi/", "miuix/"]

    defined = set()
    referenced = Counter()
    dex_count = 0
    with zipfile.ZipFile(args.apk) as apk:
        for name in apk.namelist():
            if not re.fullmatch(r"classes\d*\.dex", name):
                continue
            data = apk.read(name)
            dex_count += 1
            defined |= defined_classes(data)
            for value in string_pool(data):
                if PLAIN_DESC.fullmatch(value):
                    referenced[value] += 1

    defined_plain = {desc[1:-1] for desc in defined}
    external = Counter({
        desc: count
        for desc, count in referenced.items()
        if desc[1:-1].startswith(tuple(prefixes)) and desc[1:-1] not in defined_plain
    })

    print(f"APK                    : {args.apk}")
    print(f"dex files              : {dex_count}")
    print(f"classes defined here   : {len(defined_plain)}")
    print(f"external refs (prefix) : {len(external)}")
    groups = Counter(desc[1:].rsplit("/", 1)[0] for desc in external)
    for pkg, count in groups.most_common(args.top):
        print(f"  {count:5d}  {pkg}")

    print("\nmost referenced external classes:")
    for desc, count in external.most_common(args.top):
        print(f"  {count:5d}  {desc[1:-1]}")

    return 0


if __name__ == "__main__":
    sys.exit(main())
