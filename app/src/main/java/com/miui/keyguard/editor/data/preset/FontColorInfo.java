package com.miui.keyguard.editor.data.preset;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FontFilter.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FontColorInfo {
    public int colorId;
    public FilterColor currentFilterColor;
    public float[] currentHslColor;
    public int targetIndex;

    public String toString() {
        return "FontColorInfo(targetIndex=" + this.targetIndex + ", colorId=" + this.colorId + ", currentFilterColor=" + this.currentFilterColor + ", currentHslColor=" + Arrays.toString(this.currentHslColor) + ")";
    }

    public FontColorInfo(int i, int i2, FilterColor filterColor, float[] currentHslColor) {
        Intrinsics.checkNotNullParameter(currentHslColor, "currentHslColor");
        this.targetIndex = i;
        this.colorId = i2;
        this.currentFilterColor = filterColor;
        this.currentHslColor = currentHslColor;
    }

    public final FilterColor getCurrentFilterColor() {
        return this.currentFilterColor;
    }

    public final void setCurrentFilterColor(FilterColor filterColor) {
        this.currentFilterColor = filterColor;
    }

    public /* synthetic */ FontColorInfo(int i, int i2, FilterColor filterColor, float[] fArr, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? null : filterColor, (i3 & 8) != 0 ? new float[3] : fArr);
    }

    public final float[] getCurrentHslColor() {
        return this.currentHslColor;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(FontColorInfo.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.miui.keyguard.editor.data.preset.FontColorInfo");
        FontColorInfo fontColorInfo = (FontColorInfo) obj;
        return this.targetIndex == fontColorInfo.targetIndex && this.colorId == fontColorInfo.colorId && Intrinsics.areEqual(this.currentFilterColor, fontColorInfo.currentFilterColor) && Arrays.equals(this.currentHslColor, fontColorInfo.currentHslColor);
    }

    public int hashCode() {
        int i = ((this.targetIndex * 31) + this.colorId) * 31;
        FilterColor filterColor = this.currentFilterColor;
        return ((i + (filterColor != null ? filterColor.hashCode() : 0)) * 31) + Arrays.hashCode(this.currentHslColor);
    }
}
