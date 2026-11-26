package com.miui.keyguard.editor.utils.segment;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.SystemClock;
import com.miui.aod.category.TextStyleCategoryInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageSegmentHandler.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SegmentInfo {
    public final Bitmap bitmap;
    public final long id;
    public RectF rect;

    public SegmentInfo(long j, Bitmap bitmap, RectF rectF) {
        this.id = j;
        this.bitmap = bitmap;
        this.rect = rectF;
    }

    public /* synthetic */ SegmentInfo(long j, Bitmap bitmap, RectF rectF, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SystemClock.elapsedRealtime() : j, bitmap, rectF);
    }

    public final long getId() {
        return this.id;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final boolean isRectValid() {
        RectF rectF = this.rect;
        if (rectF == null) {
            return true;
        }
        Intrinsics.checkNotNull(rectF);
        if (rectF.width() < TextStyleCategoryInfo.MAX_TEXTSIZE) {
            return false;
        }
        RectF rectF2 = this.rect;
        Intrinsics.checkNotNull(rectF2);
        return rectF2.height() >= TextStyleCategoryInfo.MAX_TEXTSIZE;
    }
}
