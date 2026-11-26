package com.miui.keyguard.editor.data.preset;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FontFilter.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FilterTypeSelectInfo {
    public int currentColorIndex;
    public final Lazy modifyColorSet$delegate;
    public int selectColorId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterTypeSelectInfo)) {
            return false;
        }
        FilterTypeSelectInfo filterTypeSelectInfo = (FilterTypeSelectInfo) obj;
        return this.selectColorId == filterTypeSelectInfo.selectColorId && this.currentColorIndex == filterTypeSelectInfo.currentColorIndex;
    }

    public int hashCode() {
        return (Integer.hashCode(this.selectColorId) * 31) + Integer.hashCode(this.currentColorIndex);
    }

    public String toString() {
        return "FilterTypeSelectInfo(selectColorId=" + this.selectColorId + ", currentColorIndex=" + this.currentColorIndex + ")";
    }

    public FilterTypeSelectInfo(int i, int i2) {
        this.selectColorId = i;
        this.currentColorIndex = i2;
        this.modifyColorSet$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.data.preset.FilterTypeSelectInfo$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LockedHashSet modifyColorSet_delegate$lambda$0;
                modifyColorSet_delegate$lambda$0 = FilterTypeSelectInfo.modifyColorSet_delegate$lambda$0();
                return modifyColorSet_delegate$lambda$0;
            }
        });
    }

    public /* synthetic */ FilterTypeSelectInfo(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? 0 : i2);
    }

    public final int getSelectColorId() {
        return this.selectColorId;
    }

    public final void setSelectColorId(int i) {
        this.selectColorId = i;
    }

    public final int getCurrentColorIndex() {
        return this.currentColorIndex;
    }

    public final void setCurrentColorIndex(int i) {
        this.currentColorIndex = i;
    }

    public final LockedHashSet getModifyColorSet() {
        return (LockedHashSet) this.modifyColorSet$delegate.getValue();
    }

    public static final LockedHashSet modifyColorSet_delegate$lambda$0() {
        return new LockedHashSet();
    }

    public final void addModifyColor(FilterColor filterColor) {
        Intrinsics.checkNotNullParameter(filterColor, "filterColor");
        getModifyColor().add(filterColor);
    }

    public final LockedHashSet getModifyColor() {
        return getModifyColorSet();
    }
}
