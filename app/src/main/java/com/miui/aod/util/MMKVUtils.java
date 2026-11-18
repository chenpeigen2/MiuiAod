package com.miui.aod.util;

import android.content.Context;
import com.tencent.mmkv.MMKV;

/* loaded from: classes.dex */
public final class MMKVUtils {
    public static volatile boolean initialized = false;

    public static synchronized void initialize(Context context) {
        synchronized (MMKVUtils.class) {
            if (initialized) {
                return;
            }
            MMKV.initialize(context);
            initialized = true;
        }
    }
}
