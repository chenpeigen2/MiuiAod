package com.miui.keyguard.editor.utils;

import android.app.StatusBarManager;
import android.content.Context;
import android.provider.MiuiSettings;
import android.util.Log;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SystemBarController.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SystemBarController {
    public static final SystemBarController INSTANCE = new SystemBarController();
    public static StatusBarManager systemBarManager;

    public static final void disable(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            INSTANCE.getSystemBarManager(context).disable(i);
        } catch (Exception e) {
            Log.e("SystemBarController", "disable status bar error", e);
        }
    }

    public static final boolean isFullScreenGestureEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return MiuiSettings.Global.getBoolean(context.getContentResolver(), "force_fsg_nav_bar");
    }

    public final synchronized StatusBarManager getSystemBarManager(Context context) {
        StatusBarManager statusBarManager;
        synchronized (SystemBarController.class) {
            try {
                if (systemBarManager == null) {
                    Object systemService = context.getApplicationContext().getSystemService("statusbar");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.StatusBarManager");
                    systemBarManager = (StatusBarManager) systemService;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        statusBarManager = systemBarManager;
        Intrinsics.checkNotNull(statusBarManager);
        return statusBarManager;
    }
}
