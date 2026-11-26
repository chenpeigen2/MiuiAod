package com.miui.keyguard.editor.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MiuiSettingsUtils.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MiuiSettingsUtils {
    public static final MiuiSettingsUtils INSTANCE = new MiuiSettingsUtils();

    public final boolean fullAodEnable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean aodEnable = aodEnable(context);
        boolean z = Secure.INSTANCE.getInt(context.getContentResolver(), "full_screen_aod_on", 0) == 1;
        Log.i("Keyguard-Editor-MiuiSettingsUtils", "fullAodEnable=" + (aodEnable && z));
        return aodEnable && z;
    }

    public final boolean aodEnable(Context context) {
        int i = Secure.INSTANCE.getInt(context.getContentResolver(), "doze_always_on", 0);
        Log.i("Keyguard-Editor-MiuiSettingsUtils", "AOD_MODE " + i);
        return i == 1;
    }

    /* compiled from: MiuiSettingsUtils.kt */
    @Metadata
    public static final class Secure {
        public static final Secure INSTANCE = new Secure();

        public final int getInt(ContentResolver contentResolver, String str, int i) {
            return Settings.Secure.getInt(contentResolver, str, i);
        }
    }
}
