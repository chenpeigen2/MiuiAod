package com.miui.keyguard.editor.utils;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.Log;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.maml.folme.AnimatedProperty;
import java.nio.IntBuffer;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import miuix.core.util.SystemProperties;

/* compiled from: HierarchyAvoidDebugLogger.kt */
@Metadata
/* loaded from: classes2.dex */
public final class HierarchyAvoidDebugLogger {
    public static final HierarchyAvoidDebugLogger INSTANCE = new HierarchyAvoidDebugLogger();
    public static final boolean DEBUG_LOG = SystemProperties.getBoolean("persist.sysui.depth_avoid_debug", false);

    public static final void logSetUpAvoidRect(Rect rect, int i, int i2, double d, double d2) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (DEBUG_LOG) {
            int width = rect.width() * rect.height();
            double d3 = 100;
            Log.d("HierarchyImageAvoidCutController", "setUpAvoidRect: rect=" + rect + ", size=" + rect.width() + AnimatedProperty.PROPERTY_NAME_X + rect.height() + ", totalPixels=" + width + ", imageThreshold=" + i + "(" + ((int) (d * d3)) + "%), videoThreshold=" + i2 + "(" + ((int) (d2 * d3)) + "%)");
        }
    }

    public static final void logAvoidResult(Rect checkRect, int i, int i2, int i3, boolean z, double d, double d2) {
        Intrinsics.checkNotNullParameter(checkRect, "checkRect");
        if (DEBUG_LOG) {
            int width = checkRect.width() * checkRect.height();
            float f = width > 0 ? (i * 100.0f) / width : TextStyleCategoryInfo.MAX_TEXTSIZE;
            double d3 = z ? d2 * 100 : 100 * d;
            if (z) {
                i2 = i3;
            }
            boolean z2 = i >= i2;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            String format2 = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            Log.d("HierarchyImageAvoidCutController", "calculateUnAlphaPercent: opaquePixels=" + i + "/" + width + " (" + format + "%), threshold=" + format2 + "%, result=" + (z2 ? "BLOCK(avoid)" : "ALLOW(depth on)"));
        }
    }

    public static final void logAvoidOutline(Rect checkRect, IntBuffer intBuffer) {
        Intrinsics.checkNotNullParameter(checkRect, "checkRect");
        if (DEBUG_LOG && intBuffer != null) {
            int width = checkRect.width();
            int height = checkRect.height();
            int coerceAtMost = RangesKt.coerceAtMost(24, width);
            int coerceAtMost2 = RangesKt.coerceAtMost(6, height);
            if (coerceAtMost <= 0 || coerceAtMost2 <= 0) {
                return;
            }
            int i = width / coerceAtMost;
            int i2 = height / coerceAtMost2;
            StringBuilder sb = new StringBuilder();
            sb.append("avoidOutline: checkRect=" + checkRect + " " + width + AnimatedProperty.PROPERTY_NAME_X + height + "\n");
            for (int i3 = 0; i3 < coerceAtMost2; i3++) {
                sb.append("avoidOutline: [");
                for (int i4 = 0; i4 < coerceAtMost; i4++) {
                    int coerceIn = (RangesKt.coerceIn((i3 * i2) + (i2 / 2), 0, height - 1) * width) + RangesKt.coerceIn((i4 * i) + (i / 2), 0, width - 1);
                    sb.append((coerceIn >= intBuffer.limit() || Color.alpha(intBuffer.get(coerceIn)) <= 5) ? '.' : '#');
                }
                sb.append("]\n");
            }
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            Log.d("HierarchyImageAvoidCutController", StringsKt.trimEnd(sb2).toString());
        }
    }
}
