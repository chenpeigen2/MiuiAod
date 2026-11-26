package com.miui.keyguard.editor.homepage.util;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.base.TransitionKt;
import com.miui.keyguard.editor.homepage.view.viewpager.ScrollHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import miuix.animation.Folme;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.ViewProperty;

/* compiled from: TitleDescController.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class TitleDescController {
    public final String TAG;
    public final View contentView;
    public final Context context;
    public final TextView descriptionView;
    public boolean isCanPerformSettlingTransition;
    public boolean isFlingTransition;
    public float maxScrollDownIsolatedThreshold;
    public float minAlphaScrollThreshold;
    public final Resources resources;
    public float scrollDownThreshold;
    public final ScrollHelper scrollHelper;
    public float scrollUpThreshold;
    public final RelativeLayout titleModule;
    public final TextView titleView;

    public TitleDescController(View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.contentView = contentView;
        this.TAG = "Keyguard-Editor-TitleDescController";
        this.context = contentView.getContext();
        this.resources = contentView.getResources();
        View findViewById = contentView.findViewById(R.id.kg_title_module);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.titleModule = (RelativeLayout) findViewById;
        View findViewById2 = contentView.findViewById(R.id.kg_tv_title);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.titleView = (TextView) findViewById2;
        View findViewById3 = contentView.findViewById(R.id.kg_tv_description);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.descriptionView = (TextView) findViewById3;
        this.scrollUpThreshold = getDimen(R.dimen.kg_main_item_scroll_up_alpha_threshold);
        float dimen = getDimen(R.dimen.kg_main_item_scroll_down_alpha_threshold);
        this.scrollDownThreshold = dimen;
        this.minAlphaScrollThreshold = this.scrollUpThreshold;
        this.maxScrollDownIsolatedThreshold = dimen;
        this.scrollHelper = new ScrollHelper();
    }

    public final void setTitle(int i) {
        this.titleView.setText(i);
    }

    public final void performForwardTransition() {
        float f;
        Folme.clean(this.titleModule);
        ResourcesProvider resourcesProvider = ResourcesProvider.INSTANCE;
        Float provideTemplateTitleTopMargin = resourcesProvider.getProvideTemplateTitleTopMargin();
        if (provideTemplateTitleTopMargin != null) {
            float floatValue = provideTemplateTitleTopMargin.floatValue();
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            f = floatValue - resourcesProvider.provideCrossTitleTopMargin(context);
        } else {
            f = 0.0f;
        }
        Folme.useAt(this.titleModule).state().setup("performForwardTransition.title.alpha").add(ViewProperty.ALPHA, TextStyleCategoryInfo.MAX_TEXTSIZE).to("performForwardTransition.title.alpha", TransitionKt.getAnimConfig(0.95f, 0.18f));
        Folme.useAt(this.titleModule).state().setup("performForwardTransition.title.transY").add(ViewProperty.TRANSLATION_Y, f).to("performForwardTransition.title.transY", TransitionKt.getAnimConfig(0.95f, 0.3f));
    }

    public final void performBackwardTransition() {
        Folme.useAt(this.titleModule).state().setup("performBackwardTransition.title").add((FloatProperty) ViewProperty.ALPHA, 1.0f).add((FloatProperty) ViewProperty.TRANSLATION_Y, 0).to("performBackwardTransition.title", TransitionKt.getAnimConfig(0.95f, 0.3f));
    }

    public final View getTitleModule() {
        return this.titleModule;
    }

    public final float getDimen(int i) {
        return this.resources.getDimension(i);
    }

    public final void showTitleModule(boolean z) {
        Folme.clean(this.titleModule);
        if (this.titleModule.getVisibility() == 0) {
            return;
        }
        if (!z) {
            this.titleModule.setVisibility(0);
            return;
        }
        AnimState animState = new AnimState("show_start");
        ViewProperty viewProperty = ViewProperty.ALPHA;
        AnimState add = animState.add(viewProperty, TextStyleCategoryInfo.MAX_TEXTSIZE, new long[0]);
        Folme.use((View) this.titleModule).state().setTo(add).to(new AnimState("show_end").add(viewProperty, 1.0f, new long[0]), TransitionKt.getAnimConfig(0.95f, 0.35f, new TransitionListener() { // from class: com.miui.keyguard.editor.homepage.util.TitleDescController$showTitleModule$config$1
            @Override // miuix.animation.listener.TransitionListener
            public void onBegin(Object obj) {
                RelativeLayout relativeLayout;
                super.onBegin(obj);
                relativeLayout = TitleDescController.this.titleModule;
                relativeLayout.setVisibility(0);
            }

            @Override // miuix.animation.listener.TransitionListener
            public void onCancel(Object obj) {
                RelativeLayout relativeLayout;
                relativeLayout = TitleDescController.this.titleModule;
                relativeLayout.setVisibility(0);
            }
        }));
    }

    public final void hideTitleModule(boolean z) {
        Folme.clean(this.titleModule);
        if (this.titleModule.getVisibility() == 4) {
            return;
        }
        if (!z) {
            this.titleModule.setVisibility(4);
            return;
        }
        AnimState animState = new AnimState("hide_start");
        ViewProperty viewProperty = ViewProperty.ALPHA;
        AnimState add = animState.add(viewProperty, 1.0f, new long[0]);
        Folme.use((View) this.titleModule).state().setTo(add).to(new AnimState("hide_end").add(viewProperty, TextStyleCategoryInfo.MAX_TEXTSIZE, new long[0]), TransitionKt.getAnimConfig(0.95f, 0.35f, new TransitionListener() { // from class: com.miui.keyguard.editor.homepage.util.TitleDescController$hideTitleModule$config$1
            @Override // miuix.animation.listener.TransitionListener
            public void onComplete(Object obj) {
                RelativeLayout relativeLayout;
                relativeLayout = TitleDescController.this.titleModule;
                relativeLayout.setVisibility(4);
            }

            @Override // miuix.animation.listener.TransitionListener
            public void onCancel(Object obj) {
                RelativeLayout relativeLayout;
                relativeLayout = TitleDescController.this.titleModule;
                relativeLayout.setVisibility(4);
            }
        }));
    }
}
