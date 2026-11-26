package com.miui.keyguard.editor.data.template;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CurrentWallpaperBackupManager.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class BaseWallpaperBackup {
    public final Context context;
    public final TemplateFilePathGenerator filePathGenerator;

    public abstract void backup(boolean z);

    public BaseWallpaperBackup(Context context, TemplateFilePathGenerator filePathGenerator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePathGenerator, "filePathGenerator");
        this.context = context;
        this.filePathGenerator = filePathGenerator;
    }

    public final Context getContext() {
        return this.context;
    }

    public final TemplateFilePathGenerator getFilePathGenerator() {
        return this.filePathGenerator;
    }
}
