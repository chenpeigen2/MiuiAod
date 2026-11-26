package com.miui.keyguard.editor.data.template;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WallpaperSource.kt */
@Metadata
/* loaded from: classes2.dex */
public final class WallpaperSource {
    public final Bitmap homeWallpaper;
    public final Bitmap lockWallpaper;
    public Bitmap sensorLargeWallpaper;
    public Bitmap sensorSmallWallpaper;
    public final LockWallpaperSource source;
    public Bitmap videoDeepSubject;
    public final Bitmap wallpaperForPickColor;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WallpaperSource)) {
            return false;
        }
        WallpaperSource wallpaperSource = (WallpaperSource) obj;
        return Intrinsics.areEqual(this.lockWallpaper, wallpaperSource.lockWallpaper) && Intrinsics.areEqual(this.homeWallpaper, wallpaperSource.homeWallpaper) && Intrinsics.areEqual(this.wallpaperForPickColor, wallpaperSource.wallpaperForPickColor) && this.source == wallpaperSource.source;
    }

    public int hashCode() {
        Bitmap bitmap = this.lockWallpaper;
        int hashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Bitmap bitmap2 = this.homeWallpaper;
        int hashCode2 = (hashCode + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
        Bitmap bitmap3 = this.wallpaperForPickColor;
        return ((hashCode2 + (bitmap3 != null ? bitmap3.hashCode() : 0)) * 31) + this.source.hashCode();
    }

    public String toString() {
        return "WallpaperSource(lockWallpaper=" + this.lockWallpaper + ", homeWallpaper=" + this.homeWallpaper + ", wallpaperForPickColor=" + this.wallpaperForPickColor + ", source=" + this.source + ")";
    }

    public WallpaperSource(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, LockWallpaperSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.lockWallpaper = bitmap;
        this.homeWallpaper = bitmap2;
        this.wallpaperForPickColor = bitmap3;
        this.source = source;
    }

    public final Bitmap getLockWallpaper() {
        return this.lockWallpaper;
    }

    public final Bitmap getHomeWallpaper() {
        return this.homeWallpaper;
    }

    public final Bitmap getWallpaperForPickColor() {
        return this.wallpaperForPickColor;
    }

    public final LockWallpaperSource getSource() {
        return this.source;
    }

    public final Bitmap getVideoDeepSubject() {
        return this.videoDeepSubject;
    }

    public final void setVideoDeepSubject(Bitmap bitmap) {
        this.videoDeepSubject = bitmap;
    }

    public final Bitmap getSensorLargeWallpaper() {
        return this.sensorLargeWallpaper;
    }

    public final void setSensorLargeWallpaper(Bitmap bitmap) {
        this.sensorLargeWallpaper = bitmap;
    }

    public final Bitmap getSensorSmallWallpaper() {
        return this.sensorSmallWallpaper;
    }

    public final void setSensorSmallWallpaper(Bitmap bitmap) {
        this.sensorSmallWallpaper = bitmap;
    }
}
