package com.miui.clock.rhombus;

import android.content.Context;
import android.graphics.Color;
import com.miui.aod.components.view.BaseStyleSelectView;
import com.miui.clock.hct.Hct;
import com.miui.clock.hct.HctSolver;
import com.miui.clock.module.ClockBean;
import com.miui.clock.module.ClockStyleInfo;
import com.miui.clock.module.Effect;
import com.miui.clock.rhombus.MiuiRhombusClockBaseInfo;
import com.miui.clock.utils.ClockEffectUtils;
import com.miui.clock.utils.DeviceConfig;
import com.miui.clock.utils.GlobalColorUtils;
import com.miui.maml.data.VariableNames;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.ToDoubleFunction;

/* loaded from: classes.dex */
public abstract class MiuiRhombusClockBaseInfo extends ClockStyleInfo {
    public int displayType;
    public boolean enableDiffusion;
    public boolean isDiffHourMinuteColor;
    public int mAodColonColor;
    public int mAodHourColor;
    public int mAodMinuteColor;
    public int mDarkMinuteColor;
    public int mLightMinuteColor;
    public int originInfoAreaColor;
    public int mClockStyle = 1;
    public List mList = new ArrayList();
    public Map maps = new HashMap();

    public MiuiRhombusClockBaseInfo(ClockBean clockBean, int i) {
        this.displayType = i;
        parseClockBean(clockBean);
    }

    public MiuiRhombusClockBaseInfo(ClockBean clockBean) {
        parseClockBean(clockBean);
    }

    private void parseClockBean(ClockBean clockBean) {
        if (clockBean == null) {
            return;
        }
        setPrimaryColor(clockBean.getPrimaryColor());
        setSecondaryColor(clockBean.getSecondaryColor());
        setBlendColor(clockBean.getBlendColor());
        setSecondaryBlendColor(clockBean.getSecondaryBlendColor());
        setInfoAreaColor(clockBean.getInfoAreaColor());
        setFullAodInfoColor(Color.parseColor("#80FFFFFF"));
        setClockStyle(clockBean.getStyle());
        setDiffHourMinuteColor(clockBean.isDiffHourMinuteColor());
        setAutoSecondaryColor(clockBean.isAutoSecondaryColor());
        setAutoPrimaryColor(clockBean.isAutoPrimaryColor());
        setEnableDiffusion(clockBean.isEnableDiffusion());
        setDisableContainerPassBlur(clockBean.isDisableContainerPassBlur());
        setAnimationPrimaryColor(clockBean.getPrimaryColor());
        setAnimationSecondaryColor(clockBean.getSecondaryColor());
        setClockEffect(clockBean.getClockEffect());
        setMultiWindowBlur(clockBean.supportMultiWindowBlur());
    }

    @Override // com.miui.clock.module.ClockStyleInfo
    public int getSecondaryColor() {
        if (isSuperSaveOpen()) {
            return -65536;
        }
        return super.getSecondaryColor();
    }

    public void setClockStyle(int i) {
        this.mClockStyle = i;
    }

    public int getClockStyle() {
        return this.mClockStyle;
    }

    public boolean isDiffHourMinuteColor() {
        if (isSuperSaveOpen()) {
            return false;
        }
        return this.isDiffHourMinuteColor;
    }

    public void setDiffHourMinuteColor(boolean z) {
        this.isDiffHourMinuteColor = z;
    }

    public int[] getHourAndMinuteColor(Context context) {
        int calculateMinuteColor;
        int primaryColor = getPrimaryColor();
        if (DeviceConfig.isHighTextContrastEnabled(context) && isAutoPrimaryColor()) {
            return new int[]{primaryColor, primaryColor};
        }
        if (!isDiffHourMinuteColor()) {
            return new int[]{primaryColor, primaryColor};
        }
        if (DeviceConfig.supportBackgroundBlur(context) && ClockEffectUtils.isBlurMixType(getClockEffect())) {
            return new int[]{primaryColor, -6710887};
        }
        if ((primaryColor != -1 || (calculateMinuteColor = this.mLightMinuteColor) == 0) && (primaryColor != -16777216 || (calculateMinuteColor = this.mDarkMinuteColor) == 0)) {
            calculateMinuteColor = calculateMinuteColor(primaryColor, false);
            primaryColor = calculateMinuteColor(primaryColor, true);
        }
        return new int[]{primaryColor, calculateMinuteColor};
    }

