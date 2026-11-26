package com.miui.keyguard.editor.view;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.miui.aod.category.TextStyleCategoryInfo;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RoundOutlineProvider.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RoundOutlineProvider extends ViewOutlineProvider {
    public boolean isRect;
    public final Path path;
    public float[] radii;
    public final Rect selfRect;

    public RoundOutlineProvider(float f) {
        this.radii = new float[8];
        this.path = new Path();
        this.selfRect = new Rect();
        this.isRect = true;
        setRadius(f);
    }

    public RoundOutlineProvider(float[] floatArray) {
        Intrinsics.checkNotNullParameter(floatArray, "floatArray");
        this.radii = new float[8];
        this.path = new Path();
        this.selfRect = new Rect();
        this.radii = floatArray;
    }

    public final void setRadii(float[] radii) {
        Intrinsics.checkNotNullParameter(radii, "radii");
        float[] copyOf = Arrays.copyOf(radii, radii.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        this.radii = copyOf;
        this.isRect = false;
    }

    public final float getRadius() {
        return this.radii[0];
    }

    public final void setRadius(float f) {
        int length = this.radii.length;
        for (int i = 0; i < length; i++) {
            this.radii[i] = f;
        }
        this.isRect = true;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        if (this.isRect) {
            this.selfRect.set(0, 0, view.getWidth(), view.getHeight());
            outline.setRoundRect(this.selfRect, getRadius());
        } else {
            this.path.reset();
            this.path.addRoundRect(TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, view.getWidth(), view.getHeight(), this.radii, Path.Direction.CW);
            outline.setPath(this.path);
        }
        view.setClipToOutline(true);
    }
}
