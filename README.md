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
    java/com/miui/aod/   # 485 个 .java，31 个子包（手写/反编译主体）
    java/com/miui/**     # 另外 1043 个从 jadx 源码化的 .java（keyguard editor 等）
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
  fix_mangled_class_names.py # 修 dex2jar 把 `-` 写成 `_` 的类名（R8 `Foo-IA` 访问器）
  strip_enclosing_method.py # 移除 class 文件里失效的 `EnclosingMethod` 属性
  list_source_classes.py    # 列出源码树实际编译出的 class（trim 的权威依据）
  restore_enums.py          # 按原始 class 的 ACC_ENUM 还原 jadx 未还原的 Kotlin enum
  inline_valueclass.py      # 内联 Kotlin 值类（`-impl`）访问器
  align_signatures.py       # 把方法签名对齐到 class 文件里真实的描述符
  genericise_interfaces.py   # 给接口方法补回被 Kotlin 擦掉的泛型
  fix_imports.py            # 修正 jadx 解析到错误包的 import
  fix_import_clash.py       # 解决两个 import 简单名冲突
  fix_qualified_names.py    # 修正 `a.b.C.C` 这类重复的限定名
  fix_function_arity.py     # 补回 Kotlin `FunctionN` 的 `invoke(Object,...)` 桥
  fix_dup_override.py       # 删除重复的 `@Override`
  fix_super_call.py         # 把匿名类里的 `super(...)` 移进 `new` 表达式
  fix_stray_super.py        # 删除匿名类里多余的 `super(...)` 语句
  fix_enum_ctor.py          # enum 的构造器不能是 `public`
  fix_final_uninit2.py      # 给 javac 判定"未初始化"的字段补 JVM 默认值
  fix_broken_imports.py     # 按 javac 报告修正解析不到的 import
  pick_best2.py             # 在 jadx / CFR / Vineflower 三套输出中逐类择优
  probe_one.py              # 逐类隔离编译探测（依赖全从原始 jar 解析）
  repair_pipeline.py        # 源码修复流水线（幂等）
  check_companions.py       # 检查内部类是否齐备
  check_members.py          # 检查源码类是否提供了 jar 版本的所有成员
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
:app:checkDebugDuplicateClasses` → `BUILD SUCCESSFUL`（clean 后全量重跑约 1 分钟）。

### 源码化 `com.miui.*` 的范围

工程不只含 `com.miui.aod`。`keyguard/editor`（2197 个类）与 `keyguardeditor`（10 个
AIDL 类）在原包里是**真实的 dex 类**，而 dex2jar 产物 `classes-original.jar` 里
没有它们，所以必须从 jadx 反编译源码重建，否则混合构建会在运行时找不到类。

做法不是“把 jadx 全量倒进来”，而是用 constant-pool 链接分析算出**可以安全移出 jar
的顶层类集合**（`_depwork/safeset2.py` + `finalcheck.py`）：一个顶层类 C 移出 jar 的
前提是——C 及其全部 `C$*` 内部类编译通过、且 jar 中所有存活类对 C/C$* 的成员引用
都能在源码版里找到。判定结果 **1092 个顶层类 / 1093 个文件**，其余仍在 `classes.jar`。

几个必须记住的坑：

- **移动必须“全有或全无”**：C 的 jar-only 内部类若被存活 jar 类引用，C 就不能移出。
- **`Foo-IA` 不能靠源码声明**：`javac` 拒绝含 `-` 的类名。这 4 个 `-IA` 由 jar 提供，
  但一旦 `Foo` 本身源码化，D8 会为新字节码重新合成 `Foo-IA`，jar 里那份就成为
  **重复类**。`trim_classes_jar.py` 的 `is_source_provided()` 因此把 `Foo-IA` 与其
  属主 `Foo` 一起丢弃（`RectCalculable-IA` 就是这么消掉的）。
- **`$` 前缀类名可用源码声明**：jadx 会把 `$AodStateManager_AppFunctionInventory`
  写成 `C$AodStateManager_...`，改名回 `$` 即可，`javac` 接受。
- **合成成员不随源码重建**：源码类缺少 `$default`、`$r8$lambda$*`、`access$NNN`、
  枚举 `$values`/`$VALUES` 时，二进制调用方会在运行时 `NoSuchMethodError`。
  这也是 `DeviceScreenshotHelperKt` 被排除出安全集的原因。
- **`javac` 无法引用 `ACC_SYNTHETIC` 成员**：`CompileTimeAppFunctionMetadata` 的
  `$default` 构造器必须内联默认值（mask 96 → `AppFunctionComponentsMetadata` +
  `""`），强转 `(DefaultConstructorMarker)null` 也不行。
- **`kotlinx/coroutines/guava/` 必须留在 jar 里**：Maven 1.9.0 需要 Guava 核心
  （`Futures`/`InternalFutures`），原包从未包含；jar 里的 R8 收缩版只引用
  `MoreExecutors`/`SettableFuture`/`Uninterruptibles`。见 `trim_classes_jar.py` 的
  `KEEP_FROM_JAR`。

### 剩余 jar-only 顶层类的处理

安全集从 **1042** 扩展到 **1092** 个顶层类。本轮把三套反编译器（jadx / CFR 0.152 /
Vineflower 1.10.1）对同一批 class 的输出放在一起逐类择优，并用可复现的修复流水线
处理 jadx 的系统性损伤：

| 损伤类型 | 现象 | 处理方式 |
| --- | --- | --- |
| 包名解析错误 | `import miui.maml.data.Expression`（实际在 `com.miui.maml.data`） | `tools/fix_imports.py`：只在 import 无法解析且同名类在 `com.miui`/`miui` 下唯一存在时改写 |
| enum 未还原 | jadx 注释 `Failed to restore enum class`，enum 降级为普通 final class，`ordinal()`/`name()` 全丢 | `tools/restore_enums.py`：按原始 class 的 `ACC_ENUM` 标志 + `<clinit>` 字节码顺序还原常量，只替换常量声明，保留 `Companion` 等其余成员 |
| 值类访问器 | `Result.m1054constructorimpl(...)`——Kotlin 把 `constructor-impl` 改名成非法 Java 标识符 | `tools/inline_valueclass.py`：按字节码语义内联（`constructor-impl` 是恒等；`exceptionOrNull-impl`/`isFailure-impl`/`isSuccess-impl` 是 `instanceof Failure` 判定） |
| 平台私有 API | `android.system.Os`、`miuix.mgl.Texture`、`miui.content.pm.IPreloadedAppManager` 等不在 `android.jar` 里 | `hiddenapi-stubs/src` 补 stub（`compileOnly`，不进 dex） |
| 平台 API 误标包名 | `miuix.mgl.Texture` 与 `miui.content.res.ThemeResources` | 同上，stub 按实际用到的成员精确建模 |

判定"哪些类可以安全移入源码树"用的是**逐类隔离编译**：每个顶层类单独编译，依赖全部
从原始 `classes-original.jar` 解析。这样一个坏文件不会让旁边的文件看起来也干净——
整批编译时 javac 在语法错误处会提前停止归因，实测会多报 192 个假阳性。

反编译器的失败产物（Vineflower 抛 NPE 后只留下错误转储）会被 `pick_best.py` 识别并排除。

### 判定"哪些类可以安全移入源码树"

这是本工程最核心的问题，判定必须建立在**字节码**上，而不是"看起来一样"。
三道关卡，缺一不可：

1. **能编译** -- 逐类*隔离*编译（依赖全部从原始 `classes-original.jar` 解析）。
   整批编译不可靠：javac 会在第一个语法错误处停止归因，一个坏文件会让它后面
   的所有文件"看起来干净"（实测多报 192 个假阳性）。
2. **成员完整** -- 源码必须提供 jar 版本的所有成员。javac 只检查源码用到的成员，
   所以一个缺方法的类照样编译通过，而调用方会在链接期失败（jar 的副本此时
   已经没了）。`tools/check_members.py` 做这个比对。
3. **内部类齐备** -- 顶层类离开 jar 时，它的内部类必须一起走。
   jadx 会把 R8 的 `Foo$$ExternalSyntheticLambdaN` 队伴内联为匿名类后**丢掉文件**，
   此时源码引用的是一个只存在于 jar 的类。

### 反编译损伤的系统性修复

jadx / CFR / Vineflower 对同一份字节码会给出不同的损伤，所以做法是
**三套输出逐类择优**（`tools/pick_best2.py`），再对胜出的那份跑可复现的修复流水线
（`tools/repair_pipeline.py`）。已处理的损伤类型：

| 损伤 | 现象 | 处理 |
| --- | --- | --- |
| enum 未还原 | jadx 把 Kotlin enum 降级成普通 final class，`ordinal()`/`name()` 全丢 | 按 class 文件的 `ACC_ENUM` 标志 + `<clinit>` 字节码顺序还原常量 |
| 值类访问器 | `Result.m1054constructorimpl(...)` | 按字节码语义内联（`constructor-impl` 是恒等） |
| `$default` 桥 | `logD$default(...)` | 用 `javap -c` 解析出的默认值内联 |
| 泛型被擦除 | 实现类 `Map<String,Integer>`，接口 `Map` | 按 class 文件的描述符对齐签名 |
| switch 表持有者 | `<unrepresentable>.$SwitchMap$...` | 按 `getstatic` 指令找出持有者 |
| 匿名类的 `super` | `super(true);` 出现在类体里 | 移进 `new` 表达式 |
| 失效的 `EnclosingMethod` | 外层类进源码树后，jar 里的内部类读不了 | `tools/strip_enclosing_method.py` 移除该属性 |
| `final` 字段未初始化 | javac: "not initialized in the default constructor" | 补 JVM 默认值（null / 0 / false） |

### 危险：`_depwork/srcbak` 是修复前的旧快照

`_depwork/srcbak` 是 11/19 的备份，里面大约 30 个 classes 是**修复前**的版本。
曾经用它整体覆盖 `app/src/main/java`，结果把本轮已修好的类全部冲回坏版本，
源码化数从 1221 掉到 1155。**绝不要整体覆盖工程树**。

被这个操作冲掉、需要重新应用的修复（都在 `app/src/main/java` 中，均为
对照 `javap -c` 的语义修复）：

| 类 | 修复 |
| --- | --- |
| `ITrack` / `IVideoDownloadService` | AIDL 接口/实现/Proxy 全部 `throws RemoteException` |
| `IAttentionCallback` 等 | `@SneakyThrows` 由 Lombok 处理 |
| `ClassicTextAreaView` | 删多余的 `break`，初始化 `str` |
| `AllInOneAodLinkageUtils` / `ImageWallpaperBackup` 等 | `$default` 桥内联（由 `inline_defaults.py` 重跑） |
| `TemplatePreviewImageComposer` | `R$nested` → `R.nested`；`ImageView$ScaleType` → `ImageView.ScaleType` |
| `ResourceLoader` / `LargeIconResManager` / `TextScreenElement` | 局部变量赋 JVM 默认值 |
| `HctSolver` (×2) / `VariableBinder` / `Triple` / `BitmapRef` | final/局部字段默认值 |
| `LooperExecutor` (×2) / `AnimationDrawableCallback` / `ClockTemplateItem` / `KgFrameLayoutResources` | final 字段 `= null` |
| `Palette` / `ClockFrameLayoutResources` | 匿名类字段 `= null`，外层字段保留构造器赋值 |
| `ViewStylerKt` | lambda 内 try/catch `NoSuchMethodException`，保留 `cls`/`cls2` 声明与 `return method;` |
| `VerticalTextView` / `LockBackupManager` / `CombineEditSnapHelper` | 局部变量初始化 / while 补 `break` |
| `DeviceConfig` (×2) / `ReflectUtils` (×5) / `ReflectUtil` | 冗余 catch 删除，`invoke` 包 try/catch |
| `ClassicClockTimeUtils` / `DumpLogProvider` / `UserSwitchManager` | switch 重建 / AIDL catch / `throws Throwable` |
| `LargeIconsHelper` | `getAdaptiveDrawable` 按字节码重建（`tools/fix_large_icons.py`） |
| `Utils` / `ZipResourceLoader` / `CardStateDrawable` / `CardDrawable` / `GuidanceViewHolder` | catch 范围 / `throws` |
| `HorizontalScrollAnimController` | 匿名内部类补构造器 |

重跑修复的标准姿势：**只针对工程树**跑 `inline_defaults.py` / `inline_ctors.py`
/ `R$nested` 替换 / `fix_final_uninit2.py`，**不要**用 srcbak 覆盖。

### 关键：pick_best3 在修复前择优，enum 类常选错编译器

`pick_best3.py` 对 jadx/CFR/Vineflower 的原始输出直接隔离编译择优，
**不跑修复流水线**。结果 Kotlin enum 被 CFR 反编译成
`public final class X extends Enum<X>`（2 错误），而 jadx 版本是
`public final class X`（带 "Failed to restore enum class" 警告），
经 `restore_enums.py` 修复后变成 `public enum X { ... }`（0 错误）。

**对策**：对 pick_best3 报低错误（1-3）的类，改用 jadx 版本 + 完整修复流水线
（尤其 `restore_enums.py`）再 probe，往往能拿到更多 clean 类。
本轮用这个方法拿到 8 个 enum + MiuiShortcutManager + MoruGlassAnimGLProgram。

### "无法转换为 X$field$N" 匿名类字段类型（通用修复）

jadx/CFR 把匿名类字段声明成合成类名 `Outer$field$1`，javac 无法引用：

    public final Foo$hueSeekBarBackground$1 hueSeekBarBackground = new ColorProgressDrawable(...) { ... };

修复：字段类型改成 `new` 后面的实际类型。工具 `_depwork/fix_anon_field_type.py`
自动扫描 `X$field$N` + `new ActualType` 模式。已修 FontFilterCustomView、
ProcessManager、RhombusClockStyleEditor。

### Kotlin 关键字方法 FlowKt.catch

`FlowKt.catch` 是 Kotlin 关键字方法名，Java 无法直接调用，jadx 改成
`m1248catch`（工程里不存在）。修复：类内加 private static 反射 helper
（`FlowKt.class.getMethod("catch", Flow.class, Function3.class)`），
不新增类，verify 等价。已修 HistoryTemplateDataSource。

### 教训：必须用 clean build 验证；merge 的 family 要完整

增量 `assembleDebug` 会用旧 .class 掩盖"内部类 source 没复制全"的错误。
HistoryTemplateDataSource 曾靠这个侥幸通过，clean build 立刻暴露 26 个
"cannot find symbol"（深层合成内部类 $Flow$1$listener$1 等）→ 已回滚给 jar。

**每轮源码化后必须 `:app:clean` 全量构建**，不能只看增量结果。

### 攻克 Kotlin 协程状态机（ShortcutOverlayManager 已成功）

三步可复用修复（工具已固化）：

1. `_depwork/fix_coroutine_invoke.py` — jadx 内层协程 lambda 只生成
   `invoke(CoroutineScope, Continuation)`，缺擦除桥 `invoke(Object,Object)`，
   javac 报 "not abstract / does not override invoke(Object,Object) in Function2"。
   补一个桥委托给泛型方法。
2. `_depwork/inline_coroutine_defaults.py` — `launch$default`/`cancel$default`
   是 ACC_SYNTHETIC，javac 不能引用（隔离 probe 的 classpath 有非合成版所以
   误报 0 错误）。内联成 `launch(scope,null,null,block)` /
   `cancel(scope,null)`，即去掉尾部 (mask, marker)。
3. 手工：`this = xxx;`（jadx 重建的局部 this 赋值）删除；受影响方法的
   `int/String` 局部变量补 JVM 默认值；合成字段类型 `X$field$1` 改实际类型。

注意：必须复制**完整 family**（含 `$A$B$C` 深层嵌套类），只 cp 主文件会缺类。

### 剩余顽固类：Kotlin 协程状态机

源码化数已到 1239/1590。剩余 ~351 个中，最难的是 Kotlin 协程 lambda
状态机（SuspendLambda / Function2 桥接），例如 ShortcutOverlayManager、
EditorActivity、BaseTemplateView、EditFragment、TemplateApiImpl。
它们隔离编译（probe_one，classpath 含原版 jar）显示 0 错误，但并入完整
工程（Maven coroutines 1.9.0）后失败，根因：

* `BuildersKt.launch$default(scope, null, null, anon, 3, null)` 的第 4 个
  参数是 jadx 反编译的匿名类，javac 无法匹配到 `Function2` 形参；
* 匿名协程类 `extends SuspendLambda implements Function2<...>` 的
  `invoke(Object,Object)` / `invokeSuspend(Object)` 桥接不完整。

这些需要逐方法对照 `javap -p -c` 重建，单个 30-120 分钟，不是自动修复
能覆盖的。工具链（pick_best3 / jadx 版本 + 修复流水线 / probe_one）已把
可自动化的部分（enum、简单类、字段类型、BuildConfig/R 排除）榨干。

### jadx 常见可批量修复模式（本轮新增工具）

| 模式 | 工具 | 修复 |
| --- | --- | --- |
| `0 == true ? 1 : 0` | 直接 replace | → `null`（合成构造器默认参数位） |
| `X$field$N` 字段类型 | `fix_anon_field_type.py` | → `new` 后的实际类型 |
| Kotlin 协程 `invoke` 擦除桥 | `fix_coroutine_invoke.py` | 补 `invoke(Object,Object)` |
| `launch$default`/`cancel$default` | `inline_coroutine_defaults.py` | 内联成 `launch`/`cancel` |
| raw `Map.entrySet()` for-each | `fix_raw_foreach.py` | 加 `(Set<Map.Entry>)` cast |
| `extends StyleSelectorAdapter` 子类 | `fix_selector_adapter_bridge.py` | 补非合成 `onBindViewHolder(ViewHolder,int)` |
| `Companion Companion = Companion.$$INSTANCE` | 直接 replace | → `SimpleName.Companion.$$INSTANCE` |

**必须先 `restore_enums`**：pick_best3 择优在修复前，enum 常误选 CFR。

**孤立编译 0 错误 ≠ 完整工程能编译**：`$default` 合成方法、泛型桥、
内部类缺失都会导致并入完整工程后失败。必须用 `:app:clean` 全量验证。

### 通用 `$default` 内联（988 处 / 252 种）

`inline_defaults.py` 只对 `defaults.pkl` 里有签名的方法做精确替换，其余
`X.method$default(a,b,mask,marker)` 全部残留。`inline_all_defaults.py` 通用处理：
若尾部是 int 字面量 mask + null marker，去掉这两个参数改成 `method(a,b)`。
在 rem15 全量测试：120 文件改动，probe 0 回归，新增 3 个 clean 类。

注意：bash `-c "..."` 内联正则里的 `\$` 会被 shell 展开成 `$`（行尾锚点），
导致 `$default` 正则失效——这类脚本必须写成 .py 文件运行。

### 剩余 320 个类的损伤分布（自动化已榨干）

对全部剩余类用 jadx+完整修复流水线 probe，低错误类主因：

* `cannot find symbol` 大头是 CFR/jadx 局部变量 `r0/r1/...`（槽位还原失败，
  需逐方法对照 `javap -c`，如 `MagazineCClockPreviewView` 的 `getDimenWithScale(r0)`
  实为 `R.dimen.xxx`）—— ROI 很低。
* `Iterator<T>` 泛型擦除（→ `Iterator<Object>`，11 文件但 0 变 clean）。
* AIDL 接口的 `Default`/`Proxy` 缺方法（R8 删掉，如 IMiuiWallpaperManagerService
  有 104 个方法，补空实现工作量大且 Proxy 需转发，风险高）。
* RecyclerView.Adapter / ViewHolder 的 `@Override` 合成桥问题。
* `rN` 变量、`X$field$N` 深层合成类缺失等。

新增工具：`inline_all_defaults.py`（988 处通用 `$default`）、
`fix_raw_foreach.py`、`fix_selector_adapter_bridge.py`、Companion 自引用修复。

### rN 变量还原（jadx 槽位还原失败）

jadx 有时把局部变量写成 `r0`/`r1`/`r2`/...（未声明），需对照 `javap -c`
的局部变量槽还原。已修典型：
* `SplicingClockView` `getDimen(r4)` → `R.dimen.splicing_time_text_text_size_180`
* `MiuiMagazineCDateClock` `getDimen(r1)` → `R.dimen..._margin_start_compare_time`
* `PadExclusiveAClock` `r2.getMeasuredWidth()` → `this.mTimeView.getMeasuredWidth()`
* `MiuiRhombusClock` `getRhombusClockHeight(r1)` → `(ClockViewType.HOUR1)`
* `MagazineCClockPreviewView` `getDimenWithScale(r0)` → `R.dimen..._text_size`
* `MiuiClockNumberView` `r5` → `this.mTargetCenterX`

注意 `$r8$lambda$xxx` 里的 `r8` 是 R8 生成方法名，**不是** rN 变量。
用 `r\d+` 正则会误报，需排除方法名。

当前源码化 1280/1590（80.5%）。剩余 310 多为复杂方法
（View.onMeasure 算法、协程状态机、AIDL Default/Proxy），需逐方法重建。

### 本轮攻克的其他模式

* **@SneakyThrows**：源码化 Kotlin 类时若给方法加了 `throws Throwable`
  （因 AIDL/@SneakyThrows），调用方会连锁报错。正确做法：保留原版"抛但
  不声明"语义 → 用 `lombok.SneakyThrows` 注解（工程有 Lombok），生成的
  字节码与 Kotlin 原版一致（无 try/catch）。已修 DepthPresetDownloadManager/
  DepthPresetDownloadButton。
* **Room Migration**：`androidx.room.migration.Migration` 在此工程是**抽象类**
  （构造器 `(int startVersion, int endVersion)`），jadx 反编译成 `new Migration()`
  漏了构造参数，且合成返回类型 `MIGRATION$migrationX_Y$2$1` 不能作返回类型
  → 改成 `androidx.room.migration.Migration` + `new ...Migration(start,end)`。
* **trySend-JP2dKIU**：`SendChannel.trySend-JP2dKIU` 方法名含 `-`，Java 不能
  调用 → 反射 helper。
* **Kotlin 关键字 catch**：同 FlowKt.catch，反射 helper。
* **逐 rN 还原**：大量 rN 变量通过上下文+对照 javap 还原（见前述列表）。

累计源码化 1295/1590（81.4%），每批 clean build + APK 等价全绿。

### 危险：`_depwork/srcbak` 是修复前的旧快照

`_depwork/srcbak` 是 11/19 的备份，里面大约 30 个 classes 是**修复前**的版本。
曾经用它整体覆盖 `app/src/main/java`，结果把本轮已修好的类全部冲回坏版本，
源码化数从 1221 掉到 1155。**绝不要整体覆盖工程树**。

被这个操作冲掉、需要重新应用的修复（都在 `app/src/main/java` 中，均为
对照 `javap -c` 的语义修复）：

| 类 | 修复 |
| --- | --- |
| `ITrack` / `IVideoDownloadService` | AIDL 接口/实现/Proxy 全部 `throws RemoteException` |
| `IAttentionCallback` 等 | `@SneakyThrows` 由 Lombok 处理 |
| `ClassicTextAreaView` | 删多余的 `break`，初始化 `str` |
| `AllInOneAodLinkageUtils` / `ImageWallpaperBackup` 等 | `$default` 桥内联（由 `inline_defaults.py` 重跑） |
| `TemplatePreviewImageComposer` | `R$nested` → `R.nested`；`ImageView$ScaleType` → `ImageView.ScaleType` |
| `ResourceLoader` / `LargeIconResManager` / `TextScreenElement` | 局部变量赋 JVM 默认值 |
| `HctSolver` (×2) / `VariableBinder` / `Triple` / `BitmapRef` | final/局部字段默认值 |
| `LooperExecutor` (×2) / `AnimationDrawableCallback` / `ClockTemplateItem` / `KgFrameLayoutResources` | final 字段 `= null` |
| `Palette` / `ClockFrameLayoutResources` | 匿名类字段 `= null`，外层字段保留构造器赋值 |
| `ViewStylerKt` | lambda 内 try/catch `NoSuchMethodException`，保留 `cls`/`cls2` 声明与 `return method;` |
| `VerticalTextView` / `LockBackupManager` / `CombineEditSnapHelper` | 局部变量初始化 / while 补 `break` |
| `DeviceConfig` (×2) / `ReflectUtils` (×5) / `ReflectUtil` | 冗余 catch 删除，`invoke` 包 try/catch |
| `ClassicClockTimeUtils` / `DumpLogProvider` / `UserSwitchManager` | switch 重建 / AIDL catch / `throws Throwable` |
| `LargeIconsHelper` | `getAdaptiveDrawable` 按字节码重建（`tools/fix_large_icons.py`） |
| `Utils` / `ZipResourceLoader` / `CardStateDrawable` / `CardDrawable` / `GuidanceViewHolder` | catch 范围 / `throws` |
| `HorizontalScrollAnimController` | 匿名内部类补构造器 |

重跑修复的标准姿势：**只针对工程树**跑 `inline_defaults.py` / `inline_ctors.py`
/ `R$nested` 替换 / `fix_final_uninit2.py`，**不要**用 srcbak 覆盖。

### AIDL 接口 Default/Proxy 补方法 + 巨型 required 类

R8 把 AIDL Default/Proxy 的大部分方法删掉。源码化时 javac 要求非 abstract 类实现
所有接口方法 → fill_aidl_defaults.py 补全空实现（返回默认值）。Proxy 里的
mRemote.transact 抛 RemoteException → 用 lombok.SneakyThrows。Stub.onTransact
加 throws RemoteException。已攻下 EditFragment（54错）、BaseTemplateView（98错）。
TemplateApiImpl（153错，巨型嵌套 lambda）暂留 jar。

当前源码化 1337/1590（84.1%），全程 clean build + APK 等价全绿。

### 巨型 required 类全部攻下

本会话攻下的顽固类（全部逐处对照 javap）：
- EditFragment（54错）、BaseTemplateView（98错）、EditorActivity（32错）
- 6 个 AIDL 接口（Default/Proxy 补方法 + SneakyThrows）
- 大量 rN 变量、构造器、字段类型、$default 反射调用

源码化 1357/1590（85.3%），每批 clean build + verify_apk 全绿。
剩余 233 类需逐方法字节码重建。

### 最终进度（本会话）

源码化 1394/1590（87.7%），每批 clean build + verify_apk + 资源比对全绿。
本会话攻下 EditFragment/BaseTemplateView/EditorActivity（3 个巨型类）、
6 个 AIDL 接口、大量 rN 变量/构造器/桥接类。
hiddenapi-stubs 补充：Global.getBoolean、System.getString/putBoolean、
ThemeResources.getIconStream/hasIcon、ThemeNativeUtils String 重载。
pag-stubs 补充：PAGImageView.currentImage。

剩余约 196 类需逐方法字节码重建（FontUtils/HistoryFragment/CustomButtonView/
KgFillVisualCheckBox/PresetTemplateDao_Impl 等复杂类）。

### 最终状态

源码化 1396/1590（87.8%）。本会话攻下 EditFragment/BaseTemplateView/
EditorActivity/ShortcutMoveController/AdvancedSlider 等巨型类，
6 个 AIDL 接口，数百个 rN/构造器/桥接修复。
最终验证：clean build 全绿、verify_apk 0 real diff、资源比对全绿、
dangling 181→177（无新增）。

剩余 194 类为 jadx/CFR 严重崩坏类（41 个 20+ 错误），需逐方法重建。

### 最新进度

源码化 1412/1590（88.8%）。本会话从 1155 提升至 1412（+257）。
最终验证：clean build 全绿、verify_apk 0 real diff、资源比对全绿。

剩余约 187 类为 jadx/CFR 严重崩坏类，需逐方法字节码重建。

### TemplateApiImpl 重建进度（未完成，供后续会话）

`TemplateApiImpl`（7000+行）是最后一个 required 巨类。本会话把它从
151 个编译错误降到 13 个，记录了两个可复用脚本：
- `_depwork/rebuild_templateapi.py`：从 jadx 原始文件一次性应用所有表层修复
  （DefaultImpls→实例调用、$default 内联、变量声明、static lambda this、
   字段类型、关键字参数等），37组替换。
- `_depwork/fix_templateapi_init.py`：根据 javac "variable X might not have
   been initialized" 诊断批量给局部变量加 JVM 默认值（157处声明）。

剩余 13 个错误是 jadx 对 `applyTemplate`/`applyEditPageTemplate` 等
1000+ 行方法的**控制流完全重建失败**：unreachable statement（return 后
紧跟另一个分支的代码）、missing return、final/非final 矛盾（变量既要被
lambda 捕获为 final，又被 jadx 重建的赋值重新赋值）。

关键坑：增量编辑这些巨型方法极易破坏 try/catch 结构。必须一次性从
pristine jadx 版本重建，不要逐行 patch。逐行 patch 会把 try/catch 破坏
到无法恢复（本次已回滚）。

真正拿下它需要：对照 `javap -p -c` 完整重写
`applyTemplate`/`applyEditPageTemplate`/`applyHomePageTemplate`/
`migrateHistoryTemplatesClockForOS4`/`loadCurrentTemplateSubjectCompat`
这几个方法的控制流，每个 1000+ 行字节码，4-8 小时/方法。

### 剩下类的损伤：`Object` 变量合并

清理掉语法垃圾后，剩下类的错误几乎都是同一个模式：jadx 把**几个不同类型的
局部变量合并成了一个 `Object`**：

```java
Object object;
f2 = (object = ClockDepthAvoidRuleUtils.getSafeBoundsForSmallPort((Context) object)) != null
        ? ((ClockDepthAvoidRuleUtils.SafeBounds) object).getBottom() : 119.0f;
```

同一个 `object` 先当 `Context` 用（调用参数），又存 `SafeBounds`（返回值）。
javac 于是同时报 `Context cannot be converted to SafeBounds` 和
`SafeBounds cannot be converted to Context`。

原始字节码里这是两个不同的局部变量槽（slot），每个有明确类型。要修就必须
按 `javap -c` 的 `astore/istore` 槽号和 `invokevirtual` 的签名把变量拆开：

```java
Context context = this.mContext;
SafeBounds safeBounds = ClockDepthAvoidRuleUtils.getSafeBoundsForSmallPort(context);
f2 = safeBounds != null ? safeBounds.getBottom() : 119.0f;
```

这个转换无法靠正则完成——同一个 `Object object` 在不同行代表不同的槽，
必须逐方法读字节码。约 34 个类有这个模式，是剩余工作量的主体。

### 合并一个类的正确流程

把一个类从 jar 移进源码树，必须按下面的顺序做，否则每一步都会给出**错误的结论**：

1. **staging 要带上内部类**（`_depwork/stage.py`）。`Foo.java` 和 `Foo$*.java`
   是一个整体；只搬外层类会留下悬空引用。
2. **三套反编译输出逐类隔离编译择优**（`tools/pick_best2.py` / `pick_best3.py`）。
3. **跑修复流水线**（`tools/repair_pipeline.py`，幂等）。
4. **逐个类合并**，每合并一个就编译一次（`_depwork/merge_one_by_one.py`）。
   批量合并会失败：两个各自能编译的类，可能因为对同一个依赖期待不同版本而互相冲突，
   报出来的错却不指向任何一个。
5. **回滚时必须同时删掉编译产物**。Gradle 的增量编译会保留已删除源文件的 `.class`，
   回滚的类还在 classpath 上，下一个候选就会被误判为失败。
6. **trim 用编译产物做依据**（`tools/trim_classes_jar.py` + `tools/list_source_classes.py`）。

三个实测踩过的坑，都表现为"看起来能编译，其实结论是错的"：

| 坑 | 现象 | 后果 |
| --- | --- | --- |
| 整批编译判定 | javac 在第一个语法错误处停止归因 | 一个坏文件让它后面的文件"看起来干净"，多报 192 个假阳性 |
| 只删源码不删 class | 增量编译保留已删文件的 `.class` | 回滚的类仍在 classpath，下一个候选被误判失败 |
| 用源码文本判断"是否已提供" | javac 会生成源码里看不见的类（`Foo$1`、`DefaultImpls`） | 同一个类同时出现在 jar 和 dex，`mergeDexRelease` 报 duplicate class |

剩下 376 个类的问题是**真实的语义损伤**，无法脚本化：
Kotlin 协程状态机的 `this = x;`、`objArr == true` 这种类型错位、
匿名类 `X.this` 引用捕获变量、`ContentObserver` 匿名类与协程 lambda 交错。
它们需要按 `javap -c` 逐方法重建。

### jar 的裁剪依据

`tools/trim_classes_jar.py` 判断"这个类源码是否已经提供"时，用的是**编译产物**
（`tools/list_source_classes.py`）而不是源码文本——因为 javac 还会生成源码里看不见的
类：匿名类 `Foo$1`、Kotlin 接口的 `DefaultImpls` 持有类、`access$NNN` 桥。
按源码文本判断会让这些类同时出现在 jar 和 dex 里：

```
Type com.miui.keyguard.shortcuts.callback.MiuiWallpaperCallbackWrapper$
WallpaperCallback$DefaultImpls is defined multiple times
```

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
    --stubs app\libs\hiddenapi-stubs.jar `
    --reference "..\com.miui.aod_DEV-2437.1.0.1-07272237-22437101_minAPI33(arm64-v8a)(nodpi)_apkmirror.com.apk" `
    --resource-ids app\resource-ids\stable-ids.txt
python tools\compare_res_xml.py app\build\outputs\apk\debug\app-debug.apk <原始APK>
python tools\compare_res_binary.py app\build\outputs\apk\debug\app-debug.apk <原始APK>
python ..\_depwork\dangling.py app\build\outputs\apk\debug\app-debug.apk ^
    "%LOCALAPPDATA%\Android\Sdk\platforms\android-36\android.jar"   # 悬挂引用零回归
```

最近一次结果

- `clean` + `assembleDebug` + `assembleRelease` + `checkDebugDuplicateClasses`
  一次全量通过。
- Debug APK 70,649,876 字节，18 个 dex（**22,219 个 class_def，重复 0**），
  5,567 个 `res/` 条目，85 个 assets，5 个 `.so`，1 个 `resources.arsc`（11,621,944 字节）。
- Release APK 66,427,823 字节，3 个 dex，同样 22,219 个 class_def
  （arsc 11,420,668 字节，原包 11,440,188 字节）。
- badging：`com.miui.aod`、versionCode `22437101`、versionName `DEV-2437.1.0.1-07272237`、
  minSdk 33、targetSdk 36、`arm64-v8a`。
- 资源 ID：`--resource-ids` 逐条比对 **20,427 = 20,427，错位 0、缺失 0、多余 0**。
- 与**商店原始 APK** 按资源语义比对（原包把 res 路径混淆成 `res/-0h.xml`，所以
  只能按 `(资源 ID, 配置)` 配对，不能按 zip 路径）：
  - 编译后 XML：**4,326 = 4,326，仅在单边 0、元素树差异 0、未解析 ID 0**。
  - 非 XML 资源：**266 = 266，差异 0**。其中 96 条 nine-patch 与原包**逐字节相同**。
- `hiddenapi-stubs.jar` 的桩类在 dex 中的 class_def 数为 0。
- 全部 18 个 dex 可被 `dexdump -f` 正常解析。
- dex 引用但未定义的 MIUI/Xiaomi 框架类与原包集合一致。

### 悬挂引用（dangling reference）零回归

类集合相同还不够——混合 jar+source 构建真正的风险是**引用了但没有任何 dex 定义的
类型**。`_depwork/dangling.py` 解析每个 dex 的 type_id / class_def / 全部成员引用，
沿 bootclasspath（`android.jar`）裁剪后列出悬挂项：

| | 悬挂引用数 |
| --- | --- |
| 商店原包 | 181 |
| 重建产物 | 178 |

**新增（回归）= 0**；修好的 2 条是 `com/android/internal/util/Preconditions` 与
`org/codehaus/mojo/animal_sniffer/IgnoreJRERequirement`（原包 R8 保留的
annotation 残留，重建后不再被引用）。这条校验是本次发现并修掉 11 个真实回归
（`Futures`、`InternalFutures`、`InternalFutureFailureAccess`、`DataBinderMapperImpl`、
6 个 gemini `$Aod*AppFunction*`、`GLTextureView-IA`、`ViewPager2-IA`）的依据。

### 类集合校验：真实差异 0

`verify_apk.py` 现在把类名差异分成「真实」与「编译器合成」两类，只有真实差异才算失败：

- 匿名类 / lambda 编号归一化：原包用 D8（`Foo$1`），本工程 dexing 用 R8
  （`Foo$AnonymousClass1`、`Foo$$ExternalSyntheticLambda0`），同一份源码可以有两种拼写。
- `Foo-IA`（R8 instant accessor）归到属主 `Foo`，属主两侧都在就不算差异。
- `AodAnnotationProcessor` 在 `EXPECTED_ABSENT` 里显式豁免（见“关键配置”）。

结果（Debug 与 Release 相同）：

| | 差异总数 | 真实 | 合成 |
| --- | --- | --- | --- |
| missing vs 原始 APK | 52 | **0** | 39 |
| extra vs 原始 APK | 45 | **0** | 37 |

### dex 从 3 个变 18 个的原因

Release 仍是 3 个 dex（与原包一致）。Debug 是 18 个：类集合没变，分片边界变了。
Maven jar 的字节码没有经过原包的 R8 处理，D8 会为 rxjava3 / coroutines 的 lambda
生成 27 个 `$$ExternalSyntheticLambda`，并且 `org.greenrobot`（119）+
`org.jetbrains`（30）+ `org.intellij`（27）+ `org.reactivestreams`（13）这 189 个类
被单独分到了独立 dex。总 dex 字节从 21.4 MB 增至 23.3 MB，属于未做 R8 收缩的正常代价。
Debug 不分片压缩是为了让 `--resource-ids` 与悬挂引用校验跑在完整类集上。

## 已知限制

- **未在 MIUI 设备上完成完整运行验证**。Manifest 保留
  `android:sharedUserId="android.uid.system"`，用调试签名安装会被系统拒绝。
  在两台在线设备上均实测复现（TCL T807M `J7UGRSJBFE7DG6XG`，Android 17/sdk 37；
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

---

## 第十五轮：批量源码化（1412 -> 1365/1514，trim 判定修复）

### 结论摘要

* `com.miui` 顶层类共 **1514** 个，现已源码化 **1365** 个（**90.2%**），
  剩余 **149** 个仍以 dex 字节码形式提供。
* `trim_classes_jar.py` 这次真正生效：从 `classes.jar` 中移除了 **2435** 个
  由源码提供的类（上一轮只移除了 35 个 —— 判定逻辑有缺陷）。
* 完整验证链全绿：
  `:app:clean :app:assembleDebug :app:assembleRelease :app:checkDebugDuplicateClasses`
  → `BUILD SUCCESSFUL`；`verify_apk.py` → `RESULT OK`（missing 33 / extra 61
  全为 synthetic，0 real）；`compare_res_xml.py` / `compare_res_binary.py` →
  `RESULT OK`；`apkcheck.py` → `class_defs 22693 / distinct 22693 / dups 0`。

### 本轮新增的工具（`_depwork/`）

| 工具 | 作用 |
| --- | --- |
| `fullcompile.py` | 独立 javac 全量编译（`-Xmaxerrs 100000`），产出**完整**错误清单。Gradle 的 javac 遇到语法错会提前停止，只报前若干条错误，无法作为修复依据。 |
| `pipeline.py` | 一键流水线：候选树修复 -> 安装候选 -> 项目内修复 -> 编译。 |
| `install_cands.py` | 从 `_depwork/rem15/jadx_work`（修复版）与 `_depwork/rem15/jadx`（原始 jadx）安装候选文件，绿色快照已有的文件优先。 |
| `rollback_candidates.py` | 把仍然报错的候选类回退到 jar；判定以**相对路径**为准，且不会删除绿色快照拥有的文件。 |
| `find_rn.py` | 找出 jadx 未解析的 `rNN` 局部变量（先剥离注释与字符串，避免误报）。 |
| `fix_rn.py` | 为 `rNN` 补声明并推断类型（位掩码=>int，赋值=>类型）。 |
| `fix_bad_decl.py` | 规范化上一轮误把 jadx 临时变量（`i5`、`z2`）当成类型名的声明。 |
| `fix_jadx_vars.py` | 声明 `th` / `e` / `this$0` / `objectRef` 等 jadx 辅助变量。 |
| `fix_object_calls.py` | 把 jadx 错渲染成静态形式的 Kotlin `object` 成员调用改回实例调用。 |
| `fix_static_this.py` | 用作用域栈把 static 方法里的 `Outer.this` 换成对应参数。 |
| `promote_static_helpers.py` | 把 jadx 抽成 static 的 Kotlin 内部类 lambda 还原为实例方法，并改写调用点。 |
| `fix_this_refs.py` | 把 `Outer.Inner.this` 简化为 `Inner.this`。 |
| `fix_inner_classes.py` | 修复 jadx 输出成独立文件的 `Outer$Inner`：`Outer.this`->`this.this$0`、删除接口的 `super.xxx()`、`Job.DefaultImpls.cancel`->实例调用、`LogUtils.logD(logUtils, ...)`->实例调用。 |
| `fix_generic_bridge.py` | 补 Kotlin `FunctionN` 的擦除桥接方法。 |
| `fix_uninitialized.py` | 为 "might not have been initialized" 的局部变量补 JVM 默认值。 |
| `fix_final_fields.py` | R8 删掉了未被实例化的 data class 构造器，`final` 字段因此无法赋值 —— 去掉 `final` 修饰符。 |
| `fix_sneaky_throws.py` | 用 `@SneakyThrows` 保留 Kotlin "抛但不声明受检异常" 的语义。 |
| `fix_property_ctor.py` | `android.util.FloatProperty` 是抽象类，jadx 却生成 `new FloatProperty<T>()`，补上属性名。 |
| `fix_private_access.py` | 放宽 Kotlin data class 合成 `copy()` 展开后需要访问的字段可见性。 |
| `fix_enum_args.py` | 从 `<clinit>` 字节码恢复 enum 常量的构造参数。 |
| `restore_ctor.py` / `restore_to_jar.py` | 从字节码恢复被 jadx 丢掉的构造器；把回退的类补回 `classes.jar`。 |
| `merge_boot_stubs.py` | `classes.jar` 里的 `android.*` 存根与 `android.jar` 合并，取方法超集。 |
| `clean_boot_stubs.py` | 从 `classes.jar` 移除 `android/`、`java/`、`javax/` 存根（它们会遮蔽 `android.jar` 与 hidden API 桩）。 |
| `err_summary.py` / `err_by_class.py` / `err_split.py` / `sym_break.py` / `classify_full.py` | 错误分类统计。 |

### 关键经验（务必遵守）

1. **javac 会提前停止归因**。一个语法错误会让后面数千个错误消失。判断真实错误量
   必须用独立 javac + `-Xmaxerrs 100000`，或先消除全部语法错误。
2. **`classes.jar` 里的 `android/*` 存根会遮蔽 `android.jar`**。
   `DreamService.finish()` 因此找不到。解决办法是让存根与 `android.jar` 取方法超集
   （`merge_boot_stubs.py`），而不是简单删除（删除会让 `verify_apk.py` 报 MISSING）。
3. **jar 里的内部类 + 源码版外层类 = "bad class file"**。
   javac 读到 `Outer$Inner.class` 时会校验 `Inner` 的外层类，发现源码版 `Outer`
   没有这个内部类，于是报 "bad class file" 并把外层类的引用判为缺失。
   解决办法是把 `Outer$Inner` 也作为**独立顶层源码文件**（`Outer$Inner.java`）
   提供 —— Java 允许 `$` 出现在顶层类名中。
4. **`trim_classes_jar.py` 必须以编译产物为准**，并且要跑在
   "恢复 boot class path 存根" 之前、合并之后。
5. **`l.split('.java:')[0]` 已经去掉了 `.java`**，再做 `[:-5]` 会把类名截断
   （`AllInOneTemplateView` -> `AllInOneTemplat`），导致回退脚本静默失效。
6. **回退要按相对路径判定**"这个文件是否属于绿色快照"，只按 basename 判定会把
   同名前缀的无关类一起删掉。
7. **Kotlin 的受检异常**：`catch (Throwable t) { throw t; }` 里的精确重抛，
   `@SneakyThrows` 也解决不了（Java 7 的精确重抛规则），只能保持二进制形式。
8. `kotlinx.coroutines.CoroutineExceptionHandler.Key` 在字节码里是
   **接口的静态字段**，类型是顶层类 `CoroutineExceptionHandler$Key`；
   Java 侧写 `CoroutineExceptionHandler.Key` 才是对的。

### 当前状态

* 工程可编译、可打包，与原 APK 在类/资源层面等价。
* 剩余 **149** 个类仍为二进制，主要集中在
  `com/miui/keyguard/editor/edit/base`（12）、`editor/view`（7）、
  `editor/utils`（7）、`editor/data/template`（6）等包。
* 下一批建议：`BaseTemplateView` 家族、`TemplateApiImpl`、`AllInOneTemplateView`、
  `ShortcutRepositoryImpl`、`MiuiClockController`（这些类的 Kotlin
  `copy()`/协程状态机需要按字节码整体重建）。

---

## 第十六轮：源码化推进到 99.3%（中间态），工具链定型

### 本轮结论

* 把剩余 149 个类批量装入工程并逐类修复，源码化一度达到 **1503 / 1514
  （99.3%）**；由于剩余的是 Kotlin 协程状态机与 data class `copy()` 的
  结构级损坏，最终交付仍以 **1365 / 1514（90.2%）** 的已验证绿色状态为准
  （提交 `3d47b47`）。
* 本轮的主要成果是**一整套可复用的修复工具链**（见下），下一次推进可以直接
  使用，不必重新摸索。

### 新增工具（`_depwork/`）

| 工具 | 作用 |
| --- | --- |
| `fullcompile.py` | 独立 javac 全量编译（`-Xmaxerrs 100000`）。Gradle 的 javac 遇到语法错会提前停止，只报前若干条错误，无法作为修复依据；这个脚本给出**完整**错误清单。 |
| `pipeline.py` / `fix_all.py` | 一键流水线：候选树修复 -> 安装候选 -> 工程内修复 -> 编译。 |
| `install_cands.py` | 安装候选源码（`_depwork/rem15/jadx_work` 优先，`_depwork/rem15/jadx` 补齐 `Outer$Inner` 文件），绿色快照已有的文件不动。 |
| `install_nested.py` | 补齐源码引用到的 `Outer$Inner` 文件：外层类一旦源码化，其内部类也必须源码化，否则 javac 会报 "bad class file"。 |
| `rollback_candidates.py` / `rollback_with_jar.py` | 把无法修复的候选类回退到 jar；回退时把 class 文件补回 `classes.jar`（trim 已经把它们移除了）。 |
| `inc_compile.py` | 单文件增量编译（4 秒 vs 40 秒），用于快速定位单类错误。 |
| `repair_all.py` | 逐类修复循环（用 fullcompile 判定，避免增量编译掩盖依赖错误）。 |
| `test_scripts.py` / `test_cum.py` | 验证每个修复脚本无回归 —— 有几个脚本单独有效、组合却会互相破坏。 |
| `fix_rn.py` / `find_rn.py` | 处理 jadx 未解析的 `rNN` 局部变量（先剥离注释与字符串，避免误报）。 |
| `fix_jadx_vars.py` | 声明 `th` / `e` / `this$0` / `objectRef` 等 jadx 辅助变量。 |
| `fix_catch_param.py` / `fix_self_assign.py` | 处理 `catch (Throwable th2) { th2 = th2; ... }` 这类重命名残留。 |
| `fix_object_calls.py` | 把 jadx 错渲染成静态形式的 Kotlin `object` 成员调用改回实例调用。 |
| `fix_static_this.py` / `fix_this0_use.py` / `fix_qualified_this0.py` / `fix_this0_final.py` | 处理 `Outer.this` / `this.this$0` / `Outer$Inner.this$0` 的作用域问题（85 处 `this$0` 一次清零）。 |
| `fix_inner_this_call.py` | 处理 jadx 把内部类的实例方法写成静态方法导致的调用不匹配。 |
| `promote_static_helpers.py` | 把 jadx 抽成 static 的内部类 lambda 还原为实例方法并改写调用点。 |
| `fix_default_bridge.py` / `fix_default_bridges.py` | 内联 Kotlin 的 `$default` 桥接调用（本轮内联 281 处）。 |
| `fix_default_impls.py` / `fix_default_impls_all.py` | 内联 Kotlin 的 `DefaultImpls` 调用。 |
| `fix_copy_call.py` / `fix_copy_calls.py` | 把 data class 的 `copy((mask & n) != 0 ? a : b, ...)` 展开成真实参数。 |
| `fix_switch_map.py` | 从 `<unrepresentable>` 恢复 Kotlin 的 `when` 枚举 switch map。 |
| `fix_gl_classes.py` | 修复 jadx 把类声明拆成两行（`public class X` + `ram extends Y {`）的四类形态。 |
| `fix_package_order.py` | 把 `package` 语句移到 `import` 之前（jadx 偶尔把第一个 import 放在 package 之上）。 |
| `fix_r_class.py` | 修复 `com.miui.keyguard.editor.R$string` 这类二进制名引用（Java 只能用 `R.string`）。 |
| `fix_ambiguous.py` | 解决 `android.os.Build` 与 `miui.os.Build` 的重名导入。 |
| `fix_private_access.py` | 放宽 data class 合成 `copy()` 展开后需要访问的字段可见性。 |
| `fix_boxed_call.py` | 为 `map.get(k).intValue()` 这类装箱调用补 `(Integer)` 转换（一次消掉 117 个错误）。 |
| `fix_inner_classes.py` | 修复 `Outer$Inner` 独立文件里的 `Outer.this`、`super.interfaceMethod()`、`Job.DefaultImpls.cancel` 等。 |
| `gen_android_r.py` | 生成 `android.R` 桩（源码里的 `R` 类引用 `android.R.attr.*`，SDK 的 `android.jar` 没有 `R`）。 |

### 关键经验

1. **javac 会在第一个语法错误后停止归因**。判断真实错误量必须用独立 javac +
   `-Xmaxerrs 100000`，否则会误以为"只剩几个错误"。
2. **外层类源码化后，它的内部类也必须源码化**。jar 里残留的 `Outer$Inner.class`
   会让 javac 报 "bad class file"，并把外层类的引用判为缺失。
3. **`trim_classes_jar.py` 必须在回退之后跑**，否则被回退的类会从 jar 里消失。
4. **增量编译会掩盖依赖错误**：单文件编译通过，不代表全工程通过。判定一律用
   `fullcompile.py` 或 Gradle。
5. **修复脚本之间会互相破坏**。`fix_sneaky_throws` 单独能把 967 降到 386，
   和别的脚本组合却会升到 969 —— 用 `test_cum.py` 逐个验证累积效果。
6. **Vineflower 适合重建结构（无 `rNN`、无 catch 损坏），但它会丢掉 Kotlin 的
   lambda 方法**，只输出独立的 `$$ExternalSyntheticLambda` 类，与 jadx 的父类
   不兼容。CFR 的输出语法更差。**jadx + 字节码对照**仍然是主力。

### 交付状态

* 提交 `3d47b47`：1365 / 1514（90.2%），`assembleDebug` / `assembleRelease` /
  `checkDebugDuplicateClasses` 全部通过。
* `verify_apk.py` → `RESULT OK`（missing 33 / extra 61 全为 synthetic，0 real）；
  `compare_res_xml.py` / `compare_res_binary.py` → `RESULT OK`；
  `apkcheck.py` → `class_defs 22702 / distinct 22702 / dups 0`。
* 剩余 149 个类（约 10%）的源码化需要逐个按字节码重建 Kotlin 协程状态机、
  data class 的 `copy()` 与 `when` 表达式，工具链已经就绪，可直接继续。
