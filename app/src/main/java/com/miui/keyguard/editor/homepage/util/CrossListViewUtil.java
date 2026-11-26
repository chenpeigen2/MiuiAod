package com.miui.keyguard.editor.homepage.util;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CrossListViewUtil.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CrossListViewUtil {
    public static final CrossListViewUtil INSTANCE = new CrossListViewUtil();

    public final Point requireDisplayRealSize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Point point = new Point();
        Display display = context.getDisplay();
        if (display != null) {
            display.getRealSize(point);
        }
        return point;
    }

    public final float calculateTemplateViewHeightByRealRatio(float f, Point realSize) {
        Intrinsics.checkNotNullParameter(realSize, "realSize");
        return f / ((realSize.x * 1.0f) / realSize.y);
    }

    public static /* synthetic */ float calculateTemplateContainerHeight$default(CrossListViewUtil crossListViewUtil, Context context, float f, Point point, float f2, int i, Object obj) {
        if ((i & 4) != 0) {
            point = null;
        }
        return crossListViewUtil.calculateTemplateContainerHeight(context, f, point, f2);
    }

    public final float calculateTemplateContainerHeight(Context context, float f, Point point, float f2) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (point == null) {
            point = requireDisplayRealSize(context);
        }
        float f3 = f2 * 2;
        return calculateTemplateViewHeightByRealRatio(f - f3, point) + f3;
    }
}
