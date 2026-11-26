package com.miui.clock.allInOne;

import com.miui.clock.R;
import com.miui.clock.module.ClockBean;
import kotlin.Metadata;

/* compiled from: AllInOneSingleClockInfo.kt */
@Metadata
/* loaded from: classes.dex */
public final class AllInOneSingleClockInfo extends AllInOneBaseInfo {
    public AllInOneSingleClockInfo(ClockBean clockBean, int i) {
        super(clockBean, i);
    }

    @Override // com.miui.clock.module.ClockStyleInfo
    public int getLayoutId() {
        return R.layout.miui_clock_layout_all_in_one_single;
    }

    @Override // com.miui.clock.module.ClockStyleInfo
    public String getType() {
        return "all_in_one_single";
    }
}
