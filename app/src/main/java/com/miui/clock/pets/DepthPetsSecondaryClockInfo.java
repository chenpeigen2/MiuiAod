package com.miui.clock.pets;

import com.miui.clock.R;
import com.miui.clock.module.ClockBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DepthPetsSecondaryClockInfo.kt */
@Metadata
/* loaded from: classes.dex */
public final class DepthPetsSecondaryClockInfo extends DepthPetsClockBaseInfo {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthPetsSecondaryClockInfo(ClockBean clockBean, int i) {
        super(clockBean, i);
        Intrinsics.checkNotNullParameter(clockBean, "clockBean");
    }

    @Override // com.miui.clock.module.ClockStyleInfo
    public int getLayoutId() {
        return R.layout.layout_depth_pets_secondary_clock_view;
    }

    @Override // com.miui.clock.module.ClockStyleInfo
    public String getType() {
        return "depth_pets_secondary";
    }
}
