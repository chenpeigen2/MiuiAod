package com.miui.keyguard.editor.settings;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.homepage.view.adapter.BaseViewHolder;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.view.viewpager2.ViewPager2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsPagerMarginTransformer.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SettingsPagerMarginTransformer implements ViewPager2.PageTransformer {
    public final String _tag;
    public final Context context;
    public float minScale;
    public RecyclerView recyclerViewInViewPager;

    public SettingsPagerMarginTransformer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this._tag = "Keyguard-Editor-SettingsPagerMarginTransformer";
        this.minScale = 0.9f;
    }

    @Override // com.miui.keyguard.editor.view.viewpager2.ViewPager2.PageTransformer
    public void transformPage(View page, float f) {
        ViewPager2 requireViewPager;
        Intrinsics.checkNotNullParameter(page, "page");
        SettingsResourceProvider settingsResourceProvider = SettingsResourceProvider.INSTANCE;
        Context context = page.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.minScale = settingsResourceProvider.provideTemplateScale(context);
        Object tag = page.getTag(R.id.kg_template_holder);
        if (!(tag instanceof BaseViewHolder)) {
            Log.w(this._tag, "transformPageHorizontally failed: invalid pageHolder.");
            return;
        }
        BaseViewHolder baseViewHolder = (BaseViewHolder) tag;
        View targetContentView = baseViewHolder.getTargetContentView();
        if (targetContentView == null || (requireViewPager = requireViewPager(page)) == null || requireViewPager.getOrientation() != 0) {
            return;
        }
        View childAt = requireViewPager.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        this.recyclerViewInViewPager = (RecyclerView) childAt;
        transformPageHorizontally(page, targetContentView, f, baseViewHolder.getLayoutPosition());
    }

    private final void transformPageHorizontally(View view, View view2, float f, int i) {
        float viewScaleWidth;
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean isRtl = deviceUtil.isRtl(context);
        float width = (view2.getWidth() * (1 - this.minScale)) / 2;
        SettingsResourceProvider settingsResourceProvider = SettingsResourceProvider.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(view.getContext(), "getContext(...)");
        float provideSettingsTemplateSpacing = width - settingsResourceProvider.provideSettingsTemplateSpacing(view.getContext());
        RecyclerView recyclerView = this.recyclerViewInViewPager;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i + 1) : null;
        RecyclerView recyclerView2 = this.recyclerViewInViewPager;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition2 = recyclerView2 != null ? recyclerView2.findViewHolderForAdapterPosition(i - 1) : null;
        if (f < -1.0f) {
            viewScaleWidth = -getViewScaleWidth(i + 1, findViewHolderForAdapterPosition);
        } else {
            viewScaleWidth = f > 1.0f ? getViewScaleWidth(i - 1, findViewHolderForAdapterPosition2) : TextStyleCategoryInfo.MAX_TEXTSIZE;
        }
        float f2 = (provideSettingsTemplateSpacing * f) + viewScaleWidth;
        Log.d(this._tag, "item position: " + i + " position: " + f + "  adjustPixels:" + viewScaleWidth + " translateX:" + provideSettingsTemplateSpacing + "  offset:" + f2 + "  right position: " + (i + 1));
        if (!isRtl) {
            f2 = -f2;
        }
        view.setTranslationX(f2);
    }

    public final float getViewScaleWidth(int i, RecyclerView.ViewHolder viewHolder) {
        BaseViewHolder baseViewHolder;
        View targetContentView;
        return (i >= 0 && (viewHolder instanceof BaseViewHolder) && (targetContentView = (baseViewHolder = (BaseViewHolder) viewHolder).getTargetContentView()) != null) ? ((1 - baseViewHolder.itemView.getScaleX()) * targetContentView.getWidth()) / 2 : TextStyleCategoryInfo.MAX_TEXTSIZE;
    }

    private final ViewPager2 requireViewPager(View view) {
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent.getParent();
        if ((parent instanceof RecyclerView) && (parent2 instanceof ViewPager2)) {
            return (ViewPager2) parent2;
        }
        return null;
    }
}
