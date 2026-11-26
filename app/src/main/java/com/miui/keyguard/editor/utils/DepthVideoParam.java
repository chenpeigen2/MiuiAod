package com.miui.keyguard.editor.utils;

import android.graphics.Bitmap;
import com.miui.aod.category.TextStyleCategoryInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HierarchyImageAvoidController.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DepthVideoParam {
    public final Bitmap bitmap;
    public final int showHeight;
    public final int showWidth;
    public static final Companion Companion = new Companion(null);
    public static final float[] CONVERT_ALPHA_TO_ARGB_MATRIX_VALUE = {TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, 1.0f, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, 1.0f, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, 1.0f, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, 1.0f, TextStyleCategoryInfo.MAX_TEXTSIZE};

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DepthVideoParam)) {
            return false;
        }
        DepthVideoParam depthVideoParam = (DepthVideoParam) obj;
        return Intrinsics.areEqual(this.bitmap, depthVideoParam.bitmap) && this.showWidth == depthVideoParam.showWidth && this.showHeight == depthVideoParam.showHeight;
    }

    public int hashCode() {
        return (((this.bitmap.hashCode() * 31) + Integer.hashCode(this.showWidth)) * 31) + Integer.hashCode(this.showHeight);
    }

    public String toString() {
        return "DepthVideoParam(bitmap=" + this.bitmap + ", showWidth=" + this.showWidth + ", showHeight=" + this.showHeight + ")";
    }

    public DepthVideoParam(Bitmap bitmap, int i, int i2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.bitmap = bitmap;
        this.showWidth = i;
        this.showHeight = i2;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final int getShowWidth() {
        return this.showWidth;
    }

    public final int getShowHeight() {
        return this.showHeight;
    }

    /* compiled from: HierarchyImageAvoidController.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final float[] getCONVERT_ALPHA_TO_ARGB_MATRIX_VALUE() {
            return DepthVideoParam.CONVERT_ALPHA_TO_ARGB_MATRIX_VALUE;
        }
    }
}
