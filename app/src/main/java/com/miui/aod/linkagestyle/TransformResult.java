package com.miui.aod.linkagestyle;

import kotlin.Metadata;

/* compiled from: ClockViewTransformAlgo.kt */
@Metadata
/* loaded from: classes.dex */
public final class TransformResult {
    public final float scale;
    public final float translationX;
    public final float translationY;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransformResult)) {
            return false;
        }
        TransformResult transformResult = (TransformResult) obj;
        return Float.compare(this.scale, transformResult.scale) == 0 && Float.compare(this.translationX, transformResult.translationX) == 0 && Float.compare(this.translationY, transformResult.translationY) == 0;
    }

    public int hashCode() {
        return (((Float.hashCode(this.scale) * 31) + Float.hashCode(this.translationX)) * 31) + Float.hashCode(this.translationY);
    }

    public String toString() {
        return "TransformResult(scale=" + this.scale + ", translationX=" + this.translationX + ", translationY=" + this.translationY + ")";
    }

    public TransformResult(float f, float f2, float f3) {
        this.scale = f;
        this.translationX = f2;
        this.translationY = f3;
    }

    public final float getScale() {
        return this.scale;
    }

    public final float getTranslationX() {
        return this.translationX;
    }

    public final float getTranslationY() {
        return this.translationY;
    }
}
