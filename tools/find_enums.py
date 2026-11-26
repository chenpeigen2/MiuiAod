#!/usr/bin/env python3
"""Detect which classes are real Java enums in the original jar.

jadx sometimes fails to restore a Kotlin enum ("Failed to restore enum class")
and emits it as a plain final class.  The decompiled source then loses
`ordinal()`, `name()`, `values()` and the enum-ness of its constants, which
shows up as hundreds of "cannot find symbol: method ordinal()" errors.

This script reads the `ACC_ENUM` (0x4000) access flag straight out of the
class file, so the set of real enums is exact -- no guessing from the
decompiled source.
"""
import io
import json
import os
import struct
import sys
import zipfile


def workspace(*parts):
    """A path inside the analysis workspace.

    The workspace holds the artefacts the repair tools work on: the original
    `classes-original.jar` (the dex2jar output of the original APK), the
    decompiler output and the intermediate analyses.  It lives next to the
    project by default and can be pointed elsewhere with `MIUI_WORKSPACE`.
    """
    base = os.environ.get('MIUI_WORKSPACE')
    if not base:
        here = os.path.dirname(os.path.abspath(__file__))
        # <project>/tools -> <project> -> <workspace>
        candidate = os.path.normpath(os.path.join(here, '..', '..', '_depwork'))
        base = candidate if os.path.isdir(candidate) else os.path.join(here, '..')
    return os.path.join(base, *parts)


ORIG_JAR = workspace('classes-original.jar')

BS = chr(92)
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
ORIG_JAR = workspace('classes-original.jar')

ACC_ENUM = 0x4000


def class_flags(data):
    """Return the access_flags of a class file, or None if malformed."""
    if len(data) < 10 or data[:4] != b'\xca\xfe\xba\xbe':
        return None
    off = 8
    count = struct.unpack('>H', data[off:off + 2])[0]
    off += 2
    i = 1
    while i < count:
        tag = data[off]
        off += 1
        if tag == 1:            # CONSTANT_Utf8
            n = struct.unpack('>H', data[off:off + 2])[0]
            off += 2 + n
        elif tag in (7, 8, 16):  # Class, String, MethodType
            off += 2
        elif tag == 15:          # MethodHandle
            off += 3
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            off += 4
        elif tag in (5, 6):      # Long, Double
            off += 8
            i += 1
        else:
            return None
        i += 1
    if off + 6 > len(data):
        return None
    _access, _this, _super = struct.unpack('>HHH', data[off:off + 6])
    return _access


def main():
    z = zipfile.ZipFile(ORIG_JAR)
    enums = []
    for n in z.namelist():
        if not n.endswith('.class'):
            continue
        fl = class_flags(z.read(n))
        if fl is not None and (fl & ACC_ENUM):
            enums.append(n[:-6].replace('/', '.'))
    enums.sort()
    out = workspace('real_enums.json')
    with io.open(out, 'w', encoding='utf-8') as fh:
        json.dump(enums, fh, indent=1)
    print('%d real enum(s) -> %s' % (len(enums), out))
    for e in enums[:20]:
        print('   ', e)


if __name__ == '__main__':
    main()
