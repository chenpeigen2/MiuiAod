package com.miui.keyguard.shortcuts.view;

import android.view.animation.Interpolator;
import kotlin.Metadata;

/* compiled from: SineEaseInOutInterpolator.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SineEaseInOutInterpolator implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return ((float) (Math.cos(f * 3.141592653589793d) - 1.0d)) * (-0.5f);
    }
}
