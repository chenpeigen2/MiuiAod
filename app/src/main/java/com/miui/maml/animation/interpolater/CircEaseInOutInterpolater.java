package com.miui.maml.animation.interpolater;

import android.view.animation.Interpolator;

/* loaded from: classes2.dex */
public class CircEaseInOutInterpolater implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float sqrt;
        float f2;
        float f3 = f * 2.0f;
        if (f3 < 1.0f) {
            sqrt = (float) (Math.sqrt(1.0f - (f3 * f3)) - 1.0d);
            f2 = -0.5f;
        } else {
            float f4 = f3 - 2.0f;
            sqrt = (float) (Math.sqrt(1.0f - (f4 * f4)) + 1.0d);
            f2 = 0.5f;
        }
        return sqrt * f2;
    }
}
