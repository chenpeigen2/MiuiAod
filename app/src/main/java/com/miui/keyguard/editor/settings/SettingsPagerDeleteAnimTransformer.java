package com.miui.keyguard.editor.settings;

import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.view.viewpager2.ViewPager2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import miuix.animation.Folme;
import miuix.animation.controller.AnimState;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.ViewProperty;
import miuix.animation.utils.EaseManager;

/* compiled from: SettingsPagerDeleteAnimTransformer.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SettingsPagerDeleteAnimTransformer implements ViewPager2.PageTransformer {
    public static final Companion Companion = new Companion(null);
    public static final EaseManager.EaseStyle hideEase;
    public static final EaseManager.EaseStyle showAlphaEase;
    public static final EaseManager.EaseStyle showScaleEase;

    @Override // com.miui.keyguard.editor.view.viewpager2.ViewPager2.PageTransformer
    public void transformPage(View page, float f) {
        Intrinsics.checkNotNullParameter(page, "page");
        Object tag = page.getTag(R.id.kg_template_holder);
        if (tag instanceof TemplateHistoryViewHolder) {
            ImageView deleteTemplateButton = ((TemplateHistoryViewHolder) tag).getDeleteTemplateButton();
            if (deleteTemplateButton.getVisibility() != 0) {
                return;
            }
            if (f == -1.0f || f == 1.0f) {
                if (deleteTemplateButton.getAlpha() > TextStyleCategoryInfo.MAX_TEXTSIZE) {
                    hideDeleteButtonAnim(deleteTemplateButton);
                }
            } else {
                if (f != TextStyleCategoryInfo.MAX_TEXTSIZE || deleteTemplateButton.getAlpha() >= 1.0f) {
                    return;
                }
                showDeleteButtonAnim(deleteTemplateButton);
            }
        }
    }

    public final void showDeleteButtonAnim(View view) {
        Log.d("SettingsPagerDeleteAnimTransformer", "Showing delete : " + view);
        AnimState animState = new AnimState();
        ViewProperty viewProperty = ViewProperty.ALPHA;
        Folme.useAt(view).state().setEase(showAlphaEase, new FloatProperty[0]).setTo(animState.add(viewProperty, TextStyleCategoryInfo.MAX_TEXTSIZE, new long[0])).to(new AnimState().add(viewProperty, 1.0f, new long[0]), null);
        AnimState animState2 = new AnimState();
        ViewProperty viewProperty2 = ViewProperty.SCALE_X;
        AnimState add = animState2.add(viewProperty2, 0.8f, new long[0]);
        ViewProperty viewProperty3 = ViewProperty.SCALE_Y;
        Folme.useAt(view).state().setEase(showScaleEase, new FloatProperty[0]).setTo(add.add(viewProperty3, 0.8f, new long[0])).to(new AnimState().add(viewProperty2, 1.0f, new long[0]).add(viewProperty3, 1.0f, new long[0]), null);
    }

    public final void hideDeleteButtonAnim(View view) {
        Log.d("SettingsPagerDeleteAnimTransformer", "Hiding delete : " + view);
        AnimState animState = new AnimState();
        ViewProperty viewProperty = ViewProperty.ALPHA;
        AnimState add = animState.add(viewProperty, 1.0f, new long[0]);
        ViewProperty viewProperty2 = ViewProperty.SCALE_X;
        AnimState add2 = add.add(viewProperty2, 1.0f, new long[0]);
        ViewProperty viewProperty3 = ViewProperty.SCALE_Y;
        Folme.useAt(view).state().setEase(hideEase, new FloatProperty[0]).setTo(add2.add(viewProperty3, 1.0f, new long[0])).to(new AnimState().add(viewProperty, TextStyleCategoryInfo.MAX_TEXTSIZE, new long[0]).add(viewProperty2, 0.8f, new long[0]).add(viewProperty3, 0.8f, new long[0]), null);
    }

    /* compiled from: SettingsPagerDeleteAnimTransformer.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    static {
        EaseManager.EaseStyle style = EaseManager.getStyle(-2, 1.0f, 0.35f);
        Intrinsics.checkNotNullExpressionValue(style, "getStyle(...)");
        showAlphaEase = style;
        EaseManager.EaseStyle style2 = EaseManager.getStyle(-2, 0.8f, 0.35f);
        Intrinsics.checkNotNullExpressionValue(style2, "getStyle(...)");
        showScaleEase = style2;
        EaseManager.EaseStyle style3 = EaseManager.getStyle(-2, 1.0f, 0.35f);
        Intrinsics.checkNotNullExpressionValue(style3, "getStyle(...)");
        hideEase = style3;
    }
}
