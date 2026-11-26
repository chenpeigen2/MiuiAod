package com.miui.keyguard.editor.homepage.view.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.keyguard.editor.homepage.view.CrossViewPagerCallback;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseAdapterAndHolder.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class BaseViewHolder<DataType, Callback> extends RecyclerView.ViewHolder {
    public Object mCallback;
    public Object mItemData;
    public int mX;
    public int mY;

    public abstract View getTargetContentView();

    public void onViewHolderBound(Object obj, int i, List payloads) {
        Intrinsics.checkNotNullParameter(payloads, "payloads");
    }

    public abstract void onViewHolderCreated(View view);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.mY = -1;
        this.mX = -1;
    }

    public final Object getItemData() {
        return this.mItemData;
    }

    public final void setCallback(Object obj) {
        this.mCallback = obj;
    }

    public final Object getCallback() {
        return this.mCallback;
    }

    public final void setY(int i) {
        this.mY = i;
    }

    public final int getY() {
        return this.mY;
    }

    public final void setX(int i) {
        this.mX = i;
    }

    public final int getX() {
        return this.mX;
    }

    public void onPageTransformed(int i, float f, float f2, int i2) {
        Object callback = getCallback();
        if (callback instanceof CrossViewPagerCallback) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ((CrossViewPagerCallback) callback).onPageTransformed(i, this, itemView, f, f2, i2);
        }
    }

    public void onViewHolderBound(Object obj, int i) {
        this.mItemData = obj;
    }
}
