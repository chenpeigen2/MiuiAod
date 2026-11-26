package com.miui.clock.palette;

import com.miui.clock.utils.GlobalColorUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ClockPaletteStrategy.kt */
@Metadata
/* loaded from: classes.dex */
public final class SecondaryColors {
    public final int animationSecondaryColor;
    public final int aodSecondaryBlendColor;
    public final int aodSecondaryColor;
    public int fullAodSecondaryBlendColor;
    public final int fullAodSecondaryColor;
    public final int secondaryBlendColor;
    public final int secondaryColor;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SecondaryColors)) {
            return false;
        }
        SecondaryColors secondaryColors = (SecondaryColors) obj;
        return this.secondaryColor == secondaryColors.secondaryColor && this.secondaryBlendColor == secondaryColors.secondaryBlendColor && this.animationSecondaryColor == secondaryColors.animationSecondaryColor && this.aodSecondaryColor == secondaryColors.aodSecondaryColor && this.fullAodSecondaryColor == secondaryColors.fullAodSecondaryColor && this.aodSecondaryBlendColor == secondaryColors.aodSecondaryBlendColor && this.fullAodSecondaryBlendColor == secondaryColors.fullAodSecondaryBlendColor;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.secondaryColor) * 31) + Integer.hashCode(this.secondaryBlendColor)) * 31) + Integer.hashCode(this.animationSecondaryColor)) * 31) + Integer.hashCode(this.aodSecondaryColor)) * 31) + Integer.hashCode(this.fullAodSecondaryColor)) * 31) + Integer.hashCode(this.aodSecondaryBlendColor)) * 31) + Integer.hashCode(this.fullAodSecondaryBlendColor);
    }

    public String toString() {
        return "SecondaryColors(secondaryColor=" + this.secondaryColor + ", secondaryBlendColor=" + this.secondaryBlendColor + ", animationSecondaryColor=" + this.animationSecondaryColor + ", aodSecondaryColor=" + this.aodSecondaryColor + ", fullAodSecondaryColor=" + this.fullAodSecondaryColor + ", aodSecondaryBlendColor=" + this.aodSecondaryBlendColor + ", fullAodSecondaryBlendColor=" + this.fullAodSecondaryBlendColor + ')';
    }

    public SecondaryColors(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.secondaryColor = i;
        this.secondaryBlendColor = i2;
        this.animationSecondaryColor = i3;
        this.aodSecondaryColor = i4;
        this.fullAodSecondaryColor = i5;
        this.aodSecondaryBlendColor = i6;
        this.fullAodSecondaryBlendColor = i7;
    }

    public final int getSecondaryColor() {
        return this.secondaryColor;
    }

    public final int getSecondaryBlendColor() {
        return this.secondaryBlendColor;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ SecondaryColors(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i8 & 4) != 0 ? i : i3, (i8 & 8) != 0 ? GlobalColorUtils.transformAodColor(i) : i4, (i8 & 16) != 0 ? GlobalColorUtils.transformFullAodColor(i) : i5, (i8 & 32) != 0 ? GlobalColorUtils.transformAodColor(i2) : i6, (i8 & 64) != 0 ? GlobalColorUtils.transformFullAodColor(i2) : i7);
        i2 = (i8 & 2) != 0 ? i : i2;
    }

    public final int getAodSecondaryColor() {
        return this.aodSecondaryColor;
    }

    public final int getFullAodSecondaryColor() {
        return this.fullAodSecondaryColor;
    }

    public final int getAodSecondaryBlendColor() {
        return this.aodSecondaryBlendColor;
    }

    public final int getFullAodSecondaryBlendColor() {
        return this.fullAodSecondaryBlendColor;
    }
}
