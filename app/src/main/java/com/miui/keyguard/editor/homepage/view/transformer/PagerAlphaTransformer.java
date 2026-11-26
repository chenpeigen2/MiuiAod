package com.miui.keyguard.editor.homepage.view.transformer;

import android.view.View;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.homepage.view.adapter.BaseViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PagerAlphaTransformer.kt */
@Metadata
/* loaded from: classes2.dex */
public final class PagerAlphaTransformer extends ScrollStateChangedPageTransformer {
    public final int orientation;

    public PagerAlphaTransformer(int i) {
        this.orientation = i;
    }

    @Override // com.miui.keyguard.editor.view.viewpager2.ViewPager2.PageTransformer
    public void transformPage(View page, float f) {
        Intrinsics.checkNotNullParameter(page, "page");
        Object tag = page.getTag(R.id.kg_template_holder);
        if ((tag instanceof BaseViewHolder) && this.orientation == 0 && getScrollState() != 0) {
            if (f <= -1.0f || f >= 1.0f) {
                ((BaseViewHolder) tag).onPageTransformed(this.orientation, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, getScrollState());
            } else if (f <= TextStyleCategoryInfo.MAX_TEXTSIZE) {
                float f2 = 1 + f;
                ((BaseViewHolder) tag).onPageTransformed(this.orientation, f2, f2, getScrollState());
            } else {
                float f3 = 1 - f;
                ((BaseViewHolder) tag).onPageTransformed(this.orientation, f3, f3, getScrollState());
            }
        }
    }
}
