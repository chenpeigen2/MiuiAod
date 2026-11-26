package com.miui.keyguard.editor.edit.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Rect;
import android.util.Log;
import android.widget.ImageView;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.data.bean.WallpaperPositionInfo;
import com.miui.keyguard.editor.edit.wallpaper.IWallpaperLayer;
import com.miui.keyguard.editor.utils.BitmapUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TemplateViews.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TemplateViewsKt {
    public static final ColorModes colorModes(BaseTemplateView baseTemplateView, Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(baseTemplateView, "<this>");
        if (bitmap == null) {
            Log.w("TemplateViews", "get colorModes, bitmap is null");
            return null;
        }
        Log.d("TemplateViews", "cropped=" + z + " bitmap.width=" + Integer.valueOf(bitmap.getWidth()) + " bitmap.height=" + Integer.valueOf(bitmap.getHeight()));
        if (!z) {
            IWallpaperLayer wallpaperLayer = baseTemplateView.getWallpaperLayer();
            WallpaperPositionInfo position = wallpaperLayer != null ? wallpaperLayer.getPosition(bitmap) : null;
            if (position == null) {
                Log.w("TemplateViews", "get colorModes, positionInfo is null, view size rect");
                position = new WallpaperPositionInfo(TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, baseTemplateView.getWidth(), baseTemplateView.getHeight(), null, null, null, null, 224, null);
            }
            bitmap = BitmapUtil.INSTANCE.cropBitmap(bitmap, (int) position.getLeft(), (int) position.getRight(), (int) position.getTop(), (int) position.getBottom());
        }
        if (bitmap == null) {
            Log.w("TemplateViews", "get colorModes, croppedBitmap is null");
            return null;
        }
        Integer valueOf = Integer.valueOf(BitmapUtil.INSTANCE.getColorMode(bitmap));
        Context context = baseTemplateView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer wallpaperScaleHintColorMode = wallpaperScaleHintColorMode(context, bitmap);
        Context context2 = baseTemplateView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return new ColorModes(valueOf, wallpaperScaleHintColorMode, functionBarTextColorMode(context2, bitmap));
    }

    public static final Integer wallpaperScaleHintColorMode(Context context, Bitmap bitmap) {
        Rect colorModeRect = colorModeRect(context, bitmap, R.dimen.kg_scale_hint_color_mode_rect_left_scale, R.dimen.kg_scale_hint_color_mode_rect_top_scale, R.dimen.kg_scale_hint_color_mode_rect_width_scale, R.dimen.kg_scale_hint_color_mode_rect_height_scale);
        if (colorModeRect.right <= colorModeRect.left) {
            Log.d("TemplateViews", "scale hint reset right rect=" + colorModeRect + " bitmap.width=" + bitmap.getWidth());
            colorModeRect.right = Math.min(colorModeRect.left + 1, bitmap.getWidth());
        }
        if (colorModeRect.bottom <= colorModeRect.top) {
            Log.d("TemplateViews", "scale hint reset bottom rect=" + colorModeRect + " bitmap.height=" + bitmap.getHeight());
            colorModeRect.bottom = Math.min(colorModeRect.top + 1, bitmap.getHeight());
        }
        return areaColorMode(bitmap, colorModeRect);
    }

    public static final Integer functionBarTextColorMode(Context context, Bitmap bitmap) {
        Rect colorModeRect = colorModeRect(context, bitmap, R.dimen.kg_func_text_color_mode_rect_left_scale, R.dimen.kg_func_text_color_mode_rect_top_scale, R.dimen.kg_func_text_color_mode_rect_width_scale, R.dimen.kg_func_text_color_mode_rect_height_scale);
        if (colorModeRect.right <= colorModeRect.left) {
            Log.d("TemplateViews", "bar text reset right rect=" + colorModeRect + " bitmap.width=" + bitmap.getWidth());
            colorModeRect.right = Math.min(colorModeRect.left + 1, bitmap.getWidth());
        }
        if (colorModeRect.bottom <= colorModeRect.top) {
            Log.d("TemplateViews", "bar text reset bottom rect=" + colorModeRect + " bitmap.height=" + bitmap.getHeight());
            colorModeRect.bottom = Math.min(colorModeRect.top + 1, bitmap.getHeight());
        }
        return areaColorMode(bitmap, colorModeRect);
    }

    public static final Rect colorModeRect(Context context, Bitmap bitmap, int i, int i2, int i3, int i4) {
        float f = context.getResources().getFloat(i);
        float f2 = context.getResources().getFloat(i2);
        float f3 = context.getResources().getFloat(i3);
        float f4 = context.getResources().getFloat(i4);
        float width = bitmap.getWidth() * f;
        float height = bitmap.getHeight() * f2;
        return new Rect((int) width, (int) height, (int) (width + (f3 * bitmap.getWidth())), (int) (height + (f4 * bitmap.getHeight())));
    }

    public static final Integer areaColorMode(Bitmap bitmap, Rect rect) {
        BitmapUtil bitmapUtil = BitmapUtil.INSTANCE;
        Bitmap cropBitmap = bitmapUtil.cropBitmap(bitmap, rect.left, rect.right, rect.top, rect.bottom);
        if (cropBitmap == null) {
            Log.w("TemplateViews", "cropped is null");
            return null;
        }
        return Integer.valueOf(bitmapUtil.getColorMode(cropBitmap));
    }

    public static final void setColorMode(ImageView imageView, int i) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (i == 2) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setScale(-1.0f, -1.0f, -1.0f, 1.0f);
            imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            return;
        }
        imageView.setColorFilter((ColorFilter) null);
    }
}
