#!/usr/bin/env python3
"""用原始 APK 里编译好的 nine-patch 回填重建工程的 .9.png 源文件。

apktool 解包 nine-patch 时会解码成“普通 PNG + 1px 透明边框”，重新打包
（aapt2 crunch）时又做了一次预乘 alpha 往返。低 alpha 边缘像素在两次往返
中会被各自舍入一次，于是最终 APK 里的像素与原包差 ±1~17，`npTc`（padding
颜色）也随之差 1。内容本身没有错，只是无法做到逐字节一致。

本脚本直接把原包 arsc 里编译后的 nine-patch 贴回源文件的 (1,1) 位置，
让 aapt2 的 crunch 从“已经与原包一致”的像素出发。aapt2 会对已经是
预乘形态的像素保持原值（幂等），因此最终产物与原包逐像素一致。

用法：
    python tools/restore_ninepatch.py <reference.apk> <res_root> [--dry-run]
    python tools/restore_ninepatch.py <ref.apk> app/src/main/res --dry-run
"""

import argparse
import io
import os
import re
import subprocess
import sys
import zipfile

from PIL import Image

RES_HEAD = re.compile(r"^\s+resource (0x7f[0-9a-f]{6}) (\w+)/(\S+)$")
FILE_ROW = re.compile(r"^\s+\(([^)]*)\) \(file\) (\S+) type=(\w+)$")


def default_aapt2():
    sdk = os.environ.get("ANDROID_SDK_ROOT") or os.environ.get("ANDROID_HOME")
    if not sdk:
        sdk = os.path.expanduser(r"~\AppData\Local\Android\Sdk")
    build_tools = os.path.join(sdk, "build-tools")
    if not os.path.isdir(build_tools):
        return "aapt2"
    for version in sorted(os.listdir(build_tools), reverse=True):
        candidate = os.path.join(
            build_tools, version, "aapt2.exe" if os.name == "nt" else "aapt2"
        )
        if os.path.exists(candidate):
            return candidate
    return "aapt2"


def ninepatch_entries(aapt2, apk):
    """返回 [(res_id, config, zip_path, type/name)]，只保留 PNG 文件型条目。"""
    proc = subprocess.run(
        [aapt2, "dump", "resources", apk],
        capture_output=True,
        text=True,
        encoding="utf-8",
        errors="replace",
    )
    if proc.returncode != 0:
        raise SystemExit(f"aapt2 dump resources failed: {proc.stderr.strip()[:300]}")
    out = []
    current = None
    for line in proc.stdout.splitlines():
        head = RES_HEAD.match(line)
        if head:
            current = (int(head.group(1), 16), f"{head.group(2)}/{head.group(3)}")
            continue
        row = FILE_ROW.match(line)
        if row and current:
            config, path, kind = row.group(1), row.group(2), row.group(3)
            if kind == "PNG" and path.endswith(".9.png"):
                out.append((current[0], config, path, current[1]))
    return out


def find_source(res_root, name, config):
    """按 (type, config) 精确定位源文件。

    aapt2 dump 的配置串（`xxhdpi`、`ldrtl-xxxhdpi`、`default`）与 res 目录名
    一一对应：`drawable-xxhdpi`、`drawable-ldrtl-xxxhdpi`、`drawable`。
    不能按名字全局搜索，否则同一资源的不同密度/ldrtl 变体会互相覆盖。
    """
    type_name, _, leaf = name.partition("/")
    target = leaf + ".9.png"
    dir_name = type_name if config in ("", "default") else f"{type_name}-{config}"
    candidate = os.path.join(res_root, dir_name, target)
    return [candidate] if os.path.exists(candidate) else []


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("reference")
    parser.add_argument("res_root")
    parser.add_argument("--aapt2", default=None)
    parser.add_argument("--dry-run", action="store_true")
    args = parser.parse_args()

    aapt2 = args.aapt2 or default_aapt2()
    entries = ninepatch_entries(aapt2, args.reference)
    print(f"reference : {args.reference}")
    print(f"res root  : {args.res_root}")
    print(f"nine-patch entries in reference: {len(entries)}")

    changed = 0
    same = 0
    missing = 0
    bad_size = 0
    ref_zip = zipfile.ZipFile(args.reference)
    for res_id, config, zip_path, name in entries:
        sources = find_source(args.res_root, name, config)
        if not sources:
            missing += 1
            print(f"  MISSING SRC 0x{res_id:08x} [{config}] {name}")
            continue
        compiled = Image.open(io.BytesIO(ref_zip.read(zip_path))).convert("RGBA")
        for src in sources:
            target = Image.open(src).convert("RGBA")
            if target.size != (compiled.width + 2, compiled.height + 2):
                bad_size += 1
                print(
                    f"  BAD SIZE 0x{res_id:08x} [{config}] {name}: "
                    f"src {target.size} vs compiled {compiled.size}"
                )
                continue
            inner = target.crop((1, 1, target.width - 1, target.height - 1))
            if inner.tobytes() == compiled.tobytes():
                same += 1
                continue
            if not args.dry_run:
                merged = target.copy()
                merged.paste(compiled, (1, 1))
                merged.save(src, format="PNG", optimize=False)
            changed += 1
            print(f"  {'WOULD FIX' if args.dry_run else 'FIXED'} 0x{res_id:08x} [{config}] {name}")
    ref_zip.close()

    print(f"changed    : {changed}")
    print(f"already ok : {same}")
    print(f"missing src: {missing}")
    print(f"bad size   : {bad_size}")
    ok = not missing and not bad_size
    print("RESULT     :", "OK" if ok else "FAIL")
    return 0 if ok else 1


if __name__ == "__main__":
    sys.exit(main())
