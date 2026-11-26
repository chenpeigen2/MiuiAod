package com.miui.keyguard.editor.data.template;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.data.template.TemplateFilePathGenerator;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.keyguard.editor.utils.BitmapUtil;
import com.miui.keyguard.editor.utils.FileUtil;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CurrentWallpaperBackupManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ImageWallpaperRestore extends BaseWallpaperRestore {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageWallpaperRestore(Context context, WallpaperInfo wallpaperInfo, TemplateFilePathGenerator filePathGenerator) {
        super(context, wallpaperInfo, filePathGenerator);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wallpaperInfo, "wallpaperInfo");
        Intrinsics.checkNotNullParameter(filePathGenerator, "filePathGenerator");
    }

    public boolean restore(boolean z) {
        String generateTemplateBackupFilePath;
        if (z) {
            generateTemplateBackupFilePath = getFilePathGenerator().generateTemplateBackupFilePath(TemplateFilePathGenerator.TemplateBackupFileType.WALLPAPER);
        } else {
            generateTemplateBackupFilePath = getFilePathGenerator().generateTemplateBackupFilePath(TemplateFilePathGenerator.TemplateBackupFileType.WALLPAPER_HOME);
        }
        String str = generateTemplateBackupFilePath;
        if (!FileUtil.isFileExist(str)) {
            Log.w("Keyguard-Editor-BackupManager", "ImageWallpaperRestore::restore: path is not exist,path is " + str);
            return false;
        }
        Bitmap fromFile$default = BitmapUtil.INSTANCE.fromFile(str, -1, -1, null);
        if (fromFile$default == null) {
            Log.w("Keyguard-Editor-BackupManager", "ImageWallpaperRestore::restore: wallpaper = null");
            FileUtil.delete(str);
            return false;
        }
        boolean isSupportMatting = TemplateDataUtil.INSTANCE.isSupportMatting(getContext());
        Log.i("Keyguard-Editor-BackupManager", "ImageWallpaperRestore::restore: magicType = " + getWallpaperInfo().getMagicType() + ",isLock = " + z + ",isNeedDark = " + getWallpaperInfo().isNeedDark() + ",enableBlur = " + getWallpaperInfo().getEnableBlur() + ",isSupportMatting = " + isSupportMatting + ",enableDoodle = " + getWallpaperInfo().getEnableDoodle() + ",wallpaper.width = " + fromFile$default.getWidth() + ",wallpaper.height = " + fromFile$default.getHeight());
        WallpaperController.Companion.getInstance(getContext()).applyImageLockWallpaper(fromFile$default, getWallpaperInfo().getMagicType(), z, true, getWallpaperInfo().isNeedDark(), getWallpaperInfo().getEnableBlur(), isSupportMatting, getWallpaperInfo().getEnableDoodle(), new Pair(Integer.valueOf(fromFile$default.getWidth()), Integer.valueOf(fromFile$default.getHeight())), WallpaperApplyParam.Companion.defaultInstance(), false);
        FileUtil.delete(str);
        StringBuilder sb = new StringBuilder();
        sb.append("ImageWallpaperRestore::restore: restore wallpaper end,isLock = ");
        sb.append(z);
        Log.i("Keyguard-Editor-BackupManager", sb.toString());
        return true;
    }
}
