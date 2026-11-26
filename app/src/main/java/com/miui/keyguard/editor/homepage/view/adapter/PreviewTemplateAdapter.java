package com.miui.keyguard.editor.homepage.view.adapter;

import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.homepage.bean.TemplateItemBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdapterAndHolderImpl.kt */
@Metadata
/* loaded from: classes2.dex */
public final class PreviewTemplateAdapter extends TemplateAdapter {
    public static final Companion Companion = new Companion(null);

    /* compiled from: AdapterAndHolderImpl.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public PreviewTemplateAdapter() {
        super(false);
    }

    @Override // com.miui.keyguard.editor.homepage.view.adapter.TemplateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        TemplateItemBean item = getItem(i);
        if (item != null) {
            return item.getItemType();
        }
        return -1;
    }

    public final int getInitialPosition() {
        if (canLoop()) {
            return 5000 - (5000 % getMData().size());
        }
        return 0;
    }

    public final int getRealPosition(int i) {
        return i % getMData().size();
    }

    @Override // com.miui.keyguard.editor.homepage.view.adapter.BaseAdapter
    public TemplateItemBean getItem(int i) {
        return (TemplateItemBean) super.getItem(i % getMData().size());
    }

    @Override // com.miui.keyguard.editor.homepage.view.adapter.BaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (canLoop()) {
            return 10000;
        }
        return getMData().size();
    }

    public final boolean canLoop() {
        return getMData().size() >= 3;
    }

    @Override // com.miui.keyguard.editor.homepage.view.adapter.BaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.setX(i);
        holder.setY(getY());
        holder.itemView.setTag(R.id.kg_template_holder, holder);
        holder.onViewHolderBound(getItem(getRealPosition(i)), getRealPosition(i));
    }
}
