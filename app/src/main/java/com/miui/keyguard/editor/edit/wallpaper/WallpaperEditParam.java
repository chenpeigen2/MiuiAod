package com.miui.keyguard.editor.edit.wallpaper;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IWallpaperLayer.kt */
@Metadata
/* loaded from: classes2.dex */
public final class WallpaperEditParam {
    public final Bitmap depthWallpaper;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WallpaperEditParam) && Intrinsics.areEqual(this.depthWallpaper, ((WallpaperEditParam) obj).depthWallpaper);
    }

    public int hashCode() {
        Bitmap bitmap = this.depthWallpaper;
        if (bitmap == null) {
            return 0;
        }
        return bitmap.hashCode();
    }

    public String toString() {
        return "WallpaperEditParam(depthWallpaper=" + this.depthWallpaper + ")";
    }

    public WallpaperEditParam(Bitmap bitmap) {
        this.depthWallpaper = bitmap;
    }
}
