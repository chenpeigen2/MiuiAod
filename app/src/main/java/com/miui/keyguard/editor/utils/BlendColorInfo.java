package com.miui.keyguard.editor.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewUtil.kt */
@Metadata
/* loaded from: classes2.dex */
public final class BlendColorInfo {
    public final int blendColor;
    public final BlendMode blendMode;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlendColorInfo)) {
            return false;
        }
        BlendColorInfo blendColorInfo = (BlendColorInfo) obj;
        return this.blendColor == blendColorInfo.blendColor && this.blendMode == blendColorInfo.blendMode;
    }

    public int hashCode() {
        return (Integer.hashCode(this.blendColor) * 31) + this.blendMode.hashCode();
    }

    public String toString() {
        return "BlendColorInfo(blendColor=" + this.blendColor + ", blendMode=" + this.blendMode + ")";
    }

    public BlendColorInfo(int i, BlendMode blendMode) {
        Intrinsics.checkNotNullParameter(blendMode, "blendMode");
        this.blendColor = i;
        this.blendMode = blendMode;
    }

    public final int getBlendColor() {
        return this.blendColor;
    }

    public final BlendMode getBlendMode() {
        return this.blendMode;
    }
}
