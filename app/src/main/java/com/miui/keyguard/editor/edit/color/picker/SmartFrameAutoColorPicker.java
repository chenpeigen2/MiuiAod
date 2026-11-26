package com.miui.keyguard.editor.edit.color.picker;

import android.content.Context;
import android.graphics.Bitmap;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.edit.color.ColorBeanKt;
import com.miui.keyguard.editor.edit.color.ColorData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SmartFrameAutoColorPicker.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SmartFrameAutoColorPicker extends RandomAutoColorPicker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartFrameAutoColorPicker(Context context, String clockType, TemplateConfig config) {
        super(context, clockType, config);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clockType, "clockType");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.miui.keyguard.editor.edit.color.picker.RandomAutoColorPicker
    public ColorData pickColorRandomType(Bitmap wallpaper, int i) {
        Intrinsics.checkNotNullParameter(wallpaper, "wallpaper");
        Map colorPalette$default = this.getColorPalette(wallpaper, getRectWhichString(RectWhich.DEFAULT), -1);
        if (i == 1) {
            return new ColorData(0, ColorBeanKt.getOrDefaultColor(colorPalette$default, "secondary97"), 0, 0, false, false, colorPalette$default, false, null, i, 445, null);
        }
        if (i == 2) {
            return new ColorData(0, ColorBeanKt.getOrDefaultColor(colorPalette$default, "secondary60"), 0, 0, false, false, colorPalette$default, false, null, i, 445, null);
        }
        return new ColorData(0, ColorBeanKt.getOrDefaultColor(colorPalette$default, "secondary20"), 0, 0, false, false, colorPalette$default, false, null, i, 445, null);
    }
}
