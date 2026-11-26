/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.view.animation.Interpolator
 */
package com.miui.maml.animation.interpolater;

import android.view.animation.Interpolator;

public class ExpoEaseInOutInterpolater
implements Interpolator {
    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public float getInterpolation(float f) {
        double d;
        if (f == 0.0f) {
            return 0.0f;
        }
        if (f == 1.0f) {
            return 1.0f;
        }
        if ((f *= 2.0f) < 1.0f) {
            d = Math.pow(2.0, (f - 1.0f) * 10.0f);
            return (float)d * 0.5f;
        }
        d = -Math.pow(2.0, (f - 1.0f) * -10.0f) + 2.0;
        return (float)d * 0.5f;
    }
}

