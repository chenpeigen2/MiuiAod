package com.miui.keyguard.shortcuts.utils;

import android.content.Context;
import android.view.RoundedCorner;
import android.view.WindowManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowUtils.kt */
@Metadata
/* loaded from: classes2.dex */
public final class WindowUtils {
    public static final WindowUtils INSTANCE = new WindowUtils();

    public static final WindowManager getWindowManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class) WindowManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        return (WindowManager) systemService;
    }

    public final int getPhoneRadius(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        RoundedCorner roundedCorner = getWindowManager(context).getMaximumWindowMetrics().getWindowInsets().getRoundedCorner(i);
        if (roundedCorner != null) {
            return roundedCorner.getRadius();
        }
        return 0;
    }
}
