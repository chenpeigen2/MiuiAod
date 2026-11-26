package com.miui.keyguard.editor.homepage.view.adapter;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.view.FontFilterViewStatus;
import com.miui.keyguard.editor.view.WallpaperFilterSelectItemCallback;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdapterAndHolderImpl.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FilterTitleAdapter extends RecyclerView.Adapter<FilterTitleViewHolder> {
    public FilterTitleAdapter() {
        this.boldFont = null;
        this.filterViewStatus = null;
        this.glassDisabled = false;
        this.listener = null;
        this.normalFont = null;
        this.overlapDisable = false;
        this.selectColor = 0;
        this.unselectColor = 0;
    }

    @Override
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder h, int p) { onBindViewHolder((FilterTitleViewHolder) h, p); }

    public final Typeface boldFont;
    public int currentTitle;
    public final FontFilterViewStatus filterViewStatus;
    public final boolean glassDisabled;
    public int lastTitleResId;
    public final WallpaperFilterSelectItemCallback listener;
    public final Typeface normalFont;
    public final boolean overlapDisable;
    public final int selectColor;
    public List titleResData;
    public final int unselectColor;
    public View viewForMeasure;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public FilterTitleViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.viewForMeasure == null) {
            this.viewForMeasure = LayoutInflater.from(parent.getContext()).inflate(R.layout.kg_filter_title_item, (ViewGroup) null, false);
        }
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.kg_filter_title_item, parent, false);
        Intrinsics.checkNotNull(inflate);
        return new FilterTitleViewHolder(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.titleResData.size();
    }

    public void onBindViewHolder(FilterTitleViewHolder holder, final int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        int intValue = ((Number) this.titleResData.get(i)).intValue();
        TextView textView = (TextView) itemView.findViewById(R.id.filter_title);
        if ((this.overlapDisable && R.string.kg_font_filter_group_label_overlap == intValue) || (this.glassDisabled && R.string.kg_font_filter_group_label_glass == intValue)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        textView.setTypeface(this.normalFont);
        textView.setTextColor(this.unselectColor);
        int i2 = this.currentTitle;
        if (i == i2) {
            textView.setTypeface(this.boldFont);
            textView.setTextColor(this.selectColor);
            if (this.lastTitleResId == -1) {
                this.lastTitleResId = intValue;
            }
        } else if (intValue == this.lastTitleResId) {
            this.lastTitleResId = ((Number) this.titleResData.get(i2)).intValue();
        }
        textView.setText(((Number) this.titleResData.get(i)).intValue());
        itemView.setOnClickListener(new View.OnClickListener() { // from class: com.miui.keyguard.editor.homepage.view.adapter.FilterTitleAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FilterTitleAdapter.onBindViewHolder$lambda$1(FilterTitleAdapter.this, i, view);
            }
        });
    }

    public static final void onBindViewHolder$lambda$1(FilterTitleAdapter filterTitleAdapter, int i, View view) {
        FontFilterViewStatus fontFilterViewStatus = filterTitleAdapter.filterViewStatus;
        if ((fontFilterViewStatus == null || !fontFilterViewStatus.getColorViewPagerAnimStatus()) && i != filterTitleAdapter.currentTitle) {
            filterTitleAdapter.currentTitle = i;
            filterTitleAdapter.listener.onSelectItem(i, view, false);
            filterTitleAdapter.notifyDataSetChanged();
        }
    }
}
