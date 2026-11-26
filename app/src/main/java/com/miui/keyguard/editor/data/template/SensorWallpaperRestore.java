package com.miui.keyguard.editor.data.template;

import android.content.Context;
import android.util.Log;
import com.miui.keyguard.editor.data.bean.SensorWallpaperPrams;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.data.template.TemplateFilePathGenerator;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.keyguard.editor.utils.BitmapUtil;
import com.miui.keyguard.editor.utils.FileUtil;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CurrentWallpaperBackupManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SensorWallpaperRestore extends BaseWallpaperRestore {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensorWallpaperRestore(Context context, WallpaperInfo wallpaperInfo, TemplateFilePathGenerator filePathGenerator) {
        super(context, wallpaperInfo, filePathGenerator);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wallpaperInfo, "wallpaperInfo");
        Intrinsics.checkNotNullParameter(filePathGenerator, "filePathGenerator");
    }

    public boolean restore(boolean z) {
        if (getWallpaperInfo().getSensorWallpaperPrams() == null) {
            Log.i("Keyguard-Editor-BackupManager", "SensorWallpaperRestore::restore: sensorWallpaperPrams = null,isLock = " + z);
            return false;
        }
        SensorWallpaperPrams sensorWallpaperPrams = getWallpaperInfo().getSensorWallpaperPrams();
        if (sensorWallpaperPrams == null) {
            return false;
        }
        String generateTemplateBackupFilePath = getFilePathGenerator().generateTemplateBackupFilePath(TemplateFilePathGenerator.TemplateBackupFileType.WALLPAPER_VIDEO);
        sensorWallpaperPrams.setThumbnailPath(getFilePathGenerator().generateTemplateBackupFilePath(TemplateFilePathGenerator.TemplateBackupFileType.SENSOR_WALLPAPER_PREVIEW));
        sensorWallpaperPrams.setSmallThumbnailPath(getFilePathGenerator().generateTemplateBackupFilePath(TemplateFilePathGenerator.TemplateBackupFileType.SENSOR_WALLPAPER_PREVIEW_SMALL_SCREEN));
        Log.i("Keyguard-Editor-BackupManager", "SensorWallpaperRestore::restore: sensorWallpaperPrams = " + sensorWallpaperPrams + ",isLock = " + z);
        boolean z2 = FileUtil.isFileExist(generateTemplateBackupFilePath) && new File(generateTemplateBackupFilePath).length() > 0;
        boolean isFileExist = FileUtil.isFileExist(sensorWallpaperPrams.getThumbnailPath());
        boolean isFileExist2 = FileUtil.isFileExist(sensorWallpaperPrams.getSmallThumbnailPath());
        Log.i("Keyguard-Editor-BackupManager", "SensorWallpaperRestore::restore: videoWallpaperExist = " + z2 + ",thumbnailExist = " + isFileExist + ",smallThumbnailExist = " + isFileExist2 + ",isLock = " + z);
        if (!z2 || !isFileExist || !isFileExist2) {
            return false;
        }
        Log.i("Keyguard-Editor-BackupManager", "SensorWallpaperRestore::restore: restore video wallpaper,allFrames = " + sensorWallpaperPrams.getAllFrames() + ",smallFrames = " + sensorWallpaperPrams.getSmallFrames() + ",stiffness = " + sensorWallpaperPrams.getStiffness() + ",magicType = " + getWallpaperInfo().getMagicType() + ",isLock = " + z);
        WallpaperController companion = WallpaperController.Companion.getInstance(getContext());
        Context applicationContext = getContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        BitmapUtil bitmapUtil = BitmapUtil.INSTANCE;
        companion.setMiuiSensorWallpaper(applicationContext, generateTemplateBackupFilePath, bitmapUtil.fromFile(sensorWallpaperPrams.getThumbnailPath(), -1, -1, null), bitmapUtil.fromFile(sensorWallpaperPrams.getSmallThumbnailPath(), -1, -1, null), sensorWallpaperPrams.getAllFrames(), sensorWallpaperPrams.getSmallFrames(), sensorWallpaperPrams.getStiffness(), sensorWallpaperPrams.getDuration(), sensorWallpaperPrams.getFactor(), sensorWallpaperPrams.getAnimType(), getWallpaperInfo().getMagicType(), true, false, true, z);
        FileUtil.delete(generateTemplateBackupFilePath);
        FileUtil.delete(sensorWallpaperPrams.getThumbnailPath());
        FileUtil.delete(sensorWallpaperPrams.getSmallThumbnailPath());
        Log.i("Keyguard-Editor-BackupManager", "SensorWallpaperRestore::restore: restore video wallpaper end,isLock = " + z);
        return true;
    }
}
