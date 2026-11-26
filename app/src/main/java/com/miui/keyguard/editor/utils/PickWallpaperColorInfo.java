package com.miui.keyguard.editor.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseWallpaperController.kt */
@Metadata
/* loaded from: classes2.dex */
public final class PickWallpaperColorInfo {
    public Integer clockInfoStyle;
    public Integer signatureAlignment;
    public String templateId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PickWallpaperColorInfo)) {
            return false;
        }
        PickWallpaperColorInfo pickWallpaperColorInfo = (PickWallpaperColorInfo) obj;
        return Intrinsics.areEqual(this.templateId, pickWallpaperColorInfo.templateId) && Intrinsics.areEqual(this.clockInfoStyle, pickWallpaperColorInfo.clockInfoStyle) && Intrinsics.areEqual(this.signatureAlignment, pickWallpaperColorInfo.signatureAlignment);
    }

    public int hashCode() {
        String str = this.templateId;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.clockInfoStyle;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.signatureAlignment;
        return hashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "PickWallpaperColorInfo(templateId=" + this.templateId + ", clockInfoStyle=" + this.clockInfoStyle + ", signatureAlignment=" + this.signatureAlignment + ")";
    }

    public PickWallpaperColorInfo(String str, Integer num, Integer num2) {
        this.templateId = str;
        this.clockInfoStyle = num;
        this.signatureAlignment = num2;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public /* synthetic */ PickWallpaperColorInfo(String str, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? -1 : num, (i & 4) != 0 ? -1 : num2);
    }

    public final Integer getClockInfoStyle() {
        return this.clockInfoStyle;
    }

    public final void setClockInfoStyle(Integer num) {
        this.clockInfoStyle = num;
    }

    public final Integer getSignatureAlignment() {
        return this.signatureAlignment;
    }

    public final void setSignatureAlignment(Integer num) {
        this.signatureAlignment = num;
    }
}
