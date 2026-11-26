package com.miui.keyguard.editor.track;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackTimeUtils.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TrackTimeUtils {
    public static final TrackTimeUtils INSTANCE = new TrackTimeUtils();
    public static HashMap sCalTimeMap = new HashMap();
    public static long sColdStartTime;

    public void beginTimeCalculate(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        sCalTimeMap.put(key, Long.valueOf(System.currentTimeMillis()));
    }

    public final long getTimeCalculate(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        long currentTimeMillis = System.currentTimeMillis();
        Long l = (Long) sCalTimeMap.get(key);
        if (l == null) {
            return -1L;
        }
        sCalTimeMap.remove(key);
        return currentTimeMillis - l.longValue();
    }

    public final void clearTimeCalculate(String str) {
        sCalTimeMap.remove(str);
    }

    public final void clearStartTimeCalculate() {
        clearTimeCalculate("editor_start");
        sColdStartTime = 0L;
    }
}
