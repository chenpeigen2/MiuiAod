package com.miui.clock.tiny.pets;

import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.clock.tiny.R;
import com.miui.clock.tiny.model.TinyClockBean;
import com.miui.clock.tiny.model.TinyClockInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class PetsClockTopInfo extends TinyClockInfo {
    public static final List mStyleList;
    public int mInfoColor;

    static {
        ArrayList arrayList = new ArrayList();
        mStyleList = arrayList;
        arrayList.add(new PetStyle(-1, -1));
    }

    public PetsClockTopInfo(TinyClockBean tinyClockBean, int i) {
        super(tinyClockBean, i);
        this.mInfoColor = -1;
        setClockStyle(tinyClockBean.getStyle());
        if (tinyClockBean.getScale() > TextStyleCategoryInfo.MAX_TEXTSIZE) {
            setScale(tinyClockBean.getScale());
        }
    }

    @Override // com.miui.clock.tiny.model.TinyClockInfo
    public int getLayoutId(int i) {
        return getLayoutIDNormal(i);
    }

    private int getLayoutIDNormal(int i) {
        if (i == 2) {
            return R.layout.layout_pets_clock_top_view_camera_right;
        }
        return R.layout.layout_pets_clock_top_view_camera_left;
    }

    public int getInfoColor() {
        return this.mInfoColor;
    }
}
