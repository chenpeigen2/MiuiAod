package com.miui.clock.utils;

import android.animation.ArgbEvaluator;
import com.miui.aod.category.TextStyleCategoryInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: ColorParams.kt */
@Metadata
/* loaded from: classes.dex */
public final class ColorParams {
    public int currentColor;
    public int endColor;
    public final ArgbEvaluator evaluator = new ArgbEvaluator();
    public float fraction;
    public int startColor;

    public final void setStartColor(int i) {
        this.startColor = i;
    }

    public final void setEndColor(int i) {
        this.endColor = i;
    }

    public final void setFraction(float f) {
        float coerceIn = RangesKt.coerceIn(f, TextStyleCategoryInfo.MAX_TEXTSIZE, 1.0f);
        Object evaluate = this.evaluator.evaluate(coerceIn, Integer.valueOf(this.startColor), Integer.valueOf(this.endColor));
        Intrinsics.checkNotNull(evaluate, "null cannot be cast to non-null type kotlin.Int");
        this.currentColor = ((Integer) evaluate).intValue();
        this.fraction = coerceIn;
    }

    public String toString() {
        return "ColorParams(startColor=" + Integer.toHexString(this.startColor) + ", endColor=" + Integer.toHexString(this.endColor) + ", currentColor=" + Integer.toHexString(this.currentColor) + ", fraction=" + this.fraction + ')';
    }
}
