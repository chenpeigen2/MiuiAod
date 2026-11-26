#!/usr/bin/env python3
"""Rebuild app/libs/pag-stubs.jar from pag-stubs/src.

`org.libpag` (the PAG animation SDK) is not part of the original APK: the host
process supplies it at runtime, exactly like the other platform-only APIs in
hiddenapi-stubs.  The stubs therefore have to stay *out of the dex*, otherwise
the rebuilt APK's class set gains nine classes the original never had.

A `compileOnly` source directory cannot express that (AGP compiles every
`java.srcDir` into the app), so the stubs are prebuilt into a jar and consumed
as `compileOnly(files("libs/pag-stubs.jar"))`.

Usage:
    python tools/build_pag_stubs.py [--android-jar PATH]
"""

import argparse
import glob
import os
import shutil
import subprocess
import sys
import tempfile
import zipfile

REPO_ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
STUB_SRC = os.path.join(REPO_ROOT, "pag-stubs", "src")
OUT_JAR = os.path.join(REPO_ROOT, "app", "libs", "pag-stubs.jar")

DEFAULT_ANDROID_JAR = os.path.join(
    os.environ.get("LOCALAPPDATA", os.path.expanduser("~")),
    "Android", "Sdk", "platforms", "android-36", "android.jar",
)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--android-jar", default=DEFAULT_ANDROID_JAR)
    args = ap.parse_args()

    if not os.path.exists(args.android_jar):
        print("android.jar not found: %s" % args.android_jar)
        return 1

    sources = sorted(glob.glob(os.path.join(STUB_SRC, "**", "*.java"), recursive=True))
    if not sources:
        print("no sources under %s" % STUB_SRC)
        return 1

    tmp = tempfile.mkdtemp(prefix="pagstubs-")
    try:
        cmd = [
            "javac",
            "-J-Duser.language=en",
            "-J-Duser.country=US",
            "-encoding", "UTF-8",
            "-source", "17",
            "-target", "17",
            "-proc:none",
            "-nowarn",
            "-cp", args.android_jar,
            "-d", tmp,
        ] + sources
        res = subprocess.run(cmd, capture_output=True, text=True)
        if res.returncode != 0:
            sys.stderr.write(res.stdout + res.stderr)
            return res.returncode

        classes = []
        for root, _dirs, files in os.walk(tmp):
            for name in files:
                if name.endswith(".class"):
                    full = os.path.join(root, name)
                    classes.append(os.path.relpath(full, tmp).replace(os.sep, "/"))
        classes.sort()

        with zipfile.ZipFile(OUT_JAR, "w", zipfile.ZIP_DEFLATED, compresslevel=9) as out:
            for rel in classes:
                info = zipfile.ZipInfo(rel, date_time=(2024, 1, 1, 0, 0, 0))
                info.compress_type = zipfile.ZIP_DEFLATED
                with open(os.path.join(tmp, rel), "rb") as fh:
                    out.writestr(info, fh.read())
    finally:
        shutil.rmtree(tmp, ignore_errors=True)

    print("wrote %s (%d classes, %d bytes)" % (
        os.path.relpath(OUT_JAR, REPO_ROOT), len(classes), os.path.getsize(OUT_JAR)))
    return 0


if __name__ == "__main__":
    sys.exit(main())
