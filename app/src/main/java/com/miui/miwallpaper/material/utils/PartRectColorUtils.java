package com.miui.miwallpaper.material.utils;

import java.util.Set;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.provider.Settings;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.maml.folme.AnimatedProperty;
import com.miui.miwallpaper.material.utils.clockdesign.ClockDesignInfo;
import com.miui.miwallpaper.material.utils.clockdesign.RectCalculable;
import com.miui.miwallpaper.util.EffectSystemSettingUtils;
import com.miui.miwallpaper.util.SystemUtil;
import com.xiaomi.onetrack.util.ac;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import miui.os.Build;
import miui.util.MiuiMultiDisplayTypeInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class PartRectColorUtils {
    public static final boolean IS_FOLDABLE_DEVICE;
    public static final AtomicReference mStatusBarRect = new AtomicReference();
    public static final AtomicReference mClockStyleRect = new AtomicReference();
    public static final AtomicReference mFingerprintRect = new AtomicReference();
    public static final AtomicReference mBottomIconRect = new AtomicReference();
    public static final AtomicReference mMagazineScriptRect = new AtomicReference();
    public static final AtomicReference mOversizeCapsuleRect = new AtomicReference();
    public static final AtomicReference mFullImageRect = new AtomicReference();
    public static final AtomicReference mStatusBarRectLandscape = new AtomicReference();
    public static final AtomicReference mClockStyleRectLandscape = new AtomicReference();
    public static final AtomicReference mFingerprintRectLandscape = new AtomicReference();
    public static final AtomicReference mBottomIconRectLandscape = new AtomicReference();
    public static final AtomicReference mMagazineScriptRectLandscape = new AtomicReference();
    public static final AtomicReference mOversizeCapsuleLandscape = new AtomicReference();

    static {
        IS_FOLDABLE_DEVICE = isFoldDevices() || isFlipDevice();
    }

    public static Map getPartScreenRectUtils(Context context, String str, int[] iArr, float f, float f2, int i) {
        float f3;
        float f4;
        Object obj;
        float f5;
        float f6;
        float f7;
        float f8;
        Context context2 = context;
        Log.d("PartRectColorUtils", "getPartScreenRectUtils, clockStyleType=" + str + " clockTypeInfo=" + Arrays.toString(iArr));
        Rect bounds = ((WindowManager) context2.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getBounds();
        float min = (float) Math.min(bounds.width(), bounds.height());
        float max = (float) Math.max(bounds.width(), bounds.height());
        HashMap hashMap = new HashMap();
        float[] computeOffset = computeOffset(f, f2, min, max);
        initRect();
        boolean z = IS_FOLDABLE_DEVICE;
        float f9 = 392.0f;
        float f10 = 871.0f;
        if (z) {
            int[] foldDisplaySize = getFoldDisplaySize(context2, true);
            if (foldDisplaySize != null) {
                computeOffset = computeOffset(f, f2, foldDisplaySize[0], foldDisplaySize[1]);
                min = foldDisplaySize[0];
                max = foldDisplaySize[1];
            }
            if (isFoldDevices()) {
                f9 = 696.0f;
                f10 = 785.0f;
            }
        }
        float[] fArr = computeOffset;
        HashMap hashMap2 = hashMap;
        float f11 = f10;
        float f12 = min;
        float f13 = f9;
        float f14 = max;
        boolean z2 = i == 1 || i == 2;
        if (i != 2 && i != 8) {
            f6 = f14;
            f5 = f12;
            obj = "status_bar_rect";
        } else {
            if (!z) {
                f3 = f11;
                f4 = f13;
                obj = "status_bar_rect";
                if (isPad()) {
                    computeLandscapeRect(context, 4, str, iArr, f, f2, f14, f12, 1137.0f, 711.0f, hashMap2);
                    f6 = f14;
                    f5 = f12;
                    f3 = 1137.0f;
                    f4 = 711.0f;
                    computeRect(false, 4, context, str, iArr, f, f2, fArr, 711.0f, 1137.0f);
                } else {
                    f5 = f12;
                    f6 = f14;
                    computeRect(false, 1, context, str, iArr, f, f2, fArr, f4, f3);
                    context2 = context;
                    float f15 = f3;
                    f13 = f4;
                    f11 = f15;
                    hashMap2.put(obj, getCopyOfRect(mStatusBarRect));
                    hashMap2.put("clock_style_rect", getCopyOfRect(mClockStyleRect));
                    hashMap2.put("finger_print_rect", getCopyOfRect(mFingerprintRect));
                    hashMap2.put("bottom_icon_rect", getCopyOfRect(mBottomIconRect));
                    hashMap2.put("magazine_script_rect", getCopyOfRect(mMagazineScriptRect));
                    hashMap2.put("oversize_capsule_rect", getCopyOfRect(mOversizeCapsuleRect));
                    hashMap2.put("full_image_rect", getCopyOfRect(mFullImageRect));
                    Log.d("PartRectColorUtils", "getPartScreenRectUtils: " + hashMap2);
                }
            } else if (z2) {
                if (!isFlipDevice()) {
                    obj = "status_bar_rect";
                    computeLandscapeRect(context2, 2, str, iArr, f, f2, f14, f12, f11, f13, hashMap2);
                    f3 = f11;
                    f4 = f13;
                    f6 = f14;
                    f5 = f12;
                } else {
                    f3 = f11;
                    f4 = f13;
                    f6 = f14;
                    f5 = f12;
                    obj = "status_bar_rect";
                }
                computeRect(false, 2, context, str, iArr, f, f2, fArr, f4, f3);
            } else {
                if (isFoldDevices()) {
                    computeFoldSmallScreenRect(context, 3, str, iArr, f, f2, f12, f14, 392.0f, 871.0f, hashMap2);
                }
                Log.d("PartRectColorUtils", "getPartScreenRectUtils: small rect " + hashMap2);
                return hashMap2;
            }
            context2 = context;
            float f152 = f3;
            f13 = f4;
            f11 = f152;
            hashMap2.put(obj, getCopyOfRect(mStatusBarRect));
            hashMap2.put("clock_style_rect", getCopyOfRect(mClockStyleRect));
            hashMap2.put("finger_print_rect", getCopyOfRect(mFingerprintRect));
            hashMap2.put("bottom_icon_rect", getCopyOfRect(mBottomIconRect));
            hashMap2.put("magazine_script_rect", getCopyOfRect(mMagazineScriptRect));
            hashMap2.put("oversize_capsule_rect", getCopyOfRect(mOversizeCapsuleRect));
            hashMap2.put("full_image_rect", getCopyOfRect(mFullImageRect));
            Log.d("PartRectColorUtils", "getPartScreenRectUtils: " + hashMap2);
        }
        float f16 = f11;
        float f17 = f13;
        if (i != 1 && i != 4) {
            return hashMap2;
        }
        if (!z) {
            float f18 = f6;
            float f19 = f5;
            if (isPad()) {
                ClockDesignInfo.StatusBarDesign statusBarDesign = ClockDesignInfo.STATUS_BAR_DESIGN;
                computeStatusBarRect(true, true, f, f2, f18, f19, 1137.0f, 711.0f, hashMap2, statusBarDesign);
                hashMap2 = hashMap2;
                computeStatusBarRect(false, true, f, f2, f19, f18, 711.0f, 1137.0f, hashMap2, statusBarDesign);
            } else {
                computeStatusBarRect(false, true, f, f2, f19, f18, f17, f16, hashMap2, ClockDesignInfo.STATUS_BAR_DESIGN);
            }
        } else if (z2) {
            if (isFlipDevice()) {
                f7 = f6;
                f8 = f5;
            } else {
                float f20 = f6;
                float f21 = f5;
                computeStatusBarRect(true, true, f, f2, f20, f21, f16, f17, hashMap2, ClockDesignInfo.STATUS_BAR_DESIGN);
                f7 = f20;
                f8 = f21;
                f16 = f16;
                f17 = f17;
                hashMap2 = hashMap2;
            }
            computeStatusBarRect(false, true, f, f2, f8, f7, f17, f16, hashMap2, ClockDesignInfo.STATUS_BAR_DESIGN);
        } else {
            float f22 = f6;
            float f23 = f5;
            if (isFoldDevices()) {
                int[] foldDisplaySize2 = getFoldDisplaySize(context2, false);
                if (foldDisplaySize2 != null) {
                    float f24 = foldDisplaySize2[0];
                    f22 = foldDisplaySize2[1];
                    f23 = f24;
                }
                computeStatusBarRect(true, false, f, f2, f23, f22, 392.0f, 871.0f, hashMap2, ClockDesignInfo.STATUS_BAR_DESIGN);
            } else {
                computeFlipSmallScreenRect(context2, 3, str, iArr, f, f2, f23, f22, 372.0f, 428.0f, hashMap2);
            }
            hashMap2.put("status_bar_rect_small_screen", getCopyOfRect(mStatusBarRect));
            return hashMap2;
        }
        if (isFoldDevices()) {
            hashMap2.put("status_bar_rect_landscape", getCopyOfRect(mStatusBarRectLandscape));
        }
        if (isPad()) {
            hashMap2.put("status_bar_rect_landscape", getCopyOfRect(mStatusBarRectLandscape));
        }
        hashMap2.put(obj, getCopyOfRect(mStatusBarRect));
        return hashMap2;
    }

    public static void computeRect(boolean z, int i, Context context, String str, int[] iArr, float f, float f2, float[] fArr, float f3, float f4) {
        RectCalculable.fromType(str).computeImageRect(z, i, context, str, iArr, f, f2, fArr[0], fArr[1], f3, f4);
    }

    public static void computeLandscapeRect(Context context, int i, String str, int[] iArr, float f, float f2, float f3, float f4, float f5, float f6, Map map) {
        float[] computeOffset = computeOffset(f, f2, f3, f4);
        initLandscapeRect();
        computeRect(true, i, context, str, iArr, f, f2, computeOffset, f5, f6);
        map.put("status_bar_rect_landscape", getCopyOfRect(mStatusBarRectLandscape));
        map.put("clock_style_rect_landscape", getCopyOfRect(mClockStyleRectLandscape));
        map.put("finger_print_rect_landscape", getCopyOfRect(mFingerprintRectLandscape));
        map.put("bottom_icon_rect_landscape", getCopyOfRect(mBottomIconRectLandscape));
        map.put("magazine_script_rect_landscape", getCopyOfRect(mMagazineScriptRectLandscape));
        map.put("oversize_capsule_rect_landscape", getCopyOfRect(mOversizeCapsuleLandscape));
    }

    public static void computeStatusBarRect(boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, float f6, Map map, ClockDesignInfo.StatusBarDesign statusBarDesign) {
        if (!z2) {
            float[] computeOffset = computeOffset(f, f2, f3, f4);
            computeCommonStatusBarRect(false, f, f2, computeOffset[0], computeOffset[1], f5, f6, statusBarDesign);
        } else if (z) {
            float[] computeOffset2 = computeOffset(f, f2, f3, f4);
            mStatusBarRectLandscape.set(new Rect());
            computeCommonStatusBarRect(z, f, f2, computeOffset2[0], computeOffset2[1], f5, f6, statusBarDesign);
        } else {
            float[] computeOffset3 = computeOffset(f, f2, f3, f4);
            computeCommonStatusBarRect(z, f, f2, computeOffset3[0], computeOffset3[1], f5, f6, statusBarDesign);
        }
    }

    public static void computeFoldSmallScreenRect(Context context, int i, String str, int[] iArr, float f, float f2, float f3, float f4, float f5, float f6, Map map) {
        float f7;
        float f8;
        int[] foldDisplaySize = getFoldDisplaySize(context, false);
        if (foldDisplaySize != null) {
            f7 = foldDisplaySize[0];
            f8 = foldDisplaySize[1];
        } else {
            f7 = f3;
            f8 = f4;
        }
        computeRect(false, i, context, str, iArr, f, f2, computeOffset(f, f2, f7, f8), f5, f6);
        map.put("status_bar_rect_small_screen", getCopyOfRect(mStatusBarRect));
        map.put("clock_style_rect_small_screen", getCopyOfRect(mClockStyleRect));
        map.put("finger_print_rect_small_screen", getCopyOfRect(mFingerprintRect));
        map.put("bottom_icon_rect_small_screen", getCopyOfRect(mBottomIconRect));
        map.put("magazine_script_rect_small_screen", getCopyOfRect(mMagazineScriptRect));
        map.put("oversize_capsule_rect_small_screen", getCopyOfRect(mOversizeCapsuleRect));
    }

    public static void computeFlipSmallScreenRect(Context context, int i, String str, int[] iArr, float f, float f2, float f3, float f4, float f5, float f6, Map map) {
        int[] foldDisplaySize = getFoldDisplaySize(context, false);
        if (foldDisplaySize != null) {
            f3 = foldDisplaySize[0];
            f4 = foldDisplaySize[1];
        }
        float[] computeOffset = computeOffset(f, f2, f3, f4);
        computeCommonStatusBarRect(false, f, f2, computeOffset[0], computeOffset[1], f5, f6, ClockDesignInfo.STATUS_BAR_DESIGN_FLIP_SMALL_SCREEN);
    }

    public static void initRect() {
        mStatusBarRect.set(new Rect());
        mClockStyleRect.set(new Rect());
        mFingerprintRect.set(new Rect());
        mBottomIconRect.set(new Rect());
        mMagazineScriptRect.set(new Rect());
        mOversizeCapsuleRect.set(new Rect());
    }

    public static void initLandscapeRect() {
        mStatusBarRectLandscape.set(new Rect());
        mClockStyleRectLandscape.set(new Rect());
        mFingerprintRectLandscape.set(new Rect());
        mBottomIconRectLandscape.set(new Rect());
        mMagazineScriptRectLandscape.set(new Rect());
        mOversizeCapsuleLandscape.set(new Rect());
    }

    public static void setClockStyleRect(boolean z, Rect rect) {
        if (z) {
            mClockStyleRectLandscape.set(rect);
        } else {
            mClockStyleRect.set(rect);
        }
    }

    public static void setMagazineScriptRect(boolean z, Rect rect) {
        if (z) {
            mMagazineScriptRectLandscape.set(rect);
        } else {
            mMagazineScriptRect.set(rect);
        }
    }

    public static void setOversizeCapsuleRect(boolean z, Rect rect) {
        if (z) {
            mOversizeCapsuleLandscape.set(rect);
        } else {
            mOversizeCapsuleRect.set(rect);
        }
    }

    public static void computeCommonStatusBarRect(boolean z, float f, float f2, float f3, float f4, float f5, float f6, ClockDesignInfo.StatusBarDesign statusBarDesign) {
        int i = (int) (f3 / 2.0f);
        int i2 = (int) (f4 / 2.0f);
        int i3 = (int) (((f2 - f4) * statusBarDesign.height) / f6);
        int i4 = (int) f;
        Rect rect = new Rect(i, 0, i4 - i, i3);
        if (f3 >= 1.0f) {
            rect.set(i, 0, (int) (f - i), i3);
        } else if (f4 > 1.0f) {
            rect.set(0, i2, i4, i3 + i2);
        }
        if (z) {
            mStatusBarRectLandscape.set(rect);
        } else {
            mStatusBarRect.set(rect);
        }
    }

    public static void computeCommonClockStyleRect(boolean z, float f, float f2, float f3, float f4, float f5, float f6) {
        computeGlobalColor(z ? "clock_style_rect_landscape" : "clock_style_rect", f, f2, f3, f4);
    }

    public static void computeFullImageRect(float f, float f2, float f3, float f4) {
        computeGlobalColor("full_image_rect", f, f2, f3, f4);
    }

    public static void computeGlobalColor(String str, float f, float f2, float f3, float f4) {
        char c;
        int i = (int) (f3 / 2.0f);
        int i2 = (int) (f4 / 2.0f);
        int i3 = (int) f;
        int i4 = (int) f2;
        Rect rect = new Rect(i, i2, i3 - i, i4 - i2);
        int hashCode = str.hashCode();
        if (hashCode == -800661373) {
            if (str.equals("clock_style_rect")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != -790602248) {
            if (hashCode == -88259073 && str.equals("clock_style_rect_landscape")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals("full_image_rect")) {
                c = 2;
            }
            c = 65535;
        }
        if (c == 0) {
            mClockStyleRect.set(rect);
        } else if (c == 1) {
            mClockStyleRectLandscape.set(rect);
        } else {
            mFullImageRect.set(new Rect(0, 0, i3, i4));
        }
    }

    public static void computeIconAndFingerPrintRect(boolean z, float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = (int) (((f2 - f4) * ClockDesignInfo.CLASSIC_CLOCK_DESIGN.height) / f6);
        int i = (int) (f2 - f7);
        int i2 = (int) f;
        int i3 = (int) f2;
        Rect rect = new Rect(0, i, i2, i3);
        if (f3 >= 1.0f) {
            int i4 = ((int) f3) / 2;
            rect.set(i4, i, (int) (f - i4), i3);
        } else if (f4 > 1.0f) {
            float f8 = f2 - ((int) (f4 / 2.0f));
            rect.set(0, (int) (f8 - f7), i2, (int) f8);
        }
        if (z) {
            mBottomIconRectLandscape.set(rect);
            mFingerprintRectLandscape.set(rect);
        } else {
            mBottomIconRect.set(rect);
            mFingerprintRect.set(rect);
        }
    }

    public static Map convertScreenRectsToBitmapRects(Context context, Map map, float f, float f2, int i) {
        float[] screenSizeForWhich = getScreenSizeForWhich(context, i);
        float f3 = screenSizeForWhich[0];
        float f4 = screenSizeForWhich[1];
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : (Set<Map.Entry>) map.entrySet()) {
            Rect rect = (Rect) entry.getValue();
            if (rect == null || rect.isEmpty()) {
                hashMap.put((String) entry.getKey(), new Rect());
            } else {
                boolean isScreenOrientationLandscape = EffectSystemSettingUtils.isScreenOrientationLandscape(context);
                hashMap.put((String) entry.getKey(), screenRectToBitmapRect(rect, isScreenOrientationLandscape ? f4 : f3, isScreenOrientationLandscape ? f3 : f4, f, f2));
            }
        }
        Log.d("PartRectColorUtils", "convertScreenRectsToBitmapRects: which=" + i + " screen=[" + f3 + AnimatedProperty.PROPERTY_NAME_X + f4 + "] bitmap=[" + f + AnimatedProperty.PROPERTY_NAME_X + f2 + "] result=" + hashMap);
        return hashMap;
    }

    public static Rect screenRectToBitmapRect(Rect rect, float f, float f2, float f3, float f4) {
        if (f <= TextStyleCategoryInfo.MAX_TEXTSIZE || f2 <= TextStyleCategoryInfo.MAX_TEXTSIZE || f3 <= TextStyleCategoryInfo.MAX_TEXTSIZE || f4 <= TextStyleCategoryInfo.MAX_TEXTSIZE) {
            Log.w("PartRectColorUtils", "screenRectToBitmapRect: invalid dimensions, screen=[" + f + AnimatedProperty.PROPERTY_NAME_X + f2 + "] bitmap=[" + f3 + AnimatedProperty.PROPERTY_NAME_X + f4 + "]");
            return new Rect(0, 0, (int) f3, (int) f4);
        }
        Log.d("PartRectColorUtils", "screenRectToBitmapRect: screen=[" + f + AnimatedProperty.PROPERTY_NAME_X + f2 + "] bitmap=[" + f3 + AnimatedProperty.PROPERTY_NAME_X + f4 + "]");
        float max = Math.max(f / f3, f2 / f4);
        float f5 = ((f3 * max) - f) / 2.0f;
        float f6 = ((f4 * max) - f2) / 2.0f;
        int round = Math.round((((float) rect.left) + f5) / max);
        int round2 = Math.round((((float) rect.top) + f6) / max);
        int round3 = Math.round((((float) rect.right) + f5) / max);
        int round4 = Math.round((((float) rect.bottom) + f6) / max);
        int i = (int) f3;
        int i2 = (int) f4;
        int clamp = clamp(round, 0, i);
        int clamp2 = clamp(round2, 0, i2);
        int clamp3 = clamp(round3, 0, i);
        int clamp4 = clamp(round4, 0, i2);
        if (clamp >= clamp3 || clamp2 >= clamp4) {
            Log.w("PartRectColorUtils", "screenRectToBitmapRect: converted rect is empty, fallback to full bitmap. screenRect=" + rect + " bitmapRect=[" + clamp + ac.b + clamp2 + ac.b + clamp3 + ac.b + clamp4 + "]");
            return new Rect(0, 0, i, i2);
        }
        return new Rect(clamp, clamp2, clamp3, clamp4);
    }

    public static float[] getScreenSizeForWhich(Context context, int i) {
        int[] foldDisplaySize;
        boolean z = i == 4 || i == 8;
        if (IS_FOLDABLE_DEVICE && (foldDisplaySize = getFoldDisplaySize(context, !z)) != null) {
            return new float[]{Math.min(foldDisplaySize[0], foldDisplaySize[1]), Math.max(foldDisplaySize[0], foldDisplaySize[1])};
        }
        Rect bounds = ((WindowManager) context.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getBounds();
        return new float[]{Math.min(bounds.width(), bounds.height()), Math.max(bounds.width(), bounds.height())};
    }

    public static int clamp(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    public static float[] computeOffset(float f, float f2, float f3, float f4) {
        float min = Math.min(f / f3, f2 / f4);
        float abs = Math.abs(f3 - (f / min)) * min;
        float abs2 = Math.abs(f4 - (f2 / min)) * min;
        Log.d("PartRectColorUtils", "computeOffset, offsetX=" + abs + ", offsetY=" + abs2);
        return new float[]{abs, abs2};
    }

    public static int getWallpaperEffectType(Context context, int i) {
        return Settings.Secure.getInt(context.getContentResolver(), "wallpaper_effect_type_" + i, 0);
    }

    public static boolean isFoldDevices() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return ((Integer) cls.getMethod("getInt", String.class, Integer.TYPE).invoke(cls, "persist.sys.muiltdisplay_type", 0)).intValue() == 2;
        } catch (Throwable th) {
            Log.e("PartRectColorUtils", "isFoldDevices fail : ", th);
            return false;
        }
    }

    public static boolean isFlipDevice() {
        try {
            Object invoke = MiuiMultiDisplayTypeInfo.class.getMethod("isFlipDevice", new Class[0]).invoke(MiuiMultiDisplayTypeInfo.class, new Object[0]);
            if (invoke instanceof Boolean) {
                return ((Boolean) invoke).booleanValue();
            }
        } catch (Exception e) {
            Log.e("PartRectColorUtils", "isFlipDevice fail", e);
        }
        return false;
    }

    public static boolean isPad() {
        return Build.IS_TABLET;
    }

    public static int[] getFoldDisplaySize(Context context, boolean z) {
        Display display;
        Display[] displays = ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplays("android.hardware.display.category.ALL_INCLUDING_DISABLED");
        if (displays.length != 2 || (display = displays[0]) == null || displays[1] == null) {
            return null;
        }
        Display display2 = display.getMode().getPhysicalWidth() < displays[1].getMode().getPhysicalWidth() ? displays[0] : displays[1];
        Display display3 = displays[0].getMode().getPhysicalWidth() < displays[1].getMode().getPhysicalWidth() ? displays[1] : displays[0];
        if (z) {
            display2 = display3;
        }
        return new int[]{display2.getMode().getPhysicalWidth(), display2.getMode().getPhysicalHeight()};
    }

    public static int[] getCurrentLockScreenInfo(Context context) {
        int i;
        int i2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        boolean isOS3KeyguardEditorAtLeast = SystemUtil.isOS3KeyguardEditorAtLeast(context);
        String string = Settings.Secure.getString(context.getContentResolver(), isOS3KeyguardEditorAtLeast ? "constant_template_editor_info" : "constant_lockscreen_info");
        if (string != null) {
            try {
                if (isOS3KeyguardEditorAtLeast) {
                    JSONObject optJSONObject = new JSONObject(string).optJSONObject("lockscreenInfo");
                    if (optJSONObject != null) {
                        jSONObject = optJSONObject.optJSONObject("clockInfo");
                        jSONObject2 = optJSONObject.optJSONObject("signatureInfo");
                    } else {
                        jSONObject = null;
                        jSONObject2 = null;
                    }
                    i = jSONObject != null ? jSONObject.getInt("style") : -1;
                    if (jSONObject2 != null) {
                        i2 = jSONObject2.getInt("alignment");
                        Log.d("PartRectColorUtils", "getCurrentLockScreenInfo, clockStyle = " + i + ", alignment = " + i2);
                        return new int[]{i, i2};
                    }
                    i2 = -1;
                    Log.d("PartRectColorUtils", "getCurrentLockScreenInfo, clockStyle = " + i + ", alignment = " + i2);
                    return new int[]{i, i2};
                }
                JSONObject jSONObject3 = new JSONObject(string);
                JSONObject optJSONObject2 = jSONObject3.optJSONObject("clockInfo");
                int i3 = optJSONObject2 != null ? optJSONObject2.getInt("style") : -1;
                JSONObject optJSONObject3 = jSONObject3.optJSONObject("signatureInfo");
                if (optJSONObject3 != null) {
                    int i4 = optJSONObject3.getInt("alignment");
                    i = i3;
                    i2 = i4;
                    Log.d("PartRectColorUtils", "getCurrentLockScreenInfo, clockStyle = " + i + ", alignment = " + i2);
                    return new int[]{i, i2};
                }
                i = i3;
                i2 = -1;
                Log.d("PartRectColorUtils", "getCurrentLockScreenInfo, clockStyle = " + i + ", alignment = " + i2);
                return new int[]{i, i2};
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return new int[]{-1, -1};
    }

    public static Rect getCopyOfRect(AtomicReference atomicReference) {
        Rect rect = (Rect) atomicReference.get();
        return rect != null ? new Rect(rect) : new Rect();
    }
}
