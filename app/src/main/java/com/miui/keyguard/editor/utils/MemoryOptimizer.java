package com.miui.keyguard.editor.utils;

import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MemoryOptimizer.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class MemoryOptimizer {
    public static final MemoryOptimizer INSTANCE = new MemoryOptimizer();
    public static Looper mainLooper;

    static {
        Looper mainLooper2 = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper2, "getMainLooper(...)");
        mainLooper = mainLooper2;
    }
}
