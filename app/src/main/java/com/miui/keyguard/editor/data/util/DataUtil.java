package com.miui.keyguard.editor.data.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.miui.keyguard.editor.data.bean.ClockInfo;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.data.bean.LargeScreenHierarchyEnable;
import com.miui.keyguard.editor.data.bean.MagicType;
import com.miui.keyguard.editor.data.bean.PresetTemplateConfig;
import com.miui.keyguard.editor.data.bean.ScreenshotSource;
import com.miui.keyguard.editor.data.bean.SignatureInfo;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.data.bean.TemplateHistoryConfig;
import com.miui.keyguard.editor.data.bean.TemplateItemConfig;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.data.preset.FilterColor;
import com.miui.keyguard.editor.data.template.StatusRecord;
import com.miui.keyguard.editor.data.template.TemplateApi;
import com.miui.keyguard.editor.data.template.TemplateApiImpl;
import com.miui.keyguard.editor.data.template.TemplateChangeRecorder;
import com.miui.keyguard.editor.data.template.TemplateDataUtil;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.DualClockManager;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataUtil.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DataUtil {
    public static final DataUtil INSTANCE = new DataUtil();

    public final PresetTemplateConfig getPresetTemplateForScreenshot(Context context, PresetTemplateConfig presetTemplate, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(presetTemplate, "presetTemplate");
        TemplateItemConfig bindItemConfig = presetTemplate.getBindItemConfig();
        if (bindItemConfig == null) {
            Log.w("Keyguard-Editor-DataUtil", "refreshScreenshotDataForPreset: config = null.");
            return null;
        }
        PresetTemplateConfig preloadPresetTemplate = TemplateApiImpl.Companion.preloadPresetTemplate(context, bindItemConfig, null, i, i2, presetTemplate.getHideFlag());
        bindItemConfig.setReqWidth(i);
        bindItemConfig.setReqHeight(i2);
        presetTemplate.setLoadCompleted(true);
        presetTemplate.setBindItemConfig(bindItemConfig);
        return preloadPresetTemplate;
    }

    public final Bitmap getHistoryScreenshotImage(Context context, TemplateHistoryConfig history, int i, int i2) {
        String smallScreenshotUri;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(history, "history");
        TemplateApi companion = TemplateApi.Companion.getInstance(context);
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPhone()) {
            smallScreenshotUri = history.getSmallScreenshotUri();
        } else if (deviceUtil.isJ18()) {
            if (deviceUtil.isLargeDisplay(context)) {
                smallScreenshotUri = history.getLargePortraitScreenshotUri();
            } else {
                smallScreenshotUri = history.getSmallScreenshotUri();
            }
        } else if (deviceUtil.isFold()) {
            if (deviceUtil.isLargeDisplay(context)) {
                if (deviceUtil.isDisplayLandScape(context)) {
                    smallScreenshotUri = history.getLargeLandscapeScreenshotUri();
                } else {
                    smallScreenshotUri = history.getLargePortraitScreenshotUri();
                }
            } else {
                smallScreenshotUri = history.getSmallScreenshotUri();
            }
        } else if (deviceUtil.isPad()) {
            if (deviceUtil.isDisplayLandScape(context)) {
                smallScreenshotUri = history.getLargeLandscapeScreenshotUri();
            } else {
                smallScreenshotUri = history.getLargePortraitScreenshotUri();
            }
        } else {
            smallScreenshotUri = history.getSmallScreenshotUri();
        }
        return companion.getLosslessTemplateBitmap(smallScreenshotUri, false, i, i2);
    }

    public final Bitmap getHistoryHomeScreenshotImage(Context context, TemplateHistoryConfig history, int i, int i2) {
        String smallWallpaperScreenshotUri;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(history, "history");
        TemplateApi companion = TemplateApi.Companion.getInstance(context);
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPhone()) {
            smallWallpaperScreenshotUri = history.getSmallWallpaperScreenshotUri();
        } else if (deviceUtil.isJ18()) {
            if (deviceUtil.isLargeDisplay(context)) {
                smallWallpaperScreenshotUri = history.getLargePortWallpaperScreenshotUri();
            } else {
                smallWallpaperScreenshotUri = history.getSmallWallpaperScreenshotUri();
            }
        } else if (deviceUtil.isFold()) {
            if (deviceUtil.isLargeDisplay(context)) {
                if (deviceUtil.isDisplayLandScape(context)) {
                    smallWallpaperScreenshotUri = history.getLargeLandWallpaperScreenshotUri();
                } else {
                    smallWallpaperScreenshotUri = history.getLargePortWallpaperScreenshotUri();
                }
            } else {
                smallWallpaperScreenshotUri = history.getSmallWallpaperScreenshotUri();
            }
        } else if (deviceUtil.isPad()) {
            if (deviceUtil.isDisplayLandScape(context)) {
                smallWallpaperScreenshotUri = history.getLargeLandWallpaperScreenshotUri();
            } else {
                smallWallpaperScreenshotUri = history.getLargePortWallpaperScreenshotUri();
            }
        } else {
            smallWallpaperScreenshotUri = history.getSmallWallpaperScreenshotUri();
        }
        return companion.getLosslessTemplateBitmap(smallWallpaperScreenshotUri, false, i, i2);
    }

    public final CommonConfig getHistoryCommonConfig(Context context, TemplateHistoryConfig history) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(history, "history");
        return TemplateDataUtil.getTemplateConfig(context, history.getConfigUri(), false, history.getHideFlag());
    }

    public final boolean checkPresetScreenshot(Context context, ScreenshotSource screenshotSource) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenshotSource, "screenshotSource");
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        return deviceUtil.isPhone() ? screenshotSource.getSmallScreenshot() == null : deviceUtil.isJ18() ? screenshotSource.getSmallScreenshot() == null || screenshotSource.getLargePortraitScreenshot() == null : deviceUtil.isFold() ? screenshotSource.getSmallScreenshot() == null || screenshotSource.getLargePortraitScreenshot() == null || screenshotSource.getLargeLandscapeScreenshot() == null : deviceUtil.isPad() ? screenshotSource.getLargePortraitScreenshot() == null || screenshotSource.getLargeLandscapeScreenshot() == null : screenshotSource.getSmallScreenshot() == null;
    }

    public final boolean checkHistoryScreenshotUri(String str, String str2, String str3) {
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        return deviceUtil.isPhone() ? str == null || str.length() == 0 : deviceUtil.isJ18() ? str == null || str.length() == 0 || str2 == null || str2.length() == 0 : deviceUtil.isFold() ? str == null || str.length() == 0 || str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0 : deviceUtil.isPad() ? str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0 : str == null || str.length() == 0;
    }

    public final void resetWallpaperInfoMagicType(WallpaperInfo wallpaperInfo, WallpaperInfo wallpaperInfo2, Context context) {
        LargeScreenHierarchyEnable largeScreenHierarchyEnable;
        int magicType;
        TemplateChangeRecorder templateChangeRecorder;
        TemplateChangeRecorder templateChangeRecorder2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (wallpaperInfo == null || wallpaperInfo2 == null || (largeScreenHierarchyEnable = wallpaperInfo.getLargeScreenHierarchyEnable()) == null || !MagicType.INSTANCE.isDepth(Integer.valueOf(wallpaperInfo.getMagicType()))) {
            return;
        }
        int magicType2 = wallpaperInfo.getMagicType();
        boolean isDualClockAvailable = DualClockManager.isDualClockAvailable(context);
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (!deviceUtil.isPhone()) {
            if (deviceUtil.isFold()) {
                boolean isLargeDisplay = deviceUtil.isLargeDisplay(context);
                boolean isDisplayLandScape = deviceUtil.isDisplayLandScape(context);
                if (isLargeDisplay) {
                    if (isDisplayLandScape) {
                        if (isDualClockAvailable) {
                            if (largeScreenHierarchyEnable.getLargeScreenLandHierarchyEnableInDualClock()) {
                                magicType = wallpaperInfo.getMagicType();
                                magicType2 = magicType;
                            }
                            magicType2 = 0;
                        } else {
                            if (largeScreenHierarchyEnable.getLargeScreenLandHierarchyEnable()) {
                                magicType = wallpaperInfo.getMagicType();
                                magicType2 = magicType;
                            }
                            magicType2 = 0;
                        }
                    } else if (isDualClockAvailable) {
                        if (largeScreenHierarchyEnable.getLargeScreenPortHierarchyEnableInDualClock()) {
                            magicType = wallpaperInfo.getMagicType();
                            magicType2 = magicType;
                        }
                        magicType2 = 0;
                    } else {
                        if (largeScreenHierarchyEnable.getLargeScreenPortHierarchyEnable()) {
                            magicType = wallpaperInfo.getMagicType();
                            magicType2 = magicType;
                        }
                        magicType2 = 0;
                    }
                } else if (isDualClockAvailable) {
                    if (largeScreenHierarchyEnable.getSmallScreenHierarchyEnableInDualClock()) {
                        magicType = wallpaperInfo.getMagicType();
                        magicType2 = magicType;
                    } else {
                        EditorActivityViewModel viewModel = EditorActivityViewModel.Companion.getViewModel(context);
                        if (viewModel != null && (templateChangeRecorder = viewModel.getTemplateChangeRecorder()) != null) {
                            templateChangeRecorder.putLastStatusRecord(1, new StatusRecord(null, Integer.valueOf(wallpaperInfo.getMagicType()), null, 5, null));
                        }
                        magicType2 = 0;
                    }
                } else {
                    if (largeScreenHierarchyEnable.getSmallScreenHierarchyEnable()) {
                        magicType = wallpaperInfo.getMagicType();
                        magicType2 = magicType;
                    }
                    magicType2 = 0;
                }
            }
            Log.i("Keyguard-Editor-DataUtil", "template wallpaper magicType reset to " + magicType2);
            wallpaperInfo2.updateMagicType(magicType2);
        }
        if (isDualClockAvailable) {
            if (largeScreenHierarchyEnable.getSmallScreenHierarchyEnableInDualClock()) {
                magicType = wallpaperInfo.getMagicType();
                magicType2 = magicType;
            } else {
                EditorActivityViewModel viewModel2 = EditorActivityViewModel.Companion.getViewModel(context);
                if (viewModel2 != null && (templateChangeRecorder2 = viewModel2.getTemplateChangeRecorder()) != null) {
                    templateChangeRecorder2.putLastStatusRecord(1, new StatusRecord(null, Integer.valueOf(wallpaperInfo.getMagicType()), null, 5, null));
                }
                magicType2 = 0;
            }
        }
        Log.i("Keyguard-Editor-DataUtil", "template wallpaper magicType reset to " + magicType2);
        wallpaperInfo2.updateMagicType(magicType2);
    }

    public static /* synthetic */ FilterColor[] copyFilterColorArray$default(DataUtil dataUtil, FilterColor[] filterColorArr, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            set = new HashSet();
        }
        return dataUtil.copyFilterColorArray(filterColorArr, set);
    }

    public final FilterColor[] copyFilterColorArray(FilterColor[] source, Set disableColor) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(disableColor, "disableColor");
        int length = source.length;
        FilterColor[] filterColorArr = new FilterColor[length];
        for (int i = 0; i < length; i++) {
            FilterColor copy$default = FilterColor.copy$default(source[i], 0, 0, 0, 0, 0, false, false, 127, null);
            if (disableColor.contains(Integer.valueOf(copy$default.getColorId()))) {
                copy$default.setSupportSelect(false);
            }
            Unit unit = Unit.INSTANCE;
            filterColorArr[i] = copy$default;
        }
        return filterColorArr;
    }

    public final void updateClockInfoWhenBlurOff(TemplateConfig lockscreenInfo) {
        Intrinsics.checkNotNullParameter(lockscreenInfo, "lockscreenInfo");
        ClockInfo clockInfo = lockscreenInfo.getClockInfo();
        if (clockInfo != null && (clockInfo.getClockEffect() == 1 || clockInfo.getClockEffect() == 2)) {
            clockInfo.setPrimaryColor(clockInfo.getBlendColor());
            clockInfo.setSecondaryColor(clockInfo.getSecondaryBlendColor());
        }
        SignatureInfo signatureInfo = lockscreenInfo.getSignatureInfo();
        if (signatureInfo != null && (signatureInfo.getClockEffect() == 1 || signatureInfo.getClockEffect() == 2)) {
            signatureInfo.setPrimaryColor(signatureInfo.getBlendColor());
        }
        ClockInfo clockInfo2 = lockscreenInfo.getClockInfo();
        if (clockInfo2 != null) {
            clockInfo2.setClockEffect(0);
        }
        SignatureInfo signatureInfo2 = lockscreenInfo.getSignatureInfo();
        if (signatureInfo2 != null) {
            signatureInfo2.setClockEffect(0);
        }
    }
}
