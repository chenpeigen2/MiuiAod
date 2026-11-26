package com.miui.keyguard.editor.settings;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.homepage.util.CrossListViewUtil;
import com.miui.keyguard.editor.utils.DeviceUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsResourceProvider.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SettingsResourceProvider {
    public static final SettingsResourceProvider INSTANCE = new SettingsResourceProvider();

    public final int provideSettingsTemplateSpacing(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPad()) {
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_pad_item_template_spacing);
        }
        if (deviceUtil.isQ18()) {
            if (deviceUtil.isLargeDisplay(context)) {
                return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_q18_item_template_spacing);
            }
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_q18_item_template_spacing_outer);
        }
        if (deviceUtil.isFold()) {
            if (deviceUtil.isLargeDisplay(context)) {
                return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_fold_item_template_spacing);
            }
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_item_template_spacing);
        }
        return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_item_template_spacing);
    }

    public final int provideSettingsAddButtonSize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPad()) {
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_pad_item_template_add_button_size);
        }
        if (deviceUtil.isQ18()) {
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_q18_item_template_add_button_size);
        }
        if (deviceUtil.isFold()) {
            if (deviceUtil.isLargeDisplay(context)) {
                return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_fold_item_template_add_button_size);
            }
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_item_template_add_button_size);
        }
        return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_item_template_add_button_size);
    }

    public final int provideCustomMarginButtonBottom(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPad()) {
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_pad_item_customize_button_margin_bottom);
        }
        if (deviceUtil.isQ18()) {
            if (deviceUtil.isLargeDisplay(context)) {
                return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_q18_item_customize_button_margin_bottom);
            }
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_item_customize_button_margin_bottom);
        }
        if (deviceUtil.isFold()) {
            if (deviceUtil.isLargeDisplay(context)) {
                return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_fold_item_customize_button_margin_bottom);
            }
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_item_customize_button_margin_bottom);
        }
        return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_item_customize_button_margin_bottom);
    }

    public final int provideSettingsViewWidth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPad()) {
            if (deviceUtil.isDisplayLandScape(context)) {
                if (deviceUtil.isInFreeform(context)) {
                    return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_pad_dktmode_view_pager_width_land);
                }
                return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_pad_view_pager_width_land);
            }
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_pad_view_pager_width_port);
        }
        if (deviceUtil.isQ18()) {
            if (deviceUtil.isDisplayLandScape(context)) {
                return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_q18_view_pager_width_land);
            }
            if (deviceUtil.isLargeDisplay(context)) {
                return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_q18_view_pager_width_port);
            }
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_q18_view_pager_width_outer);
        }
        if (deviceUtil.isFold()) {
            if (deviceUtil.isDisplayLandScape(context)) {
                return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_fold_view_pager_width_land);
            }
            return deviceUtil.isLargeDisplay(context) ? context.getResources().getDimensionPixelSize(R.dimen.kg_settings_fold_view_pager_width_port) : context.getResources().getDimensionPixelSize(R.dimen.kg_settings_view_pager_width);
        }
        return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_view_pager_width);
    }

    public final float provideWholeSettingsViewHeight(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return provideSettingsViewWithRedDotHeight(context) + provideApplyButtonHeight(context) + provideApplyButtonMargin(context);
    }

    public final float provideSettingsViewWithRedDotHeight(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return provideTemplateContainerHeight(context) + providerDeleteHoldSpace(context);
    }

    public final float provideUsingTextViewHeight(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_template_apply_button_height);
    }

    public final float provideUsingTextViewTopMargin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_template_apply_button_margin_top);
    }

    public final float providerDeleteHoldSpace(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_red_dot_hold_space);
    }

    public final float provideApplyButtonHeight(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_template_apply_button_height);
    }

    public final float provideApplyButtonMargin(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_template_apply_button_margin_top);
    }

    public final int provideTemplateContainerWidth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPad()) {
            if (deviceUtil.isDisplayLandScape(context)) {
                if (deviceUtil.isInFreeform(context)) {
                    return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_pad_dktmode_item_template_width_land);
                }
                return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_pad_item_template_width_land);
            }
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_pad_item_template_width_port);
        }
        if (deviceUtil.isQ18()) {
            if (deviceUtil.isDisplayLandScape(context)) {
                return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_q18_item_template_width_land);
            }
            if (deviceUtil.isLargeDisplay(context)) {
                return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_q18_item_template_width_port);
            }
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_q18_item_template_width_outer);
        }
        if (deviceUtil.isFold()) {
            if (deviceUtil.isDisplayLandScape(context)) {
                return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_fold_item_template_width_land);
            }
            if (deviceUtil.isLargeDisplay(context)) {
                return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_fold_item_template_width_port);
            }
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_item_template_width);
        }
        return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_item_template_width);
    }

    public final int provideTemplateContainerHeight(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) CrossListViewUtil.calculateTemplateContainerHeight$default(CrossListViewUtil.INSTANCE, context, provideTemplateContainerWidth(context), null, TextStyleCategoryInfo.MAX_TEXTSIZE, 4, null);
    }

    public final int provideTemplateRadius(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPad()) {
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_pad_item_template_radius);
        }
        if (!deviceUtil.isQ18()) {
            return deviceUtil.isFold() ? context.getResources().getDimensionPixelSize(R.dimen.kg_settings_fold_item_template_radius) : context.getResources().getDimensionPixelSize(R.dimen.kg_settings_item_template_radius);
        }
        if (deviceUtil.isLargeDisplay(context)) {
            return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_q18_item_template_radius);
        }
        return context.getResources().getDimensionPixelSize(R.dimen.kg_settings_item_template_radius);
    }

    public final Point requireDisplayRealSize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Point point = new Point();
        Display display = context.getDisplay();
        if (display != null) {
            display.getRealSize(point);
        }
        return point;
    }

    public final float provideTemplateScale(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPad()) {
            if (deviceUtil.isDisplayLandScape(context)) {
                return context.getResources().getFloat(R.dimen.kg_settings_pad_template_scale_land);
            }
            return context.getResources().getFloat(R.dimen.kg_settings_pad_template_scale_port);
        }
        if (!deviceUtil.isQ18()) {
            return deviceUtil.isFold() ? context.getResources().getFloat(R.dimen.kg_settings_fold_template_scale) : context.getResources().getFloat(R.dimen.kg_settings_template_scale);
        }
        if (deviceUtil.isDisplayLandScape(context)) {
            return context.getResources().getFloat(R.dimen.kg_settings_q18_template_scale_land);
        }
        if (deviceUtil.isLargeDisplay(context)) {
            return context.getResources().getFloat(R.dimen.kg_settings_q18_template_scale_port);
        }
        return context.getResources().getFloat(R.dimen.kg_settings_q18_template_scale_outer);
    }

    public final int provideDeskTopIconDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPad()) {
            return deviceUtil.isDisplayLandScape(context) ? R.drawable.kg_settings_negative_desktop_placeholder_pad_land : R.drawable.kg_settings_negative_desktop_placeholder_pad_port;
        }
        if (deviceUtil.isQ18()) {
            return deviceUtil.isDisplayLandScape(context) ? R.drawable.kg_settings_negative_desktop_placeholder_fold_q18_land : deviceUtil.isLargeDisplay(context) ? R.drawable.kg_settings_negative_desktop_placeholder_fold_q18_port : R.drawable.kg_settings_negative_desktop_placeholder_q18;
        }
        if (deviceUtil.isFold()) {
            return deviceUtil.isDisplayLandScape(context) ? R.drawable.kg_settings_negative_desktop_placeholder_fold_land : deviceUtil.isLargeDisplay(context) ? R.drawable.kg_settings_negative_desktop_placeholder_fold_port : R.drawable.kg_settings_negative_desktop_placeholder;
        }
        return R.drawable.kg_settings_negative_desktop_placeholder;
    }
}
