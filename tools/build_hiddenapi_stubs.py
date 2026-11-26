#!/usr/bin/env python3
"""Rebuild `app/libs/hiddenapi-stubs.jar` from `hiddenapi-stubs/src`.

The stub jar holds the platform-private APIs (MIUI framework, hidden Android
APIs, AIDL interfaces) that the app links against on a real device but that
are absent from the public `android.jar`.  It is added to the app as
`compileOnly`, so the stub classes never end up in the APK's dex.

The jar is written with a fixed timestamp so the build is reproducible.
"""
import glob
import io
import os
import shutil
import subprocess
import sys
import zipfile

BS = chr(92)
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SRC = os.path.join(ROOT, 'hiddenapi-stubs', 'src')
CLASSES = os.path.join(ROOT, 'hiddenapi-stubs', 'classes')
JAR = os.path.join(ROOT, 'app', 'libs', 'hiddenapi-stubs.jar')
AJ = r'C:\Users\peigen1.chen\AppData\Local\Android\Sdk\platforms\android-36\android.jar'
FIXED_DATE = (2024, 1, 1, 0, 0, 0)


def main():
    shutil.rmtree(CLASSES, ignore_errors=True)
    os.makedirs(CLASSES)
    srcs = sorted(glob.glob(os.path.join(SRC, '**', '*.java'), recursive=True))
    if not srcs:
        print('no sources under', SRC)
        return 1
    # `java.lang.constant.Constable` lives in java.base on a modern JDK, so
    # the stub jar is compiled with `-source 8` to drop the module check.
    af = os.path.join(ROOT, 'hiddenapi-stubs', 'args.txt')
    with io.open(af, 'w', encoding='utf-8') as fh:
        fh.write('-encoding UTF-8\n-nowarn\n-proc:none\n-source 8\n-target 8\n')
        fh.write('-d "%s"\n' % CLASSES.replace(BS, '/'))
        fh.write('-cp "%s"\n' % AJ.replace(BS, '/'))
        for s in srcs:
            fh.write('"%s"\n' % os.path.abspath(s).replace(BS, '/'))
    r = subprocess.run(['javac', '-J-Duser.language=en', '-J-Duser.country=US',
                        '@' + af], capture_output=True, text=True,
                       encoding='utf-8', errors='replace')
    if r.returncode:
        print(r.stdout + r.stderr)
        return r.returncode

    entries = []
    for r_, _, fs in os.walk(CLASSES):
        for f in fs:
            if f.endswith('.class'):
                p = os.path.join(r_, f)
                entries.append((os.path.relpath(p, CLASSES).replace(BS, '/'), p))
    entries.sort()

    if os.path.exists(JAR):
        os.remove(JAR)
    z = zipfile.ZipFile(JAR, 'w', zipfile.ZIP_DEFLATED)
    for name, path in entries:
        zi = zipfile.ZipInfo(name, FIXED_DATE)
        zi.external_attr = 0o644 << 16
        zi.compress_type = zipfile.ZIP_DEFLATED
        with open(path, 'rb') as fh:
            z.writestr(zi, fh.read())
    z.close()
    print('hiddenapi-stubs.jar: %d class(es), %d bytes'
          % (len(entries), os.path.getsize(JAR)))
    return 0


if __name__ == '__main__':
    sys.exit(main())
