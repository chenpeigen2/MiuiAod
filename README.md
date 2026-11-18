# MiuiAod（反编译重建工程）

由 `com.miui.aod` 官方 APK 反编译、再重组而成的可编译 Gradle 工程，用于静态阅读、
二次分析与本地改动验证。

## 来源与证据链

| 环节 | 工具 | 产物 |
| --- | --- | --- |
| 字节码反编译 | jadx | `../decompile/jadx/sources`、`jadx_verbose`、`jadx_gradle` |
| 资源 / 清单解码 | apktool 2.11.1 | `../decompile/apktool_res`、`apktool_full`（smali 10600 + 11017 + 570） |
| 语义校对基准 | apktool smali | `../decompile/apktool_full/smali*` |
| 辅助反编译 | CFR 0.152、Vineflower 1.10.1、dex-tools | `../decompile/tools`、`../decompile/dexjar/1..3.jar` |

原始 APK：`../com.miui.aod_DEV-2437.1.0.1-07272237-22437101_minAPI33(arm64-v8a)(nodpi)_apkmirror.com.apk`

> 本次重建**没有使用 REA**。`rea-agents@6.8.0 doctor --client codex` 返回
> `healthy:false`：缺少 `registration:codex`、`REA_JADX_MCP_JAR` 未配置、hopper 缺失，
> 仅 ghidra 12.1.4 可用，本会话也没有暴露 REA 的 MCP 工具。全部工作由 jadx + apktool +
> smali 对照完成。

## 结构

```
app/
  build.gradle.kts
  libs/
    classes.jar          # 原 APK dex 中除 com.miui.aod 外的依赖类（已裁掉可 Maven 化的库）
    hiddenapi-stubs.jar  # 编译期隐藏 API 桩，仅 compileOnly
    lombok.jar
  src/main/
    AndroidManifest.xml
    java/com/miui/aod/   # 485 个 .java，31 个子包
    res/                 # 6197 个资源文件
    assets/              # 85 个文件
    jniLibs/arm64-v8a/   # 5 个 .so
tools/
  trim_classes_jar.py    # 从原 classes.jar 裁掉已 Maven 化的包（可精确复现当前 jar）
  verify_apk.py          # 产物完整性 + 类集合等价性校验
  gen_stable_ids.py      # 由原包 aapt2 dump 生成资源 ID 稳定表
  axml.py                # 纯 Python 二进制 AXML 解析器（不依赖 aapt2 逐文件调用）
  compare_res_xml.py     # 按 (资源 ID, 配置) 配对比较两个 APK 的编译后 XML
  compare_res_binary.py  # 按 (资源 ID, 配置) 配对比较非 XML 资源（含 nine-patch 像素）
  restore_ninepatch.py   # 用原包编译后的 nine-patch 回填 .9.png 源文件
  check_field_init_order.py  # 扫描“字段初始化器里用未赋值字段”的反编译残留
  report_external_deps.py    # 统计 dex 引用但未定义的外部框架类
app/resource-ids/
  orig-ids.txt           # 商店原包 aapt2 dump 的 20427 条资源 ID（ground truth）
  stable-ids.txt         # 传给 aapt2 --stable-ids 的表，与 orig-ids 一一对应
hiddenapi-stubs/         # 隐藏 API 桩源码与 class，供重新生成 jar
```

## 构建

```powershell
cd D:\code\MiuiAod\MiuiAod
.\gradlew.bat :app:assembleDebug --console=plain
```

需要 JDK 21、Android SDK（`compileSdk 36`、`build-tools 36.0.0`），`local.properties`
指向本机 SDK。产物：`app/build/outputs/apk/debug/app-debug.apk`。

当前实测：`:app:clean :app:assembleDebug :app:assembleRelease
:app:checkDebugDuplicateClasses --no-build-cache` → `BUILD SUCCESSFUL`，2 分 14 秒
（全部 task 重新执行，未命中缓存）。

## 关键配置

