package com.miui.keyguard.editor.data.template;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.miui.keyguard.editor.data.bean.ExtraInfo;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.data.template.TemplateFilePathGenerator;
import com.miui.keyguard.editor.edit.wallpaper.FashionGalleryHelper;
import com.miui.keyguard.editor.edit.wallpaper.IWallpaperController;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.keyguard.editor.utils.BitmapUtil;
import com.miui.keyguard.editor.utils.FileUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CurrentWallpaperBackupManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class VideoWallpaperRestore extends BaseWallpaperRestore {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoWallpaperRestore(Context context, WallpaperInfo wallpaperInfo, TemplateFilePathGenerator filePathGenerator) {
        super(context, wallpaperInfo, filePathGenerator);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wallpaperInfo, "wallpaperInfo");
        Intrinsics.checkNotNullParameter(filePathGenerator, "filePathGenerator");
    }

    public boolean restore(boolean z) {
        String generateTemplateBackupFilePath;
        String generateTemplateBackupFilePath2;
        String generateCurrentTemplateFilePath;
        WallpaperController companion = WallpaperController.Companion.getInstance(getContext());
        if (z) {
            generateTemplateBackupFilePath = getFilePathGenerator().generateTemplateBackupFilePath(TemplateFilePathGenerator.TemplateBackupFileType.WALLPAPER_VIDEO);
        } else {
            generateTemplateBackupFilePath = getFilePathGenerator().generateTemplateBackupFilePath(TemplateFilePathGenerator.TemplateBackupFileType.WALLPAPER_HOME_VIDEO);
        }
        if (z) {
            generateTemplateBackupFilePath2 = getFilePathGenerator().generateTemplateBackupFilePath(TemplateFilePathGenerator.TemplateBackupFileType.WALLPAPER);
        } else {
            generateTemplateBackupFilePath2 = getFilePathGenerator().generateTemplateBackupFilePath(TemplateFilePathGenerator.TemplateBackupFileType.WALLPAPER_HOME);
        }
        String str = generateTemplateBackupFilePath2;
        if (z) {
            generateCurrentTemplateFilePath = getFilePathGenerator().generateCurrentTemplateFilePath(TemplateFilePathGenerator.TemplateFileType.WALLPAPER);
        } else {
            generateCurrentTemplateFilePath = getFilePathGenerator().generateCurrentTemplateFilePath(TemplateFilePathGenerator.TemplateFileType.WALLPAPER_HOME);
        }
        boolean isFileExist = FileUtil.isFileExist(generateCurrentTemplateFilePath);
        boolean isFileExist2 = FileUtil.isFileExist(str);
        boolean isFileExist3 = FileUtil.isFileExist(generateTemplateBackupFilePath);
        if (!isFileExist3 || (!isFileExist2 && !isFileExist)) {
            Log.i("Keyguard-Editor-BackupManager", "VideoWallpaperRestore::restore: wallpaper exist " + isFileExist + ",wallpaper backup exist " + isFileExist2 + ",video wallpaper backup exist " + isFileExist3 + ",isLock is " + z + ",wallpaperPath is " + str + ",videoWallpaperPath is " + generateTemplateBackupFilePath);
            FileUtil.delete(generateTemplateBackupFilePath);
            return false;
        }
        Bitmap fromFile$default = BitmapUtil.INSTANCE.fromFile(isFileExist2 ? str : generateCurrentTemplateFilePath, -1, -1, null);
        if (fromFile$default == null) {
            Log.w("Keyguard-Editor-BackupManager", "VideoWallpaperRestore::restore: previewBitmap = null,isLock = " + z);
            FileUtil.delete(generateTemplateBackupFilePath);
            return false;
        }
        Log.w("Keyguard-Editor-BackupManager", "VideoWallpaperRestore::restore:videoWallpaperPath = " + generateTemplateBackupFilePath + ",previewBitmap = " + fromFile$default + ",magicType = " + getWallpaperInfo().getMagicType() + ",isLock = " + z);
        FashionGalleryHelper fashionGalleryHelper = FashionGalleryHelper.INSTANCE;
        Context context = getContext();
        ExtraInfo extraInfo = getWallpaperInfo().getExtraInfo();
        IWallpaperController.DefaultImpls.applyVideoWallpaper$default(companion, generateTemplateBackupFilePath, fromFile$default, getWallpaperInfo().getMagicType(), false, z, false, false, false, fashionGalleryHelper.isLoop(context, z, extraInfo != null ? extraInfo.getLoopType() : null) ? 1 : getWallpaperInfo().getEnableDoodle(), getWallpaperInfo().isSupportFullScreenAod(), 224, null);
        FileUtil.delete(generateTemplateBackupFilePath);
        FileUtil.delete(str);
        Log.i("Keyguard-Editor-BackupManager", "VideoWallpaperRestore::restore: restore video wallpaper end,isLock = " + z);
        return true;
    }
}
