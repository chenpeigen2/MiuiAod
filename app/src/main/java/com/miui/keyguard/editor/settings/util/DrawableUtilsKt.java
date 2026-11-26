package com.miui.keyguard.editor.settings.util;

import android.graphics.drawable.GradientDrawable;
import kotlin.Metadata;

/* compiled from: DrawableUtils.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DrawableUtilsKt {
    public static final GradientDrawable createDrawableWithStroke(float f, int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f);
        gradientDrawable.setStroke(i, i2);
        gradientDrawable.setColor(0);
        return gradientDrawable;
    }
}
