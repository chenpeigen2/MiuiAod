package com.miui.aod.analy;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.collection.ArrayMap;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.miui.aod.AODApplication;
import com.miui.aod.R;
import com.miui.aod.Utils;
import com.miui.aod.category.BigTimeCategoryInfo;
import com.miui.aod.category.CategoryConstants;
import com.miui.aod.category.CategoryFactory;
import com.miui.aod.category.FlipLinkageClockCategoryInfo;
import com.miui.aod.common.BackgroundThread;
import com.miui.aod.common.StyleInfo;
import com.miui.aod.db.HistoryProviderHelper;
import com.miui.aod.flip.AODTinyMiuiClockView;
import com.miui.aod.flip.FlipLinkageStyleClockView;
import com.miui.aod.widget.AODSettings;
import com.miui.aod.widget.notification.NotificationStyleManager;
import com.miui.clock.tiny.model.TinyClockBean;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.tencent.mmkv.MMKV;
import com.xiaomi.onetrack.api.am;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class AnalyticManager {
    public static boolean DEBUG = true;
    public static volatile AnalyticManager sInstance;
    public final Context mContext;
    public boolean sAodVisible = false;
    public long mAodVisibleStartTime = -1;
    public final MMKV mAodVisibleEventSp = MMKV.mmkvWithID("aod_visible_event", 2);

    public static AnalyticManager getInstance(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = AODApplication.sInstance;
        }
        if (sInstance == null) {
            synchronized (AnalyticManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AnalyticManager(applicationContext);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public AnalyticManager(Context context) {
        this.mContext = context;
    }

    public void trackAodEnableState() {
        int i = Settings.Secure.getInt(this.mContext.getContentResolver(), "doze_always_on", 0);
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("state_value", Integer.valueOf(i));
        arrayMap.put("state_value_user_set", Integer.valueOf(Utils.aodModeStateUserSet(this.mContext)));
        trackEvent("aod_mode", arrayMap);
        if (i == 1) {
            trackEvent("aod_mode_on", null);
        }
    }

    public void trackAodModeStateSwitch() {
        BackgroundThread.post(new Runnable() { // from class: com.miui.aod.analy.AnalyticManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AnalyticManager.m207$r8$lambda$x0AlKeKISZdEm1bo4LMo857vA(AnalyticManager.this);
            }
        });
    }

    /* renamed from: $r8$lambda$x0AlKeKISZdEm1bo4-LMo85-7vA, reason: not valid java name */
    public static /* synthetic */ void m207$r8$lambda$x0AlKeKISZdEm1bo4LMo857vA(AnalyticManager analyticManager) {
        int i = Settings.Secure.getInt(analyticManager.mContext.getContentResolver(), "doze_always_on", 0);
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("state_value", Integer.valueOf(i));
        analyticManager.trackEvent("aod_mode_switch", arrayMap);
    }

    public void trackNewAodModeStateSwitch() {
        BackgroundThread.post(new Runnable() { // from class: com.miui.aod.analy.AnalyticManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AnalyticManager.$r8$lambda$L1TexMdOdtMlZ_cr3U6SvjvYXKU(AnalyticManager.this);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$L1TexMdOdtMlZ_cr3U6SvjvYXKU(AnalyticManager analyticManager) {
        analyticManager.getClass();
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("after_set_status", analyticManager.getAodModeString());
        arrayMap.put(am.af, "348.2.2.1.36509");
        analyticManager.trackEvent("set", arrayMap);
    }

    public void trackNewAodState() {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("aod_on_status", getAodModeString());
        if (Utils.isAodEnable(this.mContext)) {
            if (Utils.isSupportFsAod()) {
                arrayMap.put("aod_style_mode", getFullAodStyleString());
                if (Utils.isFsAodSameToLock(this.mContext)) {
                    arrayMap.put("aod_notification_status", getFullAodNotifiStateString());
                }
            }
            arrayMap.put("batterysaver_aod_off", getBatterySaverModeString());
            if (DeviceUtil.INSTANCE.isPad()) {
                arrayMap.put("charging_aod_off", getChargingAodOff());
                BigTimeCategoryInfo padCategoryInfo = getPadCategoryInfo();
                String[] padAodSettingStateString = getPadAodSettingStateString(padCategoryInfo);
                arrayMap.put("used_aod_style", getPadUsedAodStyleString(padCategoryInfo));
                arrayMap.put("aod_notification_status", padAodSettingStateString[0]);
                arrayMap.put("aod_energy_status", padAodSettingStateString[1]);
                arrayMap.put("aod_date_status", padAodSettingStateString[2]);
                arrayMap.put("lunar_calendar_status", padAodSettingStateString[3]);
            } else {
                arrayMap.put("used_aod_style", getUsedAodStyleString());
                arrayMap.put("aod_off_time", getAodShowModeString());
            }
        }
        if (DeviceUtil.INSTANCE.isPad()) {
            arrayMap.put(am.af, "348.2.2.1.41260");
        } else {
            arrayMap.put(am.af, "348.2.2.1.36508");
        }
        trackEvent(am.M, arrayMap);
    }

    public void trackPadAodModeStateSwitch(final String str, final boolean z) {
        BackgroundThread.post(new Runnable() { // from class: com.miui.aod.analy.AnalyticManager$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                AnalyticManager.$r8$lambda$2mCWP5qn0KD7ObHVPUcxoWnj4N4(AnalyticManager.this, z, str);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$2mCWP5qn0KD7ObHVPUcxoWnj4N4(AnalyticManager analyticManager, boolean z, String str) {
        ArrayMap arrayMap;
        analyticManager.getClass();
        arrayMap = new ArrayMap();
        if (z) {
            arrayMap.put("after_set_status", "开");
        } else {
            arrayMap.put("after_set_status", "关");
        }
        str.getClass();
        switch (str) {
            case "aod_notification_status":
                arrayMap.put("switch_name", "显示通知");
                break;
            case "charging_aod_off":
                arrayMap.put("switch_name", "充电时始终显示");
                break;
            case "aod_on_status":
                arrayMap.put("switch_name", "息屏开关");
                break;
            case "lunar_calendar_status":
                arrayMap.put("switch_name", "显示农历");
                break;
            case "aod_date_status":
                arrayMap.put("switch_name", "显示日期");
                break;
            case "aod_energy_status":
                arrayMap.put("switch_name", "显示电量");
                break;
            case "batterysaver_aod_off":
                arrayMap.put("switch_name", "省电模式开关");
                break;
            default:
                arrayMap.put("switch_name", "未知");
                break;
        }
        arrayMap.put(am.af, "348.2.2.1.41298");
        analyticManager.trackEvent("click", arrayMap);
    }

    public final String getAodModeString() {
        return Settings.Secure.getInt(this.mContext.getContentResolver(), "doze_always_on", 0) == 1 ? "开" : "关";
    }

    public final String getFullAodStyleString() {
        return Settings.Secure.getInt(this.mContext.getContentResolver(), "full_screen_aod_on", 0) == 1 ? "和锁屏一致" : "自定义";
    }

    public final String getAodShowModeString() {
        int i = Settings.Secure.getInt(this.mContext.getContentResolver(), "aod_show_style", Utils.getDefaultShowStyle(this.mContext));
        if (i == 0) {
            return "显示10秒";
        }
        if (i == 1) {
            return "定时显示";
        }
        if (i == 2) {
            return "始终显示";
        }
        if (i == 3) {
            return "智能显示";
        }
        return "";
    }

    public final String getUsedAodStyleString() {
        if (Utils.isFsAodSameToLock(this.mContext)) {
            return "和锁屏一致";
        }
        String aodUsingCategoryName = Utils.getAodUsingCategoryName(this.mContext);
        aodUsingCategoryName.getClass();
        switch (aodUsingCategoryName) {
            case "text_style":
                return "个性签名";
            case "paint_vertical":
            case "linear_timetext":
            case "smart_cover":
            case "sun":
                return "数字时钟";
            case "image_bg_selector":
                return "相册自定义";
            case "oneline":
                return "精选图案";
            case "animate_clock_panel":
                return "表盘时钟-波点";
            case "clock_panel":
                return "表盘时钟-标准";
            case "Flip_Linkage":
            case "Linkage":
                return "联动息屏";
            case "maml":
                return "三方主题";
            case "scope":
                return "万花筒";
            default:
                return "";
        }
    }

    public final String getBatterySaverModeString() {
        return Settings.Secure.getInt(this.mContext.getContentResolver(), "permit_disable_aod_in_power_save_mode", 1) == 1 ? "开" : "关";
    }

    public final String getFullAodNotifiStateString() {
        return Settings.Secure.getInt(this.mContext.getContentResolver(), "full_screen_aod_notification", 1) == 1 ? "开" : "关";
    }

    public final String getChargingAodOff() {
        if (Utils.getShowStyle(this.mContext) == 2) {
            return "开";
        }
        return "关";
    }

    public final BigTimeCategoryInfo getPadCategoryInfo() {
        return (BigTimeCategoryInfo) new Gson().fromJson(Utils.getAodUsingCategoryParam(this.mContext, CategoryConstants.CATEGORY_BIG_TIME), BigTimeCategoryInfo.class);
    }

    public final String getPadUsedAodStyleString(BigTimeCategoryInfo bigTimeCategoryInfo) {
        return bigTimeCategoryInfo.getTitle();
    }

    public final String[] getPadAodSettingStateString(BigTimeCategoryInfo bigTimeCategoryInfo) {
        if (bigTimeCategoryInfo == null || bigTimeCategoryInfo.getLabel() == null) {
            return new String[]{"开", "开", "开", "关"};
        }
        return new String[]{bigTimeCategoryInfo.isNotificationSwitchOn() ? "开" : "关", bigTimeCategoryInfo.isBatterySwitchOn() ? "开" : "关", bigTimeCategoryInfo.isDateAndTimeSwitchOn() ? "开" : "关", bigTimeCategoryInfo.isLunarSwitchOn(this.mContext) ? "开" : "关"};
    }

    public void trackAodModeUserSetStateSwitch() {
        BackgroundThread.post(new Runnable() { // from class: com.miui.aod.analy.AnalyticManager$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                AnalyticManager.$r8$lambda$WyI8iG00EmHQsWarG8HWdQo5OEY(AnalyticManager.this);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$WyI8iG00EmHQsWarG8HWdQo5OEY(AnalyticManager analyticManager) {
        int aodModeStateUserSet = Utils.aodModeStateUserSet(analyticManager.mContext);
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("state_value", Integer.valueOf(aodModeStateUserSet));
        analyticManager.trackEvent("aod_mode_user_switch", arrayMap);
    }

    public void trackAodShowModeState() {
        int i = Settings.Secure.getInt(this.mContext.getContentResolver(), "aod_show_style", Utils.getDefaultShowStyle(this.mContext));
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("state_value", Integer.valueOf(i));
        trackEvent("aod_show_mode", arrayMap);
    }

    public void trackAodStylePage() {
        BackgroundThread.post(new Runnable() { // from class: com.miui.aod.analy.AnalyticManager.1
            @Override // java.lang.Runnable
            public void run() {
                AnalyticManager.this.trackEvent("aod_style_page", null);
            }
        });
    }

    public void trackAodStyleHistoryPage() {
        BackgroundThread.post(new Runnable() { // from class: com.miui.aod.analy.AnalyticManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AnalyticManager.this.trackEvent("aod_history_page", null);
            }
        });
    }

    public void trackAodSelectStylePage(final String str) {
        BackgroundThread.post(new Runnable() { // from class: com.miui.aod.analy.AnalyticManager$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                AnalyticManager.$r8$lambda$fOcLdRCCXvJUb32JAFGC8BbOCVk(AnalyticManager.this, str);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$fOcLdRCCXvJUb32JAFGC8BbOCVk(AnalyticManager analyticManager, String str) {
        analyticManager.getClass();
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("page_from", str);
        analyticManager.trackEvent("aod_style_select_page", arrayMap);
    }

    public void trackAodStyleClickAction(final StyleInfo styleInfo) {
        BackgroundThread.post(new Runnable() { // from class: com.miui.aod.analy.AnalyticManager$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                AnalyticManager.this.trackEvent("aod_style_click_action", AnalyticManager.this.createStyleInfoParameters(styleInfo));
            }
        });
    }

    public void trackAodApplyClickAction() {
        BackgroundThread.post(new Runnable() { // from class: com.miui.aod.analy.AnalyticManager$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                AnalyticManager.this.trackEvent("aod_apply_click_action", AnalyticManager.this.createStyleInfoParameters());
            }
        });
    }

    public void trackAodStepToImageCommunityAction() {
        BackgroundThread.post(new Runnable() { // from class: com.miui.aod.analy.AnalyticManager$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                AnalyticManager.this.trackEvent("aod_step_to_image_community_action", null);
            }
        });
    }

    public void trackAodStyleState() {
        Map createStyleInfoParameters = createStyleInfoParameters();
        String str = (String) createStyleInfoParameters.get("style_event");
        if (!TextUtils.isEmpty(str)) {
            trackEvent(str, createStyleInfoParameters);
        }
        createStyleInfoParameters.put("history_count_grade", Integer.valueOf(HistoryProviderHelper.getInstance(this.mContext).getHistoryCount() / 10));
        trackEvent("aod_style", createStyleInfoParameters);
        if (Utils.isAodEnable(this.mContext)) {
            trackEvent("aod_style_active", createStyleInfoParameters);
        }
    }

    public final Map createStyleInfoParameters(StyleInfo styleInfo) {
        ArrayMap arrayMap = new ArrayMap();
        if (styleInfo != null) {
            Map<String, Object> parameterForAnalytic = styleInfo.getParameterForAnalytic();
            if (parameterForAnalytic != null && !parameterForAnalytic.isEmpty()) {
                arrayMap.putAll(parameterForAnalytic);
            }
            arrayMap.put("style_color", styleInfo.getColorName());
            if (styleInfo.supportChangeColorAlongTime()) {
                arrayMap.put("color_change_with_time_enable", Boolean.valueOf(styleInfo.isChangeColorAlongTime()));
            }
            if (styleInfo.supportDateAndTime()) {
                arrayMap.put("date_time_enable", Boolean.valueOf(styleInfo.isDateAndTimeSwitchOn()));
            }
            if (styleInfo.supportBatteryIcon()) {
                arrayMap.put("battery_enable", Boolean.valueOf(styleInfo.isBatterySwitchOn()));
            }
            if (styleInfo.supportNotificationIcon()) {
                arrayMap.put("notification_enable", Boolean.valueOf(styleInfo.isNotificationSwitchOn()));
            }
        }
        return arrayMap;
    }

    public final Map createStyleInfoParameters() {
        return createStyleInfoParameters(CategoryFactory.createStyleInfo(this.mContext, Utils.getAodUsingCategoryName(this.mContext)));
    }

    public void trackNotificationStyleState() {
        String selectedStyleName = NotificationStyleManager.getSelectedStyleName(this.mContext);
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("style_name", selectedStyleName);
        trackEvent("aod_notification_style", arrayMap);
    }

    public final void trackEvent(String str, Map map) {
        String str2;
        if (DEBUG) {
            StringBuilder sb = new StringBuilder();
            sb.append("trackEvent: ");
            sb.append(str);
            sb.append(" ");
            if (map == null) {
                str2 = "";
            } else {
                str2 = "parameter:" + map.toString();
            }
            sb.append(str2);
            Log.i("AnalyticManager", sb.toString());
        }
        AnalyticsWrapper.trackEvent(str, map);
    }

    public void trackAodVisibility(boolean z) {
        if (z == this.sAodVisible) {
            return;
        }
        Log.i("AnalyticManager", "trackAodVisibility: " + z);
        this.sAodVisible = z;
        if (z) {
            this.mAodVisibleStartTime = System.currentTimeMillis();
            return;
        }
        if (this.mAodVisibleStartTime > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = this.mAodVisibleStartTime;
            if (j < currentTimeMillis) {
                saveAodVisibleEvent(new AodVisibleEvent(j, currentTimeMillis));
            }
            this.mAodVisibleStartTime = -1L;
        }
    }

    public final void saveAodVisibleEvent(AodVisibleEvent aodVisibleEvent) {
        Log.i("AnalyticManager", "saveAodVisibleEvent: " + aodVisibleEvent.duration());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void trackAodVisibleEvent() {
        long j = 0;
        if (this.sAodVisible && this.mAodVisibleStartTime > 0) {
            Log.i("AnalyticManager", "trackAodVisibleEvent: sAodVisible startTime:" + this.mAodVisibleStartTime);
            trackAodVisibility(false);
            trackAodVisibility(true);
        }
        String[] allKeys = this.mAodVisibleEventSp.allKeys();
        if (allKeys == null || allKeys.length <= 0) {
            return;
        }
        boolean cleared = true;
        for (String str : allKeys) {
            try {
                j += this.mAodVisibleEventSp.decodeLong(str);
            } catch (Exception e) {
                Log.e("AnalyticManager", "trackAodVisibleEvent: ", e);
                cleared = false;
                break;
            }
        }
        if (cleared) {
            this.mAodVisibleEventSp.edit().clear().apply();
        }
        if (j > 0) {
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("visible_duration_min", Long.valueOf(j / 60000));
            trackEvent("aod_show_mode", arrayMap);
        }
    }

    public void trackAodEvent() {
        if (Utils.supportAod(this.mContext)) {
            Log.i("AnalyticManager", "trackAodEvent");
            HashMap hashMap = new HashMap();
            int i = Settings.Secure.getInt(this.mContext.getContentResolver(), "doze_always_on", -1);
            hashMap.put("aod_mode", "" + i);
            int i2 = Settings.Secure.getInt(this.mContext.getContentResolver(), "aod_mode_time", 1);
            StringBuilder sb = new StringBuilder();
            sb.append("");
            sb.append(i == 1 ? i2 : -1);
            hashMap.put("aod_mode_time", sb.toString());
            AnalyticsWrapper.trackEvent("aod", hashMap);
            trackAodStyleState();
            trackAodEnableState();
            trackAodShowModeState();
            trackNotificationStyleState();
            trackAodVisibleEvent();
            trackNewAodState();
        }
    }

    public static class AodVisibleEvent {

        @SerializedName("endTime")
        final long mEndTime;

        @SerializedName("startTime")
        final long mStartTime;

        public AodVisibleEvent(long j, long j2) {
            this.mEndTime = j2;
            this.mStartTime = j;
        }

        public long duration() {
            return this.mEndTime - this.mStartTime;
        }
    }

    public void trackAodShowEvent(View view) {
        StyleInfo clockStyleInfo = AODSettings.getClockStyleInfo(this.mContext);
        ArrayMap arrayMap = new ArrayMap();
        if (!(clockStyleInfo instanceof FlipLinkageClockCategoryInfo) || view == null) {
            return;
        }
        View findViewById = view.findViewById(R.id.flip_linkage_clock_container);
        FlipLinkageStyleClockView flipLinkageStyleClockView = findViewById instanceof FlipLinkageStyleClockView ? (FlipLinkageStyleClockView) findViewById : null;
        AODTinyMiuiClockView miuiClockView = flipLinkageStyleClockView != null ? flipLinkageStyleClockView.getMiuiClockView() : null;
        TinyClockBean clockBean = miuiClockView != null ? miuiClockView.getClockBean() : null;
        String templateId = clockBean != null ? clockBean.getTemplateId() : null;
        int style = clockBean != null ? clockBean.getStyle() : 0;
        String tinyKeyguardTemplateStyle = getTinyKeyguardTemplateStyle(templateId);
        String tinyKeyguardTemplateStylePattern = getTinyKeyguardTemplateStylePattern(templateId, style);
        arrayMap.put(am.af, "348.5.3.1.40908");
        arrayMap.put("template_style", tinyKeyguardTemplateStyle);
        arrayMap.put("template_style_pattern", tinyKeyguardTemplateStylePattern);
        trackEvent("trigger", arrayMap);
        Log.d("AnalyticManager", "trackAodShowEvent");
    }

    public String getTinyKeyguardTemplateStyle(String str) {
        str.getClass();
        switch (str) {
            case "splicing":
                return "拼接";
            case "bubble":
                return "泡泡";
            case "doodle":
                return "涂鸦";
            case "interactive_pets":
                return "萌宠";
            case "ai_pets":
                return "AI萌宠";
            case "pets":
                return "萌宠";
            case "classic":
                return "经典";
            default:
                return null;
        }
    }

    public String getTinyKeyguardTemplateStylePattern(String str, int i) {
        str.getClass();
        switch (str) {
            case "bubble":
                if (i != 0 && i != 1) {
                    if (i == 2 || i == 3 || i == 4 || i == 5) {
                    }
                }
                break;
            case "doodle":
                switch (i) {
                }
            case "interactive_pets":
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                        }
                    }
                }
                break;
            case "pets":
                switch (i) {
                }
        }
        return null;
    }
}
