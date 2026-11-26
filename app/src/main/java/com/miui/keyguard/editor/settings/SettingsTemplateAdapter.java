package com.miui.keyguard.editor.settings;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.homepage.bean.TemplateItemBean;
import com.miui.keyguard.editor.homepage.view.CrossViewPagerCallback;
import com.miui.keyguard.editor.homepage.view.adapter.BaseAdapter;
import com.miui.keyguard.editor.homepage.view.adapter.BaseViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsTemplateAdapterAndHoldImpl.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SettingsTemplateAdapter extends BaseAdapter<TemplateItemBean, CrossViewPagerCallback> {
    @Override
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder holder, int position) {
        onBindViewHolder((BaseViewHolder) holder, position);
    }

    public SettingsTemplateDataModelProvider dataModelProvider;

    public SettingsTemplateAdapter(SettingsTemplateDataModelProvider settingsTemplateDataModelProvider) {
        super(0);
        this.dataModelProvider = settingsTemplateDataModelProvider;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        TemplateItemBean templateItemBean = (TemplateItemBean) getItem(i);
        if (templateItemBean != null) {
            return templateItemBean.getItemType();
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        TemplateItemBean itemBean = (TemplateItemBean) getItem(i);
        if (itemBean != null) {
            return itemBean.hashCode();
        }
        return 0L;
    }

    @Override // com.miui.keyguard.editor.homepage.view.adapter.BaseAdapter
    public BaseViewHolder createMyViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != -1) {
            if (i != 4) {
                if (i == 1) {
                    SettingsTemplateDataModelProvider settingsTemplateDataModelProvider = this.dataModelProvider;
                    View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.kg_settings_item_template_pager, parent, false);
                    Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                    return new SettingsMyTemplateViewHolder(settingsTemplateDataModelProvider, inflate);
                }
                if (i != 2) {
                    throw new IllegalArgumentException("Invalid view type");
                }
            }
            SettingsTemplateDataModelProvider settingsTemplateDataModelProvider2 = this.dataModelProvider;
            View inflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.kg_settings_item_template_pager, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new TemplateHistoryViewHolder(settingsTemplateDataModelProvider2, inflate2);
        }
        View inflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.kg_settings_item_template_negative_card_pager, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
        return new SettingsNegativeViewHolder(inflate3);
    }
}
