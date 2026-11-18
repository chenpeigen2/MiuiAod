package com.miui.aod.template.data.template.base;

import android.util.Log;
import com.miui.keyguard.editor.edit.color.ColorData;
import kotlin.Metadata;

/* compiled from: ColorPickerCache.kt */
@Metadata
/* loaded from: classes.dex */
public final class ColorPickerCache {
    public static final ColorPickerCache INSTANCE = new ColorPickerCache();
    public static ColorData myColorData;

    public final void cacheMyColorData(ColorData colorData) {
        Log.i("ColorPickerCache", "cache myColorData = " + colorData);
        myColorData = colorData;
    }

    public final ColorData myColorData() {
        Log.i("ColorPickerCache", "get cache, cache is null = " + myColorData);
        return myColorData;
    }
}
