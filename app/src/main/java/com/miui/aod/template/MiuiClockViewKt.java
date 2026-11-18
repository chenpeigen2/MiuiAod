package com.miui.aod.template;

import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.view.View;
import com.miui.clock.MiuiClockNumberView;
import com.miui.clock.MiuiClockView;
import com.miui.clock.hct.Hct;
import com.miui.clock.hct.HctSolver;
import com.miui.clock.module.ClockBean;
import com.miui.clock.module.ClockStyleInfo;
import com.miui.clock.module.ClockViewType;
import com.miui.clock.rhombus.MiuiRhombusClock;
import com.miui.clock.rhombus.MiuiRhombusClockBaseInfo;
import com.miui.clock.utils.ClockEffectUtils;
import com.miui.clock.utils.DeviceConfig;
import com.miui.clock.utils.GlobalColorUtils;
import com.miui.clock.utils.MiuiBlurUtils;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MiuiClockView.kt */
@Metadata
/* loaded from: classes.dex */
public final class MiuiClockViewKt {
    public static final void updateSvgColor(MiuiClockView miuiClockView) {
        int[] hourAndMinuteColor;
        Intrinsics.checkNotNullParameter(miuiClockView, "<this>");
        if (miuiClockView.getClockStyleInfo() == null || miuiClockView.getClockBean() == null) {
            return;
        }
        ClockBean clockBean = miuiClockView.getClockBean();
        Intrinsics.checkNotNullExpressionValue(clockBean, "getClockBean(...)");
        if (isRhombusTemplateExceptB(clockBean) && ClockEffectUtils.isBlurMixType(miuiClockView.getClockStyleInfo().getClockEffect())) {
            updateRhombusClockEffect(miuiClockView);
            return;
        }
        ClockBean clockBean2 = miuiClockView.getClockBean();
        Intrinsics.checkNotNullExpressionValue(clockBean2, "getClockBean(...)");
        if (isRhombusTemplateB(clockBean2)) {
            ClockStyleInfo clockStyleInfo = miuiClockView.getClockStyleInfo();
            Integer num = null;
            MiuiRhombusClockBaseInfo miuiRhombusClockBaseInfo = clockStyleInfo instanceof MiuiRhombusClockBaseInfo ? (MiuiRhombusClockBaseInfo) clockStyleInfo : null;
            if (miuiRhombusClockBaseInfo == null || (hourAndMinuteColor = miuiRhombusClockBaseInfo.getHourAndMinuteColor(miuiClockView.getContext())) == null) {
                return;
            }
            Integer num2 = (DeviceConfig.supportBackgroundBlur(miuiClockView.getContext()) && ClockEffectUtils.isBlurMixType(miuiClockView.getClockStyleInfo().getClockEffect())) ? -1 : null;
            View iClockView = miuiClockView.getIClockView(ClockViewType.HOUR1);
            Intrinsics.checkNotNullExpressionValue(iClockView, "getIClockView(...)");
            updateClockViewColor(iClockView, hourAndMinuteColor[0], num2);
            View iClockView2 = miuiClockView.getIClockView(ClockViewType.HOUR2);
            Intrinsics.checkNotNullExpressionValue(iClockView2, "getIClockView(...)");
            updateClockViewColor(iClockView2, hourAndMinuteColor[0], num2);
            View iClockView3 = miuiClockView.getIClockView(ClockViewType.MIN1);
            Intrinsics.checkNotNullExpressionValue(iClockView3, "getIClockView(...)");
            updateClockViewColor(iClockView3, hourAndMinuteColor[1], num2);
            View iClockView4 = miuiClockView.getIClockView(ClockViewType.MIN2);
            Intrinsics.checkNotNullExpressionValue(iClockView4, "getIClockView(...)");
            updateClockViewColor(iClockView4, hourAndMinuteColor[1], num2);
            if (DeviceConfig.supportBackgroundBlur(miuiClockView.getContext()) && ClockEffectUtils.isBlurMixType(miuiClockView.getClockStyleInfo().getClockEffect())) {
                num = Integer.valueOf(Color.parseColor("#FF4242"));
            }
            ClockStyleInfo clockStyleInfo2 = miuiClockView.getClockStyleInfo();
            Intrinsics.checkNotNull(clockStyleInfo2, "null cannot be cast to non-null type com.miui.clock.rhombus.MiuiRhombusClockBaseInfo");
            int secondaryColor = ((MiuiRhombusClockBaseInfo) clockStyleInfo2).getSecondaryColor();
            View iClockView5 = miuiClockView.getIClockView(ClockViewType.COLON1);
            Intrinsics.checkNotNullExpressionValue(iClockView5, "getIClockView(...)");
            updateClockViewColor(iClockView5, secondaryColor, num);
            View iClockView6 = miuiClockView.getIClockView(ClockViewType.COLON2);
            Intrinsics.checkNotNullExpressionValue(iClockView6, "getIClockView(...)");
            updateClockViewColor(iClockView6, secondaryColor, num);
            updateRhombusClockEffect(miuiClockView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    @lombok.SneakyThrows
    public static final void updateClockViewColor(View view, int i, Integer num) {
        Drawable drawable;
        if (view instanceof MiuiClockNumberView) {
            MiuiClockNumberView miuiClockNumberView = (MiuiClockNumberView) view;
            if (miuiClockNumberView.getVectorDrawable() instanceof AnimatedVectorDrawable) {
                Drawable vectorDrawable = miuiClockNumberView.getVectorDrawable();
                Intrinsics.checkNotNull(vectorDrawable, "null cannot be cast to non-null type android.graphics.drawable.AnimatedVectorDrawable");
                drawable = (AnimatedVectorDrawable) vectorDrawable;
                if (drawable != null) {
                    return;
                }
                Object invoke = AnimatedVectorDrawable.class.getMethod("getVectorDrawable", new Class[0]).invoke(drawable, new Object[0]);
                Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type android.graphics.drawable.VectorDrawable");
                VectorDrawable vectorDrawable2 = (VectorDrawable) invoke;
                Method declaredMethod = VectorDrawable.class.getDeclaredMethod("getTargetByName", String.class);
                declaredMethod.setAccessible(true);
                Object invoke2 = declaredMethod.invoke(vectorDrawable2, "_R_G_L_0_G_D_1_P_0");
                if (invoke2 != null) {
                    Class<?> cls = invoke2.getClass();
                    Class cls2 = Integer.TYPE;
                    Method declaredMethod2 = cls.getDeclaredMethod("setStrokeColor", cls2);
                    declaredMethod2.setAccessible(true);
                    declaredMethod2.invoke(invoke2, Integer.valueOf(num != null ? num.intValue() : GlobalColorUtils.transformFullAodColor(i)));
                    Object invoke3 = declaredMethod.invoke(vectorDrawable2, "_R_G_L_0_G_D_0_P_0");
                    if (invoke3 != null) {
                        Method declaredMethod3 = invoke2.getClass().getDeclaredMethod("setFillColor", cls2);
                        declaredMethod3.setAccessible(true);
                        declaredMethod3.invoke(invoke3, Integer.valueOf(transformFullAodColor(i)));
                    }
                }
                view.invalidate();
                return;
            }
        }
        if (view.getBackground() instanceof AnimatedVectorDrawable) {
            drawable = view.getBackground();
            drawable.setTintList(null);
        } else {
            drawable = null;
        }
        if (drawable != null) {
        }
    }

    public static final int transformFullAodColor(int i) {
        Hct fromInt = Hct.fromInt(i);
        return HctSolver.solveToInt(fromInt.getHue(), fromInt.getChroma(), fromInt.getTone() * 0.3d);
    }

    public static final void updateRhombusClockEffect(MiuiClockView miuiClockView) {
        Intrinsics.checkNotNullParameter(miuiClockView, "<this>");
        if (DeviceConfig.supportBackgroundBlur(miuiClockView.getContext())) {
            if (ClockEffectUtils.isBlurMixType(miuiClockView.getClockStyleInfo().getClockEffect())) {
                MiuiBlurUtils.setMemberBlendColor(miuiClockView.getIClockView(ClockViewType.HOUR1), false, miuiClockView.getClockStyleInfo().getFullAodBlendColor());
                MiuiBlurUtils.setMemberBlendColor(miuiClockView.getIClockView(ClockViewType.HOUR2), false, miuiClockView.getClockStyleInfo().getFullAodBlendColor());
                MiuiBlurUtils.setMemberBlendColor(miuiClockView.getIClockView(ClockViewType.MIN1), false, miuiClockView.getClockStyleInfo().getFullAodBlendColor());
                MiuiBlurUtils.setMemberBlendColor(miuiClockView.getIClockView(ClockViewType.MIN2), false, miuiClockView.getClockStyleInfo().getFullAodBlendColor());
                return;
            }
            if (ClockEffectUtils.isDifferenceType(miuiClockView.getClockStyleInfo().getClockEffect())) {
                ClockBean clockBean = miuiClockView.getClockBean();
                Intrinsics.checkNotNullExpressionValue(clockBean, "getClockBean(...)");
                if (isRhombusTemplateB(clockBean)) {
                    View iClockView = miuiClockView.getIClockView(ClockViewType.ALL_VIEW);
                    MiuiRhombusClock miuiRhombusClock = iClockView instanceof MiuiRhombusClock ? (MiuiRhombusClock) iClockView : null;
                    if (miuiRhombusClock != null) {
                        miuiRhombusClock.clearColorEffect(true);
                    }
                }
            }
        }
    }

    public static final boolean isRhombusTemplate(ClockBean clockBean) {
        Intrinsics.checkNotNullParameter(clockBean, "clockBean");
        return clockBean.getTemplateId() != null && clockBean.getTemplateId().equals("rhombus");
    }

    public static final boolean isRhombusTemplateB(ClockBean clockBean) {
        Intrinsics.checkNotNullParameter(clockBean, "clockBean");
        return isRhombusTemplate(clockBean) && clockBean.getStyle() == 2;
    }

    public static final boolean isRhombusTemplateExceptB(ClockBean clockBean) {
        Intrinsics.checkNotNullParameter(clockBean, "clockBean");
        return isRhombusTemplate(clockBean) && clockBean.getStyle() != 2;
    }
}
