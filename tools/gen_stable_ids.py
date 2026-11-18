"""Generate app/resource-ids/stable-ids.txt from an aapt2 resource dump.

The original APK's resources.arsc contains two empty type slots (menu=0x0f,
transition=0x14) that no longer exist in the rebuilt project. Without a stable
id table aapt2 renumbers every later type, so the resource ids hard-coded in
the dex (R8 folded them) point at the wrong resources.

Input format is the output of `aapt2 dump resources`:

    resource 0x7f010000 anim/abc_fade_in

The `$` prefix on 558 resource names is a placeholder that aapt2 rejects as an
invalid entry name, so the res/ tree and the id table both drop it.

Usage:
    python tools/gen_stable_ids.py <orig_ids.txt> <out stable-ids.txt>
"""

import re
import sys

PACKAGE = "com.miui.aod"
LINE = re.compile(r"^resource (0x7f[0-9a-f]{6}) (\w+)/(\S+)$")


def main() -> int:
    if len(sys.argv) != 3:
        print(__doc__)
        return 2
    src, dst = sys.argv[1], sys.argv[2]

    entries = []
    skipped = []
    seen = {}
    for raw in open(src, encoding="utf-8", errors="replace"):
        line = raw.strip()
        if not line:
            continue
        m = LINE.match(line)
        if not m:
            skipped.append(line)
            continue
        res_id, res_type, name = m.groups()
        name = name.replace("$", "")
        key = f"{res_type}/{name}"
        if key in seen:
            raise SystemExit(f"duplicate entry {key} ({seen[key]} and {res_id})")
        seen[key] = res_id
        entries.append(f"{PACKAGE}:{key} = {res_id}")

    if skipped:
        raise SystemExit(f"{len(skipped)} unparsed lines, first: {skipped[0]}")

    entries.sort(key=lambda e: e.split(" = ")[1])
    with open(dst, "w", encoding="utf-8", newline="\n") as f:
        f.write("\n".join(entries) + "\n")

    print(f"wrote {len(entries)} entries to {dst}")
    print(f"names still containing '$': {sum('$' in e for e in entries)}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
