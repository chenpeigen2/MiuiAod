package com.miui.keyguard.editor.edit.color.picker;

import android.content.Context;
import android.graphics.Bitmap;
import com.miui.clock.module.ClockBean;
import com.miui.keyguard.editor.edit.color.ColorData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RhombusAutoColorPicker.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RhombusAutoColorPicker extends AutoColorPicker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RhombusAutoColorPicker(Context context, String clockType, ClockBean clockBean) {
        super(context, clockType, clockBean);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clockType, "clockType");
    }

    @Override // com.miui.keyguard.editor.edit.color.picker.AutoColorPicker
    public ColorData pickColor(Bitmap wallpaper) {
        Intrinsics.checkNotNullParameter(wallpaper, "wallpaper");
        RectWhich rectWhich = RectWhich.CLOCK;
        return new ColorData(0, 0, 0, 0, !this.isDarkImage(wallpaper, getRectWhichString(rectWhich), -1), !this.isDarkImage(wallpaper, getRectWhichString(RectWhich.STATUS_BAR), -1), this.getColorPalette(wallpaper, getRectWhichString(rectWhich), -1), false, null, 0, 911, null);
    }
}
