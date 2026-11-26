package com.miui.keyguard.editor.view;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: KgFrame.kt */
@Metadata
/* loaded from: classes2.dex */
public final class KgFrameLayoutResources {
    public final Integer heightRes = null;
    public final Integer marginBottomRes = null;
    public final Integer marginEndRes = null;
    public final Integer marginStartRes = null;
    public final Integer marginTopRes = null;
    public final Integer widthRes = null;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KgFrameLayoutResources)) {
            return false;
        }
        KgFrameLayoutResources kgFrameLayoutResources = (KgFrameLayoutResources) obj;
        return Intrinsics.areEqual(this.widthRes, kgFrameLayoutResources.widthRes) && Intrinsics.areEqual(this.heightRes, kgFrameLayoutResources.heightRes) && Intrinsics.areEqual(this.marginStartRes, kgFrameLayoutResources.marginStartRes) && Intrinsics.areEqual(this.marginEndRes, kgFrameLayoutResources.marginEndRes) && Intrinsics.areEqual(this.marginTopRes, kgFrameLayoutResources.marginTopRes) && Intrinsics.areEqual(this.marginBottomRes, kgFrameLayoutResources.marginBottomRes);
    }

    public int hashCode() {
        Integer num = this.widthRes;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.heightRes;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.marginStartRes;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.marginEndRes;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.marginTopRes;
        int hashCode5 = (hashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.marginBottomRes;
        return hashCode5 + (num6 != null ? num6.hashCode() : 0);
    }

    public String toString() {
        return "KgFrameLayoutResources(widthRes=" + this.widthRes + ", heightRes=" + this.heightRes + ", marginStartRes=" + this.marginStartRes + ", marginEndRes=" + this.marginEndRes + ", marginTopRes=" + this.marginTopRes + ", marginBottomRes=" + this.marginBottomRes + ")";
    }
}
