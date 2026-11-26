package com.miui.keyguard.editor.data.template;

import android.content.Context;
import android.util.Log;
import com.miui.keyguard.editor.data.bean.SensorWallpaperPrams;
import com.miui.keyguard.editor.data.template.TemplateFilePathGenerator;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.keyguard.editor.utils.FileUtil;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CurrentWallpaperBackupManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SensorWallpaperBackup extends BaseWallpaperBackup {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensorWallpaperBackup(Context context, TemplateFilePathGenerator filePathGenerator) {
        super(context, filePathGenerator);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePathGenerator, "filePathGenerator");
    }

    @Override // com.miui.keyguard.editor.data.template.BaseWallpaperBackup
    public void backup(boolean z) {
        String generateTemplateBackupFilePath = getFilePathGenerator().generateTemplateBackupFilePath(TemplateFilePathGenerator.TemplateBackupFileType.WALLPAPER_VIDEO);
        Pair sensorPrams = WallpaperController.Companion.getInstance(getContext()).getSensorPrams(getContext(), z);
        if (sensorPrams == null) {
            Log.w("Keyguard-Editor-BackupManager", "SensorWallpaperBackup::backup: getSensorPrams returned null,isLock = " + z);
            return;
        }
        String str = (String) sensorPrams.getFirst();
        Log.i("Keyguard-Editor-BackupManager", "SensorWallpaperBackup::backup: backup sensor wallpaper,path is " + str + ",videoWallpaperBackupPath is " + generateTemplateBackupFilePath);
        FileUtil.copyFile(str, generateTemplateBackupFilePath);
        String generateTemplateBackupFilePath2 = getFilePathGenerator().generateTemplateBackupFilePath(TemplateFilePathGenerator.TemplateBackupFileType.SENSOR_WALLPAPER_PREVIEW);
        SensorWallpaperPrams sensorWallpaperPrams = (SensorWallpaperPrams) sensorPrams.getSecond();
        Log.i("Keyguard-Editor-BackupManager", "SensorWallpaperBackup::backup: backup sensor wallpaper,thumbnailPath is " + (sensorWallpaperPrams != null ? sensorWallpaperPrams.getThumbnailPath() : null) + ",sensorThumbnailBackupPath is " + generateTemplateBackupFilePath2);
        FileUtil.copyFile(sensorWallpaperPrams != null ? sensorWallpaperPrams.getThumbnailPath() : null, generateTemplateBackupFilePath2);
        String generateTemplateBackupFilePath3 = getFilePathGenerator().generateTemplateBackupFilePath(TemplateFilePathGenerator.TemplateBackupFileType.SENSOR_WALLPAPER_PREVIEW_SMALL_SCREEN);
        Log.i("Keyguard-Editor-BackupManager", "SensorWallpaperBackup::backup: backup sensor wallpaper,smallThumbnailPath is " + (sensorWallpaperPrams != null ? sensorWallpaperPrams.getSmallThumbnailPath() : null) + ",sensorSmallThumbnailBackupPath is " + generateTemplateBackupFilePath3);
        FileUtil.copyFile(sensorWallpaperPrams != null ? sensorWallpaperPrams.getSmallThumbnailPath() : null, generateTemplateBackupFilePath3);
    }
}
