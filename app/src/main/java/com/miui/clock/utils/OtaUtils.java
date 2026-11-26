package com.miui.clock.utils;

import android.content.Context;
import android.util.Log;
import com.miui.clock.module.ClockBean;

/* loaded from: classes.dex */
public class OtaUtils {
    public static void dealWithClassicPlusOTAFont(ClockBean clockBean) {
        switch (clockBean.getStyle()) {
            case 22:
                clockBean.setStyle(21);
                clockBean.setClockWeight(250);
                break;
            case 23:
                clockBean.setStyle(21);
                clockBean.setClockWeight(450);
                break;
            case 24:
                clockBean.setStyle(22);
                clockBean.setClockWeight(420);
                break;
            case 25:
                clockBean.setStyle(24);
                clockBean.setClockWeight(330);
                break;
            case 26:
                clockBean.setStyle(23);
                clockBean.setClockWeight(450);
                break;
            case 27:
                clockBean.setStyle(21);
                clockBean.setClockWeight(630);
                break;
            case 28:
                clockBean.setStyle(25);
                clockBean.setClockWeight(520);
                break;
            default:
                clockBean.setStyle(21);
                clockBean.setClockWeight(305);
                break;
        }
    }

    public static void dealWithClassicPlusOTATextArea(ClockBean clockBean) {
        int classicLine3 = clockBean.getClassicLine3();
        if (classicLine3 == 11) {
            classicLine3 = 100;
        }
        clockBean.setClassicLine1(classicLine3);
    }

    public static void dealWithClassicOTATextArea(ClockBean clockBean) {
        int classicLine1 = clockBean.getClassicLine1();
        if (classicLine1 == 11) {
            classicLine1 = DeviceConfig.isGlobalRom() ? 0 : 101;
        }
        clockBean.setClassicLine1(classicLine1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        if (r6.isAutoPrimaryColor() != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void dealWithClassicOTAColorEffect(Context context, ClockBean clockBean) {
        char c;
        int i = 0;
        if (DeviceConfig.supportBackgroundBlur(context)) {
            String templateId = clockBean.getTemplateId();
            int hashCode = templateId.hashCode();
            if (hashCode != -150406374) {
                if (hashCode == 853620882 && templateId.equals("classic")) {
                    c = 0;
                    if (c != 0 || c == 1) {
                        if (!clockBean.isAutoPrimaryColor() && clockBean.isAutoSecondaryColor()) {
                            Log.d("OtaUtils", "Auto primary color and auto second color");
                        } else if (!clockBean.isAutoPrimaryColor()) {
                            Log.d("OtaUtils", "Auto primary color");
                            clockBean.setSecondaryBlendColor(clockBean.getSecondaryColor());
                        } else if (clockBean.isAutoSecondaryColor()) {
                            Log.d("OtaUtils", "Auto secondary color");
                            clockBean.setBlendColor(clockBean.getPrimaryColor());
                            clockBean.setSecondaryBlendColor(clockBean.getPrimaryColor());
                        }
                    }
                    i = 1;
                }
                c = 65535;
                if (c != 0) {
                }
                if (!clockBean.isAutoPrimaryColor()) {
                }
                if (!clockBean.isAutoPrimaryColor()) {
                }
                i = 1;
            } else {
                if (templateId.equals("classic_small")) {
                    c = 1;
                    if (c != 0) {
                    }
                    if (!clockBean.isAutoPrimaryColor()) {
                    }
                    if (!clockBean.isAutoPrimaryColor()) {
                    }
                    i = 1;
                }
                c = 65535;
                if (c != 0) {
                }
                if (!clockBean.isAutoPrimaryColor()) {
                }
                if (!clockBean.isAutoPrimaryColor()) {
                }
                i = 1;
            }
        }
        Log.d("OtaUtils", "dealWithClassicOTAColorEffect: " + i);
        clockBean.setClockEffect(i);
    }
}
