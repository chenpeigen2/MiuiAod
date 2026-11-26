package com.miui.clock.module;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import com.miui.clock.aesthetics.MiuiAestheticsClockInfo;
import com.miui.clock.aesthetics.MiuiAestheticsHourClockInfo;
import com.miui.clock.aesthetics.MiuiAestheticsNotificationClockInfo;
import com.miui.clock.aesthetics.MiuiAestheticsSingleClockInfo;
import com.miui.clock.allInOne.AllInOneClockStyle;
import com.miui.clock.allInOne.AllInOneHourInfo;
import com.miui.clock.allInOne.AllInOneMinuteInfo;
import com.miui.clock.allInOne.AllInOneSingleClockInfo;
import com.miui.clock.eastern.b.EasternArtBAodInfo;
import com.miui.clock.eastern.b.EasternArtBDataUpperClockInfo;
import com.miui.clock.eastern.b.EasternArtBNotificationInfo;
import com.miui.clock.eastern.b.EasternArtBTimeBelowInfo;
import com.miui.clock.eastern.b.EasternArtBVerticalAodInfo;
import com.miui.clock.eastern.b.EasternArtBVerticalDataUpInfo;
import com.miui.clock.eastern.b.EasternArtBVerticalTimeBelowInfo;
import com.miui.clock.eastern.c.clokcinfo.EasternArtCAodInfo;
import com.miui.clock.eastern.c.clokcinfo.EasternArtCHourInfo;
import com.miui.clock.eastern.c.clokcinfo.EasternArtCMinuteInfo;
import com.miui.clock.eastern.c.clokcinfo.EasternArtCSingleInfo;
import com.miui.clock.eastern.d.EasternArtDAodInfo;
import com.miui.clock.eastern.d.EasternArtDHourInfo;
import com.miui.clock.eastern.d.EasternArtDMinuteInfo;
import com.miui.clock.graffiti.MiuiGraffitiAodClockInfo;
import com.miui.clock.graffiti.MiuiGraffitiClockInfo;
import com.miui.clock.magazine.MiuiMagazineAClockInfo;
import com.miui.clock.magazine.MiuiMagazineANotificationClockInfo;
import com.miui.clock.magazine.MiuiMagazineASingleClockInfo;
import com.miui.clock.magazine.MiuiMagazineBClockInfo;
import com.miui.clock.magazine.MiuiMagazineBNotificationClockInfo;
import com.miui.clock.magazine.MiuiMagazineCClockInfo;
import com.miui.clock.magazine.MiuiMagazineCDateClockInfo;
import com.miui.clock.magazine.MiuiMagazineCNotificationClockInfo;
import com.miui.clock.magazine.MiuiMagazineCSingleClockInfo;
import com.miui.clock.oversize.a.OversizeAHourInfo;
import com.miui.clock.oversize.a.OversizeAMinuteInfo;
import com.miui.clock.oversize.a.OversizeASingleClockInfo;
import com.miui.clock.oversize.b.OversizeBAodInfo;
import com.miui.clock.oversize.b.OversizeBHourInfo;
import com.miui.clock.oversize.b.OversizeBMinuteInfo;
import com.miui.clock.padexclusive.a.clockinfo.PadExclusiveAClockInfo;
import com.miui.clock.padexclusive.a.clockinfo.PadExclusiveASignatureClockInfo;
import com.miui.clock.padexclusive.b.PadExclusiveBClockInfo;
import com.miui.clock.padexclusive.c.PadExclusiveCHourInfo;
import com.miui.clock.padexclusive.c.PadExclusiveCMinuteInfo;
import com.miui.clock.pets.DepthPetsAodClockInfo;
import com.miui.clock.pets.DepthPetsClockInfo;
import com.miui.clock.pets.DepthPetsSecondaryClockInfo;
import com.miui.clock.rhombus.MiuiRhombusClockInfo;
import com.miui.clock.rhombus.MiuiRhombusNotificationClockInfo;
import com.miui.clock.rhombus.MiuiRhombusSingleClockInfo;
import com.miui.clock.smartframe.MiuiSmartFrameClockInfo;
import com.miui.clock.smartframe.MiuiSmartFrameSingleClockInfo;
import com.miui.clock.utils.GlobalColorUtils;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class ClockStyleInfo {
    public static final float[] Gradient_AOD_PARAMS = {1400.0f, 400.0f, 400.0f, 900.0f, 1.6f, -350.0f, 500.0f, 320.0f, 950.0f, 1.6f, 1200.0f, 2000.0f, 480.0f, 1000.0f, 1.6f};
    public static final float[] Gradient_LOCK_PARAMS = {1400.0f, 400.0f, 500.0f, 900.0f, 1.6f, -350.0f, 500.0f, 400.0f, 950.0f, 1.6f, 1200.0f, 2000.0f, 600.0f, 1000.0f, 1.6f};
    public int animationPrimaryColor;
    public int animationSecondaryColor;
    public int aodInfoColor;
    public int aodPrimaryColor;
    public int aodSecondaryColor;
    public float clockBottomRatio;
    public int clockEffect;
    public float clockTopRatio;
    public int currentBlendColor;
    public int currentPrimaryColor;
    public int currentSecondBlendColor;
    public int currentSecondaryColor;
    public boolean currentTextDark;
    public int displayType;
    public int fontStyle;
    public int fullAodBlendColor;
    public int fullAodInfoColor;
    public int fullAodPrimaryColor;
    public int fullAodSecondaryBlendColor;
    public int fullAodSecondaryColor;
    public Float glassTransparency;
    public boolean isAutoPrimaryColor;
    public boolean isAutoSecondaryColor;
    public Boolean isDoubleRow;
    public boolean isSuperSaveOpen;
    public boolean mMultiWindowBlur;
    public Map mPalette;
    public boolean mShouldObserveSettings;
    public int originMagazineColor;
    public int secondaryColor;
    public boolean skipScreenTransform;
    public float timeHeight;
    public float timeWidth;
    public String type;
    public int primaryColor = -1;
    public int infoAreaColor = Color.parseColor("#99ffffff");
    public int blendColor = -1;
    public int aodBlendColor = 0;
    public int secondaryBlendColor = -1;
    public int aodSecondaryBlendColor = 0;
    public int glassColor = -1;
    public int aodGlassColor = 0;
    public int secondaryGlassColor = -1;
    public int aodSecondaryGlassColor = 0;
    public boolean mInfoTextDark = false;
    public boolean mTextDark = false;
    public boolean disableContainerPassBlur = false;
    public AllInOneClockStyle.Region clockDepthType = AllInOneClockStyle.Region.REGION_1;
    public int hollowStyle = 0;
    public boolean isColonShow = true;
    public int currentLabAlpha = 255;
    public int GradientType = Effect.NORMAL_GRADIENT;
    public int mGradientIndex = 0;

    public static boolean hasExtraFlag(int i, int i2) {
        return (i & i2) == i2;
    }

    public static boolean isAODType(int i) {
        return (i & 1) == 1;
    }

    public static boolean isFullAODType(int i) {
        return (i & 32) == 32;
    }

    public static boolean isNotificationType(int i) {
        return (i & 2) == 2;
    }

    public static boolean isPreviewType(int i) {
        return (i & 8) == 8;
    }

    public static boolean isSecondaryType(int i) {
        return (i & 64) == 64;
    }

    public abstract int getLayoutId();

    public abstract String getType();

    public ClockStyleInfo() {
    }

    public ClockStyleInfo(ClockBean clockBean, int i) {
        this.displayType = i;
        parseClockBean(clockBean);
    }

    private void parseClockBean(ClockBean clockBean) {
        if (clockBean == null) {
            return;
        }
        setPrimaryColor(clockBean.getPrimaryColor());
        setSecondaryColor(clockBean.getSecondaryColor());
        setAutoPrimaryColor(clockBean.isAutoPrimaryColor());
        setAutoSecondaryColor(clockBean.isAutoSecondaryColor());
        setDisableContainerPassBlur(clockBean.isDisableContainerPassBlur());
        setClockEffect(clockBean.getClockEffect());
        setBlendColor(clockBean.getBlendColor());
        setSecondaryBlendColor(clockBean.getSecondaryBlendColor());
        setMultiWindowBlur(clockBean.supportMultiWindowBlur());
        setClockDepthType(clockBean.getClockDepthType());
        setClockTopRatio(clockBean.getClockTopRatio());
        setClockBottomRatio(clockBean.getClockBottomRatio());
        setTimeWidth(clockBean.getTimeWidth());
        setTimeHeight(clockBean.getTimeHeight());
        setSkipScreenTransform(clockBean.isSkipScreenTransform());
        setGlassTransparency(clockBean.getGlassTransparency());
        setHollowStyle(clockBean.getHollowStyle());
        setIsDoubleRow(Boolean.valueOf(clockBean.isDoubleRow()));
        setIsColonShow(clockBean.isColonShow());
        setFontStyle(clockBean.getFontStyle());
    }

    public int getDisplayType() {
        return this.displayType;
    }

    public void setAodSecondaryColor(int i) {
        this.aodSecondaryColor = i;
    }

    public void setAodInfoColor(int i) {
        this.aodInfoColor = i;
    }

    public int getFullAodSecondaryBlendColor() {
        int i = this.fullAodSecondaryBlendColor;
        return i == 0 ? GlobalColorUtils.transformFullAodColor(getSecondaryBlendColor()) : i;
    }

    public void setFullAodSecondaryBlendColor(int i) {
        this.fullAodSecondaryBlendColor = i;
    }

    public int getFullAodPrimaryColor() {
        int i = this.fullAodPrimaryColor;
        if (i != 0) {
            return i;
        }
        int i2 = this.animationPrimaryColor;
        if (i2 == 0) {
            i2 = getPrimaryColor();
        }
        return GlobalColorUtils.transformFullAodColor(i2);
    }

    public void setFullAodPrimaryColor(int i) {
        this.fullAodPrimaryColor = i;
    }

    public boolean isMultiWindowBlur() {
        return this.mMultiWindowBlur;
    }

    public void setShouldObserveSettings() {
        this.mShouldObserveSettings = true;
    }

    public boolean shouldObserveSettings() {
        return this.mShouldObserveSettings;
    }

    public void setMultiWindowBlur(boolean z) {
        this.mMultiWindowBlur = z;
    }

    public AllInOneClockStyle.Region getClockDepthType() {
        return this.clockDepthType;
    }

    public void setClockDepthType(AllInOneClockStyle.Region region) {
        this.clockDepthType = region;
    }

    public Float getGlassTransparency() {
        return this.glassTransparency;
    }

    public void setGlassTransparency(Float f) {
        this.glassTransparency = f;
    }

    public int getHollowStyle() {
        return this.hollowStyle;
    }

    public void setHollowStyle(int i) {
        this.hollowStyle = i;
    }

    public void setIsDoubleRow(Boolean bool) {
        this.isDoubleRow = bool;
    }

    public void setIsColonShow(boolean z) {
        this.isColonShow = z;
    }

    public float getClockTopRatio() {
        return this.clockTopRatio;
    }

    public void setClockTopRatio(float f) {
        this.clockTopRatio = f;
    }

    public float getClockBottomRatio() {
        return this.clockBottomRatio;
    }

    public void setClockBottomRatio(float f) {
        this.clockBottomRatio = f;
    }

    public float getTimeWidth() {
        return this.timeWidth;
    }

    public void setTimeWidth(float f) {
        this.timeWidth = f;
    }

    public float getTimeHeight() {
        return this.timeHeight;
    }

    public void setTimeHeight(float f) {
        this.timeHeight = f;
    }

    public boolean isSkipScreenTransform() {
        return this.skipScreenTransform;
    }

    public void setSkipScreenTransform(boolean z) {
        this.skipScreenTransform = z;
    }

    public int getPrimaryColor() {
        if (this.isSuperSaveOpen) {
            return -1;
        }
        return this.primaryColor;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ClockStyleInfo convertInfoFromClockBean(Context context, ClockBean clockBean, int i) {
        char c;
        if (clockBean == null) {
            clockBean = ClockBean.getClassicDefaultBean(context);
        }
        Log.d("ClockStyleInfo", " convertInfoFromClockBean，templateId = " + clockBean.getTemplateId());
        String templateId = clockBean.getTemplateId();
        switch (templateId.hashCode()) {
            case -2142318273:
                if (templateId.equals("eastern_c_single")) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case -2016031183:
                if (templateId.equals("magazine_a_single")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case -1967836057:
                if (templateId.equals("depth_pets_aod")) {
                    c = '9';
                    break;
                }
                c = 65535;
                break;
            case -1835470725:
                if (templateId.equals("rhombus_single")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -1744945801:
                if (templateId.equals("oversize_a")) {
                    c = '\"';
                    break;
                }
                c = 65535;
                break;
            case -1744945800:
                if (templateId.equals("oversize_b")) {
                    c = '&';
                    break;
                }
                c = 65535;
                break;
            case -1601102773:
                if (templateId.equals("oversize_b_hour")) {
                    c = '%';
                    break;
                }
                c = 65535;
                break;
            case -1504732851:
                if (templateId.equals("eastern_a_minute")) {
                    c = '(';
                    break;
                }
                c = 65535;
                break;
            case -1503150773:
                if (templateId.equals("classic_signature")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1425648868:
                if (templateId.equals("classic_max_minute")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1421582451:
                if (templateId.equals("pad_exclusive_a_signature")) {
                    c = '-';
                    break;
                }
                c = 65535;
                break;
            case -1332971647:
                if (templateId.equals("eastern_a_single")) {
                    c = '*';
                    break;
                }
                c = 65535;
                break;
            case -1326135015:
                if (templateId.equals("doodle")) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case -1177233425:
                if (templateId.equals("classic_plus_small")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1142550306:
                if (templateId.equals("eastern_b_aod")) {
                    c = '5';
                    break;
                }
                c = 65535;
                break;
            case -1110578026:
                if (templateId.equals("magazine_c_date_only")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case -1059244606:
                if (templateId.equals("eastern_b_data")) {
                    c = '1';
                    break;
                }
                c = 65535;
                break;
            case -889733805:
                if (templateId.equals("eastern_b_data_vertical")) {
                    c = '3';
                    break;
                }
                c = 65535;
                break;
            case -850455611:
                if (templateId.equals("eastern_b_vertical_aod")) {
                    c = '6';
                    break;
                }
                c = 65535;
                break;
            case -826817826:
                if (templateId.equals("rhombus_notification")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -752309009:
                if (templateId.equals("oversize_b_single")) {
                    c = '\'';
                    break;
                }
                c = 65535;
                break;
            case -724893534:
                if (templateId.equals("eastern_c_notification")) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case -717716663:
                if (templateId.equals("all_in_one_minute")) {
                    c = ';';
                    break;
                }
                c = 65535;
                break;
            case -571269142:
                if (templateId.equals("eastern_d_minute")) {
                    c = ' ';
                    break;
                }
                c = 65535;
                break;
            case -567074186:
                if (templateId.equals("magazine_a")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -567074185:
                if (templateId.equals("magazine_b")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -567074184:
                if (templateId.equals("magazine_c")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case -545955459:
                if (templateId.equals("all_in_one_single")) {
                    c = '<';
                    break;
                }
                c = 65535;
                break;
            case -399507938:
                if (templateId.equals("eastern_d_single")) {
                    c = '!';
                    break;
                }
                c = 65535;
                break;
            case -396045531:
                if (templateId.equals("depth_pets_secondary")) {
                    c = '8';
                    break;
                }
                c = 65535;
                break;
            case -159946889:
                if (templateId.equals("smart_frame")) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case -150406374:
                if (templateId.equals("classic_small")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -138709961:
                if (templateId.equals("classic_max")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -4941529:
                if (templateId.equals("classic_plus")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 3094652:
                if (templateId.equals("dual")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 126128978:
                if (templateId.equals("magazine_c_notification")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 191869213:
                if (templateId.equals("pad_exclusive_c_minute")) {
                    c = '/';
                    break;
                }
                c = 65535;
                break;
            case 225289008:
                if (templateId.equals("depth_pets")) {
                    c = '7';
                    break;
                }
                c = 65535;
                break;
            case 286223716:
                if (templateId.equals("eastern_a_notification")) {
                    c = '+';
                    break;
                }
                c = 65535;
                break;
            case 522838414:
                if (templateId.equals("eastern_b_vertical")) {
                    c = '2';
                    break;
                }
                c = 65535;
                break;
            case 631687603:
                if (templateId.equals("magazine_b_notification")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 853620882:
                if (templateId.equals("classic")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 866068384:
                if (templateId.equals("classic_plus_signature")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1137246228:
                if (templateId.equals("magazine_a_notification")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 1179492204:
                if (templateId.equals("rhombus")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1250520234:
                if (templateId.equals("all_in_one")) {
                    c = ':';
                    break;
                }
                c = 65535;
                break;
            case 1286956372:
                if (templateId.equals("pad_exclusive_a")) {
                    c = ',';
                    break;
                }
                c = 65535;
                break;
            case 1286956373:
                if (templateId.equals("pad_exclusive_b")) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case 1286956374:
                if (templateId.equals("pad_exclusive_c")) {
                    c = '.';
                    break;
                }
                c = 65535;
                break;
            case 1469589487:
                if (templateId.equals("magazine_c_single")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 1628086748:
                if (templateId.equals("oversize_a_minute")) {
                    c = '#';
                    break;
                }
                c = 65535;
                break;
            case 1664787635:
                if (templateId.equals("smart_frame_notification")) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case 1758169084:
                if (templateId.equals("eastern_b_vertical_notification")) {
                    c = '4';
                    break;
                }
                c = 65535;
                break;
            case 1786073894:
                if (templateId.equals("eastern_a")) {
                    c = ')';
                    break;
                }
                c = 65535;
                break;
            case 1786073895:
                if (templateId.equals("eastern_b")) {
                    c = '0';
                    break;
                }
                c = 65535;
                break;
            case 1786073896:
                if (templateId.equals("eastern_c")) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case 1786073897:
                if (templateId.equals("eastern_d")) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case 1799847952:
                if (templateId.equals("oversize_a_single")) {
                    c = '$';
                    break;
                }
                c = 65535;
                break;
            case 1902967342:
                if (templateId.equals("doodle_single")) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case 1946883600:
                if (templateId.equals("smart_frame_single")) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case 1980887819:
                if (templateId.equals("eastern_c_minute")) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                if (isNotificationType(i)) {
                    return new MiuiClassicClockSmallInfo(clockBean);
                }
                return new MiuiClassicClockInfo(clockBean, i);
            case 1:
                return new MiuiClassicSignatureClockInfo(clockBean, i);
            case 2:
                return new MiuiClassicClockSmallInfo(clockBean);
            case 3:
                return new MiuiClassicPlusClockInfo(clockBean, i);
            case 4:
                return new MiuiClassicPlusSignatureClockInfo(clockBean, i);
            case 5:
                return new MiuiClassicPlusClockSmallInfo(clockBean);
            case 6:
                if (isAODType(i)) {
                    return new MiuiClassicMaxAodClockInfo(clockBean, i);
                }
                return new MiuiClassicMaxHourClockInfo(clockBean, i);
            case 7:
                return new MiuiClassicMaxMinuteClockInfo(clockBean, i);
            case '\b':
                if (isAODType(i)) {
                    return new MiuiRhombusSingleClockInfo(clockBean);
                }
                if (isNotificationType(i)) {
                    return new MiuiRhombusNotificationClockInfo(clockBean);
                }
                return new MiuiRhombusClockInfo(clockBean, i);
            case '\t':
                return new MiuiRhombusNotificationClockInfo(clockBean);
            case '\n':
                return new MiuiRhombusSingleClockInfo(clockBean);
            case 11:
                if (isAODType(i)) {
                    return new MiuiMagazineASingleClockInfo(clockBean);
                }
                if (isNotificationType(i)) {
                    return new MiuiMagazineANotificationClockInfo(clockBean);
                }
                return new MiuiMagazineAClockInfo(clockBean, i);
            case '\f':
                return new MiuiMagazineANotificationClockInfo(clockBean);
            case '\r':
                return new MiuiMagazineASingleClockInfo(clockBean);
            case 14:
                if (isNotificationType(i)) {
                    return new MiuiMagazineBNotificationClockInfo(clockBean, i);
                }
                return new MiuiMagazineBClockInfo(clockBean, i);
            case 15:
                return new MiuiMagazineBNotificationClockInfo(clockBean, i);
            case 16:
                if (isAODType(i)) {
                    return new MiuiMagazineCSingleClockInfo(clockBean, i);
                }
                if (isNotificationType(i)) {
                    return new MiuiMagazineCNotificationClockInfo(clockBean, i);
                }
                return new MiuiMagazineCClockInfo(clockBean, i);
            case 17:
                return new MiuiMagazineCNotificationClockInfo(clockBean, i);
            case 18:
                return new MiuiMagazineCSingleClockInfo(clockBean, i);
            case 19:
                return new MiuiMagazineCDateClockInfo(clockBean, i);
            case 20:
                return new MiuiDualClockInfo(clockBean);
            case 21:
                if (isAODType(i)) {
                    return new MiuiGraffitiAodClockInfo(clockBean);
                }
                return new MiuiGraffitiClockInfo(clockBean);
            case 22:
            case 23:
                if (isAODType(i)) {
                    return new MiuiSmartFrameSingleClockInfo(clockBean);
                }
                return new MiuiSmartFrameClockInfo(clockBean);
            case 24:
                return new MiuiSmartFrameSingleClockInfo(clockBean);
            case 25:
                return new MiuiGraffitiAodClockInfo(clockBean);
            case 26:
                return new PadExclusiveBClockInfo(clockBean);
            case 27:
                if (isAODType(i)) {
                    return new EasternArtCAodInfo(clockBean, i);
                }
                return new EasternArtCHourInfo(clockBean, i);
            case 28:
                return new EasternArtCMinuteInfo(clockBean, i);
            case 29:
                return new EasternArtCAodInfo(clockBean, i);
            case 30:
                return new EasternArtCSingleInfo(clockBean, i);
            case 31:
                return new EasternArtDHourInfo(clockBean, i);
            case ' ':
                return new EasternArtDMinuteInfo(clockBean, i);
            case '!':
                return new EasternArtDAodInfo(clockBean, i);
            case '\"':
                if (isAODType(i)) {
                    return new OversizeASingleClockInfo(clockBean, i);
                }
                return new OversizeAHourInfo(clockBean, i);
            case '#':
                return new OversizeAMinuteInfo(clockBean, i);
            case '$':
                return new OversizeASingleClockInfo(clockBean, i);
            case '%':
                return new OversizeBHourInfo(clockBean, i);
            case '&':
                if (isAODType(i)) {
                    return new OversizeBAodInfo(clockBean, i);
                }
                return new OversizeBMinuteInfo(clockBean, i);
            case '\'':
                return new OversizeBAodInfo(clockBean, i);
            case '(':
                if (isAODType(i)) {
                    return new MiuiAestheticsSingleClockInfo(clockBean, i);
                }
                if (isNotificationType(i)) {
                    return new MiuiAestheticsNotificationClockInfo(clockBean, i);
                }
                return new MiuiAestheticsClockInfo(clockBean, i);
            case ')':
                if (isAODType(i)) {
                    return new MiuiAestheticsSingleClockInfo(clockBean, i);
                }
                if (isNotificationType(i)) {
                    return new MiuiAestheticsNotificationClockInfo(clockBean, i);
                }
                return new MiuiAestheticsHourClockInfo(clockBean, i);
            case '*':
                return new MiuiAestheticsSingleClockInfo(clockBean, i);
            case '+':
                return new MiuiAestheticsNotificationClockInfo(clockBean, i);
            case ',':
                return new PadExclusiveAClockInfo(clockBean, i);
            case '-':
                return new PadExclusiveASignatureClockInfo(clockBean, i);
            case '.':
                return new PadExclusiveCHourInfo(clockBean);
            case '/':
                return new PadExclusiveCMinuteInfo(clockBean);
            case '0':
                if (isAODType(i)) {
                    return new EasternArtBAodInfo(clockBean, i);
                }
                return new EasternArtBTimeBelowInfo(clockBean, i);
            case '1':
                return new EasternArtBDataUpperClockInfo(clockBean, i);
            case '2':
                return new EasternArtBVerticalTimeBelowInfo(clockBean);
            case '3':
                return new EasternArtBVerticalDataUpInfo(clockBean);
            case '4':
                return new EasternArtBNotificationInfo(clockBean);
            case '5':
                return new EasternArtBAodInfo(clockBean);
            case '6':
                return new EasternArtBVerticalAodInfo(clockBean);
            case '7':
                if (isAODType(i)) {
                    return new DepthPetsAodClockInfo(clockBean, i);
                }
                return new DepthPetsClockInfo(clockBean, i);
            case '8':
                return new DepthPetsSecondaryClockInfo(clockBean, i);
            case '9':
                return new DepthPetsAodClockInfo(clockBean, i);
            case ':':
                if (isAODType(i)) {
                    return new AllInOneSingleClockInfo(clockBean, i);
                }
                return new AllInOneHourInfo(clockBean, i);
            case ';':
                return new AllInOneMinuteInfo(clockBean, i);
            case '<':
                return new AllInOneSingleClockInfo(clockBean, i);
            default:
                return new MiuiClassicClockInfo(clockBean, i);
        }
    }

    public void setPrimaryColorNotChangeAodColor(int i) {
        if (i != 0) {
            this.primaryColor = i;
        }
    }

    public void setSecondaryColorNotChangeAodColor(int i) {
        if (i != 0) {
            this.secondaryColor = i;
        }
    }

    public void setPrimaryColor(int i) {
        if (i != 0) {
            this.primaryColor = i;
            this.aodPrimaryColor = GlobalColorUtils.transformAodColor(i);
        }
    }

    public int getAnimationPrimaryColor() {
        int i = this.animationPrimaryColor;
        if (i == 0) {
            return -1;
        }
        return i;
    }

    public void setAnimationPrimaryColor(int i) {
        this.animationPrimaryColor = i;
    }

    public int getAnimationSecondaryColor() {
        int i = this.animationSecondaryColor;
        if (i == 0) {
            return -1;
        }
        return i;
    }

    public void setAnimationSecondaryColor(int i) {
        this.animationSecondaryColor = i;
    }

    public int getInfoAreaColor() {
        if (this.isSuperSaveOpen) {
            return Color.parseColor("#99ffffff");
        }
        return this.infoAreaColor;
    }

    public void setInfoAreaColor(int i) {
        if (i != 0) {
            this.infoAreaColor = i;
            this.aodInfoColor = GlobalColorUtils.transformAodColor(i);
        }
    }

    public boolean isAutoPrimaryColor() {
        if (this.isSuperSaveOpen) {
            return false;
        }
        return this.isAutoPrimaryColor;
    }

    public void setAutoPrimaryColor(boolean z) {
        this.isAutoPrimaryColor = z;
    }

    public int getSecondaryColor() {
        if (this.isSuperSaveOpen) {
            return -1;
        }
        return this.secondaryColor;
    }

    public void setSecondaryColor(int i) {
        if (i != 0) {
            this.secondaryColor = i;
            this.aodSecondaryColor = GlobalColorUtils.transformAodColor(i);
        }
    }

    public boolean isSuperSaveOpen() {
        return this.isSuperSaveOpen;
    }

    public void setSuperSaveOpen(boolean z) {
        this.isSuperSaveOpen = z;
    }

    public boolean isAutoSecondaryColor() {
        if (this.isSuperSaveOpen) {
            return false;
        }
        return this.isAutoSecondaryColor;
    }

    public void setAutoSecondaryColor(boolean z) {
        this.isAutoSecondaryColor = z;
    }

    public int getAodPrimaryColor() {
        int i;
        if (this.isSuperSaveOpen) {
            return -1;
        }
        int i2 = this.aodPrimaryColor;
        if (i2 == 0 && (i = this.primaryColor) != 0) {
            return GlobalColorUtils.transformAodColor(i);
        }
        if (i2 == 0) {
            return -1;
        }
        return i2;
    }

    public void setAodPrimaryColor(int i) {
        this.aodPrimaryColor = i;
    }

    public int getAodSecondaryColor() {
        int i;
        if (this.isSuperSaveOpen) {
            return -1;
        }
        int i2 = this.aodSecondaryColor;
        if (i2 == 0 && (i = this.secondaryColor) != 0) {
            return GlobalColorUtils.transformAodColor(i);
        }
        if (i2 == 0) {
            return -1;
        }
        return i2;
    }

    public int getAodInfoColor() {
        if (this.isSuperSaveOpen) {
            return -1;
        }
        return this.aodInfoColor;
    }

    public int getBlendColor() {
        int i;
        if (this.isSuperSaveOpen || (i = this.blendColor) == 0) {
            return -1;
        }
        return i;
    }

    public int getSecondaryBlendColor() {
        int i;
        if (this.isSuperSaveOpen || (i = this.secondaryBlendColor) == 0) {
            return -1;
        }
        return i;
    }

    public int getAodSecondaryBlendColor() {
        int i;
        if (this.isSuperSaveOpen) {
            return -1;
        }
        int i2 = this.aodSecondaryBlendColor;
        if (i2 == 0 && (i = this.secondaryBlendColor) != 0) {
            return GlobalColorUtils.transformAodColor(i);
        }
        if (i2 == 0) {
            return -1;
        }
        return i2;
    }

    public int getAodBlendColor() {
        int i;
        if (this.isSuperSaveOpen) {
            return -1;
        }
        int i2 = this.aodBlendColor;
        if (i2 == 0 && (i = this.blendColor) != 0) {
            return GlobalColorUtils.transformAodColor(i);
        }
        if (i2 == 0) {
            return -1;
        }
        return i2;
    }

    public int getGlassColor() {
        int i = this.glassColor;
        if (i == 0) {
            return -1;
        }
        return i;
    }

    public int getAodGlassColor() {
        int i;
        if (this.isSuperSaveOpen) {
            return -1;
        }
        int i2 = this.aodGlassColor;
        if (i2 == 0 && (i = this.glassColor) != 0) {
            return GlobalColorUtils.transformAodColor(i);
        }
        if (i2 == 0) {
            return -1;
        }
        return i2;
    }

    public int getSecondaryGlassColor() {
        int i = this.secondaryGlassColor;
        if (i == 0) {
            return -1;
        }
        return i;
    }

    public int getAodSecondaryGlassColor() {
        int i;
        if (this.isSuperSaveOpen) {
            return -1;
        }
        int i2 = this.aodSecondaryGlassColor;
        if (i2 == 0 && (i = this.secondaryGlassColor) != 0) {
            return GlobalColorUtils.transformAodColor(i);
        }
        if (i2 == 0) {
            return -1;
        }
        return i2;
    }

    public void setGlassColor(int i) {
        this.glassColor = i;
    }

    public void setAodGlassColor(int i) {
        this.aodGlassColor = i;
    }

    public void setSecondaryGlassColor(int i) {
        this.secondaryGlassColor = i;
    }

    public void setAodSecondaryGlassColor(int i) {
        this.aodSecondaryGlassColor = i;
    }

    public void setBlendColor(int i) {
        if (i != 0) {
            this.blendColor = i;
        }
    }

    public void convertPrimaryColorByBlendColor(boolean z) {
        if (z) {
            setPrimaryColor(this.blendColor);
            setFullAodPrimaryColor(GlobalColorUtils.transformFullAodColor(this.blendColor));
        } else {
            setPrimaryColorNotChangeAodColor(this.blendColor);
        }
        setAnimationPrimaryColor(this.blendColor);
    }

    public void convertSecondaryColorByBlendColor(boolean z) {
        if (z) {
            setSecondaryColor(this.secondaryBlendColor);
            setFullAodSecondaryColor(GlobalColorUtils.transformFullAodColor(this.secondaryBlendColor));
        } else {
            setSecondaryColorNotChangeAodColor(this.secondaryBlendColor);
        }
        setAnimationSecondaryColor(this.secondaryBlendColor);
    }

    public void convertAnimationColor() {
        setAnimationPrimaryColor(getPrimaryColor());
        setAnimationSecondaryColor(getSecondaryColor());
    }

    public void setSecondaryBlendColor(int i) {
        if (i != 0) {
            this.secondaryBlendColor = i;
        }
    }

    public void setAodSecondaryBlendColor(int i) {
        if (i != 0) {
            this.aodSecondaryBlendColor = i;
        }
    }

    public void setAodBlendColor(int i) {
        if (i != 0) {
            this.aodBlendColor = i;
        }
    }

    public void setOriginMagazineColor(int i) {
        this.originMagazineColor = i;
    }

    public int getOriginMagazineColor() {
        int i = this.originMagazineColor;
        return i == 0 ? getPrimaryColor() : i;
    }

    public void setPalette(Map map) {
        this.mPalette = map;
    }

    public Map getPalette() {
        return this.mPalette;
    }

    public void setInfoTextDark(boolean z) {
        this.mInfoTextDark = z;
    }

    public boolean isInfoTextDark() {
        return this.mInfoTextDark;
    }

    public void setTextDark(boolean z) {
        this.mTextDark = z;
    }

    public void setCurrentTextDark(boolean z) {
        this.currentTextDark = z;
    }

    public boolean getCurrentTextDark() {
        return this.currentTextDark;
    }

    public void setCurrentLabAlpha(int i) {
        this.currentLabAlpha = i;
    }

    public int getCurrentLabAlpha() {
        return this.currentLabAlpha;
    }

    public boolean isDisableContainerPassBlur() {
        return this.disableContainerPassBlur;
    }

    public void setDisableContainerPassBlur(boolean z) {
        this.disableContainerPassBlur = z;
    }

    public int getFullAodBlendColor() {
        int i = this.fullAodBlendColor;
        return i == 0 ? GlobalColorUtils.transformFullAodColor(getBlendColor()) : i;
    }

    public void setFullAodBlendColor(int i) {
        this.fullAodBlendColor = i;
    }

    public void setFullAodSecondaryColor(int i) {
        this.fullAodSecondaryColor = i;
    }

    public int getFullAodSecondaryColor() {
        int i = this.fullAodSecondaryColor;
        if (i != 0) {
            return i;
        }
        int i2 = this.animationSecondaryColor;
        if (i2 == 0) {
            i2 = getSecondaryColor();
        }
        return GlobalColorUtils.transformFullAodColor(i2);
    }

    public void setFullAodInfoColor(int i) {
        this.fullAodInfoColor = i;
    }

    public int getFullAodInfoColor() {
        int i = this.fullAodInfoColor;
        return i == 0 ? GlobalColorUtils.transformFullAodColor(getInfoAreaColor()) : i;
    }

    public int getClockEffect() {
        return this.clockEffect;
    }

    public void setClockEffect(int i) {
        this.clockEffect = i;
    }

    public int getCurrentPrimaryColor() {
        int i = this.currentPrimaryColor;
        return i != 0 ? i : getPrimaryColor();
    }

    public void setCurrentPrimaryColor(int i) {
        this.currentPrimaryColor = i;
    }

    public int getCurrentSecondaryColor() {
        int i = this.currentSecondaryColor;
        return i != 0 ? i : getSecondaryColor();
    }

    public void setCurrentSecondaryColor(int i) {
        this.currentSecondaryColor = i;
    }

    public void setCurrentBlendColor(int i) {
        this.currentBlendColor = i;
    }

    public void setCurrentSecondBlendColor(int i) {
        this.currentSecondBlendColor = i;
    }

    public void snapshotCurrentColors() {
        this.currentPrimaryColor = this.primaryColor;
        this.currentSecondaryColor = this.secondaryColor;
        this.currentBlendColor = this.blendColor;
        this.currentSecondBlendColor = this.secondaryBlendColor;
    }

    public float[] getLockGradientParams() {
        if (this.GradientType == Effect.LAND_GRADIENT) {
            return getLockLandGradientParams();
        }
        return Gradient_LOCK_PARAMS;
    }

    public float[] getLockLandGradientParams() {
        return Gradient_LOCK_PARAMS;
    }

    public float[] getAodGradientParams() {
        return Gradient_AOD_PARAMS;
    }

    public void setGradientIndex(int i) {
        this.mGradientIndex = i;
        if (i >= 4) {
            this.mGradientIndex = 0;
        }
    }

    public int getGradientType() {
        return this.GradientType;
    }

    public void setGradientType(int i) {
        this.GradientType = i;
    }

    public void updateGradientTypeByOrientation(int i) {
        if (i == 2) {
            setGradientType(Effect.LAND_GRADIENT);
        } else if (i == 1) {
            setGradientType(Effect.NORMAL_GRADIENT);
        }
    }

    public void updateClockBlendColor(int i, int i2) {
        if (i != 0) {
            setCurrentBlendColor(i);
        }
        if (i2 != 0) {
            setCurrentSecondBlendColor(i2);
        }
    }

    public void updateAodHighTextColors() {
        if (this.secondaryColor == 0) {
            this.secondaryColor = -1;
        }
        if (this.aodPrimaryColor == 0 || this.aodSecondaryColor == 0) {
            this.aodPrimaryColor = -1;
            this.aodSecondaryColor = -1;
        }
    }

    public int getFontStyle() {
        return this.fontStyle;
    }

    public void setFontStyle(int i) {
        this.fontStyle = i;
    }

    public String toString() {
        return "ClockStyleInfo{aodBlendColor=" + this.aodBlendColor + ", type='" + this.type + "', fontStyle=" + this.fontStyle + ", glassTransparency=" + this.glassTransparency + ", hollowStyle=" + this.hollowStyle + ", isDoubleRow=" + this.isDoubleRow + ", isColonShow=" + this.isColonShow + ", isSuperSaveOpen=" + this.isSuperSaveOpen + ", isAutoPrimaryColor=" + this.isAutoPrimaryColor + ", primaryColor=" + this.primaryColor + ", animationPrimaryColor=" + this.animationPrimaryColor + ", animationSecondaryColor=" + this.animationSecondaryColor + ", aodPrimaryColor=" + this.aodPrimaryColor + ", fullAodPrimaryColor=" + this.fullAodPrimaryColor + ", isAutoSecondaryColor=" + this.isAutoSecondaryColor + ", secondaryColor=" + this.secondaryColor + ", aodSecondaryColor=" + this.aodSecondaryColor + ", fullAodSecondaryColor=" + this.fullAodSecondaryColor + ", infoAreaColor=" + this.infoAreaColor + ", aodInfoColor=" + this.aodInfoColor + ", fullAodInfoColor=" + this.fullAodInfoColor + ", blendColor=" + this.blendColor + ", fullAodBlendColor=" + this.fullAodBlendColor + ", secondaryBlendColor=" + this.secondaryBlendColor + ", aodSecondaryBlendColor=" + this.aodSecondaryBlendColor + ", fullAodSecondaryBlendColor=" + this.fullAodSecondaryBlendColor + ", originMagazineColor=" + this.originMagazineColor + ", clockEffect=" + this.clockEffect + ", currentPrimaryColor=" + this.currentPrimaryColor + ", currentSecondaryColor=" + this.currentSecondaryColor + ", currentBlendColor=" + this.currentBlendColor + ", currentSecondBlendColor=" + this.currentSecondBlendColor + ", GradientType=" + this.GradientType + ", mGradientIndex=" + this.mGradientIndex + '}';
    }
}
