package com.miui.keyguard.editor.data.template;

import android.app.WallpaperColors;
import android.content.Context;
import android.util.Log;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.miwallpaper.IMiuiWallpaperManagerCallback;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WallpaperChangedListener.kt */
@Metadata
/* loaded from: classes2.dex */
public final class HomeWallpaperChangedListener extends IMiuiWallpaperManagerCallback.Stub {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "HomeWallpaperChangedListener";
    public static final long TIMEOUT = 5;
    public final Context context;
    public final CountDownLatch countDownLatch;

    public /* synthetic */ HomeWallpaperChangedListener(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public HomeWallpaperChangedListener(Context context) {
        this.context = context;
        this.countDownLatch = new CountDownLatch(1);
    }

    @Override // com.miui.miwallpaper.IMiuiWallpaperManagerCallback
    public void onWallpaperChanged(WallpaperColors wallpaperColors, String str, int i) {
        this.countDownLatch.countDown();
        Log.i(TAG, "onWallpaperChanged home");
    }

    @Override // com.miui.miwallpaper.IMiuiWallpaperManagerCallback
    public void onPartColorComputeComplete(Map map, Map map2, int i) {
        Log.i(TAG, "onPartColorComputeComplete home");
    }

    @Override // com.miui.miwallpaper.IMiuiWallpaperManagerCallback
    public void onWallpaperFirstFrameRendered(int i) {
        Log.i(TAG, "onWallpaperFirstFrameRendered home");
    }

    @Override // com.miui.miwallpaper.IMiuiWallpaperManagerCallback
    public void onDrawFrameEnd() {
        Log.i(TAG, "onDrawFrameEnd home");
    }

    public final void waitWallpaperChanged(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            try {
                this.countDownLatch.await(TIMEOUT, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Log.e(TAG, "await home wallpaper changed interrupted", e);
            }
        }
        WallpaperController.Companion.getInstance(context).unregisterWallpaperChangedListener(this);
    }

    /* compiled from: WallpaperChangedListener.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final HomeWallpaperChangedListener registerHome(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            HomeWallpaperChangedListener homeWallpaperChangedListener = new HomeWallpaperChangedListener(context, null);
            WallpaperController.Companion.getInstance(context).registerWallpaperChangedListener(homeWallpaperChangedListener, 1);
            return homeWallpaperChangedListener;
        }
    }
}
