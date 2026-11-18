package com.miui.aod.template;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableKt;
import com.google.gson.Gson;
import com.miui.aod.AODApplication;
import com.miui.aod.R;
import com.miui.aod.Utils;
import com.miui.aod.category.CategoryConstants;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.data.bean.WallpaperWhich;
import com.miui.keyguard.editor.data.template.LockWallpaperSource;
import com.miui.keyguard.editor.data.template.TemplateFilePathGenerator;
import com.miui.keyguard.editor.data.template.WallpaperSource;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.keyguard.editor.utils.BitmapUtil;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.task.Task;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CurrentTemplateApi.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class CurrentTemplateApi {
    public final Context context;
    public volatile TemplateConfig currentTemplateConfig;
    public WallpaperSource currentWallpaperSource;
    public boolean enableGetCurrentLockWallpaperFromWM;
    public final TemplateFilePathGenerator filePathGenerator;
    public CountDownLatch latch;
    public final Lazy requireLockScreenInfoFromSettings$delegate;
    public final Lazy requireLockScreenWallpaper$delegate;

    public CurrentTemplateApi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.filePathGenerator = new TemplateFilePathGenerator(context);
        this.enableGetCurrentLockWallpaperFromWM = true;
        this.requireLockScreenInfoFromSettings$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.aod.template.CurrentTemplateApi$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Runnable requireLockScreenInfoFromSettings_delegate$lambda$1;
                requireLockScreenInfoFromSettings_delegate$lambda$1 = CurrentTemplateApi.requireLockScreenInfoFromSettings_delegate$lambda$1(CurrentTemplateApi.this);
                return requireLockScreenInfoFromSettings_delegate$lambda$1;
            }
        });
        this.requireLockScreenWallpaper$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.aod.template.CurrentTemplateApi$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Runnable requireLockScreenWallpaper_delegate$lambda$3;
                requireLockScreenWallpaper_delegate$lambda$3 = CurrentTemplateApi.requireLockScreenWallpaper_delegate$lambda$3(CurrentTemplateApi.this);
                return requireLockScreenWallpaper_delegate$lambda$3;
            }
        });
    }

    public final Runnable getRequireLockScreenInfoFromSettings() {
        return (Runnable) this.requireLockScreenInfoFromSettings$delegate.getValue();
    }

    public static final Runnable requireLockScreenInfoFromSettings_delegate$lambda$1(final CurrentTemplateApi currentTemplateApi) {
        return new Runnable() { // from class: com.miui.aod.template.CurrentTemplateApi$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                CurrentTemplateApi.requireLockScreenInfoFromSettings_delegate$lambda$1$lambda$0(currentTemplateApi);
            }
        };
    }

    public static final void requireLockScreenInfoFromSettings_delegate$lambda$1$lambda$0(CurrentTemplateApi currentTemplateApi) {
        try {
            currentTemplateApi.currentTemplateConfig = currentTemplateApi.requireTemplateConfig();
        } finally {
            CountDownLatch countDownLatch = currentTemplateApi.latch;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    public final Runnable getRequireLockScreenWallpaper() {
        return (Runnable) this.requireLockScreenWallpaper$delegate.getValue();
    }

    public static final Runnable requireLockScreenWallpaper_delegate$lambda$3(final CurrentTemplateApi currentTemplateApi) {
        return new Runnable() { // from class: com.miui.aod.template.CurrentTemplateApi$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                CurrentTemplateApi.requireLockScreenWallpaper_delegate$lambda$3$lambda$2(currentTemplateApi);
            }
        };
    }

    public static final void requireLockScreenWallpaper_delegate$lambda$3$lambda$2(CurrentTemplateApi currentTemplateApi) {
        try {
            currentTemplateApi.currentWallpaperSource = currentTemplateApi.requireLockScreenWallpaper();
        } finally {
            CountDownLatch countDownLatch = currentTemplateApi.latch;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    @lombok.SneakyThrows
    public final TemplateConfig requireCurrentTemplate() {
        WallpaperInfo wallpaperInfo;
        WallpaperInfo wallpaperInfo2;
        WallpaperInfo wallpaperInfo3;
        this.latch = new CountDownLatch(2);
        Task.run(getRequireLockScreenInfoFromSettings());
        Task.run(getRequireLockScreenWallpaper());
        CountDownLatch countDownLatch = this.latch;
        if (countDownLatch != null) {
            countDownLatch.await();
        }
        TemplateConfig templateConfig = this.currentTemplateConfig;
        if (templateConfig != null && (wallpaperInfo3 = templateConfig.getWallpaperInfo()) != null) {
            WallpaperSource wallpaperSource = this.currentWallpaperSource;
            wallpaperInfo3.setCurrentWallpaper(wallpaperSource != null ? wallpaperSource.getLockWallpaper() : null);
        }
        TemplateConfig templateConfig2 = this.currentTemplateConfig;
        if (templateConfig2 != null && (wallpaperInfo2 = templateConfig2.getWallpaperInfo()) != null) {
            WallpaperSource wallpaperSource2 = this.currentWallpaperSource;
            wallpaperInfo2.setCurrentSmallSensorWallpaper(wallpaperSource2 != null ? wallpaperSource2.getLockWallpaper() : null);
        }
        TemplateConfig templateConfig3 = this.currentTemplateConfig;
        if (templateConfig3 != null && (wallpaperInfo = templateConfig3.getWallpaperInfo()) != null) {
            WallpaperSource wallpaperSource3 = this.currentWallpaperSource;
            wallpaperInfo.setCurrentLockWallpaperSource(wallpaperSource3 != null ? wallpaperSource3.getSource() : null);
        }
        this.currentWallpaperSource = null;
        Log.d("CurrentTemplateApi", "requireCurrentTemplate:currentTemplateConfig=" + this.currentTemplateConfig);
        return this.currentTemplateConfig;
    }

    public final TemplateConfig requireTemplateConfig() {
        TemplateConfig currentLockScreenInfo = getCurrentLockScreenInfo();
        try {
            WallpaperInfo wallpaperInfo = currentLockScreenInfo != null ? currentLockScreenInfo.getWallpaperInfo() : null;
            String cropSubject = wallpaperInfo != null ? wallpaperInfo.getCropSubject() : null;
            Log.d("CurrentTemplateApi", "path=" + cropSubject);
            if (currentLockScreenInfo != null && (wallpaperInfo = currentLockScreenInfo.getWallpaperInfo()) != null) {
                wallpaperInfo.setSubjectBitmap(BitmapUtil.INSTANCE.fromFile(cropSubject, -1, -1, null));
            }
        } catch (Exception e) {
            Log.d("CurrentTemplateApi", "copy subject: failed=" + e.getMessage());
        }
        return currentLockScreenInfo;
    }

    public final TemplateConfig getCurrentTemplateConfig() {
        String currentTemplateInfo = Utils.getCurrentTemplateInfo();
        if (TextUtils.isEmpty(currentTemplateInfo)) {
            currentTemplateInfo = null;
        }
        if (currentTemplateInfo == null) {
            Log.d("CurrentTemplateApi", "get current lock screen info is null");
            return null;
        }
        Gson gson = new Gson();
        if (DeviceUtil.INSTANCE.isVersionOs3(this.context)) {
            CommonConfig commonConfig = (CommonConfig) gson.fromJson(currentTemplateInfo, CommonConfig.class);
            if (commonConfig != null) {
                return commonConfig.getLockscreenInfo();
            }
            return null;
        }
        return (TemplateConfig) gson.fromJson(currentTemplateInfo, TemplateConfig.class);
    }

    public final TemplateConfig getCurrentLockScreenInfo() {
        TemplateConfig currentTemplateConfig = getCurrentTemplateConfig();
        if ((currentTemplateConfig != null ? currentTemplateConfig.getWallpaperInfo() : null) != null) {
            WallpaperInfo wallpaperInfo = currentTemplateConfig.getWallpaperInfo();
            if (wallpaperInfo != null) {
                WallpaperController.Companion companion = WallpaperController.Companion;
                Context sInstance = AODApplication.sInstance;
                Intrinsics.checkNotNullExpressionValue(sInstance, "sInstance");
                wallpaperInfo.setMagicType(companion.getInstance(sInstance).getCurrentMagicType(WallpaperWhich.LockWhich.INSTANCE.getWhich()));
            }
            if (wallpaperInfo != null) {
                WallpaperController.Companion companion2 = WallpaperController.Companion;
                Context sInstance2 = AODApplication.sInstance;
                Intrinsics.checkNotNullExpressionValue(sInstance2, "sInstance");
                wallpaperInfo.setEnableBlur(companion2.getInstance(sInstance2).getCurBlurStatus().booleanValue());
            }
        }
        Log.d("CurrentTemplateApi", "getCurrentLockScreenInfo:currentTemplateConfig=" + currentTemplateConfig);
        return currentTemplateConfig;
    }

    public final WallpaperSource requireLockScreenWallpaper() {
        try {
            Bitmap currentLockWallpaper = getCurrentLockWallpaper();
            return new WallpaperSource(currentLockWallpaper, null, currentLockWallpaper, LockWallpaperSource.MIUI_WALLPAPER_MANAGER);
        } catch (Exception e) {
            Log.e("CurrentTemplateApi", "requireLockScreenWallpaper failed: " + e);
            return null;
        }
    }

    public final Bitmap getCurrentLockWallpaper() {
        try {
            if (isThirdPartyTheme()) {
                Bitmap currentOriginalLockWallpaperInternal = getCurrentOriginalLockWallpaperInternal();
                return currentOriginalLockWallpaperInternal == null ? getCurrentLockWallpaperPreview() : currentOriginalLockWallpaperInternal;
            }
            if (isThirdPartyWallpaper()) {
                return getPlaceholderWallpaper();
            }
            return getCurrentLockWallpaperPreview();
        } catch (Exception unused) {
            return null;
        }
    }

    public final Bitmap getPlaceholderWallpaper() {
        Drawable drawable = ContextCompat.getDrawable(this.context, R.drawable.kg_wallpaper_invalid_placeholder);
        if (drawable != null) {
            return DrawableKt.toBitmapOrNull(drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), null);
        }
        return null;
    }

    public final boolean isThirdPartyWallpaper() {
        return !WallpaperController.Companion.getInstance(this.context).isMiuiWallpaperComponentUsing(WallpaperWhich.LockWhich.INSTANCE.getWhich());
    }

    public final boolean isThirdPartyTheme() {
        return Intrinsics.areEqual(WallpaperController.Companion.getInstance(this.context).getLockWallpaperType(), CategoryConstants.CATEGORY_MAML);
    }

    public final Bitmap getCurrentOriginalLockWallpaperInternal() {
        try {
            return BitmapUtil.INSTANCE.fromFile(this.filePathGenerator.generateCurrentTemplateFilePath(TemplateFilePathGenerator.TemplateFileType.WALLPAPER), -1, -1, null);
        } catch (Exception e) {
            Log.e("CurrentTemplateApi", "getCurrentWallpaperSource: " + e);
            return null;
        }
    }

    public final Bitmap getCurrentLockWallpaperPreview() {
        return WallpaperController.Companion.getInstance(this.context).getLockWallpaperPreview(this.context);
    }
}
