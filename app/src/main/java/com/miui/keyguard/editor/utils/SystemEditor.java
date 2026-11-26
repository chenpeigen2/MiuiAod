package com.miui.keyguard.editor.utils;

import android.os.Build;
import android.os.SystemProperties;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

/* compiled from: Constants.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SystemEditor {
    public static final SystemEditor INSTANCE = new SystemEditor();
    public static final int osVersion;
    public static final Lazy sdkVersion$delegate;
    public static final Lazy systemVersion$delegate;

    static {
        Object m1054constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            m1054constructorimpl = (Integer.valueOf(SystemProperties.getInt("ro.mi.os.version.code", 0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m1054constructorimpl = (ResultKt.createFailure(th));
        }
        if (((m1054constructorimpl) instanceof kotlin.Result.Failure)) {
            m1054constructorimpl = 0;
        }
        osVersion = ((Number) m1054constructorimpl).intValue();
        systemVersion$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.utils.SystemEditor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String systemVersion_delegate$lambda$1;
                systemVersion_delegate$lambda$1 = SystemEditor.systemVersion_delegate$lambda$1();
                return systemVersion_delegate$lambda$1;
            }
        });
        sdkVersion$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.utils.SystemEditor$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i;
                i = Build.VERSION.SDK_INT;
                return Integer.valueOf(i);
            }
        });
    }

    public final int getOsVersion() {
        return osVersion;
    }

    public final String getSystemVersion() {
        return (String) systemVersion$delegate.getValue();
    }

    public static final String systemVersion_delegate$lambda$1() {
        return Build.VERSION.RELEASE + "_" + Build.VERSION.INCREMENTAL;
    }
}
