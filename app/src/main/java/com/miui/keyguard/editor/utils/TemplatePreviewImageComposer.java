package com.miui.keyguard.editor.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.EditorApplicationProxy;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.data.template.TemplateDataUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TemplatePreviewImageComposer.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TemplatePreviewImageComposer {
    public static final TemplatePreviewImageComposer INSTANCE = new TemplatePreviewImageComposer();
    public static final float[] CONVERT_BLACK_TO_TRANSPARENT_PIXEL_MATRIX_VALUE = {1.0f, 1.0f, -1.0f, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, 1.0f, 1.0f, -1.0f, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, 1.0f, 1.0f, -1.0f, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, 1.0f, 1.0f, -1.0f, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE};
    public static final float[] CONVERT_TO_BLACK_AND_WHITE_PIXEL_MATRIX_VALUE = {TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, 255.0f, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, 255.0f, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, 255.0f, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, 1.0f, TextStyleCategoryInfo.MAX_TEXTSIZE};

    public final Bitmap composeTemplatePreviewImage(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Bitmap bitmap4, int i, int i2) {
        Bitmap bitmap5;
        EditorApplicationProxy.Companion companion = EditorApplicationProxy.Companion;
        if (companion.getEDITOR_DEBUG()) {
            Trace.beginSection("composeTemplatePreviewImage");
        }
        Rect rect = new Rect(0, 0, i, i2);
        Bitmap createBitmap$default = BitmapCreator.createBitmap$default(BitmapCreator.INSTANCE, i, i2, Bitmap.Config.ARGB_8888, false, false, 24, null);
        Paint paint = new Paint();
        Canvas canvas = new Canvas(createBitmap$default);
        Matrix bitmapMatrix$default = BitmapUtil.INSTANCE.getBitmapMatrix(bitmap2 != null ? bitmap2.getWidth() : 0, bitmap2 != null ? bitmap2.getHeight() : 0, i, i2, android.widget.ImageView.ScaleType.CENTER_CROP);
        if (bitmap2 == null || bitmapMatrix$default == null) {
            bitmap5 = null;
        } else {
            bitmap5 = composeSubjectImage(bitmap2, bitmap4, i, i2);
            canvas.drawBitmap(bitmap2, bitmapMatrix$default, paint);
        }
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
        }
        if (bitmap5 != null) {
            canvas.drawBitmap(bitmap5, (Rect) null, rect, paint);
        }
        if (bitmap3 != null) {
            canvas.drawBitmap(bitmap3, (Rect) null, rect, paint);
        }
        if (companion.getEDITOR_DEBUG()) {
            Trace.endSection();
        }
        return createBitmap$default;
    }

    public static /* synthetic */ Bitmap composeSubjectImage$default(TemplatePreviewImageComposer templatePreviewImageComposer, WallpaperInfo wallpaperInfo, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return templatePreviewImageComposer.composeSubjectImage(wallpaperInfo, z);
    }

    public final Bitmap composeSubjectImage(WallpaperInfo wallpaperInfo, boolean z) {
        Intrinsics.checkNotNullParameter(wallpaperInfo, "wallpaperInfo");
        String source = wallpaperInfo.getSource();
        Intrinsics.checkNotNull(source);
        return composeSubjectImage(source, wallpaperInfo.getMask(), z);
    }

    public final Bitmap composeSubjectImage(String sourcePath, String str, boolean z) {
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        if (TextUtils.isEmpty(str)) {
            Log.d("Keyguard-Editor-SubjectHelper", "composeSubjectImage: maskPath is null");
            return null;
        }
        Bitmap templateBitmap$default = TemplateDataUtil.getTemplateBitmap(sourcePath, z, -1, -1, true);
        Bitmap templateBitmap$default2 = TemplateDataUtil.getTemplateBitmap(str, z, -1, -1, true);
        if (templateBitmap$default == null) {
            return null;
        }
        return composeSubjectImage(templateBitmap$default, templateBitmap$default2, templateBitmap$default.getWidth(), templateBitmap$default.getHeight());
    }

    public static /* synthetic */ Bitmap composeSubjectImage$default(TemplatePreviewImageComposer templatePreviewImageComposer, Bitmap bitmap, Bitmap bitmap2, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = bitmap.getWidth();
        }
        if ((i3 & 8) != 0) {
            i2 = bitmap.getHeight();
        }
        return templatePreviewImageComposer.composeSubjectImage(bitmap, bitmap2, i, i2);
    }

    public final Bitmap composeSubjectImage(Bitmap wallpaper, Bitmap bitmap, int i, int i2) {
        Intrinsics.checkNotNullParameter(wallpaper, "wallpaper");
        Log.i("Keyguard-Editor-SubjectHelper", "composeSubjectImage begin w=" + wallpaper.getWidth() + " h=" + wallpaper.getHeight() + " imageWidth=" + i + " imageHeight=" + i2);
        if (bitmap == null) {
            Log.i("Keyguard-Editor-SubjectHelper", "composeSubjectImage: mask invalid !");
            return null;
        }
        EditorApplicationProxy.Companion companion = EditorApplicationProxy.Companion;
        if (companion.getEDITOR_DEBUG()) {
            Trace.beginSection("composeSubjectImage");
        }
        Bitmap createBitmap$default = BitmapCreator.createBitmap$default(BitmapCreator.INSTANCE, i, i2, Bitmap.Config.ARGB_8888, WideColorGamutManager.INSTANCE.isWideColorBitmap(wallpaper), false, 16, null);
        BitmapUtil bitmapUtil = BitmapUtil.INSTANCE;
        Matrix bitmapMatrix$default = bitmapUtil.getBitmapMatrix(wallpaper.getWidth(), wallpaper.getHeight(), i, i2, android.widget.ImageView.ScaleType.CENTER_CROP);
        if (bitmapMatrix$default == null) {
            bitmapMatrix$default = new Matrix();
        }
        Matrix bitmapMatrix = bitmapUtil.getBitmapMatrix(bitmap.getWidth(), bitmap.getHeight(), wallpaper.getWidth(), wallpaper.getHeight(), ImageView.ScaleType.FIT_XY);
        if (bitmapMatrix == null) {
            bitmapMatrix = new Matrix();
        }
        bitmapMatrix.postConcat(bitmapMatrix$default);
        Canvas canvas = new Canvas(createBitmap$default);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(CONVERT_BLACK_TO_TRANSPARENT_PIXEL_MATRIX_VALUE)));
        Paint paint2 = new Paint();
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, bitmapMatrix, paint);
        canvas.drawBitmap(wallpaper, bitmapMatrix$default, paint2);
        Log.i("Keyguard-Editor-SubjectHelper", "composeSubjectImage end");
        if (companion.getEDITOR_DEBUG()) {
            Trace.endSection();
        }
        return createBitmap$default;
    }

    public static /* synthetic */ Bitmap convertSubjectMask$default(TemplatePreviewImageComposer templatePreviewImageComposer, Bitmap bitmap, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return templatePreviewImageComposer.convertSubjectMask(bitmap, z);
    }

    public final Bitmap convertSubjectMask(Bitmap subject, boolean z) {
        Intrinsics.checkNotNullParameter(subject, "subject");
        Bitmap createBitmap$default = z ? subject : BitmapCreator.createBitmap$default(BitmapCreator.INSTANCE, subject.getWidth(), subject.getHeight(), Bitmap.Config.ARGB_8888, WideColorGamutManager.INSTANCE.isWideColorBitmap(subject), false, 16, null);
        Canvas canvas = new Canvas(createBitmap$default);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(CONVERT_TO_BLACK_AND_WHITE_PIXEL_MATRIX_VALUE)));
        canvas.drawBitmap(subject, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, paint);
        return createBitmap$default;
    }
}
