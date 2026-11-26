package com.miui.keyguard.editor.view;

import com.miui.keyguard.editor.data.bean.TemplateConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClockTemplatePagerAdapter.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ClockTemplateItem {
    public int columnIndex;
    public String contentDescription;
    public int hideFlag;
    public boolean isSelected;
    public int rowIndex;
    public final TemplateConfig templateConfig = null;
    public final String templateRes = null;

    public String toString() {
        return "ClockTemplateItem(templateRes=" + this.templateRes + ", templateConfig=" + this.templateConfig + ", isSelected=" + this.isSelected + ", rowIndex=" + this.rowIndex + ", columnIndex=" + this.columnIndex + ", hideFlag=" + this.hideFlag + ")";
    }

    public final String getTemplateRes() {
        return this.templateRes;
    }

    public final TemplateConfig getTemplateConfig() {
        return this.templateConfig;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final int getRowIndex() {
        return this.rowIndex;
    }

    public final int getColumnIndex() {
        return this.columnIndex;
    }

    public final int getHideFlag() {
        return this.hideFlag;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final void setContentDescription(String str) {
        this.contentDescription = str;
    }

    public final void setIndex(int i, int i2) {
        this.rowIndex = i;
        this.columnIndex = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(ClockTemplateItem.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.miui.keyguard.editor.view.ClockTemplateItem");
        ClockTemplateItem clockTemplateItem = (ClockTemplateItem) obj;
        return Intrinsics.areEqual(this.templateRes, clockTemplateItem.templateRes) && Intrinsics.areEqual(this.templateConfig, clockTemplateItem.templateConfig) && this.isSelected == clockTemplateItem.isSelected && this.rowIndex == clockTemplateItem.rowIndex && this.columnIndex == clockTemplateItem.columnIndex && this.hideFlag == clockTemplateItem.hideFlag;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.isSelected) * 31) + this.rowIndex) * 31) + this.columnIndex) * 31) + this.hideFlag) * 31) + this.templateRes.hashCode()) * 31) + this.templateConfig.hashCode();
    }
}
