package com.miui.keyguard.editor.edit.base;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseTemplateView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ColorModes {
    public Integer funcText;
    public Integer scaleHint;
    public Integer wallpaper;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColorModes)) {
            return false;
        }
        ColorModes colorModes = (ColorModes) obj;
        return Intrinsics.areEqual(this.wallpaper, colorModes.wallpaper) && Intrinsics.areEqual(this.scaleHint, colorModes.scaleHint) && Intrinsics.areEqual(this.funcText, colorModes.funcText);
    }

    public int hashCode() {
        Integer num = this.wallpaper;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.scaleHint;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.funcText;
        return hashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "ColorModes(wallpaper=" + this.wallpaper + ", scaleHint=" + this.scaleHint + ", funcText=" + this.funcText + ")";
    }

    public ColorModes(Integer num, Integer num2, Integer num3) {
        this.wallpaper = num;
        this.scaleHint = num2;
        this.funcText = num3;
    }

    public final Integer getScaleHint() {
        return this.scaleHint;
    }

    public final Integer getWallpaper() {
        return this.wallpaper;
    }
}
