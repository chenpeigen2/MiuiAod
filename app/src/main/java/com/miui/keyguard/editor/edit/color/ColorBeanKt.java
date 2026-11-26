package com.miui.keyguard.editor.edit.color;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ColorBean.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ColorBeanKt {
    public static final ColorData EMPTY_COLOR_PICK_DATA = new ColorData(0, 0, 0, 0, false, false, null, false, null, 0, 1023, null);

    public static final int getOrDefaultColor(Map map, String key) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Number) map.getOrDefault(key, 0)).intValue();
    }

    public static final ColorData getEMPTY_COLOR_PICK_DATA() {
        return EMPTY_COLOR_PICK_DATA;
    }
}
