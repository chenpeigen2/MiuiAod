package com.miui.keyguard.editor.data.preset;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FontFilter.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FontFilterInfo {
    public int currentFilterTypeIndex;
    public int filterId;

    public String toString() {
        return "FontFilterInfo(filterId=" + this.filterId + ", currentFilterTypeIndex=" + this.currentFilterTypeIndex + ")";
    }

    public FontFilterInfo(int i, int i2) {
        this.filterId = i;
        this.currentFilterTypeIndex = i2;
    }

    public final int getFilterId() {
        return this.filterId;
    }

    public final void setFilterId(int i) {
        this.filterId = i;
    }

    public final int getCurrentFilterTypeIndex() {
        return this.currentFilterTypeIndex;
    }

    public final void setCurrentFilterTypeIndex(int i) {
        this.currentFilterTypeIndex = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(FontFilterInfo.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.miui.keyguard.editor.data.preset.FontFilterInfo");
        FontFilterInfo fontFilterInfo = (FontFilterInfo) obj;
        return this.filterId == fontFilterInfo.filterId && this.currentFilterTypeIndex == fontFilterInfo.currentFilterTypeIndex;
    }

    public int hashCode() {
        return (this.filterId * 31) + this.currentFilterTypeIndex;
    }
}
