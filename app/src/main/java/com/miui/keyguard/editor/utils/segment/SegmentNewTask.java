package com.miui.keyguard.editor.utils.segment;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Log;
import com.xiaomi.taiyi.api.segment.SegmentAbility;
import com.xiaomi.taiyi.segment.data.SegmentResult;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageSegmentHandler.kt */
@Metadata
/* loaded from: classes2.dex */
final class SegmentNewTask implements Supplier<SegmentInfo> {
    public final Bitmap bitmap;
    public final long id;
    public final SegmentAbility segmentAbility;

    public SegmentNewTask(SegmentAbility segmentAbility, Bitmap bitmap, long j) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.segmentAbility = segmentAbility;
        this.bitmap = bitmap;
        this.id = j;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.function.Supplier
    public SegmentInfo get() {
        Log.i("ImageSegmentHandler", "start segment");
        SegmentAbility segmentAbility = this.segmentAbility;
        SegmentInfo processSegmentResult = processSegmentResult(segmentAbility != null ? segmentAbility.segment(this.bitmap, false, true) : null);
        Log.i("ImageSegmentHandler", "end segment segmentResult?.bitmap: " + (processSegmentResult != null ? processSegmentResult.getBitmap() : null));
        return processSegmentResult == null ? new SegmentInfo(this.id, null, null) : processSegmentResult;
    }

    public final SegmentInfo processSegmentResult(SegmentResult segmentResult) {
        if (segmentResult == null) {
            return null;
        }
        List<Bitmap> bitmaps = segmentResult.getBitmaps();
        RectF rectF = new RectF();
        if (bitmaps == null) {
            Log.e("ImageSegmentHandler", "segmentResult is null");
            return null;
        }
        if (bitmaps.isEmpty()) {
            Log.e("ImageSegmentHandler", "segmentResult is empty");
            return null;
        }
        List<float[]> rects = segmentResult.getRects();
        Intrinsics.checkNotNullExpressionValue(rects, "getRects(...)");
        if (rects.isEmpty()) {
            Log.e("ImageSegmentHandler", "segment rect is empty");
        } else {
            List<float[]> rects2 = segmentResult.getRects();
            Intrinsics.checkNotNullExpressionValue(rects2, "getRects(...)");
            float[] fArr = (float[]) CollectionsKt.first((List) rects2);
            String arrays = Arrays.toString(fArr);
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            Log.d("ImageSegmentHandler", "rectArray=" + arrays);
            if (fArr.length >= 4) {
                float f = fArr[0];
                float f2 = fArr[1];
                rectF.set(f, f2, fArr[2] + f, fArr[3] + f2);
            }
        }
        return new SegmentInfo(this.id, (Bitmap) CollectionsKt.first((List) bitmaps), rectF);
    }
}
