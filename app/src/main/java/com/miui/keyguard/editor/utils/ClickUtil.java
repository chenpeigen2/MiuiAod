package com.miui.keyguard.editor.utils;

import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

/* compiled from: ClickUtil.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ClickUtil {
    public static final int BUTTON_FREE = 0;
    public static final ClickUtil INSTANCE = new ClickUtil();
    public static final AtomicInteger editButtonLock = new AtomicInteger(0);
    public static final AtomicBoolean isClickProcessing = new AtomicBoolean(false);
    public static long lastClickTime;

    public final int getBUTTON_FREE() {
        return BUTTON_FREE;
    }

    public final boolean isFastDoubleClick() {
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = lastClickTime;
        if (uptimeMillis - j < 500) {
            Log.d("ClickUtil", "isFastDoubleClick true, lastClickTime=" + j);
            return true;
        }
        lastClickTime = uptimeMillis;
        return false;
    }

    public final AtomicInteger getEditButtonLock() {
        return editButtonLock;
    }

    public final AtomicBoolean isClickProcessing() {
        return isClickProcessing;
    }
}
