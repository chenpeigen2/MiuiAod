package com.miui.keyguard.editor.edit.color.picker;

import android.content.Context;
import android.graphics.Bitmap;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.edit.color.ColorData;
import com.miui.keyguard.editor.edit.color.RandomColorUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RandomAutoColorPicker.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class RandomAutoColorPicker extends AutoColorPicker {
    public final TemplateConfig config;

    public abstract ColorData pickColorRandomType(Bitmap bitmap, int i);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RandomAutoColorPicker(Context context, String clockType, TemplateConfig templateConfig) {
        super(context, clockType, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clockType, "clockType");
        this.config = templateConfig;
    }

    @Override // com.miui.keyguard.editor.edit.color.picker.AutoColorPicker
    public final ColorData pickColor(Bitmap wallpaper) {
        Intrinsics.checkNotNullParameter(wallpaper, "wallpaper");
        TemplateConfig templateConfig = this.config;
        return pickColorRandomType(wallpaper, templateConfig != null ? templateConfig.getRandomColorType() : RandomColorUtil.INSTANCE.getCurrentRandomColorType(getContext()));
    }
}
