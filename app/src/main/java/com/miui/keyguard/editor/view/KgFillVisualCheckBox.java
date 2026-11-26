package com.miui.keyguard.editor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.utils.BlendMode;
import com.miui.keyguard.editor.utils.ViewStylerKt;
import com.miui.keyguard.editor.utils.ViewUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KgFillVisualCheckBox.kt */
@Metadata
/* loaded from: classes2.dex */
public final class KgFillVisualCheckBox extends KgVisualCheckBox {
    public static final /* synthetic */ int $r8$clinit = 0;
    public View background;
    public int blendColor1;
    public int blendColor2;
    public BlendMode blendMode1;
    public BlendMode blendMode2;
    public boolean isNormalButton;
    public int selectedBackgroundColor;

    public KgFillVisualCheckBox(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.blendMode1 = BlendMode.SRC_OVER;
        this.blendMode2 = BlendMode.COLOR;
    }


    @NotNull
    public final View getBgView() {
        View view = this.background;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("background");
        return null;
    }

    public final void setBgView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.background = view;
    }

    public final void setNormalButton(boolean z) {
        this.isNormalButton = z;
    }

    @Override // com.miui.keyguard.editor.view.KgVisualCheckBox, miuix.visual.check.VisualCheckBox, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setIcon((ImageView) findViewById(R.id.kg_func_button_icon));
        setBgView(findViewById(R.id.kg_func_icon_box));
    }

    @Override // com.miui.keyguard.editor.view.KgVisualCheckBox
    public void updateWhenCheckedChanged(boolean z) {
        if (this.isNormalButton) {
            return;
        }
        if (z) {
            getBgView().setBackgroundColor(this.selectedBackgroundColor);
            ViewStylerKt.clearBackgroundBlendColor(getBgView());
        } else {
            getBgView().setBackgroundColor(0);
            ViewUtil.INSTANCE.decorateFrostedPured(getBgView(), getResources().getDimension(R.dimen.kg_function_button_icon_radius), false, getContext().getColor(R.color.kg_white_14));
        }
    }

    public final void setUnselectedBlendStyle(int i, @NotNull BlendMode blendMode1, int i2, @NotNull BlendMode blendMode2) {
        Intrinsics.checkNotNullParameter(blendMode1, "blendMode1");
        Intrinsics.checkNotNullParameter(blendMode2, "blendMode2");
        this.blendColor1 = i;
        this.blendMode1 = blendMode1;
        this.blendColor2 = i2;
        this.blendMode2 = blendMode2;
    }

    public final void setSelectedBackgroundColor(int i) {
        this.selectedBackgroundColor = i;
    }
}
