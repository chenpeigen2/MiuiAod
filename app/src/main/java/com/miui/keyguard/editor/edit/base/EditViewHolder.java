package com.miui.keyguard.editor.edit.base;

import android.graphics.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CombineEditView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class EditViewHolder {
    public final BaseTemplateView itemView;
    public final int viewType;

    public EditViewHolder(BaseTemplateView itemView, int i) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.itemView = itemView;
        this.viewType = i;
    }

    public final BaseTemplateView getItemView() {
        return this.itemView;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public final Point getCenter() {
        return new Point(this.itemView.getLeft() + (this.itemView.getWidth() / 2), this.itemView.getTop() + (this.itemView.getHeight() / 2));
    }
}
