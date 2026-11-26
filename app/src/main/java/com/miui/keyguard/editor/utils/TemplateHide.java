package com.miui.keyguard.editor.utils;

import com.miui.keyguard.editor.view.AutoBottomSheetKt;
import kotlin.Metadata;

/* compiled from: Constants.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TemplateHide {
    public static final TemplateHide INSTANCE = new TemplateHide();

    public final boolean shouldHide(int i) {
        if (i <= 0) {
            return false;
        }
        if (i == Integer.MAX_VALUE) {
            return true;
        }
        boolean z = (i & 1) != 0 ? !DeviceUtil.INSTANCE.isGreaterChinaByRegion() : false;
        if (!z && (i & 2) != 0) {
            z = !DeviceUtil.INSTANCE.isChineseLanguage();
        }
        if (!z && (i & 4) != 0) {
            DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
            z = (deviceUtil.isGteAndroidV() && deviceUtil.isGteOS22()) ? false : true;
        }
        if (!z && (i & 8) != 0) {
            z = DeviceUtil.INSTANCE.isPad();
        }
        if (!z && (i & 16) != 0) {
            z = !DeviceUtil.INSTANCE.isO8();
        }
        if (!z && (i & 32) != 0) {
            z = DeviceUtil.INSTANCE.isOS4PickerLiteDevice();
        }
        if (!z && (i & 64) != 0) {
            z = !DeviceUtil.INSTANCE.isPad();
        }
        if (!z && (i & 128) != 0) {
            z = DeviceUtil.INSTANCE.isQ18();
        }
        return (z || (i & AutoBottomSheetKt.ALIGN_SCREEN_CENTER_HORIZONTAL) == 0) ? z : !DeviceUtil.INSTANCE.isQ18();
    }
}
