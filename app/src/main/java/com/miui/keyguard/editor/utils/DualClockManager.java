package com.miui.keyguard.editor.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.MiuiSettings;
import android.text.TextUtils;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DualClockManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DualClockManager {
    public static final DualClockManager INSTANCE = new DualClockManager();

    public final boolean getBooleanFromSystem(ContentResolver contentResolver, String str, boolean z) {
        return MiuiSettings.System.getBoolean(contentResolver, str, z);
    }

    public final String getStringFromSystem(ContentResolver contentResolver, String str) {
        return MiuiSettings.System.getString(contentResolver, str);
    }

    public final boolean setBooleanFromSystem(ContentResolver contentResolver, String str, boolean z) {
        return MiuiSettings.System.putBoolean(contentResolver, str, z);
    }

    public static final String getDualClockResidentTimeZone(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DualClockManager dualClockManager = INSTANCE;
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        return dualClockManager.getStringFromSystem(contentResolver, "resident_timezone");
    }

    public static final boolean isDualClockEnable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DualClockManager dualClockManager = INSTANCE;
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        return dualClockManager.getBooleanFromSystem(contentResolver, "auto_dual_clock", false);
    }

    public static final boolean isDualClockAvailable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isDualClockEnable(context)) {
            String id = Calendar.getInstance().getTimeZone().getID();
            String dualClockResidentTimeZone = getDualClockResidentTimeZone(context);
            if (dualClockResidentTimeZone != null && dualClockResidentTimeZone.length() != 0 && id != null && id.length() != 0 && !TextUtils.equals(id, dualClockResidentTimeZone)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean closeDualClock(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DualClockManager dualClockManager = INSTANCE;
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        return dualClockManager.setBooleanFromSystem(contentResolver, "auto_dual_clock", false);
    }
}
