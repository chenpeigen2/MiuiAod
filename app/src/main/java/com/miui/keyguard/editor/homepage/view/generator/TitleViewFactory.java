package com.miui.keyguard.editor.homepage.view.generator;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.utils.LargeFontLanguageHelper;
import com.miui.keyguard.editor.utils.ViewUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TitleViewFactory.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TitleViewFactory extends DynamicViewFactory {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleViewFactory(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.miui.keyguard.editor.homepage.view.generator.DynamicViewFactory
    public View create(FactoryParams factoryParams) {
        return buildTitleLayout();
    }

    public final RelativeLayout buildTitleLayout() {
        RelativeLayout generateTitleLayout = generateTitleLayout();
        TextView generateTitleView = generateTitleView();
        generateTitleLayout.addView(generateTitleView);
        TextView generateDescriptionView = generateDescriptionView();
        generateTitleLayout.addView(generateDescriptionView);
        LargeFontLanguageHelper.INSTANCE.adaptTitleAndDescriptionForLargeFontLanguage(generateTitleView, generateDescriptionView, false);
        return generateTitleLayout;
    }

    public final RelativeLayout generateTitleLayout() {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setId(R.id.kg_title_module);
        FrameLayout.LayoutParams generateFrameLayoutParams = generateFrameLayoutParams(getDimenPixelSize(R.dimen.kg_main_item_floor_title_bar_width), getDimenPixelSize(R.dimen.kg_main_item_floor_title_bar_height));
        generateFrameLayoutParams.gravity = 1;
        generateFrameLayoutParams.topMargin = getDimenPixelSize(R.dimen.kg_main_pager_margin_top);
        relativeLayout.setVisibility(4);
        relativeLayout.setLayoutParams(generateFrameLayoutParams);
        return relativeLayout;
    }

    public final TextView generateTitleView() {
        TextView textView = new TextView(getContext());
        textView.setId(R.id.kg_tv_title);
        RelativeLayout.LayoutParams generateRelativeLayoutParams = generateRelativeLayoutParams(wrapContent(), matchParent());
        generateRelativeLayoutParams.addRule(14);
        generateRelativeLayoutParams.addRule(2, R.id.kg_tv_description);
        textView.setAccessibilityTraversalAfter(R.id.kg_btn_editor_apply);
        textView.setLayoutParams(generateRelativeLayoutParams);
        textView.setGravity(81);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setIncludeFontPadding(false);
        textView.setMaxLines(2);
        textView.setTextSize(0, getDimenPixelSize(R.dimen.kg_main_item_floor_title_text_size));
        textView.setTextColor(ViewUtil.INSTANCE.getColor(textView, R.color.kg_main_item_floor_title_text_color));
        textView.setTypeface(getFont(R.string.kg_font_mi_sans_normal));
        return textView;
    }

    public final TextView generateDescriptionView() {
        TextView textView = new TextView(getContext());
        textView.setId(R.id.kg_tv_description);
        RelativeLayout.LayoutParams generateRelativeLayoutParams = generateRelativeLayoutParams(matchParent(), wrapContent());
        generateRelativeLayoutParams.addRule(12);
        textView.setLayoutParams(generateRelativeLayoutParams);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setIncludeFontPadding(false);
        textView.setMaxLines(2);
        textView.setTextSize(0, getDimenPixelSize(R.dimen.kg_main_item_floor_desc_text_size));
        textView.setTextColor(ViewUtil.INSTANCE.getColor(textView, R.color.kg_main_item_floor_desc_text_color));
        textView.setTypeface(getFont(R.string.kg_font_mi_sans_normal));
        textView.setVisibility(8);
        textView.setAccessibilityTraversalAfter(R.id.kg_tv_title);
        return textView;
    }
}
