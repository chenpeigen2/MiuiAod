package com.miui.keyguard.editor.data.template;

import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.keyguard.editor.utils.DeviceType;
import kotlin.Metadata;
import miuix.device.DeviceUtils;

/* compiled from: CurrentWallpaperBackupManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CurrentWallpaperBackupManagerKt {
    public static final String getWallpaperType(WallpaperController wallpaperController, boolean z) {
        if (DeviceUtils.isFoldDevice()) {
            return wallpaperController.getWallpaperType(DeviceType.FOLD, z);
        }
        return wallpaperController.getWallpaperType(DeviceType.PHONE, z);
    }
}
