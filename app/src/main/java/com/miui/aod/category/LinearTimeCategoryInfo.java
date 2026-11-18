package com.miui.aod.category;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.collection.ArrayMap;
import com.google.gson.annotations.SerializedName;
import com.miui.aod.AODApplication;
import com.miui.aod.R;
import com.miui.aod.common.StyleInfo;
import com.miui.aod.components.view.ClockStyleSelectView;
import com.miui.aod.resource.ColorPool;
import com.miui.aod.widget.HorizontalClock;
import com.miui.aod.widget.IAodClock;
import com.miui.aod.widget.VerticalClock;
import java.util.Map;

/* loaded from: classes.dex */
public class LinearTimeCategoryInfo extends CategoryInfo {

    @SerializedName("is_left_gravity")
    private boolean mIsLeftGravity;

    @SerializedName("is_vertical")
    private boolean mIsVertical;

    @Override // com.miui.aod.common.StyleInfo
    public int getNotificationAnimTime() {
        return 1500;
    }

    @Override // com.miui.aod.common.StyleInfo
    public int getPreviewTopPaddingResId() {
        return R.dimen.aod_preview_large_top_padding;
    }

    @Override // com.miui.aod.common.StyleInfo
    public long getStartDelay() {
        return 300L;
    }

    @Override // com.miui.aod.common.StyleInfo
    public boolean hasAnimation() {
        return true;
    }

    @Override // com.miui.aod.common.StyleInfo
    public boolean supportChangeColorAlongTime() {
        return true;
    }

    @Override // com.miui.aod.common.StyleInfo
    public boolean supportStepComponent() {
        return true;
    }

    public LinearTimeCategoryInfo() {
        super(CategoryConstants.CATEGORY_LINEAR_TIMETEXT);
    }

    @Override // com.miui.aod.common.StyleInfo
    public IAodClock createAodClock(boolean z, int i) {
        if (i == 2 || i == 4) {
            z = false;
        }
        if (isLeftGravity()) {
            return new HorizontalClock(i, z, 3);
        }
        if (this.mIsVertical) {
            return new VerticalClock(i, z);
        }
        return new HorizontalClock(i, z, 17);
    }

    @Override // com.miui.aod.common.StyleInfo
    public String getColorName() {
        String colorName = super.getColorName();
        return (!isLeftGravity() && TextUtils.isEmpty(colorName)) ? this.mIsVertical ? "aod_gradient_2" : "aod_gradient_1" : colorName;
    }

    public void setLeftGravity(boolean z) {
        this.mIsLeftGravity = z;
    }

    @Override // com.miui.aod.common.StyleInfo
    public boolean isLeftGravity() {
        return this.mIsLeftGravity;
    }

    @Override // com.miui.aod.common.StyleInfo
    public int getClockGravity() {
        if (this.mIsLeftGravity) {
            return 3;
        }
        return super.getClockGravity();
    }

    @Override // com.miui.aod.common.StyleInfo
    public StyleInfo.PresetStyle getPresetStyle() {
        return new StyleInfo.PresetStyle(R.string.time_style, new String[]{"{\"panel\":\"CENTER_HORIZON\"}", "{\"is_vertical\":true}", "{\"is_left_gravity\":true}"});
    }

    @Override // com.miui.aod.common.StyleInfo
    public void setBg(View view, int i) {
        View findViewById = view.findViewById(R.id.aod_bg);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
    }

    @Override // com.miui.aod.common.StyleInfo
    public String getFullTitle() {
        if (this.mIsVertical) {
            return AODApplication.sInstance.getResources().getString(R.string.vertical_clock);
        }
        return AODApplication.sInstance.getResources().getString(R.string.horizontal_clock);
    }

    @Override // com.miui.aod.common.StyleInfo
    public boolean compareToForPresetStyle(StyleInfo styleInfo) {
        if (styleInfo != null && (styleInfo instanceof LinearTimeCategoryInfo)) {
            LinearTimeCategoryInfo linearTimeCategoryInfo = (LinearTimeCategoryInfo) styleInfo;
            if (linearTimeCategoryInfo.isLeftGravity() == isLeftGravity() && linearTimeCategoryInfo.isVertical() == isVertical()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.miui.aod.common.StyleInfo
    public String getStyleSelectViewName() {
        return ClockStyleSelectView.class.getName();
    }

    @Override // com.miui.aod.common.StyleInfo
    public int getTopMargin(Context context) {
        if (isVertical()) {
            return context.getResources().getDimensionPixelOffset(R.dimen.icons_margin_top_vertical);
        }
        return super.getTopMargin(context);
    }

    @Override // com.miui.aod.common.StyleInfo
    public int getClockMask() {
        if (isVertical()) {
            return ColorPool.getClockMaskY(getColorName());
        }
        return super.getClockMask();
    }

    public boolean isVertical() {
        return this.mIsVertical;
    }

    public void setVertical(boolean z) {
        this.mIsVertical = z;
    }

    @Override // com.miui.aod.common.StyleInfo
    public Map<String, Object> getParameterForAnalytic() {
        String str;
        ArrayMap arrayMap = new ArrayMap();
        if (isVertical()) {
            str = "style2";
        } else if (!isLeftGravity()) {
            str = "style1";
        } else {
            str = "style3";
        }
        arrayMap.put("style_name", "standard");
        arrayMap.put("style_event", "standard");
        arrayMap.put("style_type", str);
        return arrayMap;
    }
}
