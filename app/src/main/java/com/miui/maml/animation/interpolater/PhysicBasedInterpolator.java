/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.view.animation.Interpolator
 *  com.miui.maml.data.Expression
 */
package com.miui.maml.animation.interpolater;

import android.view.animation.Interpolator;
import com.miui.maml.data.Expression;

public class PhysicBasedInterpolator
implements Interpolator {
    private float c;
    private float c1;
    private float c2;
    private float k;
    private float m;
    private float mDamping;
    private Expression mDampingExp;
    private float mInitial;
    private boolean mNeedEvaluate;
    private float mResponse;
    private Expression mResponseExp;
    private float r;
    private float w;

    public PhysicBasedInterpolator() {
        this.mDamping = 0.9f;
        this.mResponse = 0.3f;
        this.mInitial = -1.0f;
        this.m = 1.0f;
        this.c1 = -1.0f;
        this.mNeedEvaluate = true;
    }

    public PhysicBasedInterpolator(float f, float f2) {
        this.mInitial = -1.0f;
        this.m = 1.0f;
        this.c1 = -1.0f;
        this.mNeedEvaluate = true;
        this.mDamping = f;
        this.mResponse = f2;
    }

    public PhysicBasedInterpolator(Expression[] expressionArray) {
        this.mDamping = 0.9f;
        this.mResponse = 0.3f;
        this.mInitial = -1.0f;
        this.m = 1.0f;
        this.c1 = -1.0f;
        this.mNeedEvaluate = true;
        if (expressionArray != null) {
            if (expressionArray.length > 0) {
                this.mDampingExp = expressionArray[0];
            }
            if (expressionArray.length > 1) {
                this.mResponseExp = expressionArray[1];
            }
        }
    }

    private void evaluate() {
        if (this.mNeedEvaluate) {
            float f;
            float f2;
            double d = Math.pow(Math.PI * 2 / (double)this.mResponse, 2.0);
            float f3 = this.m;
            this.k = f2 = (float)(d * (double)f3);
            this.c = f = (float)((double)this.mDamping * (Math.PI * 4) * (double)f3 / (double)this.mResponse);
            f = (float)Math.sqrt(f3 * 4.0f * f2 - f * f);
            f2 = this.m;
            this.w = f /= f2 * 2.0f;
            this.r = f2 = -(this.c / 2.0f * f2);
            this.c2 = (0.0f - f2 * this.mInitial) / f;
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

