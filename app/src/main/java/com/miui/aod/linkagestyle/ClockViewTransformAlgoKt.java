package com.miui.aod.linkagestyle;

import android.graphics.RectF;
import com.miui.aod.Utils;
import com.miui.aod.category.TextStyleCategoryInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClockViewTransformAlgo.kt */
@Metadata
/* loaded from: classes.dex */
public final class ClockViewTransformAlgoKt {
    public static final TransformResult calcClockTransform(RectF targetRect, RectF clockContainerRect, int i, RectF clockRect, float f, float f2) {
        Intrinsics.checkNotNullParameter(targetRect, "targetRect");
        Intrinsics.checkNotNullParameter(clockContainerRect, "clockContainerRect");
        Intrinsics.checkNotNullParameter(clockRect, "clockRect");
        if (f < 0.0f || targetRect.width() <= 0.0f || targetRect.height() <= 0.0f || clockContainerRect.width() <= 0.0f || clockContainerRect.height() <= 0.0f || clockRect.width() <= 0.0f || clockRect.height() <= 0.0f) {
            throw new IllegalArgumentException("invalid params, " + targetRect + ", " + clockContainerRect + ", " + clockRect + ", " + f + ", " + f2);
        }
        float width = targetRect.width();
        float height = targetRect.height();
        float width2 = clockContainerRect.width();
        float height2 = clockContainerRect.height();
        float width3 = clockRect.width();
        float height3 = clockRect.height();
        float f3 = width / 2.0f;
        float f4 = (height / 2.0f) - f;
        float f5 = width2 / 2.0f;
        float f6 = height2 / 2.0f;
        float f7 = (i + (height3 / 2.0f)) - f6;
        float f8 = 2 * f2;
        float min = Math.min(1.0f, Math.min((width - f8) / width3, ((height - f) - f8) / height3));
        float f9 = Utils.isLayoutRtl() ? f5 - f3 : f3 - f5;
        float f10 = (f4 - f6) - (f7 * min);
        return new TransformResult(min, f9, f10);
    }
}
