package com.miui.keyguard.editor.settings.util;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.window.embedding.ActivityEmbeddingController;
import androidx.window.embedding.SplitController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActivityEmbeddingUtils.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ActivityEmbeddingUtils {
    public static final ActivityEmbeddingUtils INSTANCE = new ActivityEmbeddingUtils();

    public static final boolean isSplitEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean areEqual = Intrinsics.areEqual(SplitController.Companion.getInstance(context).getSplitSupportStatus(), SplitController.SplitSupportStatus.SPLIT_AVAILABLE);
        Log.d("ActivityEmbeddingUtils", "isSplitEnabled: " + areEqual);
        return areEqual;
    }

    public static final boolean isActivityAlreadyEmbedded(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean z = false;
        if (!(activity instanceof Activity)) {
            return false;
        }
        if (isSplitEnabled(activity) && ActivityEmbeddingController.Companion.getInstance(activity).isActivityEmbedded((Activity) activity)) {
            z = true;
        }
        Log.d("ActivityEmbeddingUtils", "isActivityAlreadyEmbedded: " + z);
        return z;
    }
}
