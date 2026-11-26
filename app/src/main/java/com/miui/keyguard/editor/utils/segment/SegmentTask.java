package com.miui.keyguard.editor.utils.segment;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Log;
import com.xiaomi.aicr.vision.VisionAttribute;
import com.xiaomi.aicr.vision.imagesegment.ImageSegmentManager;
import com.xiaomi.aicr.vision.imagesegment.SegmentResult;
import java.util.List;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageSegmentHandler.kt */
@Metadata
/* loaded from: classes2.dex */
final class SegmentTask implements Supplier<SegmentInfo> {
    public final Bitmap bitmap;
    public final long id;
    public final ImageSegmentManager segmentManager;

    public SegmentTask(ImageSegmentManager imageSegmentManager, Bitmap bitmap, long j) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.segmentManager = imageSegmentManager;
        this.bitmap = bitmap;
        this.id = j;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.function.Supplier
    public SegmentInfo get() {
        Log.i("ImageSegmentHandler", "start segment");
        ImageSegmentManager imageSegmentManager = this.segmentManager;
        SegmentInfo processSegmentResult = processSegmentResult(imageSegmentManager != null ? imageSegmentManager.segment(this.bitmap, new VisionAttribute(false, true)) : null);
        Log.i("ImageSegmentHandler", "end segment segmentResult?.bitmap: " + (processSegmentResult != null ? processSegmentResult.getBitmap() : null));
        return processSegmentResult == null ? new SegmentInfo(this.id, null, null) : processSegmentResult;
    }

    public final SegmentInfo processSegmentResult(SegmentResult segmentResult) {
        if (segmentResult == null) {
            return null;
        }
        List bitmaps = segmentResult.getBitmaps();
        if (bitmaps == null) {
            Log.e("ImageSegmentHandler", "segmentResult is null");
            return null;
        }
        if (bitmaps.isEmpty()) {
            Log.e("ImageSegmentHandler", "segmentResult is empty");
            return null;
        }
        return new SegmentInfo(this.id, (Bitmap) CollectionsKt.first(bitmaps), new RectF());
    }
}
