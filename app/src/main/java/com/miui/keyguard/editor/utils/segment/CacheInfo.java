package com.miui.keyguard.editor.utils.segment;

import android.graphics.Bitmap;
import kotlin.Metadata;

/* compiled from: ImageSegmentCache.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CacheInfo {
    public final Bitmap bitmap;

    public CacheInfo(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }
}
