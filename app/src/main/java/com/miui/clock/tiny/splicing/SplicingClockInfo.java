package com.miui.clock.tiny.splicing;

import android.graphics.Color;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.clock.tiny.R;
import com.miui.clock.tiny.model.TinyClockBean;
import com.miui.clock.tiny.model.TinyClockInfo;

/* loaded from: classes.dex */
public class SplicingClockInfo extends TinyClockInfo {
    public static final int DEFAULT_PRIMARY_COLOR = Color.parseColor("#000000");
    public static final int DEFAULT_AOD_PRIMARY_COLOR = Color.parseColor("#D7D7D7");

    public SplicingClockInfo(TinyClockBean tinyClockBean, int i) {
        super(tinyClockBean, i);
        if (tinyClockBean.getPrimaryColor() != 0) {
            setPrimaryColor(tinyClockBean.getPrimaryColor());
        } else {
            setPrimaryColor(DEFAULT_PRIMARY_COLOR);
        }
        if (tinyClockBean.getScale() != TextStyleCategoryInfo.MAX_TEXTSIZE) {
            setScale(tinyClockBean.getScale());
        }
        if (tinyClockBean.getAodColor() != 0) {
            setAODColor(tinyClockBean.getAodColor());
        } else {
            setAODColor(DEFAULT_AOD_PRIMARY_COLOR);
        }
    }

    @Override // com.miui.clock.tiny.model.TinyClockInfo
    public int getLayoutId(int i) {
        if (getType() == 1) {
            return getLayoutIDAOD(i);
        }
        return getLayoutIDNormal(i);
    }

    private int getLayoutIDNormal(int i) {
        if (i == 2) {
            return R.layout.layout_splicing_clock_view_camera_right;
        }
        return R.layout.layout_splicing_clock_view_camera_left;
    }

    private int getLayoutIDAOD(int i) {
        if (i == 2) {
            return R.layout.layout_splicing_clock_view_aod_camera_right;
        }
        return R.layout.layout_splicing_clock_view_aod_camera_left;
    }
}
