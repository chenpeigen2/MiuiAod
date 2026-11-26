package com.miui.keyguard.editor.edit;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.edit.base.BaseClockView;
import com.miui.keyguard.editor.edit.color.picker.AutoColorPicker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ThemeClockView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ThemeClockView extends FrameLayout {
    public AutoColorPicker autoColorPicker;
    public BaseClockView clockView;
    public CommonConfig templateConfig;
    public Bitmap wallpaperForPickColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemeClockView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    }

    @Nullable
    public final AutoColorPicker getAutoColorPicker() {
        return this.autoColorPicker;
    }

    public final void setAutoColorPicker(@Nullable AutoColorPicker autoColorPicker) {
        this.autoColorPicker = autoColorPicker;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThemeClockView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThemeClockView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
