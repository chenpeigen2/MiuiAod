package com.miui.keyguard.editor.utils;

import android.content.Context;
import android.content.res.Configuration;
import com.miui.keyguard.editor.utils.DeviceScreenshotHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MiuiClockScreenshotHelper.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MiuiClockScreenshotHelper {
    public static final MiuiClockScreenshotHelper INSTANCE = new MiuiClockScreenshotHelper();

    public final Context createScreenshotConfiguration(DeviceScreenshotHelper.ScreenshotContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Configuration configuration = new Configuration();
        configuration.setTo(context.getResources().getConfiguration());
        if (configuration.orientation == 0) {
            configuration.orientation = 1;
        }
        return context.createConfigurationContext(configuration);
    }
}
