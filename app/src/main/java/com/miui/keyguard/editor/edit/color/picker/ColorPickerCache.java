package com.miui.keyguard.editor.edit.color.picker;

import android.util.Log;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.miui.keyguard.editor.edit.color.ColorData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ColorPickerCache.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ColorPickerCache implements DefaultLifecycleObserver {
    public static final ColorPickerCache INSTANCE = new ColorPickerCache();
    public static ColorData aodColorData;
    public static ColorData editableColorData;
    public static ColorData myColorData;

    private ColorPickerCache() {
    }

    public final void cacheMyColorData(ColorData colorData) {
        Intrinsics.checkNotNullParameter(colorData, "colorData");
        Log.i("ColorPickerCache", "cache myColorData");
        myColorData = colorData;
    }

    public final void cacheAodColorData(ColorData colorData) {
        Log.i("ColorPickerCache", "cache aodColorData");
        aodColorData = colorData;
    }

    public final void cacheEditableColorData(ColorData colorData) {
        Log.i("ColorPickerCache", "cache editableColorData");
        editableColorData = colorData;
    }

    public final ColorData editableColorData() {
        return editableColorData;
    }

    public final ColorData aodColorData() {
        return aodColorData;
    }

    public final ColorData myColorData() {
        Log.i("ColorPickerCache", "get cache, cache is null = " + (myColorData == null));
        return myColorData;
    }

    public final void clearMyColorData() {
        Log.i("ColorPickerCache", "clear cache");
        myColorData = null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Log.i("ColorPickerCache", "onDestroy");
        myColorData = null;
        aodColorData = null;
    }
}
