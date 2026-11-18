package com.miui.aod.superwallpaper;

import android.app.WallpaperColors;
import android.os.ParcelFileDescriptor;
import android.service.wallpaper.IWallpaperConnection;
import android.service.wallpaper.IWallpaperEngine;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MiWallpaperConnection.kt */
@Metadata
/* loaded from: classes.dex */
public class MiWallpaperConnection extends IWallpaperConnection.Stub {
    @Override // android.service.wallpaper.IWallpaperConnection
    public void attachEngine(IWallpaperEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // android.service.wallpaper.IWallpaperConnection
    public void engineShown(IWallpaperEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // android.service.wallpaper.IWallpaperConnection
    public void onWallpaperColorsChanged(WallpaperColors wallpaperColors, int i) {
    }

    @Override // android.service.wallpaper.IWallpaperConnection
    public void onLocalWallpaperColorsChanged(android.graphics.RectF rectF, WallpaperColors wallpaperColors, int i) {
    }

    @Override // android.service.wallpaper.IWallpaperConnection
    public ParcelFileDescriptor setWallpaper(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return null;
    }
}
