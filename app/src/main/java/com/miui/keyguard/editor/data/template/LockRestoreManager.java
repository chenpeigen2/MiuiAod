package com.miui.keyguard.editor.data.template;

import android.content.Context;
import android.util.Log;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.utils.KeyguardEditorMiSightUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CurrentWallpaperBackupManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class LockRestoreManager extends BaseWallpaperRestore {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockRestoreManager(Context context, WallpaperInfo wallpaperInfo, TemplateFilePathGenerator filePathGenerator) {
        super(context, wallpaperInfo, filePathGenerator);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wallpaperInfo, "wallpaperInfo");
        Intrinsics.checkNotNullParameter(filePathGenerator, "filePathGenerator");
    }

    public boolean restore(boolean z) {
        Log.w("Keyguard-Editor-BackupManager", "LockRestoreManager::restore: ");
        if (new SensorWallpaperRestore(getContext(), getWallpaperInfo(), getFilePathGenerator()).restore(z) || new VideoWallpaperRestore(getContext(), getWallpaperInfo(), getFilePathGenerator()).restore(z) || new ImageWallpaperRestore(getContext(), getWallpaperInfo(), getFilePathGenerator()).restore(z)) {
            return true;
        }
        KeyguardEditorMiSightUtil.INSTANCE.reportWallpaperRestoreFail("lock", "sensor,video,image", "all lock restore strategies failed");
        return false;
    }
}
