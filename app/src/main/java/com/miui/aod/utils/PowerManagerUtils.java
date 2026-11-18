package com.miui.aod.utils;

import android.os.PowerManager;

/* loaded from: classes.dex */
public final class PowerManagerUtils {
    private PowerManagerUtils() {
    }

    public static void setDozeAfterScreenOff(PowerManager powerManager, boolean z) {
        powerManager.setDozeAfterScreenOff(z);
    }

    public static boolean isAmbientDisplaySuppressed(PowerManager powerManager) {
        return powerManager.isAmbientDisplaySuppressed();
    }

    public static void goToSleep(PowerManager powerManager, long j) {
        powerManager.goToSleep(j);
    }

    public static void wakeUp(PowerManager powerManager, long j, String str) {
        powerManager.wakeUp(j, str);
    }
}