- `namespace` / `applicationId` = `com.miui.aod`，`minSdk 33`，`targetSdk 36`
- `versionCode 22437101`，`versionName DEV-2437.1.0.1-07272237`（与原包一致）
- 只打包 `arm64-v8a`，`useLegacyPackaging = true`（保留原包的 so 释放方式）
- `buildConfig = false`，`aodannotation/AodAnnotationProcessor.java` 不参与编译
- `androidResources.additionalParameters += "--stable-ids app/resource-ids/stable-ids.txt"`

### 资源 ID 必须固定，否则运行期错位崩溃

原包 `resources.arsc` 里有 `menu(0x0f)`、`transition(0x14)` 两个**空类型槽位**。
重建工程的 `res/` 没有这两类资源，aapt2 会按自己的类型顺序重新编号，
`plurals/raw/string/style/xml` 整体前移一位。dex 里的资源 ID 是 R8 折叠后的常量，
不会跟着变，于是全部指向错误资源。

真机实测表现：

```
java.lang.RuntimeException: Unable to get provider androidx.startup.InitializationProvider
Caused by: android.content.res.Resources$NotFoundException: String resource ID #0x7f12003a
```

`0x7f12003a` 在原包是 `string/androidx_startup`，错位后落到了别的字符串上。

修复方式：把原包 `aapt2 dump resources` 的结果固化成 `app/resource-ids/stable-ids.txt`，
通过 `--stable-ids` 让 aapt2 沿用原始 ID。重新生成：

```powershell
aapt2 dump resources <原始APK> | Select-String '^\s+resource 0x' `
    | ForEach-Object { $_.Line.Trim() } | Set-Content app\resource-ids\orig-ids.txt
