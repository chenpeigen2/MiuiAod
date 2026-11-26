/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.view.animation.Interpolator
 *  miui.maml.data.Expression
 */
package com.miui.keyguard.editor.homepage.view.viewpager;

import android.view.animation.Interpolator;
import com.miui.maml.data.Expression;

public class DampInterceptor
implements Interpolator {
    public float c;
    public float c1 = -1.0f;
    public float c2;
    public float k;
    public float m = 1.0f;
    public float mDamping;
    public Expression mDampingExp;
    public float mInitial = -1.0f;
    public boolean mNeedEvaluate = true;
    public float mResponse;
    public Expression mResponseExp;
    public float r;
    public float w;

    public DampInterceptor(float f, float f2) {
        this.mDamping = f;
        this.mResponse = f2;
    }

    public final void evaluate() {
        if (this.mNeedEvaluate) {
            float f;
            float f2;
            double d = Math.pow(Math.PI * 2 / (double)this.mResponse, 2.0);
            float f3 = this.m;
            this.k = f2 = (float)(d * (double)f3);
            this.c = f = (float)((double)this.mDamping * (Math.PI * 4) * (double)f3 / (double)this.mResponse);
            f2 = (float)Math.sqrt(f3 * 4.0f * f2 - f * f);
            f = this.m;
            this.w = f2 /= f * 2.0f;
            this.r = f = -(this.c / 2.0f * f);
            this.c2 = (0.0f - f * this.mInitial) / f2;
            this.mNeedEvaluate = false;
        }
    }

    public float getInterpolation(float f) {
        float f2;
        Expression expression = this.mDampingExp;
        if (expression != null && this.mDamping != (f2 = (float)expression.evaluate())) {
            this.mDamping = f2;
            this.mNeedEvaluate = true;
        }
        if ((expression = this.mResponseExp) != null && this.mResponse != (f2 = (float)expression.evaluate())) {
            this.mResponse = f2;
            this.mNeedEvaluate = true;
        }
        this.evaluate();
        return (float)(Math.pow(Math.E, this.r * f) * ((double)this.c1 * Math.cos(this.w * f) + (double)this.c2 * Math.sin(this.w * f)) + 1.0);
    }
}

