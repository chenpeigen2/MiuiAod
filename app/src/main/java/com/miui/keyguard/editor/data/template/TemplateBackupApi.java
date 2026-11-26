package com.miui.keyguard.editor.data.template;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import miui.app.backup.FullBackupAgent;

/* compiled from: TemplateBackupApi.kt */
@Metadata
/* loaded from: classes2.dex */
public interface TemplateBackupApi {
    public static final Companion Companion = TemplateBackupApi.Companion.$$INSTANCE;

    void backupAllTemplates(FullBackupAgent fullBackupAgent);

    void backupAllTemplatesCompleted();

    void deleteBackupZipFile(String str);

    SystemParams getBackupSettings();

    String getBackupZipFilePathByVersion(int i);

    String getOldBackupZipFilePath();

    void tryRestoreAllTemplates(String str);

    void unzipSettingBackupFile(ParcelFileDescriptor parcelFileDescriptor, String str);

    /* compiled from: TemplateBackupApi.kt */
    @Metadata
    @SourceDebugExtension
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static volatile TemplateBackupApi INSTANCE;

        public final TemplateBackupApi getInstance(Context context) {
            TemplateBackupApi templateBackupApi;
            Intrinsics.checkNotNullParameter(context, "context");
            TemplateBackupApi templateBackupApi2 = INSTANCE;
            if (templateBackupApi2 != null) {
                return templateBackupApi2;
            }
            synchronized (this) {
                templateBackupApi = INSTANCE;
                if (templateBackupApi == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    templateBackupApi = new TemplateBackupApiImpl(applicationContext);
                    INSTANCE = templateBackupApi;
                }
            }
            return templateBackupApi;
        }
    }
}
