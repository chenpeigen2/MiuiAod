package com.miui.maml.animation.interpolater;

import android.view.animation.Interpolator;
import com.miui.aod.category.TextStyleCategoryInfo;

/* loaded from: classes2.dex */
public class ExpoEaseInInterpolater implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return f == TextStyleCategoryInfo.MAX_TEXTSIZE ? TextStyleCategoryInfo.MAX_TEXTSIZE : (float) Math.pow(2.0d, (f - 1.0f) * 10.0f);
    }
}
