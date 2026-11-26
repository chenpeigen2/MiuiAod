package com.miui.keyguard.editor.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import com.miui.miwallpaper.material.utils.MiuiWallpaperColors;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import miui.os.Build;
import miuix.core.util.SystemProperties;
import miuix.os.DeviceHelper;

/* compiled from: CommonUtils.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class CommonUtils {
    public static ActivityManager activityManager;
    public static final CommonUtils INSTANCE = new CommonUtils();
    public static final String TAG = "CommonUtils";
    public static Pair[] darkCache = new Pair[0];

    public final boolean isFlipDevice(int i) {
        return i == 4;
    }

    public final boolean isFoldDevice(int i) {
        return i == 3;
    }

    public final boolean isPhoneDevice(int i) {
        return i == 1;
    }

    public final boolean isTabletDevice(int i) {
        return i == 2;
    }

    public final int parseInt(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return -1;
        }
    }

    public final float parseFloat(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (TextUtils.isEmpty(str)) {
            return -1.0f;
        }
        try {
            return Float.parseFloat(str);
        } catch (Exception unused) {
            return -1.0f;
        }
    }

    public final boolean isRuRegion() {
        return StringsKt.equals("RU", SystemProperties.get("ro.miui.build.region", "cn"), true);
    }

    public final boolean activityVisible(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return activity.getWindow().getDecorView().getVisibility() == 0;
    }

    public final boolean checkThemeSupportDownload(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Build.IS_INTERNATIONAL_BUILD) {
            return true;
        }
        ThemeProperty themeProperty = ThemeProperty.INSTANCE;
        if (themeProperty.isSupportDownload() != null) {
            Log.d(TAG, "checkThemeSupportDownload: cache is " + themeProperty.isSupportDownload());
            Boolean isSupportDownload = themeProperty.isSupportDownload();
            Intrinsics.checkNotNull(isSupportDownload);
            return isSupportDownload.booleanValue();
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            Bundle call = context.getContentResolver().call(Uri.parse("content://com.android.thememanager.theme_provider"), "isSupportDownload", (String) null, (Bundle) null);
            Boolean valueOf = call != null ? Boolean.valueOf(call.getBoolean("support")) : null;
            Log.d(TAG, "checkThemeSupportDownload: " + valueOf + ",consume time is " + (System.currentTimeMillis() - currentTimeMillis));
            if (valueOf != null) {
                return valueOf.booleanValue();
            }
            return false;
        } catch (Exception e) {
            Log.e(TAG, "checkThemeSupportDownload failed " + e);
            return false;
        }
    }

    public final Integer obtainHomeColumnNums(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            long currentTimeMillis = System.currentTimeMillis();
            String str = SystemProperties.get("ro.product.brand", "");
            String str2 = StringsKt.equals("Poco", str, true) ? "content://com.mi.android.globallauncher.launcher.settings" : "content://com.miui.home.launcher.settings";
            Bundle call = context.getContentResolver().call(Uri.parse(str2), "getRowColumnNums", (String) null, (Bundle) null);
            Integer valueOf = call != null ? Integer.valueOf(call.getInt("COLUMN_NUMS")) : null;
            Log.d(TAG, "obtainHomeColumnNums: " + valueOf + ",product brand is " + str + ",author is " + str2 + ",consume time is " + (System.currentTimeMillis() - currentTimeMillis));
            return valueOf;
        } catch (Exception e) {
            Log.e(TAG, "obtainHomeColumnNums failed " + e);
            return 0;
        }
    }

    public final int getDeskColorBlockForColumn(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPad()) {
            return deviceUtil.isDisplayLandScape(context) ? !z ? R.drawable.kg_miui_home_desktop_black_sw711dp_land : R.drawable.kg_miui_home_desktop_white_sw711dp_land : !z ? R.drawable.kg_miui_home_desktop_black_sw711dp_port : R.drawable.kg_miui_home_desktop_white_sw711dp_port;
        }
        if (!deviceUtil.isFold()) {
            return !z ? R.drawable.kg_miui_home_desktop_black_sw392dp : R.drawable.kg_miui_home_desktop_white_sw392dp;
        }
        if (!deviceUtil.isQ18()) {
            return deviceUtil.isDisplayLandScape(context) ? !z ? R.drawable.kg_miui_home_desktop_black_sw696dp_land : R.drawable.kg_miui_home_desktop_white_sw696dp_land : deviceUtil.isLargeDisplay(context) ? !z ? R.drawable.kg_miui_home_desktop_black_sw696dp_port : R.drawable.kg_miui_home_desktop_white_sw696dp_port : !z ? R.drawable.kg_miui_home_desktop_black_sw392dp : R.drawable.kg_miui_home_desktop_white_sw392dp;
        }
        if (deviceUtil.isDisplayLandScape(context)) {
            Log.d("wangmin", "getDeskColorBlockForColumn: isLandScape   ROTATION_90");
            return !z ? R.drawable.kg_miui_home_desktop_black_sw608dp_land : R.drawable.kg_miui_home_desktop_white_sw608dp_land;
        }
        if (!deviceUtil.isLargeDisplay(context)) {
            return !z ? R.drawable.kg_miui_home_desktop_black_sw424dp : R.drawable.kg_miui_home_desktop_white_sw424dp;
        }
        Log.d("wangmin", "getDeskColorBlockForColumn: isLandScape  ROTATION_0");
        return !z ? R.drawable.kg_miui_home_desktop_black_sw608dp_port : R.drawable.kg_miui_home_desktop_white_sw608dp_port;
    }

    public final int obtainHomeLayoutDrawable(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPad() || deviceUtil.isFold()) {
            return getDeskColorBlockForColumn(context, z);
        }
        String str = TAG;
        Log.d(str, "obtainHomeLayoutDrawable start,dark is " + z);
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = !z ? R.drawable.kg_miui_home_desktop_black : R.drawable.kg_miui_home_desktop_white;
        if (DeviceHelper.detectType(context) == 1 || DeviceHelper.detectType(context) == 4) {
            BuildersKt.launch(EditorActivityViewModel.Companion.getCoroutineScope(context), null, null, new CommonUtils$obtainHomeLayoutDrawable$1(context, intRef, z, null));
            Log.d(str, "obtainHomeLayoutDrawable end");
            return intRef.element;
        }
        Log.d(str, "obtainHomeLayoutDrawable not phone");
        return intRef.element;
    }

    public final synchronized boolean isDarkWallpaper(Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        for (Pair pair : darkCache) {
            WeakReference weakReference = (WeakReference) pair.component1();
            boolean booleanValue = ((Boolean) pair.component2()).booleanValue();
            if (weakReference.get() == bitmap) {
                return booleanValue;
            }
        }
        boolean z = true;
        if ((MiuiWallpaperColors.generateWallpaperColors(bitmap).getColorHints() & 1) != 0) {
            z = false;
        }
        Pair[] pairArr = darkCache;
        darkCache = pairArr.length == 0 ? new Pair[]{new Pair(new WeakReference(bitmap), Boolean.valueOf(z))} : new Pair[]{new Pair(new WeakReference(bitmap), Boolean.valueOf(z)), pairArr[0]};
        return z;
    }

    public final int detectType() {
        if (miuix.os.Build.IS_FOLD_INSIDE) {
            return 3;
        }
        if (miuix.os.Build.IS_FLIP) {
            return 4;
        }
        if (miuix.os.Build.IS_FOLD_OUTSIDE) {
            return 5;
        }
        if (miuix.os.Build.IS_TABLET) {
            return 2;
        }
        return miuix.os.Build.IS_AUTOMOTIVE ? 11 : 1;
    }

    public final boolean isPhoneOrFlipDevice(int i) {
        return isPhoneDevice(i) || isFlipDevice(i);
    }

    public final boolean isFlipOrFoldDevice() {
        int detectType = detectType();
        return isFlipDevice(detectType) || isFoldDevice(detectType);
    }

    public final boolean isActivityPinned(Context context) {
        ActivityManager activityManager2;
        if (context == null) {
            return false;
        }
        if (activityManager == null) {
            if (context instanceof Activity) {
                Object systemService = ((Activity) context).getApplicationContext().getSystemService("activity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                activityManager2 = (ActivityManager) systemService;
            } else {
                Object systemService2 = context.getSystemService("activity");
                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.ActivityManager");
                activityManager2 = (ActivityManager) systemService2;
            }
            activityManager = activityManager2;
        }
        ActivityManager activityManager3 = activityManager;
        return activityManager3 != null && activityManager3.getLockTaskModeState() == 2;
    }
}
