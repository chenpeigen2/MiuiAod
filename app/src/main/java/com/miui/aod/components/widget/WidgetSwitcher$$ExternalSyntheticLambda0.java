package com.miui.aod.components.widget;

import java.util.function.BooleanSupplier;
import miuix.slidingwidget.widget.SlidingButton;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class WidgetSwitcher$$ExternalSyntheticLambda0 implements BooleanSupplier {
    public final /* synthetic */ SlidingButton f$0;

    public WidgetSwitcher$$ExternalSyntheticLambda0(SlidingButton slidingButton) {
        this.f$0 = slidingButton;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        return this.f$0.isChecked();
    }
}
