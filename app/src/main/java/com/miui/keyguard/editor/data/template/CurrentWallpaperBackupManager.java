package com.miui.keyguard.editor.data.template;

import android.content.Context;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CurrentWallpaperBackupManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CurrentWallpaperBackupManager {
    public final void backup(Context context, TemplateFilePathGenerator filePathGenerator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePathGenerator, "filePathGenerator");
        new LockBackupManager(context, filePathGenerator).backup(true);
        new HomeBackupManager(context, filePathGenerator).backup(false);
    }

    public final void restoreLock(Context context, WallpaperInfo lockWallpaperInfo, TemplateFilePathGenerator filePathGenerator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lockWallpaperInfo, "lockWallpaperInfo");
        Intrinsics.checkNotNullParameter(filePathGenerator, "filePathGenerator");
        new LockRestoreManager(context, lockWallpaperInfo, filePathGenerator).restore(true);
    }

    public final void restoreHome(Context context, WallpaperInfo homeWallpaperInfo, TemplateFilePathGenerator filePathGenerator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(homeWallpaperInfo, "homeWallpaperInfo");
        Intrinsics.checkNotNullParameter(filePathGenerator, "filePathGenerator");
        new HomeRestoreManager(context, homeWallpaperInfo, filePathGenerator).restore(false);
    }
}
