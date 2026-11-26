package com.miui.support.cardview;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.Keep;
import androidx.annotation.RequiresApi;

@Keep
@RequiresApi
@TargetApi(21)
/* loaded from: classes2.dex */
public class BackgroundOutline extends ViewOutlineProvider {
    private float mAlpha;

    public BackgroundOutline(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, R.styleable.BackgroundOutline);
        this.mAlpha = obtainStyledAttributes.getFloat(R.styleable.BackgroundOutline_android_alpha, 1.0f);
        obtainStyledAttributes.recycle();
    }

    private BackgroundOutline(float f) {
        this.mAlpha = f;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        Drawable background;
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return;
        }
        if (view.isAttachedToWindow() && (background = view.getBackground()) != null) {
            background.getOutline(outline);
        }
        outline.setAlpha(this.mAlpha);
    }

    public BackgroundOutline of(float f) {
        return new BackgroundOutline(f);
    }
}
