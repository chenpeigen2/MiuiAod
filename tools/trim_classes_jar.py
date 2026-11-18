#!/usr/bin/env python3
"""从原 APK dex 合并出的 classes.jar 中裁掉已改为 Maven 依赖的包。

原 jar 由 dex2jar 从原始 APK 的 dex 生成（20801 条），其中一部分第三方库
可以精确还原为 Maven 坐标。本脚本把这些包删掉，只保留无法从 Maven 获取、
或带资源会与本地 res 冲突的类。

用法：
    python tools/trim_classes_jar.py <原 classes.jar> <输出 classes.jar>

裁剪结果必须仍能通过 `assembleDebug` 与 `tools/verify_apk.py`，否则说明
被删掉的包里还有只存在于 jar 的类。
"""

import argparse
import os
import zipfile

# 已改为 Maven 依赖、且版本经类集合逐版本比对确认过的包。
MAVEN_PACKAGES = [
    "io/reactivex/rxjava3/",     # io.reactivex.rxjava3:rxjava:3.1.12 / rxandroid:3.0.2
    "com/google/gson/",          # com.google.code.gson:gson:2.11.0
    "org/greenrobot/eventbus/",  # org.greenrobot:eventbus:3.3.1
    "org/greenrobot/greendao/",  # org.greenrobot:greendao:3.3.0
    "kotlinx/coroutines/",       # org.jetbrains.kotlinx:kotlinx-coroutines-*:1.9.0
    "_COROUTINE/",               # 同上，coroutines 内部调试包
    "okio/",                     # com.squareup.okio:okio:1.17.4
    "org/reactivestreams/",      # rxjava3 的传递依赖
]

# 故意保留、不 Maven 化的包，改由 build.gradle.kts 里 exclude 传递依赖：
#   androidx/*、com.google.android.material  -> 带 res 与固定 public id，会与原包冲突
#   com/bumptech/glide、com/airbnb/lottie     -> AAR 带 res/values，同上
#   kotlin/*、org/jetbrains/*、org/intellij/*、com/google/errorprone/*
#                                            -> 原包已打进 dex，排除传递依赖即可


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("source", help="原始 classes.jar（含全部依赖）")
    parser.add_argument("target", help="输出 classes.jar")
    args = parser.parse_args()

    with zipfile.ZipFile(args.source) as src:
        names = src.namelist()
        kept = [n for n in names if not any(n.startswith(p) for p in MAVEN_PACKAGES)]
        with zipfile.ZipFile(args.target, "w", zipfile.ZIP_DEFLATED, compresslevel=6) as out:
            for name in kept:
                info = src.getinfo(name)
                entry = zipfile.ZipInfo(name, date_time=info.date_time)
                entry.compress_type = zipfile.ZIP_DEFLATED
                entry.external_attr = info.external_attr
                out.writestr(entry, b"" if name.endswith("/") else src.read(name))

    print(f"source entries : {len(names)}")
    print(f"kept entries   : {len(kept)}")
    print(f"dropped        : {len(names) - len(kept)}")
    print(f"output bytes   : {os.path.getsize(args.target)}")


if __name__ == "__main__":
    main()
