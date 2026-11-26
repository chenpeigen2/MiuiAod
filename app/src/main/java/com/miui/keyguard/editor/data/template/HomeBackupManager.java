package com.miui.keyguard.editor.data.template;

import android.content.Context;
import android.util.Log;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.keyguard.editor.utils.KeyguardEditorMiSightUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CurrentWallpaperBackupManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class HomeBackupManager extends BaseWallpaperBackup {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeBackupManager(Context context, TemplateFilePathGenerator filePathGenerator) {
        super(context, filePathGenerator);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePathGenerator, "filePathGenerator");
    }

    @Override // com.miui.keyguard.editor.data.template.BaseWallpaperBackup
    public void backup(boolean z) {
        String wallpaperType;
        BaseWallpaperBackup baseWallpaperBackup;
        wallpaperType = CurrentWallpaperBackupManagerKt.getWallpaperType(WallpaperController.Companion.getInstance(getContext()), z);
        Log.w("Keyguard-Editor-BackupManager", "HomeBackupManager::backup: homeWallpaperType is " + wallpaperType);
        if (Intrinsics.areEqual(wallpaperType, "image")) {
            baseWallpaperBackup = new ImageWallpaperBackup(getContext(), getFilePathGenerator());
        } else if (Intrinsics.areEqual(wallpaperType, "video")) {
            baseWallpaperBackup = new VideoWallpaperBackup(getContext(), getFilePathGenerator());
        } else {
            KeyguardEditorMiSightUtil.INSTANCE.reportBackupWallpaperNullType();
            baseWallpaperBackup = null;
        }
        if (baseWallpaperBackup != null) {
            baseWallpaperBackup.backup(z);
        }
    }
}
