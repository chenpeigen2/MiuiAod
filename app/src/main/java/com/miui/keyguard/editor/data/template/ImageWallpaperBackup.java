package com.miui.keyguard.editor.data.template;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.miui.keyguard.editor.data.template.TemplateFilePathGenerator;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.keyguard.editor.utils.BitmapUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CurrentWallpaperBackupManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ImageWallpaperBackup extends BaseWallpaperBackup {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageWallpaperBackup(Context context, TemplateFilePathGenerator filePathGenerator) {
        super(context, filePathGenerator);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePathGenerator, "filePathGenerator");
    }

    @Override // com.miui.keyguard.editor.data.template.BaseWallpaperBackup
    public void backup(boolean z) {
        String generateTemplateBackupFilePath;
        WallpaperController companion = WallpaperController.Companion.getInstance(getContext());
        Context context = getContext();
        Bitmap lockWallpaperPreview = z ? companion.getLockWallpaperPreview(context) : companion.getHomeWallpaperPreview(context);
        if (z) {
            generateTemplateBackupFilePath = getFilePathGenerator().generateTemplateBackupFilePath(TemplateFilePathGenerator.TemplateBackupFileType.WALLPAPER);
        } else {
            generateTemplateBackupFilePath = getFilePathGenerator().generateTemplateBackupFilePath(TemplateFilePathGenerator.TemplateBackupFileType.WALLPAPER_HOME);
        }
        String str = generateTemplateBackupFilePath;
        if (lockWallpaperPreview != null) {
            Log.i("Keyguard-Editor-BackupManager", "ImageWallpaperBackup::backup: backup wallpaper,isLock is " + z + ",wallpaperBackupPath is " + str);
            BitmapUtil.INSTANCE.toWebp(lockWallpaperPreview, str, false);
            return;
        }
        Log.w("Keyguard-Editor-BackupManager", "ImageWallpaperBackup::backup: backup wallpaper is null,isLock is " + z);
    }
}
