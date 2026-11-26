package com.miui.clock.tiny.bubble;

import com.miui.clock.tiny.R;
import com.miui.clock.tiny.model.TinyClockBean;

/* loaded from: classes.dex */
public class BubbleClockInfo extends BubbleClockBaseInfo {
    public BubbleClockInfo(TinyClockBean tinyClockBean, int i) {
        super(tinyClockBean, i);
    }

    @Override // com.miui.clock.tiny.model.TinyClockInfo
    public int getLayoutId(int i) {
        if (i == 2) {
            return R.layout.layout_bubble_clock_view_right;
        }
        return R.layout.layout_bubble_clock_view_left;
    }
}
