#!/usr/bin/env python3
"""按“资源名”口径比较两个 APK 的编译后 XML。

aapt2 重新编译 XML 时，内嵌的资源引用会写成新的数值 ID，所以逐字节比
res/*.xml 只能证明“没变过”，不能证明“指向同一个资源”。真正要看的是每个
`@0x7f......` 解析出来的名字。

商店原包还对 res 文件路径做了短名混淆（`res/-0h.xml`），所以不能按 zip 路径
配对。本脚本先用 `aapt2 dump resources` 建立 (资源 ID, 配置) → 文件 的映射，
再用自带的 AXML 解析器还原元素树，把引用 ID 换成各自 arsc 里对应的
`type/name` 后逐行比较。这样既能发现引用了错误资源，又不会被合法的 ID 重排、
路径混淆或 `(line=N)` 调试行号干扰。

用法：
    python tools/compare_res_xml.py <apk> <reference.apk> [--aapt2 <path>]
"""

import argparse
import re
import subprocess
import sys
import zipfile

import axml
from verify_apk import read_arsc_ids

RES_HEAD = re.compile(r"^\s+resource (0x7f[0-9a-f]{6}) (\w+)/(\S+)$")
FILE_ROW = re.compile(r"^\s+\(([^)]*)\) \(file\) (\S+) type=(\w+)$")


def default_aapt2():
    import os
    sdk = os.environ.get("ANDROID_SDK_ROOT") or os.environ.get("ANDROID_HOME")
    if not sdk:
        sdk = os.path.expanduser(r"~\AppData\Local\Android\Sdk")
    build_tools = os.path.join(sdk, "build-tools")
    if not os.path.isdir(build_tools):
        return "aapt2"
    versions = sorted(os.listdir(build_tools), reverse=True)
    for version in versions:
        candidate = os.path.join(build_tools, version, "aapt2.exe" if os.name == "nt" else "aapt2")
        if os.path.exists(candidate):
            return candidate
    return "aapt2"


def resource_files(aapt2, apk):
    """返回 {(res_id, config): (file_path, type, 'type/name')}，仅文件型条目。"""
    proc = subprocess.run(
        [aapt2, "dump", "resources", apk],
        capture_output=True,
        text=True,
        encoding="utf-8",
        errors="replace",
    )
    if proc.returncode != 0:
        raise SystemExit(f"aapt2 dump resources failed on {apk}: {proc.stderr.strip()[:300]}")
    out = {}
    current = None
    for line in proc.stdout.splitlines():
        head = RES_HEAD.match(line)
        if head:
            current = (int(head.group(1), 16), f"{head.group(2)}/{head.group(3)}")
            continue
        row = FILE_ROW.match(line)
        if row and current:
            config, path, kind = row.group(1), row.group(2), row.group(3)
            out[(current[0], config)] = (path, kind, current[1])
    return out


def arsc_ids(apk):
    with zipfile.ZipFile(apk) as z:
        return read_arsc_ids(z.read("resources.arsc"))


def resolve_with(ids, unresolved):
    def resolve(rid):
        name = ids.get(rid)
        if name is None:
            # 0x01xxxxxx 是 android 框架自身资源，不在本 APK 的 arsc 里，
            # 两个包都引用同一框架 ID，直接保留数值即可。
            if rid >> 24 == 0x01:
                return f"@android:0x{rid:08x}"
            unresolved.add(rid)
            return f"@<unresolved 0x{rid:08x}>"
        return "@" + name.replace("$", "")

    return resolve


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("apk")
    parser.add_argument("reference")
    parser.add_argument("--aapt2", default=None)
    parser.add_argument("--show", type=int, default=5, help="每个 APK 打印多少个差异样例")
    args = parser.parse_args()

    aapt2 = args.aapt2 or default_aapt2()
    new_ids = arsc_ids(args.apk)
    ref_ids = arsc_ids(args.reference)
    new_files = resource_files(aapt2, args.apk)
    ref_files = resource_files(aapt2, args.reference)
    new_zip = zipfile.ZipFile(args.apk)
    ref_zip = zipfile.ZipFile(args.reference)
    new_xml = {k: v for k, v in new_files.items() if v[1] == "XML"}
    ref_xml = {k: v for k, v in ref_files.items() if v[1] == "XML"}

    only_new = sorted(set(new_xml) - set(ref_xml))
    only_ref = sorted(set(ref_xml) - set(new_xml))
    common = sorted(set(new_xml) & set(ref_xml))

    differ = []
    unresolved = set()
    for key in common:
        left = axml.parse(
            new_zip.read(new_xml[key][0]), resolve_with(new_ids, unresolved)
        )
        right = axml.parse(
            ref_zip.read(ref_xml[key][0]), resolve_with(ref_ids, unresolved)
        )
        if left != right:
            differ.append((key, new_xml[key][2], left, right))

    print(f"apk        : {args.apk}")
    print(f"reference  : {args.reference}")
    print(f"xml entries: {len(new_xml)} vs {len(ref_xml)}, common {len(common)}")
    print(f"only in apk: {len(only_new)}")
    print(f"only in ref: {len(only_ref)}")
    print(f"tree differ: {len(differ)}")
    print(f"unresolved ids: {len(unresolved)}")

    for key in only_new[: args.show]:
        print(f"  ONLY-APK 0x{key[0]:08x} [{key[1]}] {new_xml[key][2]}")
    for key in only_ref[: args.show]:
        print(f"  ONLY-REF 0x{key[0]:08x} [{key[1]}] {ref_xml[key][2]}")
    for key, name, left, right in differ[: args.show]:
        print(f"  DIFF 0x{key[0]:08x} [{key[1]}] {name}")
        shown = 0
        for i in range(max(len(left), len(right))):
            l1 = left[i] if i < len(left) else "<none>"
            l2 = right[i] if i < len(right) else "<none>"
            if l1 != l2:
                print(f"    apk: {l1}")
                print(f"    ref: {l2}")
                shown += 1
                if shown >= 3:
                    break
    for rid in sorted(unresolved)[: args.show]:
        print(f"  UNRESOLVED 0x{rid:08x}")

    new_zip.close()
    ref_zip.close()

    ok = not only_new and not only_ref and not differ and not unresolved
    print("RESULT     :", "OK" if ok else "FAIL")
    return 0 if ok else 1


if __name__ == "__main__":
    sys.exit(main())
