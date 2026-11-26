package com.miui.keyguard.editor.settings;

import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import com.miui.keyguard.editor.data.bean.ClockInfo;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.data.bean.HomeConfig;
import com.miui.keyguard.editor.data.bean.SignatureInfo;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.data.bean.TemplateHistoryConfig;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.data.template.CurrentTemplateApi;
import com.miui.keyguard.editor.data.template.TemplateApi;
import com.miui.keyguard.editor.data.template.TemplateApiImpl;
import com.miui.keyguard.editor.data.template.TemplateDataUtil;
import com.miui.keyguard.editor.data.template.WallpaperInfoType;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.keyguard.editor.utils.GsonSingletonKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;

/* compiled from: SettingsTemplatesProviderManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SettingsTemplatesProviderManager {
    public static final SettingsTemplatesProviderManager INSTANCE = new SettingsTemplatesProviderManager();
    public static volatile boolean isApplying;

    public final boolean isApplying() {
        return isApplying;
    }

    public final void setApplying(boolean z) {
        isApplying = z;
    }

    public final CommonConfig getHistoryConfig(Context context, Bundle bundle) {
        String str;
        if (context == null) {
            return null;
        }
        if (bundle == null || (str = bundle.getString("configUri")) == null) {
            str = "";
        }
        return TemplateDataUtil.getTemplateConfig(context, str, false, bundle != null ? bundle.getInt("hideFlag") : 0);
    }

    public final void refreshCurrentTemplateInKeyEditor(Context context) {
        Log.d("SettingsTemplatesProviderManager", "CALL_REFRESH_CURRENT_TEMPLATE start");
        if (context != null) {
            (new CurrentTemplateApi(context)).requireCurrentTemplate("wallpaper_for_screenshot");
        }
        Log.d("SettingsTemplatesProviderManager", "CALL_REFRESH_CURRENT_TEMPLATE start");
    }

    public final void deleteHistory(Context context, Bundle bundle, Bundle result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Log.d("SettingsTemplatesProviderManager", "CALL_DELETE_HISTORY_TEMPLATE start");
        if (context != null) {
            long j = bundle != null ? bundle.getLong("entityId") : 0L;
            TemplateApi.Companion companion = TemplateApi.Companion;
            TemplateHistoryConfig historyTemplate = companion.getInstance(context).getHistoryTemplate(j);
            if (historyTemplate != null) {
                result.putBoolean("resultDeleteTemplate", companion.getInstance(context).deleteHistoryTemplate(historyTemplate, false, true));
            }
        }
    }

    public final void applyCurrentTemplate(Context context, Bundle bundle, Bundle result) {
        String str;
        TemplateConfig lockscreenInfo;
        SignatureInfo signatureInfo;
        TemplateConfig lockscreenInfo2;
        ClockInfo clockInfo;
        TemplateConfig lockscreenInfo3;
        ClockInfo clockInfo2;
        HomeConfig homeInfo;
        TemplateConfig lockscreenInfo4;
        String string;
        Intrinsics.checkNotNullParameter(result, "result");
        Log.d("SettingsTemplatesProviderManager", "CALL_APPLY_CURRENT_TEMPLATE start");
        if (context != null) {
            isApplying = true;
            String str2 = "";
            if (bundle == null || (str = bundle.getString("configUri")) == null) {
                str = "";
            }
            if (Intrinsics.areEqual(str, "@MINE") && (string = Settings.Secure.getString(context.getContentResolver(), "constant_template_editor_info")) != null) {
                str2 = string;
            }
            if (StringsKt.isBlank(str2)) {
                Log.e("SettingsTemplatesProviderManager", "Empty settings template info");
                result.putBoolean("resultApplyCurrentTemplate", false);
                isApplying = false;
                return;
            }
            try {
                Object fromJson = GsonSingletonKt.getGSON_SINGLETON().fromJson(str2, (Class) CommonConfig.class);
                CommonConfig commonConfig = (CommonConfig) fromJson;
                WallpaperInfo wallpaperInfo = commonConfig.getLockscreenInfo().getWallpaperInfo();
                if (wallpaperInfo != null) {
                    wallpaperInfo.setInfoType(WallpaperInfoType.LOCK_WALLPAPER);
                }
                WallpaperInfo wallpaperInfo2 = commonConfig.getHomeInfo().getWallpaperInfo();
                if (wallpaperInfo2 != null) {
                    wallpaperInfo2.setInfoType(WallpaperInfoType.HOME_WALLPAPER);
                }
                CommonConfig commonConfig2 = (CommonConfig) fromJson;
                TemplateApi companion = TemplateApi.Companion.getInstance(context);
                Integer num = null;
                WallpaperInfo wallpaperInfo3 = (commonConfig2 == null || (lockscreenInfo4 = commonConfig2.getLockscreenInfo()) == null) ? null : lockscreenInfo4.getWallpaperInfo();
                WallpaperInfo wallpaperInfo4 = (commonConfig2 == null || (homeInfo = commonConfig2.getHomeInfo()) == null) ? null : homeInfo.getWallpaperInfo();
                WallpaperController.Companion companion2 = WallpaperController.Companion;
                String templateId = (commonConfig2 == null || (lockscreenInfo3 = commonConfig2.getLockscreenInfo()) == null || (clockInfo2 = lockscreenInfo3.getClockInfo()) == null) ? null : clockInfo2.getTemplateId();
                Integer valueOf = (commonConfig2 == null || (lockscreenInfo2 = commonConfig2.getLockscreenInfo()) == null || (clockInfo = lockscreenInfo2.getClockInfo()) == null) ? null : Integer.valueOf(clockInfo.getStyle());
                if (commonConfig2 != null && (lockscreenInfo = commonConfig2.getLockscreenInfo()) != null && (signatureInfo = lockscreenInfo.getSignatureInfo()) != null) {
                    num = Integer.valueOf(signatureInfo.getAlignment());
                }
                companion.reapplyCurrentWallpaper(wallpaperInfo3, wallpaperInfo4, companion2.getPickWallpaperColorInfo(templateId, valueOf, num));
                Log.d("SettingsTemplatesProviderManager", "CALL_APPLY_CURRENT_TEMPLATE end");
                result.putBoolean("resultApplyCurrentTemplate", true);
                isApplying = false;
            } catch (Exception e) {
                result.putBoolean("resultApplyCurrentTemplate", false);
                Log.e("SettingsTemplatesProviderManager", "Failed to parse template config", e);
                isApplying = false;
            }
        }
    }

    @lombok.SneakyThrows
    public final void applyHistoryTemplate(Context context, Bundle bundle, Bundle result) {
        Object runBlocking$default;
        Intrinsics.checkNotNullParameter(result, "result");
        Log.d("SettingsTemplatesProviderManager", "CALL_APPLY_HISTORY_TEMPLATE start, waitFlush=" + TemplateApiImpl.Companion.isWaitingFlush());
        if (context != null) {
            isApplying = true;
            runBlocking$default = BuildersKt.runBlocking(null, new SettingsTemplatesProviderManager$applyHistoryTemplate$1$1(bundle, context, result, null));
        }
    }
}
