package com.miui.keyguard.editor.edit.base;

import kotlin.Metadata;

/* compiled from: BaseTemplateView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ClockFrameLayoutResources {
    public final int heightRes = 0;
    public final int marginEndRes = 0;
    public final int marginStartRes = 0;
    public final int marginTopRes = 0;
    public final int widthRes = 0;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClockFrameLayoutResources)) {
            return false;
        }
        ClockFrameLayoutResources clockFrameLayoutResources = (ClockFrameLayoutResources) obj;
        return this.widthRes == clockFrameLayoutResources.widthRes && this.heightRes == clockFrameLayoutResources.heightRes && this.marginTopRes == clockFrameLayoutResources.marginTopRes && this.marginStartRes == clockFrameLayoutResources.marginStartRes && this.marginEndRes == clockFrameLayoutResources.marginEndRes;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.widthRes) * 31) + Integer.hashCode(this.heightRes)) * 31) + Integer.hashCode(this.marginTopRes)) * 31) + Integer.hashCode(this.marginStartRes)) * 31) + Integer.hashCode(this.marginEndRes);
    }

    public String toString() {
        return "ClockFrameLayoutResources(widthRes=" + this.widthRes + ", heightRes=" + this.heightRes + ", marginTopRes=" + this.marginTopRes + ", marginStartRes=" + this.marginStartRes + ", marginEndRes=" + this.marginEndRes + ")";
    }
}
