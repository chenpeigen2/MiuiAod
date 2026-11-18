package com.miui.aod.util;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowUtils.kt */
@Metadata
/* loaded from: classes.dex */
public final class WindowUtils {
    public static final WindowUtils INSTANCE = new WindowUtils();

    public final int getWidthPixel(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return getWindowSize(ctx).x;
    }

    public final Point getWindowSize(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Point windowSize = miuix.core.util.WindowUtils.getWindowSize(ctx);
        Intrinsics.checkNotNullExpressionValue(windowSize, "getWindowSize(...)");
        return windowSize;
    }

    public final boolean windowEquals(Point original, Point current) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(current, "current");
        return Intrinsics.areEqual(original, current);
    }

    public final PointF scale(Point original, Point current) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(current, "current");
        return new PointF(current.x / original.x, current.y / original.y);
    }
}
