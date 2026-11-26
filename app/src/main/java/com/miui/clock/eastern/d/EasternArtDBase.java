/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.AttributeSet
 *  android.view.View
 *  com.miui.clock.eastern.d.EasternArtDBaseInfo
 *  com.miui.clock.module.ClockStyleInfo
 */
package com.miui.clock.eastern.d;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.miui.clock.MiuiGalleryBaseClock;
import com.miui.clock.R;
import com.miui.clock.eastern.d.EasternArtDBaseInfo;
import com.miui.clock.module.ClockStyleInfo;
import java.util.Map;

public abstract class EasternArtDBase
extends MiuiGalleryBaseClock {
    public EasternArtDBaseInfo mClockInfo;

    public EasternArtDBase(Context context) {
        super(context);
    }

    public EasternArtDBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public EasternArtDBase(Context context, AttributeSet attributeSet, int n) {
        super(context, attributeSet, n);
    }

    @Override
    public int getNotificationClockBottom() {
        return this.getDimen(R.dimen.miui_eastern_art_d_notification_margin_top);
    }

    @Override
    public View getNotificationClockTopView() {
        return null;
    }

    @Override
    public void init(Context context) {
        super.init(context);
    }

    @Override
    public void setClockPalette(int n, boolean bl, Map map2, boolean bl2) {
        super.setClockPalette(n, bl, map2, bl2);
    }

    @Override
    public void setClockStyleInfo(ClockStyleInfo clockStyleInfo) {
        this.mClockInfo = (EasternArtDBaseInfo)clockStyleInfo;
    }

    @Override
    public void updateTime() {
        super.updateTime();
    }
}

