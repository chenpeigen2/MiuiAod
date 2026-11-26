package com.miui.keyguard.editor.edit.color.handler;

import com.miui.clock.module.ClockBean;
import com.miui.keyguard.editor.edit.base.BaseClockView;
import com.miui.keyguard.editor.edit.color.ColorSelectBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RhombusColorPickHandler.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RhombusColorPickHandler extends ColorPickHandler {
    public final ClockBean currentClockBean;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RhombusColorPickHandler(BaseClockView templateView, ClockBean clockBean) {
        super(templateView, clockBean, null, 4, null);
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        Intrinsics.checkNotNullParameter(clockBean, "clockBean");
        this.currentClockBean = clockBean;
    }

    @Override // com.miui.keyguard.editor.edit.color.handler.ColorPickHandler
    public void handleSecondaryColor(ColorSelectBean data) {
        Intrinsics.checkNotNullParameter(data, "data");
        getClockBean().setSecondaryColor(data.getSelectedColor());
        getClockBean().setSecondaryBlendColor(data.getSelectedColor());
        getClockBean().setAutoSecondaryColor(data.isAutoPickColor());
    }

    @Override // com.miui.keyguard.editor.edit.color.handler.ColorPickHandler
    public void onDifferentColorSelected(boolean z) {
        this.currentClockBean.setDiffHourMinuteColor(z);
        getTemplateView().onClockInfoUpdate();
    }
}
