package com.miui.clock.utils;

import android.content.Context;
import android.graphics.RectF;
import android.util.Log;
import com.miui.aod.category.TextStyleCategoryInfo;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: VariableFontQueryUtils.kt */
@Metadata
/* loaded from: classes.dex */
public final class VariableFontQueryUtils {
    public static final Companion Companion = new Companion(null);
    public final Context context;
    public FontSetData fontSetData;
    public float initialWght;

    /* compiled from: VariableFontQueryUtils.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public VariableFontQueryUtils(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.initialWght = 700.0f;
    }

    public final void setFontSetData(FontSetData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.fontSetData = data;
    }

    public final float[] query(RectF bounds, boolean z, Boolean bool) {
        Boolean bool2;
        float f;
        float f2;
        boolean z2;
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        FontSetData fontSetData = this.fontSetData;
        if (fontSetData == null) {
            Log.w("VariableFontQueryUtils", "FontSetData 未初始化，请先调用 setFontSetData()");
            return null;
        }
        float pxToDp = pxToDp(bounds.width());
        float pxToDp2 = pxToDp(bounds.height());
        if (pxToDp <= TextStyleCategoryInfo.MAX_TEXTSIZE || pxToDp2 <= TextStyleCategoryInfo.MAX_TEXTSIZE) {
            Log.w("VariableFontQueryUtils", "bounds 尺寸无效: " + pxToDp + 'x' + pxToDp2 + " dp");
            return null;
        }
        if (bool == null) {
            bool2 = Boolean.valueOf(pxToDp / pxToDp2 >= 0.75f);
        } else {
            bool2 = bool;
        }
        if (bool2.booleanValue()) {
            z2 = z;
            f2 = pxToDp;
            f = pxToDp2;
        } else {
            f = 0.49f * pxToDp2;
            f2 = 2.0f * pxToDp;
            z2 = false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("查询参数: bounds=");
        sb.append((int) bounds.width());
        sb.append('x');
        sb.append((int) bounds.height());
        sb.append("px -> ");
        String format = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(pxToDp)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        sb.append(format);
        sb.append('x');
        String format2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(pxToDp2)}, 1));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        sb.append(format2);
        sb.append("dp, isSingleRow=");
        sb.append(bool2);
        sb.append(", queryWidth=");
        String format3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
        Intrinsics.checkNotNullExpressionValue(format3, "format(...)");
        sb.append(format3);
        sb.append(", queryHeight=");
        String format4 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(format4, "format(...)");
        sb.append(format4);
        sb.append(", queryHasColon=");
        sb.append(z2);
        Log.d("VariableFontQueryUtils", sb.toString());
        float[] query = fontSetData.query(f2, f, z2);
        if (query == null || query.length < 2) {
            Log.w("VariableFontQueryUtils", "查询字体参数失败或结果不完整");
            return null;
        }
        float f3 = query[0];
        float f4 = query[1];
        float[] queryTextSizeParams = fontSetData.queryTextSizeParams(f4);
        if (queryTextSizeParams == null || queryTextSizeParams.length < 2) {
            Log.w("VariableFontQueryUtils", "查询 textSize 参数失败或结果不完整");
            return null;
        }
        float f5 = (f * 128.0f) / ((queryTextSizeParams[0] * f4) + queryTextSizeParams[1]);
        float coerceIn = RangesKt.coerceIn(this.initialWght, 150.0f, 700.0f) * ((float) Math.pow(f5 / 100.0f, -0.2d));
        float[] fArr = {f3, f4, f5, coerceIn};
        StringBuilder sb2 = new StringBuilder();
        sb2.append("查询结果: wdth=");
        String format5 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f3)}, 1));
        Intrinsics.checkNotNullExpressionValue(format5, "format(...)");
        sb2.append(format5);
        sb2.append(", hght=");
        String format6 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f4)}, 1));
        Intrinsics.checkNotNullExpressionValue(format6, "format(...)");
        sb2.append(format6);
        sb2.append(", textSize=");
        String format7 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f5)}, 1));
        Intrinsics.checkNotNullExpressionValue(format7, "format(...)");
        sb2.append(format7);
        sb2.append(", wght=");
        String format8 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(coerceIn)}, 1));
        Intrinsics.checkNotNullExpressionValue(format8, "format(...)");
        sb2.append(format8);
        sb2.append(", isSingleRow=");
        sb2.append(bool2);
        Log.d("VariableFontQueryUtils", sb2.toString());
        return fArr;
    }

    public final float pxToDp(float f) {
        return f / this.context.getResources().getDisplayMetrics().density;
    }
}
