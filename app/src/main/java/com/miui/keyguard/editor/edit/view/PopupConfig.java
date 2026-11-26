package com.miui.keyguard.editor.edit.view;

import kotlin.Metadata;

/* compiled from: PopupLayerView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class PopupConfig {
    public int bottomMargin;
    public Integer fixedGap;
    public Gravity horizontalGravity;
    public int horizontalOffset;
    public Gravity verticalGravity;
    public int verticalOffset;

    public final Gravity getHorizontalGravity() {
        return this.horizontalGravity;
    }

    public final int getHorizontalOffset() {
        return this.horizontalOffset;
    }

    public final Gravity getVerticalGravity() {
        return this.verticalGravity;
    }

    public final int getVerticalOffset() {
        return this.verticalOffset;
    }

    public final int getBottomMargin() {
        return this.bottomMargin;
    }

    public final Integer getFixedGap() {
        return this.fixedGap;
    }
}
