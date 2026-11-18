package com.miui.aod.utils;

import android.content.res.Resources;
import android.service.dreams.DreamService;
import android.util.Log;
import android.util.TypedValue;
import com.miui.aod.category.TextStyleCategoryInfo;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DreamServiceUtils.kt */
@Metadata
/* loaded from: classes.dex */
public final class DreamServiceUtils {
    private static final int DEFAULT_LOW_BRIGHTNESS = 1;

    @NotNull
    private static final String TAG = "DreamServiceUtils";

    @NotNull
    public static final DreamServiceUtils INSTANCE = new DreamServiceUtils();

    @NotNull
    private static final Lazy DEFAULT_HIGH_BRIGHTNESS$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.aod.utils.DreamServiceUtils$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int DEFAULT_HIGH_BRIGHTNESS_delegate$lambda$0;
            DEFAULT_HIGH_BRIGHTNESS_delegate$lambda$0 = DreamServiceUtils.DEFAULT_HIGH_BRIGHTNESS_delegate$lambda$0();
            return Integer.valueOf(DEFAULT_HIGH_BRIGHTNESS_delegate$lambda$0);
        }
    });

    @NotNull
    private static final Lazy floatBrightnessMethod$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.aod.utils.DreamServiceUtils$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Method floatBrightnessMethod_delegate$lambda$2;
            floatBrightnessMethod_delegate$lambda$2 = DreamServiceUtils.floatBrightnessMethod_delegate$lambda$2();
            return floatBrightnessMethod_delegate$lambda$2;
        }
    });

    @NotNull
    private static final Lazy lowBrightnessFloat$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.aod.utils.DreamServiceUtils$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            float lowBrightnessFloat_delegate$lambda$3;
            lowBrightnessFloat_delegate$lambda$3 = DreamServiceUtils.lowBrightnessFloat_delegate$lambda$3();
            return Float.valueOf(lowBrightnessFloat_delegate$lambda$3);
        }
    });

    @NotNull
    private static final Lazy highBrightnessFloat$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.aod.utils.DreamServiceUtils$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            float highBrightnessFloat_delegate$lambda$4;
            highBrightnessFloat_delegate$lambda$4 = DreamServiceUtils.highBrightnessFloat_delegate$lambda$4();
            return Float.valueOf(highBrightnessFloat_delegate$lambda$4);
        }
    });

    @JvmStatic
    public static final int getDefaultLowBrightness() {
        return 1;
    }

    private DreamServiceUtils() {
    }

    private final int getDEFAULT_HIGH_BRIGHTNESS() {
        return ((Number) DEFAULT_HIGH_BRIGHTNESS$delegate.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int DEFAULT_HIGH_BRIGHTNESS_delegate$lambda$0() {
        int i = CommonUtils.BRIGHTNESS_ON;
        if (i <= 1) {
            return 16383;
        }
        return i;
    }

    private final Method getFloatBrightnessMethod() {
        return (Method) floatBrightnessMethod$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method floatBrightnessMethod_delegate$lambda$2() {
        try {
            Method method = DreamService.class.getMethod("setDozeScreenBrightness", Float.TYPE);
            Log.d(TAG, "Float brightness API available");
            return method;
        } catch (NoSuchMethodException unused) {
            Log.d(TAG, "Float brightness API not available, using int API");
            return null;
        }
    }

    private final float getLowBrightnessFloat() {
        return ((Number) lowBrightnessFloat$delegate.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float lowBrightnessFloat_delegate$lambda$3() {
        DreamServiceUtils dreamServiceUtils = INSTANCE;
        if (dreamServiceUtils.getFloatBrightnessMethod() == null) {
            Log.d(TAG, "lowBrightnessFloat skipped (no float API), default: 0.0");
            return 0.0f;
        }
        Float deviceFeatureFloat = dreamServiceUtils.getDeviceFeatureFloat("BRIGHTNESS_MIN_FLOAT");
        float floatValue = deviceFeatureFloat != null ? deviceFeatureFloat.floatValue() : dreamServiceUtils.getFloatSystemConfig("config_screenBrightnessSettingMinimumFloat", 0.0f);
        Log.d(TAG, "lowBrightnessFloat initialized: " + floatValue);
        return floatValue;
    }

    private final float getHighBrightnessFloat() {
        return ((Number) highBrightnessFloat$delegate.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float highBrightnessFloat_delegate$lambda$4() {
        DreamServiceUtils dreamServiceUtils = INSTANCE;
        if (dreamServiceUtils.getFloatBrightnessMethod() == null) {
            Log.d(TAG, "highBrightnessFloat skipped (no float API), default: 1.0");
            return 1.0f;
        }
        Float deviceFeatureFloat = dreamServiceUtils.getDeviceFeatureFloat("BRIGHTNESS_MAX_FLOAT");
        float floatValue = deviceFeatureFloat != null ? deviceFeatureFloat.floatValue() : dreamServiceUtils.getFloatSystemConfig("config_screenBrightnessSettingMaximumFloat", 1.0f);
        Log.d(TAG, "highBrightnessFloat initialized: " + floatValue);
        return floatValue;
    }

    @JvmStatic
    public static final boolean isSupportFloatBrightness() {
        return INSTANCE.getFloatBrightnessMethod() != null;
    }

    @JvmStatic
    public static final int getDefaultHighBrightness() {
        return INSTANCE.getDEFAULT_HIGH_BRIGHTNESS();
    }

    private final Float getDeviceFeatureFloat(String str) {
        try {
            return Float.valueOf(Class.forName("miui.os.DeviceFeature").getField(str).getFloat(null));
        } catch (Exception e) {
            Log.d(TAG, "DeviceFeature." + str + " not available: " + e.getMessage());
            return null;
        }
    }

    private final float getFloatSystemConfig(String str, float f) {
        try {
            Resources system = Resources.getSystem();
            int identifier = system.getIdentifier(str, "dimen", "android");
            if (identifier != 0) {
                TypedValue typedValue = new TypedValue();
                system.getValue(identifier, typedValue, true);
                if (typedValue.type == 4) {
                    return typedValue.getFloat();
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to get " + str, e);
        }
        return f;
    }

    private final float convertToFloatBrightness(int i) {
        if (i == -1 || i == 0) {
            return i;
        }
        if (i == getDEFAULT_HIGH_BRIGHTNESS()) {
            return getHighBrightnessFloat();
        }
        if (i != 1) {
            Log.w(TAG, "convertToFloatBrightness brightness:" + i + " not low(1), please confirm.");
        }
        return getLowBrightnessFloat();
    }

    @JvmStatic
    public static final void setDozeScreenState(@NotNull DreamService dreamService, int i) {
        Intrinsics.checkNotNullParameter(dreamService, "dreamService");
        try {
            dreamService.setDozeScreenState(i);
        } catch (Throwable th) {
            Log.e(TAG, "setDozeScreenState error, please adapt it, " + th.getMessage());
        }
        Log.d(TAG, "screen state set to: " + i);
    }

    @JvmStatic
    public static final void setDozeScreenBrightness(@NotNull DreamService dreamService, int i) {
        Intrinsics.checkNotNullParameter(dreamService, "dreamService");
        DreamServiceUtils dreamServiceUtils = INSTANCE;
        Method floatBrightnessMethod = dreamServiceUtils.getFloatBrightnessMethod();
        if (floatBrightnessMethod != null) {
            float convertToFloatBrightness = dreamServiceUtils.convertToFloatBrightness(i);
            try {
                floatBrightnessMethod.invoke(dreamService, Float.valueOf(convertToFloatBrightness));
                Log.d(TAG, "brightness set to float: " + convertToFloatBrightness + " (from int: " + i + ")");
                return;
            } catch (Exception e) {
                Log.e(TAG, "Float brightness invoke failed, fallback to int", e);
            }
        }
        try {
            dreamService.setDozeScreenBrightness(i);
        } catch (Throwable th) {
            Log.e(TAG, "setDozeScreenBrightness error, please adapt it, " + th.getMessage());
        }
        Log.d(TAG, "brightness set to: " + i);
    }

    @JvmStatic
    public static final void startDozing(@NotNull DreamService dreamService) {
        Intrinsics.checkNotNullParameter(dreamService, "dreamService");
        try {
            dreamService.startDozing();
        } catch (Throwable th) {
            Log.e(TAG, "startDozing error, please adapt it, " + th.getMessage());
        }
    }

    @JvmStatic
    public static final void setDebug(@NotNull DreamService dreamService, boolean z) {
        Intrinsics.checkNotNullParameter(dreamService, "dreamService");
        try {
            dreamService.setDebug(z);
        } catch (Throwable th) {
            Log.e(TAG, "setDebug error, please adapt it, " + th.getMessage());
        }
    }
}
