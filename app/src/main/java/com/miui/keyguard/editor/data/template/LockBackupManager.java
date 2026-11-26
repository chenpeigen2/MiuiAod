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
public final class LockBackupManager extends BaseWallpaperBackup {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockBackupManager(Context context, TemplateFilePathGenerator filePathGenerator) {
        super(context, filePathGenerator);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePathGenerator, "filePathGenerator");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // com.miui.keyguard.editor.data.template.BaseWallpaperBackup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void backup(boolean z) {
        String wallpaperType;
        BaseWallpaperBackup baseWallpaperBackup = null;
        wallpaperType = CurrentWallpaperBackupManagerKt.getWallpaperType(WallpaperController.Companion.getInstance(getContext()), z);
        Log.w("Keyguard-Editor-BackupManager", "LockBackupManager::backup: lockWallpaperType is " + wallpaperType);
        if (wallpaperType != null) {
            int hashCode = wallpaperType.hashCode();
            if (hashCode != -905948230) {
                if (hashCode != 100313435) {
                    if (hashCode == 112202875 && wallpaperType.equals("video")) {
                        baseWallpaperBackup = new VideoWallpaperBackup(getContext(), getFilePathGenerator());
                    }
                } else if (wallpaperType.equals("image")) {
                    baseWallpaperBackup = new ImageWallpaperBackup(getContext(), getFilePathGenerator());
                }
            } else if (wallpaperType.equals("sensor")) {
                baseWallpaperBackup = new SensorWallpaperBackup(getContext(), getFilePathGenerator());
            }
            if (baseWallpaperBackup == null) {
                baseWallpaperBackup.backup(z);
                return;
            }
            return;
        }
        KeyguardEditorMiSightUtil.INSTANCE.reportBackupWallpaperNullType();
        baseWallpaperBackup = null;
        if (baseWallpaperBackup == null) {
        }
    }
}