    public int[] getHourAndMinuteBlendColor() {
        int calculateMinuteColor;
        int blendColor = getBlendColor();
        if (!isDiffHourMinuteColor()) {
            return new int[]{blendColor, blendColor};
        }
        if ((blendColor != -1 || (calculateMinuteColor = this.mLightMinuteColor) == 0) && (blendColor != -16777216 || (calculateMinuteColor = this.mDarkMinuteColor) == 0)) {
            calculateMinuteColor = calculateMinuteColor(blendColor, false);
            blendColor = calculateMinuteColor(blendColor, true);
        }
        return new int[]{blendColor, calculateMinuteColor};
    }

    public int calculateMinuteColor(int i, boolean z) {
        Hct fromInt = Hct.fromInt(i);
        double tone = fromInt.getTone();
        return (tone >= 40.0d ? !z : z) ? HctSolver.solveToInt(fromInt.getHue(), fromInt.getChroma(), Math.max(BaseStyleSelectView.COLLAPSE_SLIDE_VALUE, tone - 8.0d)) : HctSolver.solveToInt(fromInt.getHue(), fromInt.getChroma(), Math.min(100.0d, (0.8500000238418579d * tone) + 15.5d));
    }

    public void setLightMinuteColor(int i) {
        this.mLightMinuteColor = i;
    }

    public void setDarkMinuteColor(int i) {
        this.mDarkMinuteColor = i;
    }

    public boolean isEnableDiffusion() {
        return this.enableDiffusion;
    }

    public void setEnableDiffusion(boolean z) {
        this.enableDiffusion = z;
    }

    public int getAodHourColor() {
        return this.mAodHourColor;
    }

    public void setAodHourColor(int i) {
        this.mAodHourColor = i;
    }

    public int getAodMinuteColor() {
        return this.mAodMinuteColor;
    }

    public void setAodMinuteColor(int i) {
        this.mAodMinuteColor = i;
    }

    public int getAodColonColor() {
        return this.mAodColonColor;
    }

    public void setAodColonColor(int i) {
        this.mAodColonColor = i;
    }

    public void setOriginInfoAreaColor(int i) {
        this.originInfoAreaColor = i;
    }

    public void calculateFinalAODColor(Context context) {
        if (DeviceConfig.isHighTextContrastEnabled(context) && isAutoPrimaryColor()) {
            setAodHourColor(getAodPrimaryColor());
            setAodMinuteColor(getAodPrimaryColor());
            setAodColonColor(getAodSecondaryColor());
        } else if (!isDiffHourMinuteColor()) {
            getNormalAodColor(context);
        } else {
            getDiffHourMinuteAodColor(context);
        }
    }

    public final void getNormalAodColor(Context context) {
        int aodPrimaryColor = getAodPrimaryColor();
        int aodSecondaryColor = getAodSecondaryColor();
        Map palette = getPalette();
        boolean z = ClockEffectUtils.isBlurMixType(getClockEffect()) && DeviceConfig.supportBackgroundBlur(context);
        if (!z || !isAutoPrimaryColor() || palette == null) {
            if (z) {
                setAodHourColor(getAodBlendColor());
                setAodMinuteColor(getAodBlendColor());
                setAodColonColor(aodSecondaryColor);
                return;
            } else {
                setAodHourColor(aodPrimaryColor);
                setAodMinuteColor(aodPrimaryColor);
                setAodColonColor(aodSecondaryColor);
                return;
            }
        }
        if (isInfoTextDark()) {
            if (palette.get("secondary70") != null) {
                aodPrimaryColor = ((Integer) palette.get("secondary70")).intValue();
            }
            setAodHourColor(aodPrimaryColor);
            setAodMinuteColor(aodPrimaryColor);
        } else {
            setAodHourColor(Color.parseColor("#BEBEBE"));
            setAodMinuteColor(Color.parseColor("#BEBEBE"));
        }
        if (isAutoSecondaryColor()) {
            setAodColonColor(Color.parseColor("#FF3535"));
        } else {
            setAodColonColor(aodSecondaryColor);
        }
    }

