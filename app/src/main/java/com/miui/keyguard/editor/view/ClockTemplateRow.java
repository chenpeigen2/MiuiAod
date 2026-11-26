package com.miui.keyguard.editor.view;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClockTemplatePagerAdapter.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ClockTemplateRow {
    public int hideFlag;
    public final List templateList;
    public final int titleId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClockTemplateRow)) {
            return false;
        }
        ClockTemplateRow clockTemplateRow = (ClockTemplateRow) obj;
        return this.titleId == clockTemplateRow.titleId && Intrinsics.areEqual(this.templateList, clockTemplateRow.templateList) && this.hideFlag == clockTemplateRow.hideFlag;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.titleId) * 31) + this.templateList.hashCode()) * 31) + Integer.hashCode(this.hideFlag);
    }

    public String toString() {
        return "ClockTemplateRow(titleId=" + this.titleId + ", templateList=" + this.templateList + ", hideFlag=" + this.hideFlag + ")";
    }

    public ClockTemplateRow(int i, List templateList, int i2) {
        Intrinsics.checkNotNullParameter(templateList, "templateList");
        this.titleId = i;
        this.templateList = templateList;
        this.hideFlag = i2;
    }

    public /* synthetic */ ClockTemplateRow(int i, List list, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, list, (i3 & 4) != 0 ? 0 : i2);
    }

    public final int getTitleId() {
        return this.titleId;
    }

    public final List getTemplateList() {
        return this.templateList;
    }
}
