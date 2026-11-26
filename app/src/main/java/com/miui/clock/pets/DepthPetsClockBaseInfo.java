package com.miui.clock.pets;

import com.miui.clock.module.ClockBean;
import com.miui.clock.module.ClockStyleInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DepthPetsClockBaseInfo.kt */
@Metadata
/* loaded from: classes.dex */
public abstract class DepthPetsClockBaseInfo extends ClockStyleInfo {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthPetsClockBaseInfo(ClockBean clockBean, int i) {
        super(clockBean, i);
        Intrinsics.checkNotNullParameter(clockBean, "clockBean");
        setCurrentPrimaryColor(-1);
        setCurrentSecondaryColor(-1);
    }
}
