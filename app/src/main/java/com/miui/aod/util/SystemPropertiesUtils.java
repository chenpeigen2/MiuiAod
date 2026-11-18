package com.miui.aod.util;

import com.miui.aod.utils.MiuiSettingsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SystemPropertiesUtils.kt */
@Metadata
/* loaded from: classes.dex */
public final class SystemPropertiesUtils {
    public static final SystemPropertiesUtils INSTANCE = new SystemPropertiesUtils();

    public final String get(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String stringFromSystemProperties = MiuiSettingsUtils.getStringFromSystemProperties(key, defaultValue);
        Intrinsics.checkNotNullExpressionValue(stringFromSystemProperties, "getStringFromSystemProperties(...)");
        return stringFromSystemProperties;
    }

    public final int getInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        return MiuiSettingsUtils.getIntFromSystemProperties(key, i);
    }

    public final boolean getBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return MiuiSettingsUtils.getBooleanFromSystemProperties(key, z);
    }
}
