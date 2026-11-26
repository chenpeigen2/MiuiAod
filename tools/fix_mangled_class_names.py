#!/usr/bin/env python3
"""Undo dex2jar's illegal-class-name mangling in a classes jar.

DEX allows class names that Java source cannot express (a leading ``$``, or a
``-`` anywhere, which R8 emits for its synthetic "instant accessor" classes such
as ``Foo-IA``).  ``d2j-dex2jar`` rewrites those characters to ``_``, so

    com/miui/keyguard/editor/edit/wallpaper/GLTextureView-IA   (in DEX)
    com/miui/keyguard/editor/edit/wallpaper/GLTextureView_IA   (in the jar)

end up in the jar *entry name* and in the class file's own ``this_class``
constant, while every class that *references* it still holds the original
``-IA`` spelling (dex2jar only mangles definitions).  The jar therefore
disagrees with itself and the rebuilt APK has a dangling reference.

This tool renames such entries back to the true DEX name.  The swap is
character-for-character (``_`` -> ``-``), so the constant pool keeps its exact
length and no offsets need patching -- we only rewrite the UTF-8 constant that
equals the entry's class name.

Usage:
    python tools/fix_mangled_class_names.py <in.jar> <out.jar> [--dex-names names.txt]

``--dex-names`` is a newline-separated list of class names taken from the
original APK's DEX.  When given, a jar entry is only renamed if the ``_``->``-``
candidate really exists in the DEX, which rules out false positives.
"""

import argparse
import struct
import sys
import zipfile

CONSTANT_Utf8 = 1
CONSTANT_Class = 7


def utf8_constants(data):
    """Yield (offset_of_length_field, value_bytes) for every Utf8 constant."""
    count = struct.unpack(">H", data[8:10])[0]
    index = 1
    off = 10
    while index < count:
        tag = data[off]
        if tag == CONSTANT_Utf8:
            length = struct.unpack(">H", data[off + 1:off + 3])[0]
            yield off + 1, data[off + 3:off + 3 + length]
            off += 3 + length
        elif tag in (7, 8, 16, 19, 20):
            off += 3
        elif tag == 15:
            off += 4
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            off += 5
        elif tag in (5, 6):
            off += 9
            index += 1
        else:
            raise ValueError(f"unknown constant pool tag {tag} at {off}")
        index += 1


def patch_class(data, old, new):
    """Replace the Utf8 constant equal to `old` with `new` (same length)."""
    if len(old) != len(new):
        raise ValueError("rename must be length-preserving")
    old_b = old.encode("utf-8")
    new_b = new.encode("utf-8")
    out = bytearray(data)
    hits = 0
    for length_off, value in utf8_constants(data):
        if value == old_b:
            out[length_off + 2:length_off + 2 + len(old_b)] = new_b
            hits += 1
    return bytes(out), hits


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("source")
    ap.add_argument("target")
    ap.add_argument("--dex-names")
    args = ap.parse_args()

    known = None
    if args.dex_names:
        with open(args.dex_names, encoding="utf-8") as fh:
            known = {line.strip() for line in fh if line.strip()}

    with zipfile.ZipFile(args.source) as src:
        infos = src.infolist()
        payloads = {i.filename: src.read(i.filename) for i in infos}

    renames = {}
    for name in payloads:
        if not name.endswith(".class"):
            continue
        stem = name[:-len(".class")]
        if "_" not in stem:
            continue
        candidate = stem.replace("_", "-")
        if candidate == stem:
            continue
        if known is not None and candidate not in known:
            continue
        renames[name] = candidate + ".class"

    if not renames:
        print("nothing to rename")
    else:
        for old, new in sorted(renames.items()):
            print(f"  {old}  ->  {new.split('/')[-1]}")

    with zipfile.ZipFile(args.target, "w", zipfile.ZIP_DEFLATED, compresslevel=6) as out:
        for info in infos:
            name = info.filename
            blob = payloads[name]
            if name in renames:
                new_stem = renames[name][:-len(".class")]
                old_stem = name[:-len(".class")]
                blob, hits = patch_class(blob, old_stem, new_stem)
                if hits == 0:
                    print(f"WARNING: {name} has no matching Utf8 constant", file=sys.stderr)
                name = renames[name]
            entry = zipfile.ZipInfo(name, date_time=info.date_time)
            entry.compress_type = zipfile.ZIP_DEFLATED
            entry.external_attr = info.external_attr
            out.writestr(entry, blob)

    print(f"entries {len(infos)} -> renamed {len(renames)}")


if __name__ == "__main__":
    main()
