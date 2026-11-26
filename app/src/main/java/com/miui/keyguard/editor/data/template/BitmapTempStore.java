package com.miui.keyguard.editor.data.template;

import android.graphics.Bitmap;
import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BitmapTempStore.kt */
@Metadata
/* loaded from: classes2.dex */
public final class BitmapTempStore {
    public static final Companion Companion = new Companion(null);
    public static BitmapTempStore INSTANCE;
    public ConcurrentHashMap dataMap = new ConcurrentHashMap();

    /* compiled from: BitmapTempStore.kt */
    @Metadata
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final BitmapTempStore getInstance() {
            BitmapTempStore bitmapTempStore;
            BitmapTempStore bitmapTempStore2 = BitmapTempStore.INSTANCE;
            if (bitmapTempStore2 != null) {
                return bitmapTempStore2;
            }
            synchronized (this) {
                bitmapTempStore = BitmapTempStore.INSTANCE;
                if (bitmapTempStore == null) {
                    bitmapTempStore = new BitmapTempStore();
                    BitmapTempStore.INSTANCE = bitmapTempStore;
                }
            }
            return bitmapTempStore;
        }
    }

    public final Bitmap getBitmap(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (Bitmap) this.dataMap.get(key);
    }

    public final void putBitmap(String key, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (bitmap != null) {
            this.dataMap.put(key, bitmap);
            return;
        }
        Log.w("BitmapTempStore", "key:" + key + " bitmap is null");
    }

    public final void removeBitmap(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.dataMap.remove(key);
    }

    public final void clear() {
        this.dataMap.clear();
    }
}
