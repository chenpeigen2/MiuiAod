package com.miui.clock.allInOne;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import com.miui.clock.module.ClockStyleInfo;
import com.miui.clock.utils.ClockEffectUtils;
import com.miui.clock.utils.DeviceConfig;
import com.miui.clock.utils.GlobalColorUtils;
import com.miui.clock.utils.avoid.DepthAvoidEvaluatorDebug;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: AllInOneColor.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class AllInOneColor {
    public static final Companion Companion = new Companion(null);
    public ClockStyleInfo mClockInfo;
    public final Context mContext;

    public AllInOneColor(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
    }

    public final void updateHighTextColors(ClockStyleInfo clockStyleInfo) {
        if (!DeviceConfig.isHighTextContrastEnabled(this.mContext) || clockStyleInfo == null) {
            return;
        }
        clockStyleInfo.updateAodHighTextColors();
    }

    public final void processingClockPalette(ClockStyleInfo clockStyleInfo, int i, boolean z, Map map, boolean z2) {
        ClockStyleInfo clockStyleInfo2;
        int intValue;
        String str;
        this.mClockInfo = clockStyleInfo;
        if (clockStyleInfo != null) {
            clockStyleInfo.setTextDark(z);
        }
        Log.d("ClockPalette", "setClockPalette: type = " + i + ", textDark = " + z + ", palette = " + (map != null ? "secondary30=" + map.get("secondary30") : "null"));
        if (DepthAvoidEvaluatorDebug.DEBUG_LOG && map != null) {
            Log.d("ClockPalette", "┌── Full Palette Dump ──");
            for (Map.Entry entry : (java.util.List<Map.Entry>) (java.util.List<?>) CollectionsKt.sortedWith(map.entrySet(), new Comparator() { // from class: com.miui.clock.allInOne.AllInOneColor$processingClockPalette$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ComparisonsKt.compareValues((String) ((Map.Entry) obj).getKey(), (String) ((Map.Entry) obj2).getKey());
                }
            })) {
                String str2 = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                StringBuilder sb = new StringBuilder();
                sb.append("│ ");
                sb.append(str2);
                sb.append(" = ");
                if (num != null) {
                    int intValue2 = num.intValue();
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    str = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(intValue2)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    str = "null";
                }
                sb.append(str);
                Log.d("ClockPalette", sb.toString());
            }
            Log.d("ClockPalette", "└── end (" + map.size() + " entries) ──");
        }
        updateHighTextColors(this.mClockInfo);
        if (this.mClockInfo == null || DeviceConfig.isHighTextContrastEnabled(this.mContext)) {
            return;
        }
        ClockStyleInfo clockStyleInfo3 = this.mClockInfo;
        Intrinsics.checkNotNull(clockStyleInfo3);
        if (clockStyleInfo3.isSuperSaveOpen()) {
            return;
        }
        applyClassicMaxPalette(i, z, map, z2);
        ClockStyleInfo clockStyleInfo4 = this.mClockInfo;
        Intrinsics.checkNotNull(clockStyleInfo4);
        if (ClockEffectUtils.isGlassType(clockStyleInfo4.getClockEffect()) && DeviceConfig.isGlassEffectEnable(this.mContext)) {
            ClockStyleInfo clockStyleInfo5 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo5);
            ClockStyleInfo clockStyleInfo6 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo6);
            clockStyleInfo5.setGlassColor(clockStyleInfo6.getBlendColor());
            ClockStyleInfo clockStyleInfo7 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo7);
            ClockStyleInfo clockStyleInfo8 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo8);
            clockStyleInfo7.setAodGlassColor(clockStyleInfo8.getAodBlendColor());
            ClockStyleInfo clockStyleInfo9 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo9);
            ClockStyleInfo clockStyleInfo10 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo10);
            clockStyleInfo9.setSecondaryGlassColor(clockStyleInfo10.getSecondaryBlendColor());
            ClockStyleInfo clockStyleInfo11 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo11);
            ClockStyleInfo clockStyleInfo12 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo12);
            clockStyleInfo11.setAodSecondaryGlassColor(clockStyleInfo12.getAodSecondaryBlendColor());
            GlobalColorUtils.transformAodColor(-1275068417);
            if (!z) {
                intValue = Color.parseColor("#FFBEBEBE");
            } else {
                Integer num2 = (map == null || map.get("secondary70") == null) ? -1 : (Integer) map.get("secondary70");
                Intrinsics.checkNotNull(num2);
                intValue = num2.intValue();
            }
            ClockStyleInfo clockStyleInfo13 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo13);
            if (clockStyleInfo13.isAutoPrimaryColor()) {
                ClockStyleInfo clockStyleInfo14 = this.mClockInfo;
                Intrinsics.checkNotNull(clockStyleInfo14);
                clockStyleInfo14.setGlassColor(-1275068417);
                ClockStyleInfo clockStyleInfo15 = this.mClockInfo;
                Intrinsics.checkNotNull(clockStyleInfo15);
                clockStyleInfo15.setAodGlassColor(intValue);
                ClockStyleInfo clockStyleInfo16 = this.mClockInfo;
                Intrinsics.checkNotNull(clockStyleInfo16);
                clockStyleInfo16.setAodPrimaryColor(intValue);
                ClockStyleInfo clockStyleInfo17 = this.mClockInfo;
                Intrinsics.checkNotNull(clockStyleInfo17);
                clockStyleInfo17.setAodBlendColor(intValue);
                ClockStyleInfo clockStyleInfo18 = this.mClockInfo;
                Intrinsics.checkNotNull(clockStyleInfo18);
                clockStyleInfo18.setFullAodPrimaryColor(GlobalColorUtils.transformFullAodColor(intValue));
                if (!z) {
                    ClockStyleInfo clockStyleInfo19 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo19);
                    clockStyleInfo19.setOriginMagazineColor(-1275068417);
                }
            }
            ClockStyleInfo clockStyleInfo20 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo20);
            if (clockStyleInfo20.isAutoSecondaryColor()) {
                ClockStyleInfo clockStyleInfo21 = this.mClockInfo;
                Intrinsics.checkNotNull(clockStyleInfo21);
                clockStyleInfo21.setSecondaryGlassColor(-1275068417);
                ClockStyleInfo clockStyleInfo22 = this.mClockInfo;
                Intrinsics.checkNotNull(clockStyleInfo22);
                clockStyleInfo22.setAodSecondaryGlassColor(intValue);
                if (!z) {
                    ClockStyleInfo clockStyleInfo23 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo23);
                    clockStyleInfo23.setOriginMagazineColor(-1275068417);
                }
            }
            ClockStyleInfo clockStyleInfo24 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo24);
            clockStyleInfo24.setAodSecondaryColor(intValue);
            ClockStyleInfo clockStyleInfo25 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo25);
            clockStyleInfo25.setAodSecondaryBlendColor(intValue);
            ClockStyleInfo clockStyleInfo26 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo26);
            clockStyleInfo26.setFullAodSecondaryColor(GlobalColorUtils.transformFullAodColor(intValue));
        }
        if (!DepthAvoidEvaluatorDebug.DEBUG_LOG || (clockStyleInfo2 = this.mClockInfo) == null) {
            return;
        }
        Intrinsics.checkNotNull(clockStyleInfo2);
        Log.d("ClockPalette", "┌── Color Result (region=" + clockStyleInfo2.getClockDepthType() + ", effect=" + clockStyleInfo2.getClockEffect() + ") ──");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("│ primaryColor     = ");
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String format = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(clockStyleInfo2.getPrimaryColor())}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        sb2.append(format);
        Log.d("ClockPalette", sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append("│ secondaryColor   = ");
        String format2 = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(clockStyleInfo2.getSecondaryColor())}, 1));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        sb3.append(format2);
        Log.d("ClockPalette", sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append("│ blendColor       = ");
        String format3 = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(clockStyleInfo2.getBlendColor())}, 1));
        Intrinsics.checkNotNullExpressionValue(format3, "format(...)");
        sb4.append(format3);
        Log.d("ClockPalette", sb4.toString());
        StringBuilder sb5 = new StringBuilder();
        sb5.append("│ secondBlendColor = ");
        String format4 = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(clockStyleInfo2.getSecondaryBlendColor())}, 1));
        Intrinsics.checkNotNullExpressionValue(format4, "format(...)");
        sb5.append(format4);
        Log.d("ClockPalette", sb5.toString());
        StringBuilder sb6 = new StringBuilder();
        sb6.append("│ aodPrimary       = ");
        String format5 = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(clockStyleInfo2.getAodPrimaryColor())}, 1));
        Intrinsics.checkNotNullExpressionValue(format5, "format(...)");
        sb6.append(format5);
        Log.d("ClockPalette", sb6.toString());
        StringBuilder sb7 = new StringBuilder();
        sb7.append("│ aodSecondary     = ");
        String format6 = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(clockStyleInfo2.getAodSecondaryColor())}, 1));
        Intrinsics.checkNotNullExpressionValue(format6, "format(...)");
        sb7.append(format6);
        Log.d("ClockPalette", sb7.toString());
        StringBuilder sb8 = new StringBuilder();
        sb8.append("│ fullAodPrimary   = ");
        String format7 = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(clockStyleInfo2.getFullAodPrimaryColor())}, 1));
        Intrinsics.checkNotNullExpressionValue(format7, "format(...)");
        sb8.append(format7);
        Log.d("ClockPalette", sb8.toString());
        StringBuilder sb9 = new StringBuilder();
        sb9.append("│ fullAodSecondary = ");
        String format8 = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(clockStyleInfo2.getFullAodSecondaryColor())}, 1));
        Intrinsics.checkNotNullExpressionValue(format8, "format(...)");
        sb9.append(format8);
        Log.d("ClockPalette", sb9.toString());
        StringBuilder sb10 = new StringBuilder();
        sb10.append("│ magazineColor    = ");
        String format9 = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(clockStyleInfo2.getOriginMagazineColor())}, 1));
        Intrinsics.checkNotNullExpressionValue(format9, "format(...)");
        sb10.append(format9);
        Log.d("ClockPalette", sb10.toString());
        Log.d("ClockPalette", "│ autoPrimary=" + clockStyleInfo2.isAutoPrimaryColor() + ", autoSecondary=" + clockStyleInfo2.isAutoSecondaryColor());
        Log.d("ClockPalette", "└── end ──");
    }

    public final void applyClassicMaxPalette(int i, boolean z, Map map, boolean z2) {
        Integer valueOf;
        int aodSecondaryColor;
        Integer valueOf2;
        int intValue;
        Integer valueOf3;
        int intValue2;
        int parseColor;
        Integer valueOf4;
        int intValue3;
        Integer valueOf5;
        int intValue4;
        int intValue5;
        ClockStyleInfo clockStyleInfo = this.mClockInfo;
        Intrinsics.checkNotNull(clockStyleInfo);
        int clockEffect = clockStyleInfo.getClockEffect();
        if (!ClockEffectUtils.isGradualType(clockEffect)) {
            if (ClockEffectUtils.isDifferenceType(clockEffect)) {
                ClockStyleInfo clockStyleInfo2 = this.mClockInfo;
                Intrinsics.checkNotNull(clockStyleInfo2);
                if (clockStyleInfo2.isAutoPrimaryColor()) {
                    String str = z ? "secondary15" : "secondary85";
                    if (map != null && map.get(str) != null) {
                        Object obj = map.get(str);
                        Intrinsics.checkNotNull(obj);
                        int intValue6 = ((Number) obj).intValue();
                        ClockStyleInfo clockStyleInfo3 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo3);
                        ClockStyleInfo clockStyleInfo4 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo4);
                        clockStyleInfo3.setPrimaryColor(ClockStyleInfo.isAODType(clockStyleInfo4.getDisplayType()) ? GlobalColorUtils.transformAodColor(intValue6) : intValue6);
                        ClockStyleInfo clockStyleInfo5 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo5);
                        clockStyleInfo5.setBlendColor(intValue6);
                        ClockStyleInfo clockStyleInfo6 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo6);
                        clockStyleInfo6.setFullAodPrimaryColor(GlobalColorUtils.transformFullAodColor(intValue6));
                        ClockStyleInfo clockStyleInfo7 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo7);
                        clockStyleInfo7.setFullAodBlendColor(GlobalColorUtils.transformFullAodColor(intValue6));
                    }
                } else {
                    ClockStyleInfo clockStyleInfo8 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo8);
                    ClockStyleInfo clockStyleInfo9 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo9);
                    clockStyleInfo8.setFullAodPrimaryColor(GlobalColorUtils.transformFullAodColor(clockStyleInfo9.getPrimaryColor()));
                    ClockStyleInfo clockStyleInfo10 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo10);
                    ClockStyleInfo clockStyleInfo11 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo11);
                    clockStyleInfo10.setFullAodBlendColor(GlobalColorUtils.transformFullAodColor(clockStyleInfo11.getBlendColor()));
                }
                ClockStyleInfo clockStyleInfo12 = this.mClockInfo;
                Intrinsics.checkNotNull(clockStyleInfo12);
                if (clockStyleInfo12.isAutoSecondaryColor()) {
                    String str2 = z ? "secondary15" : "secondary85";
                    if (map != null && map.get(str2) != null) {
                        Object obj2 = map.get(str2);
                        Intrinsics.checkNotNull(obj2);
                        int intValue7 = ((Number) obj2).intValue();
                        ClockStyleInfo clockStyleInfo13 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo13);
                        ClockStyleInfo clockStyleInfo14 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo14);
                        clockStyleInfo13.setSecondaryColor(ClockStyleInfo.isAODType(clockStyleInfo14.getDisplayType()) ? GlobalColorUtils.transformAodColor(intValue7) : intValue7);
                        ClockStyleInfo clockStyleInfo15 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo15);
                        clockStyleInfo15.setSecondaryBlendColor(intValue7);
                        ClockStyleInfo clockStyleInfo16 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo16);
                        clockStyleInfo16.setFullAodSecondaryColor(GlobalColorUtils.transformFullAodColor(intValue7));
                        ClockStyleInfo clockStyleInfo17 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo17);
                        clockStyleInfo17.setFullAodSecondaryBlendColor(GlobalColorUtils.transformFullAodColor(intValue7));
                    }
                } else {
                    ClockStyleInfo clockStyleInfo18 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo18);
                    ClockStyleInfo clockStyleInfo19 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo19);
                    clockStyleInfo18.setFullAodSecondaryColor(GlobalColorUtils.transformFullAodColor(clockStyleInfo19.getSecondaryColor()));
                    ClockStyleInfo clockStyleInfo20 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo20);
                    ClockStyleInfo clockStyleInfo21 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo21);
                    clockStyleInfo20.setFullAodSecondaryBlendColor(GlobalColorUtils.transformFullAodColor(clockStyleInfo21.getSecondaryBlendColor()));
                }
                ClockStyleInfo clockStyleInfo22 = this.mClockInfo;
                Intrinsics.checkNotNull(clockStyleInfo22);
                clockStyleInfo22.convertAnimationColor();
            } else if (!ClockEffectUtils.isGlowType(clockEffect) || !DeviceConfig.supportAdvanceVisualEffect(this.mContext)) {
                ClockStyleInfo clockStyleInfo23 = this.mClockInfo;
                Intrinsics.checkNotNull(clockStyleInfo23);
                if (clockStyleInfo23.isAutoPrimaryColor()) {
                    if (ClockEffectUtils.hasBlurBlendRendering(clockEffect) && DeviceConfig.supportBackgroundBlur(this.mContext)) {
                        int parseColor2 = Color.parseColor("#FFE6E6E6");
                        if (!z) {
                            intValue4 = Color.parseColor("#FFABABAB");
                        } else {
                            if (map == null || map.get("neutral-variant30") == null) {
                                ClockStyleInfo clockStyleInfo24 = this.mClockInfo;
                                Intrinsics.checkNotNull(clockStyleInfo24);
                                valueOf5 = Integer.valueOf(clockStyleInfo24.getPrimaryColor());
                            } else {
                                valueOf5 = (Integer) map.get("neutral-variant30");
                            }
                            Intrinsics.checkNotNull(valueOf5);
                            intValue4 = valueOf5.intValue();
                        }
                        if (!z) {
                            intValue5 = Color.parseColor("#FFBEBEBE");
                        } else {
                            Integer valueOf6 = (map == null || map.get("secondary70") == null) ? Integer.valueOf(intValue4) : (Integer) map.get("secondary70");
                            Intrinsics.checkNotNull(valueOf6);
                            intValue5 = valueOf6.intValue();
                        }
                        ClockStyleInfo clockStyleInfo25 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo25);
                        clockStyleInfo25.setPrimaryColor(parseColor2);
                        ClockStyleInfo clockStyleInfo26 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo26);
                        clockStyleInfo26.setFullAodPrimaryColor(parseColor2);
                        ClockStyleInfo clockStyleInfo27 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo27);
                        clockStyleInfo27.setFullAodBlendColor(GlobalColorUtils.transformFullAodColor(intValue4));
                        ClockStyleInfo clockStyleInfo28 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo28);
                        clockStyleInfo28.setBlendColor(intValue4);
                        ClockStyleInfo clockStyleInfo29 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo29);
                        clockStyleInfo29.setAodPrimaryColor(intValue5);
                        ClockStyleInfo clockStyleInfo30 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo30);
                        clockStyleInfo30.setAodBlendColor(intValue5);
                    } else {
                        if (z) {
                            if (map == null || map.get("secondary30") == null) {
                                ClockStyleInfo clockStyleInfo31 = this.mClockInfo;
                                Intrinsics.checkNotNull(clockStyleInfo31);
                                valueOf4 = Integer.valueOf(clockStyleInfo31.getPrimaryColor());
                            } else {
                                valueOf4 = (Integer) map.get("secondary30");
                            }
                            Intrinsics.checkNotNull(valueOf4);
                            intValue3 = valueOf4.intValue();
                        } else {
                            intValue3 = -1;
                        }
                        ClockStyleInfo clockStyleInfo32 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo32);
                        clockStyleInfo32.setPrimaryColor(intValue3);
                        ClockStyleInfo clockStyleInfo33 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo33);
                        clockStyleInfo33.setAodPrimaryColor(GlobalColorUtils.transformAodColor(intValue3));
                        ClockStyleInfo clockStyleInfo34 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo34);
                        clockStyleInfo34.setAodBlendColor(GlobalColorUtils.transformAodColor(intValue3));
                        ClockStyleInfo clockStyleInfo35 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo35);
                        clockStyleInfo35.setFullAodPrimaryColor(GlobalColorUtils.transformFullAodColor(intValue3));
                    }
                } else if (ClockEffectUtils.hasBlurBlendRendering(clockEffect) && DeviceConfig.supportBackgroundBlur(this.mContext)) {
                    ClockStyleInfo clockStyleInfo36 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo36);
                    int transformAodColor = GlobalColorUtils.transformAodColor(clockStyleInfo36.getBlendColor());
                    ClockStyleInfo clockStyleInfo37 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo37);
                    int transformFullAodColor = GlobalColorUtils.transformFullAodColor(clockStyleInfo37.getBlendColor());
                    ClockStyleInfo clockStyleInfo38 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo38);
                    clockStyleInfo38.setPrimaryColor(-1);
                    ClockStyleInfo clockStyleInfo39 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo39);
                    clockStyleInfo39.setAodPrimaryColor(transformAodColor);
                    ClockStyleInfo clockStyleInfo40 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo40);
                    clockStyleInfo40.setAodBlendColor(transformAodColor);
                    ClockStyleInfo clockStyleInfo41 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo41);
                    clockStyleInfo41.setFullAodPrimaryColor(-1);
                    ClockStyleInfo clockStyleInfo42 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo42);
                    clockStyleInfo42.setFullAodBlendColor(transformFullAodColor);
                } else {
                    if (ClockEffectUtils.hasBlurBlendRendering(clockEffect) && !DeviceConfig.supportBackgroundBlur(this.mContext)) {
                        ClockStyleInfo clockStyleInfo43 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo43);
                        clockStyleInfo43.convertPrimaryColorByBlendColor(true);
                    }
                    ClockStyleInfo clockStyleInfo44 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo44);
                    int aodPrimaryColor = clockStyleInfo44.getAodPrimaryColor();
                    ClockStyleInfo clockStyleInfo45 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo45);
                    clockStyleInfo45.setAodBlendColor(aodPrimaryColor);
                    ClockStyleInfo clockStyleInfo46 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo46);
                    ClockStyleInfo clockStyleInfo47 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo47);
                    clockStyleInfo46.setFullAodPrimaryColor(GlobalColorUtils.transformFullAodColor(clockStyleInfo47.getPrimaryColor()));
                }
                ClockStyleInfo clockStyleInfo48 = this.mClockInfo;
                Intrinsics.checkNotNull(clockStyleInfo48);
                if (clockStyleInfo48.isAutoSecondaryColor()) {
                    if (ClockEffectUtils.hasBlurBlendRendering(clockEffect) && DeviceConfig.supportBackgroundBlur(this.mContext)) {
                        int parseColor3 = Color.parseColor("#FFE6E6E6");
                        if (!z) {
                            intValue2 = Color.parseColor("#FFABABAB");
                        } else {
                            if (map == null || map.get("neutral-variant30") == null) {
                                ClockStyleInfo clockStyleInfo49 = this.mClockInfo;
                                Intrinsics.checkNotNull(clockStyleInfo49);
                                valueOf3 = Integer.valueOf(clockStyleInfo49.getSecondaryColor());
                            } else {
                                valueOf3 = (Integer) map.get("neutral-variant30");
                            }
                            Intrinsics.checkNotNull(valueOf3);
                            intValue2 = valueOf3.intValue();
                        }
                        if (z) {
                            Integer valueOf7 = (map == null || map.get("secondary70") == null) ? Integer.valueOf(intValue2) : (Integer) map.get("secondary70");
                            Intrinsics.checkNotNull(valueOf7);
                            parseColor = valueOf7.intValue();
                        } else {
                            parseColor = Color.parseColor("#FFBEBEBE");
                        }
                        ClockStyleInfo clockStyleInfo50 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo50);
                        clockStyleInfo50.setSecondaryColor(parseColor3);
                        ClockStyleInfo clockStyleInfo51 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo51);
                        clockStyleInfo51.setFullAodSecondaryColor(parseColor3);
                        ClockStyleInfo clockStyleInfo52 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo52);
                        clockStyleInfo52.setFullAodSecondaryBlendColor(GlobalColorUtils.transformFullAodColor(intValue2));
                        ClockStyleInfo clockStyleInfo53 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo53);
                        clockStyleInfo53.setSecondaryBlendColor(intValue2);
                        ClockStyleInfo clockStyleInfo54 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo54);
                        clockStyleInfo54.setAodSecondaryColor(parseColor);
                        ClockStyleInfo clockStyleInfo55 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo55);
                        clockStyleInfo55.setAodSecondaryBlendColor(parseColor);
                    } else {
                        if (z) {
                            if (map == null || map.get("secondary30") == null) {
                                ClockStyleInfo clockStyleInfo56 = this.mClockInfo;
                                Intrinsics.checkNotNull(clockStyleInfo56);
                                valueOf2 = Integer.valueOf(clockStyleInfo56.getSecondaryColor());
                            } else {
                                valueOf2 = (Integer) map.get("secondary30");
                            }
                            Intrinsics.checkNotNull(valueOf2);
                            intValue = valueOf2.intValue();
                        } else {
                            intValue = -1;
                        }
                        ClockStyleInfo clockStyleInfo57 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo57);
                        clockStyleInfo57.setSecondaryColor(intValue);
                        ClockStyleInfo clockStyleInfo58 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo58);
                        clockStyleInfo58.setAodSecondaryColor(GlobalColorUtils.transformAodColor(intValue));
                        ClockStyleInfo clockStyleInfo59 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo59);
                        clockStyleInfo59.setAodSecondaryBlendColor(GlobalColorUtils.transformAodColor(intValue));
                        ClockStyleInfo clockStyleInfo60 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo60);
                        clockStyleInfo60.setFullAodSecondaryColor(GlobalColorUtils.transformFullAodColor(intValue));
                    }
                } else {
                    if (ClockEffectUtils.hasBlurBlendRendering(clockEffect) && DeviceConfig.supportBackgroundBlur(this.mContext)) {
                        ClockStyleInfo clockStyleInfo61 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo61);
                        aodSecondaryColor = GlobalColorUtils.transformAodColor(clockStyleInfo61.getSecondaryBlendColor());
                        ClockStyleInfo clockStyleInfo62 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo62);
                        clockStyleInfo62.setSecondaryColor(-1);
                        ClockStyleInfo clockStyleInfo63 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo63);
                        clockStyleInfo63.setFullAodSecondaryColor(-1);
                        ClockStyleInfo clockStyleInfo64 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo64);
                        ClockStyleInfo clockStyleInfo65 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo65);
                        clockStyleInfo64.setFullAodSecondaryBlendColor(GlobalColorUtils.transformFullAodColor(clockStyleInfo65.getSecondaryBlendColor()));
                    } else {
                        if (ClockEffectUtils.hasBlurBlendRendering(clockEffect) && !DeviceConfig.supportBackgroundBlur(this.mContext)) {
                            ClockStyleInfo clockStyleInfo66 = this.mClockInfo;
                            Intrinsics.checkNotNull(clockStyleInfo66);
                            clockStyleInfo66.convertSecondaryColorByBlendColor(true);
                        }
                        ClockStyleInfo clockStyleInfo67 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo67);
                        aodSecondaryColor = clockStyleInfo67.getAodSecondaryColor();
                        ClockStyleInfo clockStyleInfo68 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo68);
                        ClockStyleInfo clockStyleInfo69 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo69);
                        clockStyleInfo68.setFullAodSecondaryColor(GlobalColorUtils.transformFullAodColor(clockStyleInfo69.getSecondaryColor()));
                    }
                    ClockStyleInfo clockStyleInfo70 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo70);
                    clockStyleInfo70.setAodSecondaryColor(aodSecondaryColor);
                    ClockStyleInfo clockStyleInfo71 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo71);
                    clockStyleInfo71.setAodSecondaryBlendColor(aodSecondaryColor);
                }
                if (ClockEffectUtils.needFallbackToSolid(clockEffect) && !DeviceConfig.supportBackgroundBlur(this.mContext)) {
                    ClockStyleInfo clockStyleInfo72 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo72);
                    if (!clockStyleInfo72.isAutoPrimaryColor()) {
                        ClockStyleInfo clockStyleInfo73 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo73);
                        clockStyleInfo73.convertPrimaryColorByBlendColor(true);
                    }
                    ClockStyleInfo clockStyleInfo74 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo74);
                    if (!clockStyleInfo74.isAutoSecondaryColor()) {
                        ClockStyleInfo clockStyleInfo75 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo75);
                        clockStyleInfo75.convertSecondaryColorByBlendColor(true);
                    }
                }
            }
        }
        ClockStyleInfo clockStyleInfo76 = this.mClockInfo;
        Intrinsics.checkNotNull(clockStyleInfo76);
        if (clockStyleInfo76.isAutoPrimaryColor()) {
            ClockStyleInfo clockStyleInfo77 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo77);
            if (!z) {
                valueOf = -1;
            } else if (map == null || map.get("secondary30") == null) {
                ClockStyleInfo clockStyleInfo78 = this.mClockInfo;
                Intrinsics.checkNotNull(clockStyleInfo78);
                valueOf = Integer.valueOf(clockStyleInfo78.getPrimaryColor());
            } else {
                valueOf = (Integer) map.get("secondary30");
            }
            Intrinsics.checkNotNull(valueOf);
            clockStyleInfo77.setOriginMagazineColor(valueOf.intValue());
        } else {
            ClockStyleInfo clockStyleInfo79 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo79);
            if (!ClockEffectUtils.isBlurMixType(clockStyleInfo79.getClockEffect())) {
                ClockStyleInfo clockStyleInfo80 = this.mClockInfo;
                Intrinsics.checkNotNull(clockStyleInfo80);
                if (!ClockEffectUtils.isGlassType(clockStyleInfo80.getClockEffect())) {
                    ClockStyleInfo clockStyleInfo81 = this.mClockInfo;
                    Intrinsics.checkNotNull(clockStyleInfo81);
                    if (!ClockEffectUtils.isDifferenceType(clockStyleInfo81.getClockEffect())) {
                        ClockStyleInfo clockStyleInfo82 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo82);
                        ClockStyleInfo clockStyleInfo83 = this.mClockInfo;
                        Intrinsics.checkNotNull(clockStyleInfo83);
                        clockStyleInfo82.setOriginMagazineColor(clockStyleInfo83.getPrimaryColor());
                    }
                }
            }
            ClockStyleInfo clockStyleInfo84 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo84);
            ClockStyleInfo clockStyleInfo85 = this.mClockInfo;
            Intrinsics.checkNotNull(clockStyleInfo85);
            clockStyleInfo84.setOriginMagazineColor(clockStyleInfo85.getBlendColor());
        }
        ClockStyleInfo clockStyleInfo86 = this.mClockInfo;
        Intrinsics.checkNotNull(clockStyleInfo86);
        ClockStyleInfo clockStyleInfo87 = this.mClockInfo;
        Intrinsics.checkNotNull(clockStyleInfo87);
        clockStyleInfo86.setAnimationPrimaryColor(clockStyleInfo87.getPrimaryColor());
        ClockStyleInfo clockStyleInfo88 = this.mClockInfo;
        Intrinsics.checkNotNull(clockStyleInfo88);
        ClockStyleInfo clockStyleInfo89 = this.mClockInfo;
        Intrinsics.checkNotNull(clockStyleInfo89);
        clockStyleInfo88.setAnimationSecondaryColor(clockStyleInfo89.getSecondaryColor());
    }

    /* compiled from: AllInOneColor.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    /* compiled from: AllInOneColor.kt */
    @Metadata
    public static final class FakeClockStyle extends ClockStyleInfo {
        @Override // com.miui.clock.module.ClockStyleInfo
        public int getLayoutId() {
            throw new NotImplementedError("An operation is not implemented: Not yet implemented");
        }

        @Override // com.miui.clock.module.ClockStyleInfo
        public String getType() {
            throw new NotImplementedError("An operation is not implemented: Not yet implemented");
        }
    }
}
