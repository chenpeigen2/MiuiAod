package com.miui.keyguard.editor.homepage.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.keyguard.editor.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseAdapterAndHolder.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class BaseAdapter<DataType, Callback> extends RecyclerView.Adapter<BaseViewHolder<DataType, Callback>> {
    public Object mCallback;
    public LayoutInflater mInflater;
    public final int orientation;
    public final Lazy mData$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.homepage.view.adapter.BaseAdapter$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            List mData_delegate$lambda$0;
            mData_delegate$lambda$0 = BaseAdapter.mData_delegate$lambda$0();
            return mData_delegate$lambda$0;
        }
    });
    public int mY = -1;

    public abstract BaseViewHolder createMyViewHolder(ViewGroup viewGroup, int i);

    public BaseAdapter(int i) {
        this.orientation = i;
    }

    public static final List mData_delegate$lambda$0() {
        return new ArrayList();
    }

    public final List getMData() {
        return (List) this.mData$delegate.getValue();
    }

    public final List getData() {
        return getMData();
    }

    public final boolean setData(List list) {
        getMData().clear();
        if (list == null || list.isEmpty()) {
            return false;
        }
        return getMData().addAll(list);
    }

    public final LayoutInflater getLayoutInflater(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.mInflater == null) {
            this.mInflater = LayoutInflater.from(context);
        }
        LayoutInflater layoutInflater = this.mInflater;
        Intrinsics.checkNotNull(layoutInflater);
        return layoutInflater;
    }

    public final void setCallback(Object obj) {
        this.mCallback = obj;
    }

    public final void setY(int i) {
        this.mY = i;
    }

    public final int getY() {
        return this.mY;
    }

    public Object getItem(int i) {
        if (i < 0 || i > getItemCount() - 1) {
            return null;
        }
        return getMData().get(i);
    }

    public final int getItemRealCount() {
        return getMData().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getMData().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        BaseViewHolder createMyViewHolder = createMyViewHolder(parent, i);
        createMyViewHolder.setCallback(this.mCallback);
        View itemView = createMyViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        createMyViewHolder.onViewHolderCreated(itemView);
        return createMyViewHolder;
    }

    public void onBindViewHolder(BaseViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int i2 = this.orientation;
        if (i2 == 0) {
            holder.setX(i);
            holder.setY(getY());
        } else if (i2 == 1) {
            holder.setY(i);
        }
        holder.itemView.setTag(R.id.kg_template_holder, holder);
        holder.onViewHolderBound(getItem(i), i);
    }
}
