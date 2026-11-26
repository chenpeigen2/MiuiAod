package com.miui.keyguard.editor.data.template;

import android.content.Context;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CurrentWallpaperBackupManager.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class BaseWallpaperRestore {
    public final Context context;
    public final TemplateFilePathGenerator filePathGenerator;
    public final WallpaperInfo wallpaperInfo;

    public BaseWallpaperRestore(Context context, WallpaperInfo wallpaperInfo, TemplateFilePathGenerator filePathGenerator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wallpaperInfo, "wallpaperInfo");
        Intrinsics.checkNotNullParameter(filePathGenerator, "filePathGenerator");
        this.context = context;
        this.wallpaperInfo = wallpaperInfo;
        this.filePathGenerator = filePathGenerator;
    }

    public final Context getContext() {
        return this.context;
    }

    public final WallpaperInfo getWallpaperInfo() {
        return this.wallpaperInfo;
    }

    public final TemplateFilePathGenerator getFilePathGenerator() {
        return this.filePathGenerator;
    }
}