    public final void getDiffHourMinuteAodColor(Context context) {
        int calculateMinuteColor;
        int i = 0;
        boolean z = DeviceConfig.supportBackgroundBlur(context) && ClockEffectUtils.isBlurMixType(getClockEffect());
        int primaryColor = getPrimaryColor();
        if (z && !isAutoPrimaryColor()) {
            primaryColor = getBlendColor();
        }
        if ((primaryColor != -1 || (calculateMinuteColor = this.mLightMinuteColor) == 0) && (primaryColor != -16777216 || (calculateMinuteColor = this.mDarkMinuteColor) == 0)) {
            calculateMinuteColor = calculateMinuteColor(primaryColor, false);
            primaryColor = calculateMinuteColor(primaryColor, true);
        }
        int transformAodColor = GlobalColorUtils.transformAodColor(primaryColor);
        int transformAodColor2 = GlobalColorUtils.transformAodColor(calculateMinuteColor);
        int aodSecondaryColor = getAodSecondaryColor();
        Hct fromInt = Hct.fromInt(transformAodColor);
        Hct fromInt2 = Hct.fromInt(transformAodColor2);
        Hct fromInt3 = Hct.fromInt(aodSecondaryColor);
        this.mList.clear();
        this.mList.add(new HctWrapper("hour", fromInt));
        this.mList.add(new HctWrapper(VariableNames.VAR_MINUTE, fromInt2));
        this.mList.add(new HctWrapper("colon", fromInt3));
        Collections.sort(this.mList, Comparator.comparingDouble(new ToDoubleFunction() { // from class: com.miui.clock.rhombus.MiuiRhombusClockBaseInfo$$ExternalSyntheticLambda0
            @Override // java.util.function.ToDoubleFunction
            public final double applyAsDouble(Object obj) {
                return ((MiuiRhombusClockBaseInfo.HctWrapper) obj).getTone();
            }
        }));
        ((HctWrapper) this.mList.get(0)).hct.setTone(50.0d);
        Map palette = getPalette();
        if (z && isAutoPrimaryColor() && palette != null) {
            while (i < this.mList.size()) {
                HctWrapper hctWrapper = (HctWrapper) this.mList.get(i);
                if ("colon".equals(hctWrapper.name)) {
                    setAodColonColor(hctWrapper.hct.toInt());
                }
                i++;
            }
            if (isInfoTextDark()) {
                if (palette.get("secondary80") != null) {
                    primaryColor = ((Integer) palette.get("secondary80")).intValue();
                }
                setAodHourColor(primaryColor);
                if (palette.get("secondary60") != null) {
                    calculateMinuteColor = ((Integer) palette.get("secondary60")).intValue();
                }
                setAodMinuteColor(calculateMinuteColor);
            } else {
                setAodHourColor(Color.parseColor("#D9D9D9"));
                setAodMinuteColor(Color.parseColor("#A6A6A6"));
            }
            setAodColonColor(aodSecondaryColor);
            return;
        }
        while (i < this.mList.size()) {
            HctWrapper hctWrapper2 = (HctWrapper) this.mList.get(i);
            if ("hour".equals(hctWrapper2.name)) {
                setAodHourColor(hctWrapper2.hct.toInt());
            } else if (VariableNames.VAR_MINUTE.equals(hctWrapper2.name)) {
                setAodMinuteColor(hctWrapper2.hct.toInt());
            } else if ("colon".equals(hctWrapper2.name)) {
                setAodColonColor(hctWrapper2.hct.toInt());
            }
            i++;
        }
    }

    public class HctWrapper {
        public Hct hct;
        public String name;

        public HctWrapper(String str, Hct hct) {
            this.hct = hct;
            this.name = str;
        }

        public double getTone() {
            return this.hct.getTone();
        }
    }

    @Override // com.miui.clock.module.ClockStyleInfo
    public int getDisplayType() {
        return this.displayType;
    }

    @Override // com.miui.clock.module.ClockStyleInfo
    public float[] getLockGradientParams() {
        float[] fArr;
        int i = this.mGradientIndex;
        if (i == 1) {
            fArr = Effect.RhombusEffect.Gradient_NORMAL_PARAMS_1;
        } else if (i == 2) {
            fArr = Effect.RhombusEffect.Gradient_NORMAL_PARAMS_2;
        } else if (i == 3) {
            fArr = Effect.RhombusEffect.Gradient_NORMAL_PARAMS_3;
        } else {
            fArr = Effect.RhombusEffect.Gradient_NORMAL_PARAMS_0;
        }
        return ClockEffectUtils.scaleGradientParamsRadius(fArr, 0.5f);
    }

    @Override // com.miui.clock.module.ClockStyleInfo
    public float[] getAodGradientParams() {
        float[] fArr;
        int i = this.mGradientIndex;
        if (i == 1) {
            fArr = Effect.RhombusEffect.Gradient_AOD_PARAMS_1;
        } else if (i == 2) {
            fArr = Effect.RhombusEffect.Gradient_AOD_PARAMS_2;
        } else if (i == 3) {
            fArr = Effect.RhombusEffect.Gradient_AOD_PARAMS_3;
        } else {
            fArr = Effect.RhombusEffect.Gradient_AOD_PARAMS_0;
        }
        return ClockEffectUtils.scaleGradientParamsRadius(fArr, 0.5f);
    }

    @Override // com.miui.clock.module.ClockStyleInfo
    public void updateAodHighTextColors() {
        if (isAutoPrimaryColor()) {
            setPrimaryColor(-1);
        }
    }
}
