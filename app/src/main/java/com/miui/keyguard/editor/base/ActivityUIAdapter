package com.miui.keyguard.editor.base;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import com.miui.keyguard.editor.EditorActivity;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.utils.DeviceUtil;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActivityUIAdapter.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ActivityUIAdapter {
    public static final Companion Companion = new Companion(null);
    public final EditorDisplayListener mDisplayListener;
    public int orientation;
    public int screenWidthDp;

    public ActivityUIAdapter(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mDisplayListener = new EditorDisplayListener(new WeakReference(activity));
        this.screenWidthDp = activity.getResources().getConfiguration().screenWidthDp;
        this.orientation = activity.getResources().getConfiguration().orientation;
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isJ18() || deviceUtil.isPhone()) {
            activity.setRequestedOrientation(1);
        }
    }

    /* compiled from: ActivityUIAdapter.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final boolean isLightTheme(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.isLightTheme});
            boolean z = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
            return z;
        }

        public final void correctActivityResource(Context context) {
            if (context != null) {
                context.getResources().updateConfiguration(context.getResources().getConfiguration(), ActivityUIAdapter.Companion.displayMetrics(context));
            }
        }

        public final DisplayMetrics displayMetrics(Context context) {
            if (!DeviceUtil.INSTANCE.isFold()) {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
                return displayMetrics;
            }
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                DisplayMetrics displayMetrics2 = new DisplayMetrics();
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                if (defaultDisplay != null) {
                    defaultDisplay.getRealMetrics(displayMetrics2);
                }
                return displayMetrics2;
            }
            DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
            Intrinsics.checkNotNullExpressionValue(displayMetrics3, "getDisplayMetrics(...)");
            return displayMetrics3;
        }
    }

    public static /* synthetic */ void onConfigurationChanged$default(ActivityUIAdapter activityUIAdapter, Activity activity, Configuration configuration, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        activityUIAdapter.onConfigurationChanged(activity, configuration, z);
    }

    public final void onConfigurationChanged(Activity activity, Configuration newConfig, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (this.screenWidthDp != newConfig.screenWidthDp || this.orientation != newConfig.orientation || z) {
            resetNewConfig(activity, newConfig);
            this.screenWidthDp = newConfig.screenWidthDp;
            this.orientation = newConfig.orientation;
        }
        activity.getResources().updateConfiguration(newConfig, Companion.displayMetrics(activity));
    }

    public final void resetNewConfig(Activity activity, Configuration configuration) {
        Display display = activity.getDisplay();
        Integer valueOf = display != null ? Integer.valueOf(display.getDisplayId()) : null;
        if (valueOf == null) {
            Log.w("ActivityUIAdapter", "can't get displayId");
            return;
        }
        Log.i("ActivityUIAdapter", "old config " + configuration);
        int i = configuration.densityDpi;
        int initialDensityDpi = DeviceUtil.INSTANCE.initialDensityDpi(valueOf.intValue());
        configuration.densityDpi = initialDensityDpi;
        float f = i;
        configuration.screenWidthDp = (int) (((configuration.screenWidthDp * 1.0f) * f) / initialDensityDpi);
        configuration.screenHeightDp = (int) (((configuration.screenHeightDp * 1.0f) * f) / initialDensityDpi);
        configuration.smallestScreenWidthDp = (int) Math.ceil(((configuration.smallestScreenWidthDp * 1.0f) * f) / initialDensityDpi);
        Log.i("ActivityUIAdapter", "new config " + configuration);
    }

    public final void initNightMode(EditorActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity.getApplicationContext().getResources().getConfiguration().uiMode & 48) == 32) {
            Log.d("ActivityUIAdapter", "initNightMode: UI_MODE_NIGHT");
            activity.setTheme(activity.getTheme(true));
        } else if ((activity.getApplicationContext().getResources().getConfiguration().uiMode & 48) == 16) {
            Log.d("ActivityUIAdapter", "initNightMode: UI_MODE_LIGHT");
            activity.setTheme(activity.getTheme(false));
        }
    }

    public final void registerDisplayListener(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (DeviceUtil.INSTANCE.isPhone()) {
            return;
        }
        Object systemService = context.getSystemService("display");
        DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.mDisplayListener, new Handler(Looper.getMainLooper()));
        }
    }

    public final void unregisterDisplayListener(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (DeviceUtil.INSTANCE.isPhone()) {
            return;
        }
        Object systemService = context.getSystemService("display");
        DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
        if (displayManager != null) {
            displayManager.unregisterDisplayListener(this.mDisplayListener);
        }
    }

    public final void updateNightMode(EditorActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean isLightTheme = Companion.isLightTheme(activity);
        if ((activity.getApplicationContext().getResources().getConfiguration().uiMode & 48) == 32) {
            Log.d("ActivityUIAdapter", "updateNightMode: UI_MODE_NIGHT");
            if (isLightTheme) {
                activity.setTheme(activity.getTheme(true));
                Configuration configuration = activity.getResources().getConfiguration();
                Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
                onConfigurationChanged(activity, configuration, true);
                clearAllDrawable(activity);
                return;
            }
            return;
        }
        if ((activity.getApplicationContext().getResources().getConfiguration().uiMode & 48) == 16) {
            Log.d("ActivityUIAdapter", "updateNightMode: UI_MODE_LIGHT");
            if (isLightTheme) {
                return;
            }
            activity.setTheme(activity.getTheme(false));
            Configuration configuration2 = activity.getResources().getConfiguration();
            Intrinsics.checkNotNullExpressionValue(configuration2, "getConfiguration(...)");
            onConfigurationChanged(activity, configuration2, true);
            clearAllDrawable(activity);
        }
    }

    public final void clearAllDrawable(EditorActivity editorActivity) {
        Object m1054constructorimpl;
        Resources resources = editorActivity.getResources();
        try {
            Result.Companion companion = Result.Companion;
            Method method = resources.getClass().getMethod("getImpl", new Class[0]);
            method.setAccessible(true);
            Object invoke = method.invoke(resources, new Object[0]);
            Method method2 = invoke.getClass().getMethod("clearAllCaches", new Class[0]);
            method2.setAccessible(true);
            m1054constructorimpl = (method2.invoke(invoke, new Object[0]));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m1054constructorimpl = (ResultKt.createFailure(th));
        }
        Throwable m1056exceptionOrNullimpl = ((m1054constructorimpl) instanceof kotlin.Result.Failure ? ((kotlin.Result.Failure) (m1054constructorimpl)).exception : null);
        if (m1056exceptionOrNullimpl == null) {
            return;
        }
        Log.w("ActivityUIAdapter", "clear drawable error:" + m1056exceptionOrNullimpl);
    }
}
