package com.miui.keyguard.editor.utils.segment;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.miui.keyguard.editor.utils.BitmapUtil;
import java.io.File;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageSegmentCache.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ImageSegmentCache {
    public static final Companion Companion = new Companion(null);
    public File cacheDir;
    public final Context context;

    public ImageSegmentCache(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final CacheInfo get(String fileId) {
        Intrinsics.checkNotNullParameter(fileId, "fileId");
        if (this.cacheDir == null) {
            this.cacheDir = new File(this.context.getFilesDir(), "segment");
        }
        File file = this.cacheDir;
        Log.i("ImageSegmentCache", "cacheDir " + (file != null ? file.getAbsolutePath() : null));
        File file2 = this.cacheDir;
        Boolean valueOf = file2 != null ? Boolean.valueOf(file2.exists()) : null;
        Intrinsics.checkNotNull(valueOf);
        if (!valueOf.booleanValue()) {
            return null;
        }
        File file3 = new File(this.cacheDir, fileId);
        Log.i("ImageSegmentCache", "fileDir " + file3.getAbsolutePath());
        if (!file3.exists()) {
            return null;
        }
        return new CacheInfo(BitmapUtil.INSTANCE.fromFile(new File(file3, fileId + ".webp").getAbsolutePath(), -1, -1, null));
    }

    public final void store(Bitmap bitmap, String fileId) {
        Intrinsics.checkNotNullParameter(fileId, "fileId");
        Log.i("ImageSegmentCache", "store bitmap=" + bitmap + " ,fileId=" + fileId);
        if (this.cacheDir == null) {
            this.cacheDir = new File(this.context.getFilesDir(), "segment");
        }
        if (bitmap != null) {
            File file = new File(this.cacheDir, fileId);
            file.mkdir();
            BitmapUtil bitmapUtil = BitmapUtil.INSTANCE;
            String absolutePath = new File(file, fileId + ".webp").getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            bitmapUtil.toWebp(bitmap, absolutePath, false);
        }
    }

    /* compiled from: ImageSegmentCache.kt */
    @Metadata
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final File getCacheDir(Context context) {
            return new File(context.getFilesDir(), "segment");
        }

        public final void clearCache(Context context) {
            if (context != null) {
                FilesKt.deleteRecursively(ImageSegmentCache.Companion.getCacheDir(context));
            }
        }
    }
}
