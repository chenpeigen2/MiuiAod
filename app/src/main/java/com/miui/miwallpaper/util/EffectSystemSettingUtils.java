/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.util.Log
 *  miui.os.Build
 */
package com.miui.miwallpaper.util;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import miui.os.Build;

public class EffectSystemSettingUtils {
    public static final boolean IS_FOLD_DEVICE = EffectSystemSettingUtils.isFoldDevices();
    public static final boolean IS_TABLE_OR_FOLD;
    public static final boolean NEED_ROTATE_WALLPAPER;

    static {
        boolean bl = EffectSystemSettingUtils.isFoldDevices() || Build.IS_TABLET;
        IS_TABLE_OR_FOLD = bl;
        NEED_ROTATE_WALLPAPER = bl;
    }

    public static boolean isFoldDevices() {
        boolean bl = false;
        try {
            Class<?> clazz = Class.forName("android.os.SystemProperties");
            int n = (Integer)clazz.getMethod("getInt", String.class, Integer.TYPE).invoke(clazz, "persist.sys.muiltdisplay_type", 0);
            if (n == 2) {
                bl = true;
            }
            return bl;
        }
        catch (Throwable throwable) {
            Log.e((String)"SystemSettingUtils", (String)"isFoldDevices fail : ", (Throwable)throwable);
            return false;
        }
    }

    public static boolean isLargeScreen(Context context) {
        return EffectSystemSettingUtils.isLargeScreen(context.getResources().getConfiguration());
    }

    public static boolean isLargeScreen(Configuration configuration) {
        return (configuration.screenLayout & 0xF) == 3;
    }

    public static boolean isScreenOrientationLandscape(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }
}

