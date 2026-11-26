package com.miui.keyguard.editor.edit.color.picker;

import android.content.Context;
import android.graphics.Bitmap;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.edit.color.ColorBeanKt;
import com.miui.keyguard.editor.edit.color.ColorData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DoodleAutoColorPicker.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DoodleAutoColorPicker extends RandomAutoColorPicker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoodleAutoColorPicker(Context context, String clockType, TemplateConfig templateConfig) {
        super(context, clockType, templateConfig);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clockType, "clockType");
    }

    @Override // com.miui.keyguard.editor.edit.color.picker.RandomAutoColorPicker
    public ColorData pickColorRandomType(Bitmap wallpaper, int i) {
        Intrinsics.checkNotNullParameter(wallpaper, "wallpaper");
        boolean z = !this.isDarkImage(wallpaper, getRectWhichString(RectWhich.CLOCK), -1);
        Map colorPalette$default = this.getColorPalette(wallpaper, getRectWhichString(RectWhich.DEFAULT), -1);
        if (i == 1) {
            return new ColorData(ColorBeanKt.getOrDefaultColor(colorPalette$default, "primary7"), ColorBeanKt.getOrDefaultColor(colorPalette$default, "primary97"), ColorBeanKt.getOrDefaultColor(colorPalette$default, "primary70"), ColorBeanKt.getOrDefaultColor(colorPalette$default, "primary30"), z, false, colorPalette$default, false, null, i, 416, null);
        }
        if (i == 2) {
            return new ColorData(ColorBeanKt.getOrDefaultColor(colorPalette$default, "primary18"), ColorBeanKt.getOrDefaultColor(colorPalette$default, "secondary60"), ColorBeanKt.getOrDefaultColor(colorPalette$default, "primary85"), ColorBeanKt.getOrDefaultColor(colorPalette$default, "primary60"), z, false, colorPalette$default, false, null, i, 416, null);
        }
        return new ColorData(ColorBeanKt.getOrDefaultColor(colorPalette$default, "secondary60"), ColorBeanKt.getOrDefaultColor(colorPalette$default, "secondary10"), ColorBeanKt.getOrDefaultColor(colorPalette$default, "primary70"), ColorBeanKt.getOrDefaultColor(colorPalette$default, "primary40"), z, false, colorPalette$default, false, null, i, 416, null);
    }
}
