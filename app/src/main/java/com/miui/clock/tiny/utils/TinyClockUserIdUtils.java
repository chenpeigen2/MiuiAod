package com.miui.clock.tiny.utils;

import android.app.ActivityManager;
import android.util.Log;
import com.miui.clock.tiny.pets.interactive.InteractivePetsStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TinyClockUserIdUtils.kt */
@Metadata
/* loaded from: classes.dex */
public final class TinyClockUserIdUtils {
    public static final TinyClockUserIdUtils INSTANCE = new TinyClockUserIdUtils();
    public static Integer mUserId;

    public final Integer updateCurrentUserId() {
        Integer num = mUserId;
        if (num != null) {
            return num;
        }
        try {
            try {
                Object invoke = ActivityManager.class.getMethod("getCurrentUser", new Class[0]).invoke(null, new Object[0]);
                Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Int");
                Integer num2 = (Integer) invoke;
                Log.d("TinyClockUserIdUtils", "get current user id successful， before" + mUserId + ", new: " + num2.intValue());
                mUserId = num2;
            } catch (Exception e) {
                mUserId = 0;
                Log.e("TinyClockUserIdUtils", "get current user id fail" + e.getMessage());
            }
            Integer num3 = mUserId;
            if (num3 != null) {
                return num3;
            }
            return 0;
        } finally {
            refreshResourceByUserId();
        }
    }

    public final void refreshResourceByUserId() {
        InteractivePetsStyle.InteractivePetsResourceUtil.updateDownDir();
    }
}
