package com.miui.keyguard.editor.homepage.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.utils.ClickUtil;
import com.miui.keyguard.editor.view.FilterIconLayout;
import com.miui.keyguard.editor.view.FontFilterSelectItemCallback;
import com.miui.keyguard.editor.view.FontFilterViewStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdapterAndHolderImpl.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FontFilterTitleAdapter extends RecyclerView.Adapter<FilterTitleViewHolder> {
    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        onBindViewHolder((FilterTitleViewHolder) holder, position);
    }

    public int currentTitleIndex;
    public final FontFilterViewStatus filterViewStatus;
    public boolean glassDisabled;
    public int lastTitleResId;
    public final FontFilterSelectItemCallback listener;
    public final boolean overlapDisable;
    public FilterIconLayout selectedView;
    public List titleResData;
    public View viewForMeasure;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i;
    }

    public FontFilterTitleAdapter(List titleResData, int i, FontFilterSelectItemCallback listener, FontFilterViewStatus fontFilterViewStatus, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(titleResData, "titleResData");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.titleResData = titleResData;
        this.currentTitleIndex = i;
        this.listener = listener;
        this.filterViewStatus = fontFilterViewStatus;
        this.overlapDisable = z;
        this.glassDisabled = z2;
        this.lastTitleResId = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public FilterTitleViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.viewForMeasure == null) {
            this.viewForMeasure = LayoutInflater.from(parent.getContext()).inflate(R.layout.kg_filter_font_effect_title_item, (ViewGroup) null, false);
        }
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.kg_filter_font_effect_title_item, parent, false);
        Intrinsics.checkNotNull(inflate);
        return new FilterTitleViewHolder(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.titleResData.size();
    }

    public void onBindViewHolder(FilterTitleViewHolder holder, final int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.miui.keyguard.editor.view.FilterIconLayout");
        final FilterIconLayout filterIconLayout = (FilterIconLayout) view;
        int intValue = ((Number) this.titleResData.get(i)).intValue();
        Button button = (Button) filterIconLayout.findViewById(R.id.filter_title);
        if ((this.overlapDisable && R.string.kg_font_filter_group_label_overlap == intValue) || (this.glassDisabled && R.string.kg_font_filter_group_label_glass == intValue)) {
            button.setVisibility(8);
        } else {
            button.setVisibility(0);
        }
        if (i == this.currentTitleIndex) {
            if (this.lastTitleResId == -1) {
                this.selectedView = filterIconLayout;
                this.lastTitleResId = intValue;
                filterIconLayout.changeSelect(true, false);
            }
        } else {
            filterIconLayout.changeSelect(false, false);
        }
        button.setText(((Number) this.titleResData.get(i)).intValue());
        button.setOnClickListener(new View.OnClickListener() { // from class: com.miui.keyguard.editor.homepage.view.adapter.FontFilterTitleAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FontFilterTitleAdapter.onBindViewHolder$lambda$1(FontFilterTitleAdapter.this, i, filterIconLayout, view2);
            }
        });
    }

    public static final void onBindViewHolder$lambda$1(FontFilterTitleAdapter fontFilterTitleAdapter, int i, FilterIconLayout filterIconLayout, View view) {
        FontFilterViewStatus fontFilterViewStatus = fontFilterTitleAdapter.filterViewStatus;
        if ((fontFilterViewStatus == null || !fontFilterViewStatus.getColorViewPagerAnimStatus()) && fontFilterTitleAdapter.currentTitleIndex != i && ClickUtil.INSTANCE.isClickProcessing().compareAndSet(false, true)) {
            filterIconLayout.changeSelect(true, true);
            FilterIconLayout filterIconLayout2 = fontFilterTitleAdapter.selectedView;
            if (filterIconLayout2 != null) {
                filterIconLayout2.changeSelect(false, true);
            }
            fontFilterTitleAdapter.selectedView = filterIconLayout;
            fontFilterTitleAdapter.currentTitleIndex = i;
            fontFilterTitleAdapter.listener.onSelectItem(i, view);
            fontFilterTitleAdapter.notifyDataSetChanged();
        }
    }

    public final void updateTitleIndex(int i) {
        this.currentTitleIndex = i;
        this.lastTitleResId = -1;
        notifyDataSetChanged();
    }
}
