package com.miui.keyguard.shortcuts.utils;

import kotlin.Metadata;

/* compiled from: AnimationUtils.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AnimationUtils {
    public static final AnimationUtils INSTANCE = new AnimationUtils();

    public final float perFromVal(float f, float f2, float f3) {
        return (f - f2) / (f3 - f2);
    }

    public final float valFromPer(float f, float f2, float f3) {
        return f2 + ((f3 - f2) * f);
    }
}
