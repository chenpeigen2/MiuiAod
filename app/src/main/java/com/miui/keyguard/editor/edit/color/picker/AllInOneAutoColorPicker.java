package com.miui.keyguard.editor.edit.color.picker;

import java.util.Set;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import com.miui.clock.module.ClockBean;
import com.miui.keyguard.editor.edit.color.ColorData;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.DualClockManager;
import com.miui.miwallpaper.material.MiuiColorScheme;
import com.miui.miwallpaper.material.utils.PartRectColorUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AllInOneAutoColorPicker.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class AllInOneAutoColorPicker extends AutoColorPicker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllInOneAutoColorPicker(Context context, String clockType, ClockBean clockBean) {
        super(context, clockType, clockBean);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clockType, "clockType");
    }

    @Override // com.miui.keyguard.editor.edit.color.picker.AutoColorPicker
    public ColorData pickColor(Bitmap wallpaper, Rect rect) {
        Intrinsics.checkNotNullParameter(wallpaper, "wallpaper");
        if (DualClockManager.isDualClockAvailable(getContext())) {
            return super.pickColor(wallpaper, rect);
        }
        if (rect == null || rect.isEmpty()) {
            Log.w("AllInOneAutoColorPicker", "pickColor: Clock view not created yet, returning null");
            return null;
        }
        Rect convertScreenRectsToBitmapRects = convertScreenRectsToBitmapRects(wallpaper, rect);
        boolean isDeepWallpaper = MiuiColorScheme.getIsDeepWallpaper(wallpaper, false, convertScreenRectsToBitmapRects);
        Map miuiWallpaperPalette = MiuiColorScheme.getMiuiWallpaperPalette(wallpaper, convertScreenRectsToBitmapRects);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (miuiWallpaperPalette != null) {
            for (Map.Entry entry : (Set<Map.Entry>) miuiWallpaperPalette.entrySet()) {
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                if (str != null && num != null) {
                    linkedHashMap.put(str, num);
                }
            }
        }
        Log.d("AllInOneAutoColorPicker", "pickColor: screenRect=" + rect + ", wallpaperRect=" + convertScreenRectsToBitmapRects + "， isDarkWallpaper: " + isDeepWallpaper);
        return new ColorData(0, 0, 0, 0, !isDeepWallpaper, false, linkedHashMap, false, null, 0);
    }

    public final Rect convertScreenRectsToBitmapRects(Bitmap bitmap, Rect rect) {
        HashMap hashMap = new HashMap();
        hashMap.put("clock_style_rect", rect);
        try {
            Map convertScreenRectsToBitmapRects = PartRectColorUtils.convertScreenRectsToBitmapRects(DeviceUtil.INSTANCE.createConfigurationContext(getContext()), hashMap, bitmap.getWidth(), bitmap.getHeight(), WallpaperController.Companion.getCurrentWallpaperWhich(getContext()).getWhich());
            Intrinsics.checkNotNullExpressionValue(convertScreenRectsToBitmapRects, "convertScreenRectsToBitmapRects(...)");
            Rect rect2 = (Rect) convertScreenRectsToBitmapRects.get("clock_style_rect");
            return rect2 == null ? new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()) : rect2;
        } catch (Throwable th) {
            Log.w("AllInOneAutoColorPicker", "convertScreenRectsToBitmapRects failed, fallback to full wallpaper rect", th);
            return new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        }
    }
}
