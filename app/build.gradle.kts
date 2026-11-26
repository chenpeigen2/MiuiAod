plugins {
    id("com.android.application")
}

android {
    namespace = "com.miui.aod"
    compileSdk = 36
    buildToolsVersion = "36.0.0"

    defaultConfig {
        applicationId = "com.miui.aod"
        minSdk = 33
        targetSdk = 36
        versionCode = 22437101
        versionName = "DEV-2437.1.0.1-07272237"

        ndk {
            abiFilters += listOf("arm64-v8a")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        buildConfig = false
    }

    lint {
        abortOnError = false
        checkReleaseBuilds = false
    }

    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
        resources {
            excludes += setOf(
                "META-INF/*.version",
                "META-INF/*.kotlin_module",
                "META-INF/DEPENDENCIES",
                "META-INF/LICENSE*",
                "META-INF/NOTICE*",
            )
        }
    }

    // 原 APK 的 resources.arsc 中存在 menu(0x0f)、transition(0x14) 两个"空类型槽位"，
    // 而重建工程里没有这两类资源，aapt2 会按自身类型顺序重新编号，导致
    // plurals/raw/string/style/xml 整体前移一位，dex 中被 R8 折叠的硬编码资源 ID
    // 全部指向错误资源（实测会 crash: Resources$NotFoundException #0x7f12003a）。
    // 这里用原包 dump 生成的 stable-ids 表强制 aapt2 沿用原始 ID。
    androidResources {
        additionalParameters += listOf(
            "--stable-ids", file("resource-ids/stable-ids.txt").absolutePath,
        )
    }
}

tasks.withType<JavaCompile>().configureEach {
    exclude("**/aodannotation/AodAnnotationProcessor.java")
    options.compilerArgs.add("-Xmaxerrs")
    options.compilerArgs.add("5000")
    options.encoding = "UTF-8"
}

dependencies {
    // 仅保留无法从 Maven 解析的类（miuix、com.miui.*、com.xiaomi.*、cn.kuaipan、micloud、
    // android/* 框架桩、systemui.miui、effect_engine、appfunctions 等），见 README「依赖边界」。
    implementation(files("libs/classes.jar"))
    compileOnly(files("libs/hiddenapi-stubs.jar"))
    // Compile-time-only stand-ins for `org.libpag` (the PAG animation SDK): the
    // original APK never embeds it, the host process supplies it at runtime.
    // A prebuilt jar (instead of a source dir) keeps the stubs out of the dex,
    // so the rebuilt APK's class set matches the original exactly.
    //   source: pag-stubs/src, rebuild with tools/build_pag_stubs.py
    compileOnly(files("libs/pag-stubs.jar"))
    compileOnly(files("libs/lombok.jar"))
    annotationProcessor(files("libs/lombok.jar"))

    // 与原包一致的第三方库（版本按类集合逐版本比对确定）
    implementation("io.reactivex.rxjava3:rxjava:3.1.12")
    implementation("io.reactivex.rxjava3:rxandroid:3.0.2")
    implementation("com.google.code.gson:gson:2.11.0")
    implementation("org.greenrobot:eventbus:3.3.1")
    implementation("org.greenrobot:greendao:3.3.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core-jvm:1.9.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    // kotlinx-coroutines-guava 不在此处声明：Maven 的 1.9.0 产物需要 Guava 核心
    // （Futures / internal.InternalFutures），而原包从未包含 Guava 核心类。
    // 原包的 R8 收缩版 kotlinx/coroutines/guava/* 完整保留在 libs/classes.jar 中
    // （见 tools/trim_classes_jar.py 的 KEEP_FROM_JAR），引用图与原包一致。
    implementation("com.squareup.okio:okio:1.17.4")
}

// 原包的 androidx / material 类与其资源、清单都来自 libs/classes.jar 与本地 res，
// 而 Maven 传递依赖会带入旧版 androidx（例如 androidx.core:1.2.0），
// 其 AndroidManifest、资源与 public id 会与原包冲突，故按 group 整体排除。
// 这些包里的类本来就完整保留在 classes.jar 中，不会造成缺类。
val bundledGroups = listOf(
    "androidx.annotation", "androidx.core", "androidx.fragment", "androidx.vectordrawable",
    "androidx.exifinterface", "androidx.tracing", "androidx.lifecycle", "androidx.arch.core",
    "androidx.collection", "androidx.activity", "androidx.savedstate", "androidx.viewpager",
    "androidx.customview", "androidx.loader", "androidx.interpolator",
    "androidx.versionedparcelable", "androidx.appcompat", "androidx.recyclerview",
    "androidx.constraintlayout", "androidx.window", "androidx.appsearch",
    "androidx.appfunctions", "androidx.room", "androidx.sqlite", "androidx.databinding",
    "androidx.emoji2", "androidx.profileinstaller", "androidx.startup",
    "androidx.documentfile", "androidx.drawerlayout", "androidx.dynamicanimation",
    "androidx.legacy", "androidx.localbroadcastmanager", "androidx.preference",
    "androidx.print", "androidx.slidingpanelayout", "androidx.transition",
    "androidx.viewpager2", "androidx.cardview", "androidx.coordinatorlayout",
    "androidx.cursoradapter", "androidx.multidex", "androidx.webkit",
    "com.google.android.material",
)

configurations.configureEach {
    bundledGroups.forEach { exclude(group = it) }
    // 工程是纯 Java 编译（无 Kotlin 插件）。原包把 kotlin-stdlib 与 30 个
    // org.jetbrains:annotations 类都打进了 dex，对应的类留在 libs/classes.jar 中，
    // 因此排除 coroutines 传递引入的同名类，避免重复定义与多出原包没有的类。
    // exclude 的 group 是精确匹配，所以 org.jetbrains.kotlin 与 org.jetbrains 需分别写。
    exclude(group = "org.jetbrains.kotlin")
    exclude(group = "org.jetbrains")
    // error_prone_annotations 随 gson/okio 传递引入；原包的 27 个类在 classes.jar 中。
    exclude(group = "com.google.errorprone")
}

tasks.register("dumpCompileClasspath") {
    val out = layout.buildDirectory.file("compile-classpath.txt")
    val cp = configurations.getByName("debugCompileClasspath")
    doLast {
        out.get().asFile.writeText(cp.files.joinToString(";") { it.absolutePath })
    }
}
