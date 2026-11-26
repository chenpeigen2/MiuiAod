package com.miui.keyguard.editor.edit.color.picker;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.miui.clock.module.ClockBean;
import com.miui.keyguard.editor.edit.color.ColorData;
import com.miui.lockscreeninfo.model.SignatureInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MagazineABAutoColorPicker.kt */
@Metadata
/* loaded from: classes2.dex */
public class MagazineABAutoColorPicker extends AutoColorPicker {
    public final SignatureInfo signatureInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagazineABAutoColorPicker(Context context, String clockType, ClockBean clockBean, SignatureInfo signatureInfo) {
        super(context, clockType, clockBean);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clockType, "clockType");
        this.signatureInfo = signatureInfo;
    }

    @Override // com.miui.keyguard.editor.edit.color.picker.AutoColorPicker
    public ColorData pickColor(Bitmap wallpaper) {
        Intrinsics.checkNotNullParameter(wallpaper, "wallpaper");
        int clockStyle = getClockStyle();
        int signatureAlign = getSignatureAlign();
        String rectWhichString = getRectWhichString(RectWhich.CLOCK);
        String rectWhichString2 = getRectWhichString(RectWhich.MAGAZINE);
        boolean isDarkImage = isDarkImage(wallpaper, rectWhichString, signatureAlign);
        Map colorPalette = getColorPalette(wallpaper, rectWhichString, signatureAlign);
        boolean isDarkImage2 = isDarkImage(wallpaper, rectWhichString2, signatureAlign);
        Map colorPalette2 = getColorPalette(wallpaper, rectWhichString2, signatureAlign);
        Log.i("MagazineAAutoColorPicker", "pickColor: clockStyle=" + clockStyle + ",signatureAlign=" + signatureAlign);
        return new ColorData(0, 0, 0, 0, !isDarkImage, false, colorPalette, !isDarkImage2, colorPalette2, 0, 559, null);
    }

    @Override // com.miui.keyguard.editor.edit.color.picker.AutoColorPicker
    public int getClockStyle() {
        ClockBean clockBean = getClockBean();
        if (clockBean != null) {
            return clockBean.getStyle();
        }
        return -1;
    }

    public int getSignatureAlign() {
        SignatureInfo signatureInfo = this.signatureInfo;
        if (signatureInfo != null) {
            return signatureInfo.getAlignment();
        }
        return -1;
    }
}
