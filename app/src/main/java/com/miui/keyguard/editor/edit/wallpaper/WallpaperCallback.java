package com.miui.keyguard.editor.edit.wallpaper;

import android.graphics.Bitmap;
import kotlin.Metadata;

/* compiled from: GestureManager.kt */
@Metadata
/* loaded from: classes2.dex */
public interface WallpaperCallback {

    /* compiled from: GestureManager.kt */
    @Metadata
    public static final class DefaultImpls {
        public static void checkNeedRemoveBackground(WallpaperCallback wallpaperCallback) {
        }
    }

    void checkNeedRemoveBackground();

    void onFirstBindWallpaper(Bitmap bitmap);

    void onGestureWallpaperEnd(Bitmap bitmap);
}
