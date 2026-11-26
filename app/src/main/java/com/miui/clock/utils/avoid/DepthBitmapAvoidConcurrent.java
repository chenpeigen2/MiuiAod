package com.miui.clock.utils.avoid;

import android.content.Context;
import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DepthBitmapAvoidConcurrent.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class DepthBitmapAvoidConcurrent {
    public static final Companion Companion = new Companion(null);
    public static final boolean DEBUG_LOG = DepthAvoidEvaluatorDebug.DEBUG_LOG;
    public final Context appContext;
    public volatile WeakReference avoidRectProviderRef;
    public volatile Config config;

    /* compiled from: DepthBitmapAvoidConcurrent.kt */
    @Metadata
    public interface OnReadyListener {
    }

    public DepthBitmapAvoidConcurrent(Context context, DepthAvoidRectProvider avoidRectProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(avoidRectProvider, "avoidRectProvider");
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext != null ? applicationContext : context;
        this.config = new Config(null, null, null, 7, null);
        this.avoidRectProviderRef = new WeakReference(avoidRectProvider);
    }

    /* compiled from: DepthBitmapAvoidConcurrent.kt */
    @Metadata
    public static final class Config {
        public final Bitmap depthBitmap;
        public final Boolean isDepthVideo;
        public final Boolean supportWideColor;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return Intrinsics.areEqual(this.depthBitmap, config.depthBitmap) && Intrinsics.areEqual(this.isDepthVideo, config.isDepthVideo) && Intrinsics.areEqual(this.supportWideColor, config.supportWideColor);
        }

        public int hashCode() {
            Bitmap bitmap = this.depthBitmap;
            int hashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
            Boolean bool = this.isDepthVideo;
            int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.supportWideColor;
            return hashCode2 + (bool2 != null ? bool2.hashCode() : 0);
        }

        public String toString() {
            return "Config(depthBitmap=" + this.depthBitmap + ", isDepthVideo=" + this.isDepthVideo + ", supportWideColor=" + this.supportWideColor + ')';
        }

        public Config(Bitmap bitmap, Boolean bool, Boolean bool2) {
            this.depthBitmap = bitmap;
            this.isDepthVideo = bool;
            this.supportWideColor = bool2;
        }

        public /* synthetic */ Config(Bitmap bitmap, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bitmap, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2);
        }
    }

    /* compiled from: DepthBitmapAvoidConcurrent.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
