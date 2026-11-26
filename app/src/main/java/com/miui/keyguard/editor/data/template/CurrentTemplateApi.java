package com.miui.keyguard.editor.data.template;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.data.bean.ExtraInfo;
import com.miui.keyguard.editor.data.bean.HomeConfig;
import com.miui.keyguard.editor.data.bean.MagicType;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.data.bean.WallpaperWhich;
import com.miui.keyguard.editor.edit.color.picker.ColorPickerCache;
import com.miui.keyguard.editor.edit.wallpaper.FashionGalleryHelper;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.Wallpaper;
import com.miui.keyguard.editor.utils.task.Task;
import java.util.concurrent.CountDownLatch;
import java.util.function.Consumer;
import java.util.function.Supplier;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CurrentTemplateApi.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CurrentTemplateApi {
    public static final Companion Companion = new Companion(null);
    public static boolean isGalleryContentRequesting;
    public final Context applicationContext;
    public final Context context;
    public volatile CommonConfig currentTemplateConfig;
    public WallpaperSource currentWallpaperSource;
    public final Lazy dataApi$delegate;

    public CurrentTemplateApi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.dataApi$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.data.template.CurrentTemplateApi$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TemplateApi dataApi_delegate$lambda$0;
                dataApi_delegate$lambda$0 = CurrentTemplateApi.dataApi_delegate$lambda$0(CurrentTemplateApi.this);
                return dataApi_delegate$lambda$0;
            }
        });
        this.applicationContext = context.getApplicationContext();
    }

    /* compiled from: CurrentTemplateApi.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final boolean isGalleryContentRequesting() {
            return CurrentTemplateApi.isGalleryContentRequesting;
        }
    }

    public static final TemplateApi dataApi_delegate$lambda$0(CurrentTemplateApi currentTemplateApi) {
        return TemplateApi.Companion.getInstance(currentTemplateApi.context);
    }

    public final TemplateApi getDataApi() {
        return (TemplateApi) this.dataApi$delegate.getValue();
    }

    public static /* synthetic */ CommonConfig requireCurrentTemplate$default(CurrentTemplateApi currentTemplateApi, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "wallpaper_for_screenshot";
        }
        return currentTemplateApi.requireCurrentTemplate(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x009d, code lost:
    
        if (r6.isSensorWallpaper((r4 == null || (r4 = r4.getHomeInfo()) == null || (r4 = r4.getWallpaperInfo()) == null) ? null : r4.getResourceType()) != false) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CommonConfig requireCurrentTemplate(final String target) {
        boolean z;
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        HomeConfig homeInfo;
        WallpaperInfo wallpaperInfo2;
        CommonConfig commonConfig;
        CommonConfig commonConfig2;
        WallpaperSource wallpaperSource;
        Bitmap lockWallpaper = null;
        HomeConfig homeInfo2 = null;
        TemplateConfig lockscreenInfo2;
        WallpaperInfo wallpaperInfo3 = null;
        CommonConfig commonConfig3;
        TemplateConfig lockscreenInfo3;
        WallpaperInfo wallpaperInfo4;
        HomeConfig homeInfo3;
        WallpaperInfo wallpaperInfo5;
        HomeConfig homeInfo4;
        WallpaperInfo wallpaperInfo6;
        TemplateConfig lockscreenInfo4;
        WallpaperInfo wallpaperInfo7;
        TemplateConfig lockscreenInfo5;
        WallpaperInfo wallpaperInfo8;
        TemplateConfig lockscreenInfo6;
        WallpaperInfo wallpaperInfo9;
        Intrinsics.checkNotNullParameter(target, "target");
        Log.i("Keyguard-Editor-CurrentTemplateApi", " start requireCurrentTemplate target=" + target);
        boolean z2 = true;
        isGalleryContentRequesting = true;
        int tryClearLocalInvalidWallpaper = getDataApi().tryClearLocalInvalidWallpaper();
        this.currentTemplateConfig = getDataApi().requireLockScreenInfoBySettings();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        Task.run(new Runnable() { // from class: com.miui.keyguard.editor.data.template.CurrentTemplateApi$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CurrentTemplateApi.requireCurrentTemplate$lambda$1(CurrentTemplateApi.this, target, countDownLatch);
            }
        });
        this.currentWallpaperSource = getDataApi().requireLockScreenWallpaper(this.currentTemplateConfig, tryClearLocalInvalidWallpaper);
        try { countDownLatch.await(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        requestGalleryContent();
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isFold()) {
            Wallpaper.Companion companion = Wallpaper.Companion;
            CommonConfig commonConfig4 = this.currentTemplateConfig;
            if (companion.isSensorWallpaper((commonConfig4 == null || (lockscreenInfo6 = commonConfig4.getLockscreenInfo()) == null || (wallpaperInfo9 = lockscreenInfo6.getWallpaperInfo()) == null) ? null : wallpaperInfo9.getResourceType())) {
                z = true;
                if (deviceUtil.isFold()) {
                    Wallpaper.Companion companion2 = Wallpaper.Companion;
                    CommonConfig commonConfig5 = this.currentTemplateConfig;
                }
                z2 = false;
                if (!z) {
                    CommonConfig commonConfig6 = this.currentTemplateConfig;
                    if (commonConfig6 != null && (lockscreenInfo5 = commonConfig6.getLockscreenInfo()) != null && (wallpaperInfo8 = lockscreenInfo5.getWallpaperInfo()) != null) {
                        WallpaperSource wallpaperSource2 = this.currentWallpaperSource;
                        wallpaperInfo8.setCurrentWallpaper(wallpaperSource2 != null ? wallpaperSource2.getSensorLargeWallpaper() : null);
                    }
                    CommonConfig commonConfig7 = this.currentTemplateConfig;
                    if (commonConfig7 != null && (lockscreenInfo4 = commonConfig7.getLockscreenInfo()) != null && (wallpaperInfo7 = lockscreenInfo4.getWallpaperInfo()) != null) {
                        WallpaperSource wallpaperSource3 = this.currentWallpaperSource;
                        wallpaperInfo7.setCurrentSmallSensorWallpaper(wallpaperSource3 != null ? wallpaperSource3.getSensorSmallWallpaper() : null);
                    }
                } else {
                    CommonConfig commonConfig8 = this.currentTemplateConfig;
                    if (commonConfig8 != null && (lockscreenInfo = commonConfig8.getLockscreenInfo()) != null && (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) != null) {
                        WallpaperSource wallpaperSource4 = this.currentWallpaperSource;
                        wallpaperInfo.setCurrentWallpaper(wallpaperSource4 != null ? wallpaperSource4.getLockWallpaper() : null);
                    }
                }
                if (!z2) {
                    CommonConfig commonConfig9 = this.currentTemplateConfig;
                    if (commonConfig9 != null && (homeInfo4 = commonConfig9.getHomeInfo()) != null && (wallpaperInfo6 = homeInfo4.getWallpaperInfo()) != null) {
                        WallpaperSource wallpaperSource5 = this.currentWallpaperSource;
                        wallpaperInfo6.setCurrentWallpaper(wallpaperSource5 != null ? wallpaperSource5.getSensorLargeWallpaper() : null);
                    }
                    CommonConfig commonConfig10 = this.currentTemplateConfig;
                    if (commonConfig10 != null && (homeInfo3 = commonConfig10.getHomeInfo()) != null && (wallpaperInfo5 = homeInfo3.getWallpaperInfo()) != null) {
                        WallpaperSource wallpaperSource6 = this.currentWallpaperSource;
                        wallpaperInfo5.setCurrentSmallSensorWallpaper(wallpaperSource6 != null ? wallpaperSource6.getSensorSmallWallpaper() : null);
                    }
                } else {
                    CommonConfig commonConfig11 = this.currentTemplateConfig;
                    if (commonConfig11 != null && (homeInfo = commonConfig11.getHomeInfo()) != null && (wallpaperInfo2 = homeInfo.getWallpaperInfo()) != null) {
                        WallpaperSource wallpaperSource7 = this.currentWallpaperSource;
                        wallpaperInfo2.setCurrentWallpaper(wallpaperSource7 != null ? wallpaperSource7.getHomeWallpaper() : null);
                    }
                }
                if (MagicType.INSTANCE.isDepthVideo(Integer.valueOf(WallpaperController.Companion.getInstance(this.context).getCurrentMagicType(WallpaperWhich.LockWhich.INSTANCE.getWhich())))) {
                    WallpaperSource wallpaperSource8 = this.currentWallpaperSource;
                    if ((wallpaperSource8 != null ? wallpaperSource8.getVideoDeepSubject() : null) != null && (commonConfig3 = this.currentTemplateConfig) != null && (lockscreenInfo3 = commonConfig3.getLockscreenInfo()) != null && (wallpaperInfo4 = lockscreenInfo3.getWallpaperInfo()) != null) {
                        WallpaperSource wallpaperSource9 = this.currentWallpaperSource;
                        wallpaperInfo4.setSubjectBitmap(wallpaperSource9 != null ? wallpaperSource9.getVideoDeepSubject() : null);
                    }
                }
                commonConfig = this.currentTemplateConfig;
                if (commonConfig != null && (lockscreenInfo2 = commonConfig.getLockscreenInfo()) != null && (wallpaperInfo3 = lockscreenInfo2.getWallpaperInfo()) != null) {
                    WallpaperSource wallpaperSource10 = this.currentWallpaperSource;
                    wallpaperInfo3.setCurrentLockWallpaperSource(wallpaperSource10 == null ? wallpaperSource10.getSource() : null);
                }
                commonConfig2 = this.currentTemplateConfig;
                if (commonConfig2 != null && (homeInfo2 = commonConfig2.getHomeInfo()) != null) {
                    homeInfo2.setCurrentLockWallpaperSource(LockWallpaperSource.MIUI_WALLPAPER_MANAGER);
                }
                BitmapTempStore companion3 = BitmapTempStore.Companion.getInstance();
                wallpaperSource = this.currentWallpaperSource;
                if (wallpaperSource != null || (lockWallpaper = wallpaperSource.getWallpaperForPickColor()) == null) {
                    WallpaperSource wallpaperSource11 = this.currentWallpaperSource;
                    lockWallpaper = wallpaperSource11 == null ? wallpaperSource11.getLockWallpaper() : null;
                }
                companion3.putBitmap("wallpaper_for_pick_color", lockWallpaper);
                this.currentWallpaperSource = null;
                ColorPickerCache.INSTANCE.clearMyColorData();
                return this.currentTemplateConfig;
            }
        }
        z = false;
        if (deviceUtil.isFold()) {
        }
        z2 = false;
        if (!z) {
        }
        if (!z2) {
        }
        if (MagicType.INSTANCE.isDepthVideo(Integer.valueOf(WallpaperController.Companion.getInstance(this.context).getCurrentMagicType(WallpaperWhich.LockWhich.INSTANCE.getWhich())))) {
        }
        commonConfig = this.currentTemplateConfig;
        if (commonConfig != null) {
            WallpaperSource wallpaperSource102 = this.currentWallpaperSource;
            wallpaperInfo3.setCurrentLockWallpaperSource(wallpaperSource102 == null ? wallpaperSource102.getSource() : null);
        }
        commonConfig2 = this.currentTemplateConfig;
        if (commonConfig2 != null) {
            homeInfo2.setCurrentLockWallpaperSource(LockWallpaperSource.MIUI_WALLPAPER_MANAGER);
        }
        BitmapTempStore companion32 = BitmapTempStore.Companion.getInstance();
        wallpaperSource = this.currentWallpaperSource;
        if (wallpaperSource != null) {
        }
        WallpaperSource wallpaperSource112 = this.currentWallpaperSource;
        if (wallpaperSource112 == null) {
        }
        companion32.putBitmap("wallpaper_for_pick_color", lockWallpaper);
        this.currentWallpaperSource = null;
        ColorPickerCache.INSTANCE.clearMyColorData();
        return this.currentTemplateConfig;
    }

    public static final void requireCurrentTemplate$lambda$1(CurrentTemplateApi currentTemplateApi, String str, CountDownLatch countDownLatch) {
        TemplateConfig lockscreenInfo;
        TemplateApi dataApi = currentTemplateApi.getDataApi();
        CommonConfig commonConfig = currentTemplateApi.currentTemplateConfig;
        dataApi.requireOriginWallpaperForScreenshot((commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null) ? null : lockscreenInfo.getWallpaperInfo(), str);
        countDownLatch.countDown();
    }

    public final void requestGalleryContent() {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        ExtraInfo extraInfo;
        HomeConfig homeInfo;
        WallpaperInfo wallpaperInfo2;
        TemplateConfig lockscreenInfo2;
        WallpaperInfo wallpaperInfo3 = null;
        Log.i("Keyguard-Editor-CurrentTemplateApi", "start requestGalleryContent.");
        CommonConfig commonConfig = this.currentTemplateConfig;
        Integer num = null;
        final String resourceType = (commonConfig == null || (lockscreenInfo2 = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo3 = lockscreenInfo2.getWallpaperInfo()) == null) ? null : wallpaperInfo3.getResourceType();
        CommonConfig commonConfig2 = this.currentTemplateConfig;
        final String resourceType2 = (commonConfig2 == null || (homeInfo = commonConfig2.getHomeInfo()) == null || (wallpaperInfo2 = homeInfo.getWallpaperInfo()) == null) ? null : wallpaperInfo2.getResourceType();
        CommonConfig commonConfig3 = this.currentTemplateConfig;
        if (commonConfig3 != null && (lockscreenInfo = commonConfig3.getLockscreenInfo()) != null && (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) != null && (extraInfo = wallpaperInfo.getExtraInfo()) != null) {
            num = extraInfo.getLoopType();
        }
        final Integer numFinal = num;
        Task.create(new Supplier() { // from class: com.miui.keyguard.editor.data.template.CurrentTemplateApi$$ExternalSyntheticLambda2
            @Override // java.util.function.Supplier
            public final Object get() {
                Pair requestGalleryContent$lambda$2;
                requestGalleryContent$lambda$2 = CurrentTemplateApi.requestGalleryContent$lambda$2(CurrentTemplateApi.this, resourceType, numFinal, resourceType2);
                return requestGalleryContent$lambda$2;
            }
        }).post(new Consumer() { // from class: com.miui.keyguard.editor.data.template.CurrentTemplateApi$$ExternalSyntheticLambda3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                CurrentTemplateApi.requestGalleryContent$lambda$3(resourceType, resourceType2, CurrentTemplateApi.this, (Pair) obj);
            }
        });
    }

    public static final Pair requestGalleryContent$lambda$2(CurrentTemplateApi currentTemplateApi, String str, Integer num, String str2) {
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            try {
                FashionGalleryHelper fashionGalleryHelper = FashionGalleryHelper.INSTANCE;
                Context applicationContext = currentTemplateApi.applicationContext;
                Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                String lockGalleryJson = fashionGalleryHelper.getLockGalleryJson(applicationContext, str, num);
                Context applicationContext2 = currentTemplateApi.applicationContext;
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
                return new Pair(lockGalleryJson, fashionGalleryHelper.getDeskGalleryJson(applicationContext2, str2, num));
            } catch (Exception e) {
                Log.e("Keyguard-Editor-CurrentTemplateApi", "requestGalleryContent", e);
                Log.i("Keyguard-Editor-CurrentTemplateApi", "requestGalleryContent used " + (SystemClock.uptimeMillis() - uptimeMillis) + "ms.");
                return null;
            }
        } finally {
            Log.i("Keyguard-Editor-CurrentTemplateApi", "requestGalleryContent used " + (SystemClock.uptimeMillis() - uptimeMillis) + "ms.");
        }
    }

    public static final void requestGalleryContent$lambda$3(String str, String str2, CurrentTemplateApi currentTemplateApi, Pair pair) {
        HomeConfig homeInfo;
        WallpaperInfo wallpaperInfo;
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo2;
        Log.i("Keyguard-Editor-CurrentTemplateApi", "requestGalleryContentCompleted: lockResourceType = " + str + ", deskResourceType = " + str2 + ", \ngalleryContent = " + pair);
        CommonConfig commonConfig = currentTemplateApi.currentTemplateConfig;
        if (commonConfig != null && (lockscreenInfo = commonConfig.getLockscreenInfo()) != null && (wallpaperInfo2 = lockscreenInfo.getWallpaperInfo()) != null) {
            wallpaperInfo2.setGalleryContent(pair != null ? (String) pair.getFirst() : null);
        }
        CommonConfig commonConfig2 = currentTemplateApi.currentTemplateConfig;
        if (commonConfig2 != null && (homeInfo = commonConfig2.getHomeInfo()) != null && (wallpaperInfo = homeInfo.getWallpaperInfo()) != null) {
            wallpaperInfo.setGalleryContent(pair != null ? (String) pair.getSecond() : null);
        }
        isGalleryContentRequesting = false;
    }
}
