package com.miui.keyguard.editor.view;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LockScreenTransformerLayer.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TransformerInfo {
    public final TransformerPositionInfo bottomPositionInfo;
    public final TransformerPositionInfo currentPositionInfo;
    public final Integer descriptionRes;
    public final TransformerPositionInfo leftPositionInfo;
    public final TransformerPositionInfo rightPositionInfo;
    public final Integer titleRes;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransformerInfo)) {
            return false;
        }
        TransformerInfo transformerInfo = (TransformerInfo) obj;
        return Intrinsics.areEqual(this.titleRes, transformerInfo.titleRes) && Intrinsics.areEqual(this.descriptionRes, transformerInfo.descriptionRes) && Intrinsics.areEqual(this.currentPositionInfo, transformerInfo.currentPositionInfo) && Intrinsics.areEqual(this.leftPositionInfo, transformerInfo.leftPositionInfo) && Intrinsics.areEqual(this.rightPositionInfo, transformerInfo.rightPositionInfo) && Intrinsics.areEqual(this.bottomPositionInfo, transformerInfo.bottomPositionInfo);
    }

    public int hashCode() {
        Integer num = this.titleRes;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.descriptionRes;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        TransformerPositionInfo transformerPositionInfo = this.currentPositionInfo;
        int hashCode3 = (hashCode2 + (transformerPositionInfo == null ? 0 : transformerPositionInfo.hashCode())) * 31;
        TransformerPositionInfo transformerPositionInfo2 = this.leftPositionInfo;
        int hashCode4 = (hashCode3 + (transformerPositionInfo2 == null ? 0 : transformerPositionInfo2.hashCode())) * 31;
        TransformerPositionInfo transformerPositionInfo3 = this.rightPositionInfo;
        int hashCode5 = (hashCode4 + (transformerPositionInfo3 == null ? 0 : transformerPositionInfo3.hashCode())) * 31;
        TransformerPositionInfo transformerPositionInfo4 = this.bottomPositionInfo;
        return hashCode5 + (transformerPositionInfo4 != null ? transformerPositionInfo4.hashCode() : 0);
    }

    public String toString() {
        return "TransformerInfo(titleRes=" + this.titleRes + ", descriptionRes=" + this.descriptionRes + ", currentPositionInfo=" + this.currentPositionInfo + ", leftPositionInfo=" + this.leftPositionInfo + ", rightPositionInfo=" + this.rightPositionInfo + ", bottomPositionInfo=" + this.bottomPositionInfo + ")";
    }

    public TransformerInfo(Integer num, Integer num2, TransformerPositionInfo transformerPositionInfo, TransformerPositionInfo transformerPositionInfo2, TransformerPositionInfo transformerPositionInfo3, TransformerPositionInfo transformerPositionInfo4) {
        this.titleRes = num;
        this.descriptionRes = num2;
        this.currentPositionInfo = transformerPositionInfo;
        this.leftPositionInfo = transformerPositionInfo2;
        this.rightPositionInfo = transformerPositionInfo3;
        this.bottomPositionInfo = transformerPositionInfo4;
    }

    public final Integer getTitleRes() {
        return this.titleRes;
    }

    public final Integer getDescriptionRes() {
        return this.descriptionRes;
    }

    public final TransformerPositionInfo getCurrentPositionInfo() {
        return this.currentPositionInfo;
    }

    public final TransformerPositionInfo getLeftPositionInfo() {
        return this.leftPositionInfo;
    }

    public final TransformerPositionInfo getRightPositionInfo() {
        return this.rightPositionInfo;
    }

    public final TransformerPositionInfo getBottomPositionInfo() {
        return this.bottomPositionInfo;
    }
}
