#!/usr/bin/env python3
"""按 (资源 ID, 配置) 配对比较两个 APK 的非 XML 资源。

原包把 res 路径混淆成 `res/-0h.png`，且 aapt2 重新编译时可能改变压缩方式，
所以不能按 zip 路径或文件字节直接比。本脚本先用 `aapt2 dump resources`
建立映射，再对每条资源按类型比较：

  - PNG/9-patch：解码成 RGBA 后逐像素比，并单独报告 `npTc`（padding 颜色）
    与 `npOl`（可选 padding 行）的差异
  - 其它二进制（raw/font/...）：直接比解压后的字节

9-patch 会额外说明尺寸关系：aapt2 crunch 后尺寸为 `源尺寸 - (2,2)`。

用法：
    python tools/compare_res_binary.py <apk> <reference.apk> [--show N]
"""

import argparse
import io
import os
import re
import struct
import subprocess
import sys
import zipfile

from PIL import Image

RES_HEAD = re.compile(r"^\s+resource (0x7f[0-9a-f]{6}) (\w+)/(\S+)$")
FILE_ROW = re.compile(r"^\s+\(([^)]*)\) \(file\) (\S+) type=(\w+)$")

PNG_MAGIC = b"\x89PNG\r\n\x1a\n"
NPTC = b"npTc"
NPOL = b"npOl"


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


def resource_files(aapt2, apk):
    proc = subprocess.run(
        [aapt2, "dump", "resources", apk],
        capture_output=True,
        text=True,
        encoding="utf-8",
        errors="replace",
    )
    if proc.returncode != 0:
        raise SystemExit(f"aapt2 dump resources failed: {proc.stderr.strip()[:300]}")
    out = {}
    current = None
    for line in proc.stdout.splitlines():
        head = RES_HEAD.match(line)
        if head:
            current = (int(head.group(1), 16), f"{head.group(2)}/{head.group(3)}")
            continue
        row = FILE_ROW.match(line)
        if row and current:
            out[(current[0], row.group(1))] = (row.group(2), row.group(3), current[1])
    return out


def png_chunks(data):
    """返回 {chunk_type: [payload, ...]}。"""
    chunks = {}
    pos = 8
    while pos + 8 <= len(data):
        length, ctype = struct.unpack_from(">I4s", data, pos)
        payload = data[pos + 8:pos + 8 + length]
        chunks.setdefault(ctype, []).append(payload)
        pos += 12 + length
        if ctype == b"IEND":
            break
    return chunks


def compare_png(left, right):
    """返回 (是否像素一致, 说明列表)。"""
    notes = []
    a = Image.open(io.BytesIO(left))
    b = Image.open(io.BytesIO(right))
    size_a, size_b = a.size, b.size
    if size_a != size_b:
        return False, [f"size {size_a} vs {size_b}"]
    ra, rb = a.convert("RGBA"), b.convert("RGBA")
    pa, pb = ra.tobytes(), rb.tobytes()
    if pa == pb:
        pixels_equal = True
    else:
        pixels_equal = False
        diff = sum(1 for i in range(0, len(pa), 4) if pa[i:i + 4] != pb[i:i + 4])
        max_delta = 0
        for i in range(len(pa)):
            d = abs(pa[i] - pb[i])
            if d > max_delta:
                max_delta = d
        notes.append(f"pixels differ in {diff} px, max channel delta {max_delta}")
    ca, cb = png_chunks(left), png_chunks(right)
    for key, label in ((NPTC, "npTc"), (NPOL, "npOl")):
        if ca.get(key) != cb.get(key):
            va = ca.get(key)
            vb = cb.get(key)
            notes.append(
                f"{label} {va[0].hex() if va else None} vs {vb[0].hex() if vb else None}"
            )
    return pixels_equal, notes


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("apk")
    parser.add_argument("reference")
    parser.add_argument("--aapt2", default=None)
    parser.add_argument("--show", type=int, default=20)
    args = parser.parse_args()

    aapt2 = args.aapt2 or default_aapt2()
    new_files = resource_files(aapt2, args.apk)
    ref_files = resource_files(aapt2, args.reference)

    def binary(entries):
        return {k: v for k, v in entries.items() if v[1] != "XML"}

    new_bin, ref_bin = binary(new_files), binary(ref_files)
    only_new = sorted(set(new_bin) - set(ref_bin))
    only_ref = sorted(set(ref_bin) - set(new_bin))
    common = sorted(set(new_bin) & set(ref_bin))

    diffs = []
    with zipfile.ZipFile(args.apk) as new_zip, zipfile.ZipFile(args.reference) as ref_zip:
        for key in common:
            left = new_zip.read(new_bin[key][0])
            right = ref_zip.read(ref_bin[key][0])
            name = new_bin[key][2]
            if left == right:
                continue
            if left[:8] == PNG_MAGIC and right[:8] == PNG_MAGIC:
                equal, notes = compare_png(left, right)
                if equal and not notes:
                    continue
                diffs.append((key, name, "PNG", equal, notes))
            else:
                diffs.append((key, name, new_bin[key][1], False, [f"{len(left)} vs {len(right)} bytes"]))

    print(f"apk           : {args.apk}")
    print(f"reference     : {args.reference}")
    print(f"binary entries: {len(new_bin)} vs {len(ref_bin)}, common {len(common)}")
    print(f"only in apk   : {len(only_new)}")
    print(f"only in ref   : {len(only_ref)}")
    print(f"differing     : {len(diffs)}")

    for key in only_new[: args.show]:
        print(f"  ONLY-APK 0x{key[0]:08x} [{key[1]}] {new_bin[key][2]}")
    for key in only_ref[: args.show]:
        print(f"  ONLY-REF 0x{key[0]:08x} [{key[1]}] {ref_bin[key][2]}")
    for key, name, kind, equal, notes in diffs[: args.show]:
        tag = "PIXEL-SAME" if equal else "DIFF"
        print(f"  {tag} 0x{key[0]:08x} [{key[1]}] {name} ({kind})")
        for note in notes[:4]:
            print(f"    {note}")

    ok = not only_new and not only_ref and not diffs
    print("RESULT        :", "OK" if ok else "FAIL")
    return 0 if ok else 1


if __name__ == "__main__":
    sys.exit(main())
