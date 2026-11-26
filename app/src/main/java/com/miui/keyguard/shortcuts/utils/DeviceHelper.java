package com.miui.keyguard.shortcuts.utils;

import android.content.Context;
import com.miui.keyguard.shortcuts.R;
import com.miui.keyguard.shortcuts.manager.DeviceFoldStateManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import miuix.device.DeviceUtils;

/* compiled from: DeviceHelper.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DeviceHelper {
    public static final DeviceHelper INSTANCE = new DeviceHelper();
    public static final Lazy cpuLevel$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.shortcuts.utils.DeviceHelper$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int cpuLevel_delegate$lambda$1;
            cpuLevel_delegate$lambda$1 = DeviceHelper.cpuLevel_delegate$lambda$1();
            return Integer.valueOf(cpuLevel_delegate$lambda$1);
        }
    });
    public static final Lazy gpuLevel$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.shortcuts.utils.DeviceHelper$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int gpuLevel_delegate$lambda$3;
            gpuLevel_delegate$lambda$3 = DeviceHelper.gpuLevel_delegate$lambda$3();
            return Integer.valueOf(gpuLevel_delegate$lambda$3);
        }
    });
    public static boolean isForceMiddleDevice;

    public final void updateForceMiddle(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        isForceMiddleDevice = isForceMiddleDevice(context);
    }

    public final boolean isForceMiddleDevice(Context context) {
        try {
            return context.getResources().getInteger(context.getResources().getIdentifier("force_middle_device", "integer", "com.android.systemui")) == 1;
        } catch (Throwable th) {
            LogUtils.logE$default(LogUtils.INSTANCE, "DeviceHelper", "get integer from systemUI failed: " + th, null, 4, null);
            return false;
        }
    }

    public final boolean isDeviceUseBlur() {
        return isCpuAndGpuHighLevel() && BlurHelper.Companion.supportsBlursOnWindows();
    }

    public final int getCpuLevel() {
        return ((Number) cpuLevel$delegate.getValue()).intValue();
    }

    public static final int cpuLevel_delegate$lambda$1() {
        int deviceLevel = DeviceUtils.getDeviceLevel(DeviceUtils.DEV_STANDARD_VERSION, DeviceUtils.TYPE_CPU);
        LogUtils.logI$default(LogUtils.INSTANCE, "DeviceHelper", "cpu level " + deviceLevel, null, 4, null);
        return deviceLevel;
    }

    public final int getGpuLevel() {
        return ((Number) gpuLevel$delegate.getValue()).intValue();
    }

    public static final int gpuLevel_delegate$lambda$3() {
        int deviceLevel = DeviceUtils.getDeviceLevel(DeviceUtils.DEV_STANDARD_VERSION, DeviceUtils.TYPE_GPU);
        LogUtils.logI$default(LogUtils.INSTANCE, "DeviceHelper", "gpu level " + deviceLevel, null, 4, null);
        return deviceLevel;
    }

    public final boolean isCpuAndGpuHighLevel() {
        return getCpuLevel() == 2 && getGpuLevel() == 2;
    }

    public final boolean isFlipDevice(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return miuix.os.DeviceHelper.detectType(context) == 4;
    }

    public final boolean isTinyScreen(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isFlipDevice(context)) {
            return DeviceFoldStateManager.INSTANCE.isFolded() || miuix.os.DeviceHelper.isTinyScreen(context);
        }
        return false;
    }

    public final boolean isFoldDevice(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return miuix.os.DeviceHelper.detectType(context) == 3 || miuix.os.DeviceHelper.detectType(context) == 5;
    }

    public final boolean isInternalScreen(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isFlipDevice(context)) {
            return !isTinyScreen(context);
        }
        return miuix.os.DeviceHelper.isWideScreen(context);
    }

    public final boolean isCornerCutoutDevice(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isFoldDevice(context) && isInternalScreen(context);
    }

    public final int getShortcutHorizontalMargin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isCornerCutoutDevice(context)) {
            return context.getResources().getDimensionPixelSize(R.dimen.keyguard_shortcut_container_margin_horizontal);
        }
        return 0;
    }
}
