package com.miui.keyguard.shortcuts.callback;

import android.app.WallpaperColors;
import com.miui.miwallpaper.IMiuiWallpaperManagerCallback;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MiuiWallpaperCallbackWrapper.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MiuiWallpaperCallbackWrapper extends IMiuiWallpaperManagerCallback.Stub {
    public WallpaperCallback weakChangeCallback;

    /* compiled from: MiuiWallpaperCallbackWrapper.kt */
    @Metadata
    public interface WallpaperCallback {

        /* compiled from: MiuiWallpaperCallbackWrapper.kt */
        @Metadata
        public static final class DefaultImpls {
        }

        void onWallpaperChanged(WallpaperColors wallpaperColors, String str, int i);
    }

    @Override // com.miui.miwallpaper.IMiuiWallpaperManagerCallback
    public void onDrawFrameEnd() {
    }

    @Override // com.miui.miwallpaper.IMiuiWallpaperManagerCallback
    public void onPartColorComputeComplete(Map map, Map map2, int i) {
    }

    @Override // com.miui.miwallpaper.IMiuiWallpaperManagerCallback
    public void onWallpaperFirstFrameRendered(int i) {
    }

    @Override // com.miui.miwallpaper.IMiuiWallpaperManagerCallback
    public void onWallpaperChanged(WallpaperColors wallpaperColors, String type, int i) {
        Intrinsics.checkNotNullParameter(wallpaperColors, "wallpaperColors");
        Intrinsics.checkNotNullParameter(type, "type");
        WallpaperCallback wallpaperCallback = this.weakChangeCallback;
        if (wallpaperCallback != null) {
            wallpaperCallback.onWallpaperChanged(wallpaperColors, type, i);
        }
    }

    public final void setCallback(WallpaperCallback wallpaperCallback) {
        this.weakChangeCallback = wallpaperCallback;
    }
}