python tools\gen_stable_ids.py app\resource-ids\orig-ids.txt app\resource-ids\stable-ids.txt
```

注意 `res/` 与 `stable-ids.txt` 必须同时去掉 558 条 `$` 前缀资源名的 `$`
（`drawable/$aod_24_gradient_0__0` → `drawable/aod_24_gradient_0__0`），
因为 `$` 是 aapt2 非法条目名，带 `$` 的条目会被静默忽略、退回自动编号。
两个文件的不一致是本轮最隐蔽的一个坑。

### nine-patch 的预乘 alpha 舍入差异

资源 ID 修好后，按 `(资源 ID, 配置)` 逐条比对非 XML 资源，266 条里有 7 条
`.9.png` 的像素不一致（`abc_list_focused_holo`、
`abc_menu_hardkey_panel_mtrl_mult`、`miuix_appcompat_action_mode_bg_navigation_light`、
`miuix_appcompat_action_mode_title_default_button_bg_{disable,normal,pressed}_light`、
`miuix_appcompat_btn_bg_rect_pressed_light`）。

原因是 apktool 解包 nine-patch 时解码成“普通 PNG + 1px 透明边框”，重新打包时
aapt2 又做了一次预乘 alpha 往返。低 alpha 边缘像素在两次往返中各舍入一次，
于是差 ±1~17，`npTc` padding 颜色也随之差 1（如 `99 34 b6 e4` vs `99 33 b5 e5`）。
内容本身没错：`npOl` 完全一致，尺寸关系 `target = compiled + (2,2)` 正常，
把源文件裁掉 1px 边框后与新产物条目逐像素相同（0 差异）。

修复不是靠“容忍差异”，而是把原包里已经编译好的 nine-patch 直接贴回源文件
的 `(1,1)` 位置，让 aapt2 从“已与原包一致”的像素出发（对已预乘像素幂等）：

```powershell
python tools\restore_ninepatch.py <原始APK> app\src\main\res --dry-run   # 先确认命中 7 条
python tools\restore_ninepatch.py <原始APK> app\src\main\res
```

结果：96 条 nine-patch **全部与原包逐字节相同**（不只是像素相同），
非 XML 资源比对 **266 / 266 一致**。

## 依赖边界

`classes.jar` 从 20801 条裁剪到 17716 条（21.5 MB → 18.6 MB）。裁掉的包改为 Maven 依赖，
版本不是猜的，而是按类集合逐版本比对反推出来的：

```powershell
python tools\trim_classes_jar.py <原 classes.jar> app\libs\classes.jar
```

| 依赖 | 版本 | 判定依据 |
| --- | --- | --- |
| `io.reactivex.rxjava3:rxjava` | 3.1.12 | 1757 类，仅差 R8 合成类 |
| `io.reactivex.rxjava3:rxandroid` | 3.0.2 | 7/7 完全一致 |
| `com.google.code.gson:gson` | 2.11.0 | 223/223（仅 package-info 命名差异） |
| `org.greenrobot:eventbus` | 3.3.1 | 43/43 |
| `org.greenrobot:greendao` | 3.3.0 | 119/119（含 greendao-api） |
| `org.jetbrains.kotlinx:kotlinx-coroutines-*` | 1.9.0 | core-jvm + android + guava，868 类 |
| `com.squareup.okio:okio` | 1.17.4 | 46/46 |

原包 AAR 的版本另有 `META-INF/*.version` 佐证：miuix `4.0.0-alpha17`、core 1.13.1、
appcompat 1.6.1、activity 1.8.0、fragment 1.3.6、recyclerview 1.3.2、room 2.6.1、
material 1.12.0、coroutines 1.9.0、databinding 8.9.1、viewpager2 1.1.0-beta02、
appsearch 1.1.0、appfunctions 1.0.0-alpha05、emoji2 1.2.0、exifinterface 1.3.6、
transition 1.5.0、window 1.2.0。

### 为什么只能部分 Maven 化

- **miuix / com.miui.* / com.xiaomi.* / cn.kuaipan / micloud / effect_engine**：不在
  Maven Central，也没有公开坐标，只能留在 `classes.jar`。
- **androidx / material（5038 + 类）**：Maven 传递依赖会引入旧版 androidx（例如
  `androidx.core:1.2.0`），其 `AndroidManifest`、`res/` 与 `public.xml` 里固定的
  `0x7f...` id 会和原包资源冲突。这些类在 `classes.jar` 里本来就完整，所以按 group 整体排除。
- **glide 4.16.0 / lottie 5.2.0**：版本已精确反推（glide 614 类 maven-only=0；lottie 264 类
  仅差 1 个 package-info），但它们的 AAR 带 `res/values`：glide 带
  `id/glide_custom_view_target_tag`，lottie 带 `lottieAnimationViewStyle`、
  `lottie_layer_name` 与 `declare-styleable LottieAnimationView`。这些在工程里已存在
  （`res/values/attrs.xml`、`res/values/ids.xml`、`res/values/public.xml`），引入 AAR
  会重复定义并破坏 public id，因此 `com/bumptech/glide`（653）与 `com/airbnb/lottie`（309）
  继续留在 jar 内。
- **kotlin-stdlib（952 类）**：原包把 stdlib 打进了 dex。工程是纯 Java 编译、没有 Kotlin
  插件，所以 `kotlin/*` 留在 jar 内，同时排除 coroutines 传递引入的
  `org.jetbrains.kotlin:kotlin-stdlib`，否则 `checkDebugDuplicateClasses` 会失败。
- **org.jetbrains:annotations（30）/ org.intellij.lang.annotations（27）/
  com.google.errorprone.annotations（27）**：同理留在 jar 内并排除传递依赖，避免多出
  原包经 R8 裁掉的 `NotNullByDefault`、`ApiStatus$Obsolete` 等类。

## 验证

```powershell
.\gradlew.bat :app:checkDebugDuplicateClasses   # 零重复类
python tools\verify_apk.py app\build\outputs\apk\debug\app-debug.apk `
    --stubs app\libs\hiddenapi-stubs.jar --reference ..\_depwork\baseline.apk `
    --resource-ids app\resource-ids\stable-ids.txt
python tools\compare_res_xml.py app\build\outputs\apk\debug\app-debug.apk <原始APK>
python tools\compare_res_binary.py app\build\outputs\apk\debug\app-debug.apk <原始APK>
```

最近一次结果：

- `clean` + `assembleDebug` + `assembleRelease` + `checkDebugDuplicateClasses`
  （`--no-build-cache`）一次全量通过。
- Debug APK 69,906,585 字节，17 个 dex（22,201 个 class_def），5,567 个 `res/` 条目，
  85 个 assets，5 个 `.so`，1 个 `resources.arsc`（11,621,944 字节）。
- Release APK 66,217,171 字节，3 个 dex，同样 22,201 个 class_def
  （arsc 11,420,668 字节，原包 11,440,188 字节）。
- badging：`com.miui.aod`、versionCode `22437101`、versionName `DEV-2437.1.0.1-07272237`、
  minSdk 33、targetSdk 36、`arm64-v8a`。
- 与拆分前基线比：语义类集合 **19625 = 19625**，缺失 0、多余 0（忽略
  `$$ExternalSyntheticLambda` 与 `package_info`/`package-info` 命名差异）。
- 资源 ID：`--resource-ids` 逐条比对 **20,427 = 20,427，错位 0、缺失 0、多余 0**
  （`$` 前缀按归一化口径比较）。这条校验能发现“arsc 字节不同但 ID 语义正确”之外的
  真正错位，是之前只比 arsc SHA-1 时的盲区。
- 与**商店原始 APK** 按资源语义比对（原包把 res 路径混淆成 `res/-0h.xml`，所以
  只能按 `(资源 ID, 配置)` 配对，不能按 zip 路径）：
  - 编译后 XML：**4,326 = 4,326，仅在单边 0、元素树差异 0、未解析 ID 0**。
    内嵌 `@0x7f...` 引用全部解析回同一个 `type/name`，即没有“ID 对了但引用错了”。
  - 非 XML 资源：**266 = 266，差异 0**。其中 96 条 nine-patch 与原包**逐字节相同**。
- `AndroidManifest.xml` 语义比对：**Release 产物 vs 商店原包 0 行差异**；
  Debug 产物 vs 基线 APK 也是 0 行（两者都带 `debuggable=true`，Release 与原包
  都不带，所以这唯一的属性差异只出现在 Debug vs 原包）。引用 ID 全部解析回同一个
  `type/name`。
- 与基线 APK 逐项比对：5,567 个 `res/` 条目集合相同（重新编译后 XML 的字节不同
  属正常，语义由上面的 `compare_res_xml` 保证）；85 个 assets 与 5 个 `.so`
  集合相同、内容 SHA-1 全同。
- `hiddenapi-stubs.jar` 的 15 个桩类在 dex 中的 class_def 数为 0。
- 17 个 dex 全部可被 `dexdump -f` 正常解析。
- dex 引用但未定义的 MIUI/Xiaomi 框架类 **73 个**，与基线集合完全相同。

### dex 从 16 个变 17 个的原因

类集合没变，分片边界变了：Maven jar 的字节码没有经过原包的 R8 处理，D8 会为
rxjava3 / coroutines 的 lambda 生成 27 个 `$$ExternalSyntheticLambda`，并且
`org.greenrobot`（119）+ `org.jetbrains`（30）+ `org.intellij`（27）+
`org.reactivestreams`（13）这 189 个类被单独分到了 `classes17.dex`。
总 dex 字节从 21.4 MB 增至 23.3 MB，属于未做 R8 收缩的正常代价。

## 已知限制

- **未在 MIUI 设备上完成完整运行验证**。Manifest 保留
  `android:sharedUserId="android.uid.system"`，用调试签名安装会被系统拒绝。
  在两台在线设备上均实测复现（TCL T807M/T807U `J7UGRSJBFE7DG6XG`，Android 17/sdk 37；
  以及 `JBOJ49CEAEVSOJKV`，Android 16/sdk 36 userdebug）：
  ```
  INSTALL_FAILED_SHARED_USER_INCOMPATIBLE:
  Package com.miui.aod has no signatures that match those in shared user android.uid.system
  ```
  需要平台签名（`android.uid.system` 同一证书）与同 uid 环境才能完整运行。

  为了把“能否加载资源、能否走完 Application 初始化”验证出来，在 `_smoke/` 下用
  apktool 解包**产物副本**，去掉 `sharedUserId` 与 `micloud-sdk` 依赖后重打包、
  zipalign、调试签名再安装。工程 Manifest 未做任何修改。结果：

  | 阶段 | 结果 |
  | --- | --- |
  | `adb install -r` | Success |
  | `cmd package compile -f -m verify` | Success（ART 全量校验 dex） |
  | `cmd package compile -f -m speed` | Success |
  | 启动 `EditorActivityForSettings` | 进程启动、`InitializationProvider` 正常、资源加载正常 |
  | 当前崩溃点 | `NoClassDefFoundError: miui/os/UserHandle`（设备无 MIUI 框架） |

  最后一处不是重建缺陷：原始 `classes-original.jar` 里 `miui/os/` 条目数为 0，
  这 73 个类本来就依赖 MIUI 系统框架提供。在非 MIUI 设备上到此为止是预期行为。

### 真机发现并修复的两个反编译缺陷 + 一处字节级保真修复

1. **数据库控制器字段初始化顺序**：jadx 把构造器里的
   `new DaoMaster(getWritableDatabase())` 提升成了字段初始化器，导致 `this.context`
   还没赋值就被调用，运行期 NPE。已按 smali 的真实顺序改回构造器内赋值，涉及
   `db/ThemeDbController.java`、`db/HistoryDbController.java`。
   `tools/check_field_init_order.py` 用于扫描同类问题：用 `_smoke/fixture/Bad.java`
   反向验证能命中，真实 485 个文件扫描结果为 0 处。
2. **资源 ID 全表错位**：见上文“资源 ID 必须固定”。这是只在真机上才会暴露、
   静态校验完全看不出来的缺陷。
3. **7 条 nine-patch 的预乘 alpha 舍入**：见上文“nine-patch 的预乘 alpha 舍入差异”。
   不是内容错误，但会让产物与原包在字节层面永久不同；回填后 96 条 nine-patch
   全部与原包逐字节一致。
- **资源条目名本身没被混淆，但 zip 内路径被混淆了**：原包 `res/` 下的 5567 个条目里
  有 5133 个是 `res/-1I.webp`、`res/-62.webp` 这类 1~3 字符的短路径（资源名混淆器
  只改文件名，不改 arsc 里的 `type/name`）。所以“还原资源名”不需要做，但任何按
  zip 路径配对原包与重建产物的比较都会失效，必须走 `(资源 ID, 配置)` 配对，
  见 `tools/compare_res_xml.py` 与 `tools/compare_res_binary.py`。
- **`DualClock` 是不可实例化的死类**：smali 中 `DualClock.smali` 没有 `<init>`、没有
  `iput` 写 `mSize`，全工程也没有 `new-instance ...Lcom/miui/aod/widget/DualClock;`，
  31 处引用全部落在自身文件内；`StyleInfo.createAodClock` 基类返回 null，各子类也不构造它。
  也就是说 `mSize` 在原包里永远读不到值。Java 侧去掉 `final` 只是为了让 javac 生成默认
  构造器，不构成语义改变。
- 反编译无法完全还原的语义让步点：Kotlin `$default` 合成构造被内联；部分桥接方法与
  接口 `super` 转发被改写；`classes.jar` 抽样 500 个类只有 17.8% 保留 `Signature` 属性，
  其余泛型签名在原始 dex 中已被擦除，因此 rxjava3 的 `Observer` 回调在源码里是
  `onNext(Object)`。换用带泛型的 Maven rxjava3 后，这些匿名类已按真实泛型签名修正为
  `onNext(List<HistoryEntity>)`、`onSuccess(String)` 等，否则无法通过 javac 编译。
- `classes.jar` 的类来自原 dex，只有 `major version 52`（Java 8）这一层信息可用；
  没有原始 `.class` 的调试信息（局部变量名、行号表）与注解保留策略。
