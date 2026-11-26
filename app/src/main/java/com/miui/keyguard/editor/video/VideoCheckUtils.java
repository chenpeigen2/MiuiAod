package com.miui.keyguard.editor.video;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: VideoCheckUtils.kt */
@Metadata
/* loaded from: classes2.dex */
public final class VideoCheckUtils {
    public static final Companion Companion = new Companion(null);

    /* compiled from: VideoCheckUtils.kt */
    @Metadata
    public static abstract class CheckVideoResult {
        public /* synthetic */ CheckVideoResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: VideoCheckUtils.kt */
        @Metadata
        public static final class DurationCrop extends CheckVideoResult {
            public static final DurationCrop INSTANCE = new DurationCrop();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof DurationCrop);
            }

            public int hashCode() {
                return -1904723685;
            }

            public String toString() {
                return "DurationCrop";
            }

            public DurationCrop() {
                super(null);
            }
        }

        public CheckVideoResult() {
        }

        /* compiled from: VideoCheckUtils.kt */
        @Metadata
        public static final class Compression extends CheckVideoResult {
            public static final Compression INSTANCE = new Compression();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Compression);
            }

            public int hashCode() {
                return 1987181487;
            }

            public String toString() {
                return ExifInterface.TAG_COMPRESSION;
            }

            public Compression() {
                super(null);
            }
        }

        /* compiled from: VideoCheckUtils.kt */
        @Metadata
        public static final class Success extends CheckVideoResult {
            public static final Success INSTANCE = new Success();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Success);
            }

            public int hashCode() {
                return 897806028;
            }

            public String toString() {
                return "Success";
            }

            public Success() {
                super(null);
            }
        }

        /* compiled from: VideoCheckUtils.kt */
        @Metadata
        public static final class Invalid extends CheckVideoResult {
            public final int code;
            public final String msg;

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Invalid)) {
                    return false;
                }
                Invalid invalid = (Invalid) obj;
                return this.code == invalid.code && Intrinsics.areEqual(this.msg, invalid.msg);
            }

            public int hashCode() {
                int hashCode = Integer.hashCode(this.code) * 31;
                String str = this.msg;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Invalid(code=" + this.code + ", msg=" + this.msg + ")";
            }

            public Invalid(int i, String str) {
                super(null);
                this.code = i;
                this.msg = str;
            }

            public /* synthetic */ Invalid(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str);
            }

            public final int getCode() {
                return this.code;
            }
        }
    }

    /* compiled from: VideoCheckUtils.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isAtLeast4KVideo(int i, int i2) {
            return i2 > 10000 || i > 10000 || i2 * i >= 8294400;
        }

        public final boolean isLessThan2KVideo(int i, int i2) {
            return i2 <= 10000 && i <= 10000 && i2 * i <= 3276800;
        }

        public Companion() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r4, "video/hevc") != false) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean isVideoCodecSupported(String str) {
            boolean z = false;
            if (str == null || str.length() == 0) {
                return false;
            }
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(str);
                MediaFormat videoFormat = getVideoFormat(mediaExtractor);
                if (videoFormat == null) {
                    return false;
                }
                String string = videoFormat.getString("mime");
                if (!Intrinsics.areEqual(string, "video/avc")) {
                }
                z = true;
                return z;
            } catch (Exception e) {
                Log.e("VideoCheckUtils", "isVideoCodecSupported: " + e);
                return false;
            } finally {
                mediaExtractor.release();
            }
        }

        public final MediaFormat getVideoFormat(MediaExtractor extractor) {
            Intrinsics.checkNotNullParameter(extractor, "extractor");
            int trackCount = extractor.getTrackCount();
            for (int i = 0; i < trackCount; i++) {
                MediaFormat trackFormat = extractor.getTrackFormat(i);
                String string = trackFormat.getString("mime");
                if (string != null && StringsKt.startsWith(string, "video/", false)) {
                    return trackFormat;
                }
            }
            return null;
        }

        public final Pair getVideoSize(MediaFormat format) {
            Intrinsics.checkNotNullParameter(format, "format");
            return new Pair(Integer.valueOf(format.getInteger("width", -1)), Integer.valueOf(format.getInteger("height", -1)));
        }

        public final boolean isHorizontalVideo(MediaFormat format) {
            Intrinsics.checkNotNullParameter(format, "format");
            int videoRotation = getVideoRotation(format);
            Pair videoSize = getVideoSize(format);
            Log.i("VideoCheckUtils", "videoRotation = " + videoRotation + " , size = " + videoSize);
            int intValue = ((Number) videoSize.getFirst()).intValue();
            int intValue2 = ((Number) videoSize.getSecond()).intValue();
            if (intValue > intValue2 && videoRotation != 90 && videoRotation != 270) {
                return true;
            }
            if (intValue < intValue2) {
                return videoRotation == 90 || videoRotation == 270;
            }
            return false;
        }

        public final int getVideoRotation(MediaFormat format) {
            Intrinsics.checkNotNullParameter(format, "format");
            int integer = format.getInteger("rotation-degrees", -1);
            if (integer == -1) {
                Log.e("VideoCheckUtils", "getVideoRotation: get video rotation error");
                return 0;
            }
            Log.d("VideoCheckUtils", "getVideoRotation: rotation = " + integer);
            return integer;
        }

        public final int getVideoFrameRate(MediaFormat format) {
            Intrinsics.checkNotNullParameter(format, "format");
            int integer = format.getInteger("frame-rate", -1);
            if (integer == -1) {
                Log.e("VideoCheckUtils", "getVideoFrameRate: get video frame rate error");
            }
            return integer;
        }

        public final long getVideoDuration(MediaFormat format) {
            Intrinsics.checkNotNullParameter(format, "format");
            long j = format.getLong("durationUs", -1L);
            if (j != -1) {
                return j;
            }
            Log.e("VideoCheckUtils", "getVideoDuration: get video duration error");
            return -1L;
        }
    }
}
