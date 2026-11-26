package com.miui.keyguard.editor.utils;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import com.miui.aod.category.TextStyleCategoryInfo;
import kotlin.Metadata;

/* compiled from: Drawables.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DrawablesKt {
    public static final Drawable createRoundDrawable(float f, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(f);
        if (f > TextStyleCategoryInfo.MAX_TEXTSIZE) {
            try {
                gradientDrawable.getClass().getMethod("setSmoothCornerEnabled", Boolean.TYPE).invoke(gradientDrawable, Boolean.TRUE);
                return gradientDrawable;
            } catch (Exception e) {
                Log.e("Keyguard-Editor-", "createRoundDrawable : " + e.getMessage());
            }
        }
        return gradientDrawable;
    }

    public static final Drawable createTopRoundDrawable(float f, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadii(new float[]{f, f, f, f, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE});
        if (f > TextStyleCategoryInfo.MAX_TEXTSIZE) {
            try {
                gradientDrawable.getClass().getMethod("setSmoothCornerEnabled", Boolean.TYPE).invoke(gradientDrawable, Boolean.TRUE);
                return gradientDrawable;
            } catch (Exception e) {
                Log.e("Keyguard-Editor-", "createTopRoundDrawable : " + e.getMessage());
            }
        }
        return gradientDrawable;
    }
}
