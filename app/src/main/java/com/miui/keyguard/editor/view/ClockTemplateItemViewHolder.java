package com.miui.keyguard.editor.view;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.base.ActivityUIAdapter;
import com.miui.keyguard.editor.data.bean.ClockInfo;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.data.template.TemplateDataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ClockTemplatePagerAdapter.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ClockTemplateItemViewHolder extends RecyclerView.ViewHolder {
    public final View itemView;
    public final ImageView templateImageView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClockTemplateItemViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.itemView = itemView;
        View findViewById = itemView.findViewById(R.id.kg_clock_template_image);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.templateImageView = (ImageView) findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bindTemplateItemView(final ClockTemplateItem clockTemplateItem, final Function2 clickCallback, final int i) {
        int findDrawableResIdByName;
        Resources resources;
        ClockInfo clockInfo;
        Intrinsics.checkNotNullParameter(clockTemplateItem, "clockTemplateItem");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.miui.keyguard.editor.view.ClockTemplateItemViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClockTemplateItemViewHolder.bindTemplateItemView$lambda$0(clickCallback, clockTemplateItem, i, view);
            }
        });
        this.itemView.setSelected(clockTemplateItem.isSelected());
        if (clockTemplateItem.getContentDescription() != null) {
            TemplateDataUtil templateDataUtil = TemplateDataUtil.INSTANCE;
            TemplateConfig templateConfig = clockTemplateItem.getTemplateConfig();
            ClockInfo clockInfo2 = templateConfig != null ? templateConfig.getClockInfo() : null;
            TemplateConfig templateConfig2 = clockTemplateItem.getTemplateConfig();
            Integer templateNameForAccessibility = templateDataUtil.getTemplateNameForAccessibility(clockInfo2, templateConfig2 != null ? templateConfig2.getTemplateName() : null);
            if (templateNameForAccessibility == null) {
                templateNameForAccessibility = Integer.valueOf(R.string.kg_template_preview_content_description);
            }
            TemplateConfig templateConfig3 = clockTemplateItem.getTemplateConfig();
            String templateId = (templateConfig3 == null || (clockInfo = templateConfig3.getClockInfo()) == null) ? null : clockInfo.getTemplateId();
            if (templateId != null && Intrinsics.areEqual(templateId, "depth_pets")) {
                templateNameForAccessibility = Integer.valueOf(R.string.kg_doodle_clock_type_digital);
            }
            View view = this.itemView;
            if (view != null) {
                Context context = view.getContext();
                view.setContentDescription((context == null || (resources = context.getResources()) == null) ? null : resources.getString(templateNameForAccessibility.intValue()));
            }
        }
        if (StringsKt.contains((CharSequence) clockTemplateItem.getTemplateRes(), (CharSequence) "doodle", false)) {
            ActivityUIAdapter.Companion companion = ActivityUIAdapter.Companion;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (!companion.isLightTheme(context2)) {
                TemplateDataUtil templateDataUtil2 = TemplateDataUtil.INSTANCE;
                Context context3 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                findDrawableResIdByName = templateDataUtil2.findDrawableResIdByName(context3, clockTemplateItem.getTemplateRes() + "_night");
                if (findDrawableResIdByName <= 0) {
                    this.templateImageView.setImageDrawable(ResourcesCompat.getDrawable(this.itemView.getResources(), findDrawableResIdByName, this.itemView.getContext().getTheme()));
                    this.templateImageView.setImportantForAccessibility(2);
                    return;
                }
                return;
            }
        }
        TemplateDataUtil templateDataUtil3 = TemplateDataUtil.INSTANCE;
        Context context4 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        findDrawableResIdByName = templateDataUtil3.findDrawableResIdByName(context4, clockTemplateItem.getTemplateRes());
        if (findDrawableResIdByName <= 0) {
        }
    }

    public static final void bindTemplateItemView$lambda$0(Function2 function2, ClockTemplateItem clockTemplateItem, int i, View view) {
        function2.invoke(clockTemplateItem, Integer.valueOf(i));
    }
}
