package com.miui.keyguard.editor.edit.color.picker;

import android.content.Context;
import android.graphics.Bitmap;
import com.miui.clock.module.ClockBean;
import com.miui.keyguard.editor.edit.color.ColorData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MagazineCAutoColorPicker.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MagazineCAutoColorPicker extends AutoColorPicker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagazineCAutoColorPicker(Context context, String clockType, ClockBean clockBean) {
        super(context, clockType, clockBean);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clockType, "clockType");
    }

    @Override // com.miui.keyguard.editor.edit.color.picker.AutoColorPicker
    public ColorData pickColor(Bitmap wallpaper) {
        Intrinsics.checkNotNullParameter(wallpaper, "wallpaper");
        int clockStyle = getClockStyle();
        String rectWhich = getRectWhichString(RectWhich.CLOCK);
        return new ColorData(0, 0, 0, 0, !isDarkImage(wallpaper, rectWhich, clockStyle), false, getColorPalette(wallpaper, getRectWhichString(RectWhich.CLOCK), clockStyle), false, null, 0);
    }
}
