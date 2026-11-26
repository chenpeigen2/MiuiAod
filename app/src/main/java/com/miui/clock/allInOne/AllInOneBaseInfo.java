package com.miui.clock.allInOne;

import android.content.Context;
import android.util.Log;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.clock.R;
import com.miui.clock.allInOne.AllInOneAodLinkageUtils;
import com.miui.clock.allInOne.AllInOneClockStyle;
import com.miui.clock.allInOne.AllInOneUtil;
import com.miui.clock.hct.Hct;
import com.miui.clock.module.ClockBean;
import com.miui.clock.module.ClockStyleInfo;
import com.miui.clock.module.MiuiClassicClockInfoBase;
import com.miui.clock.utils.ClockEffectUtils;
import com.miui.clock.utils.DeviceConfig;
import com.miui.clock.utils.GlobalColorUtils;
import com.miui.clock.utils.avoid.ClockDepthAvoidRuleUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllInOneBaseInfo.kt */
@Metadata
/* loaded from: classes.dex */
public abstract class AllInOneBaseInfo extends MiuiClassicClockInfoBase {
    public static final Companion Companion = new Companion(null);
    public final String CONVERT_TAG;
    public int clockStyle;
    public boolean isDoubleRow;
    public int magazineHeight;
    public AllInOneRectParams rectParamsOrNull;
    public int signatureLineCount;

    /* compiled from: AllInOneBaseInfo.kt */
    @Metadata
    public static final class AllInOneRectParams {
        public final float clockBottomRatio;
        public final AllInOneClockStyle.Region clockDepthType;
        public final float clockTopRatio;
        public final int timeHeight;
        public final int timeWidth;
        public static final Companion Companion = new Companion(null);
        public static final int NO_OP_INT = -1;
        public static final float NO_OP_FLOAT = -1.0f;

        public AllInOneRectParams(AllInOneClockStyle.Region region, float f, float f2, int i, int i2) {
            this.clockDepthType = region;
            this.clockTopRatio = f;
            this.clockBottomRatio = f2;
            this.timeWidth = i;
            this.timeHeight = i2;
        }

        /* compiled from: AllInOneBaseInfo.kt */
        @Metadata
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public Companion() {
            }
        }
    }

    public AllInOneBaseInfo(ClockBean clockBean, int i) {
        super(clockBean, i);
        this.CONVERT_TAG = "AllInOneConvertDataDebug";
        this.magazineHeight = -1;
        this.clockStyle = 1;
        parseClockBean(clockBean);
    }

    public final AllInOneRectParams getRectParamsOrNull() {
        return this.rectParamsOrNull;
    }

    public final boolean isDoubleRow() {
        return this.isDoubleRow;
    }

    public final void setDoubleRow(boolean z) {
        this.isDoubleRow = z;
    }

    public final int getMagazineHeight() {
        return this.magazineHeight;
    }

    public final void setMagazineHeight(int i) {
        this.magazineHeight = i;
    }

    public final int getSignatureLineCount() {
        return this.signatureLineCount;
    }

    public final void setSignatureLineCount(int i) {
        this.signatureLineCount = i;
    }

    public final AllInOneRectParams exportRectParamsFromClockStyleInfo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AllInOneRectParams(getClockDepthType(), getClockTopRatio(), getClockBottomRatio(), (int) getTimeWidth(), (int) getTimeHeight());
    }

    public final AllInOneUtil.RectComputeResult computeLayoutResult(Context context) {
        int i;
        float f;
        AllInOneClockStyle.Region region;
        float f2;
        float f3;
        float f4;
        Intrinsics.checkNotNullParameter(context, "context");
        if (hasSignature()) {
            AllInOneUtil allInOneUtil = AllInOneUtil.INSTANCE;
            String signature = getSignature();
            Intrinsics.checkNotNullExpressionValue(signature, "getSignature(...)");
            i = allInOneUtil.getSignatureLines(context, signature);
        } else {
            i = 0;
        }
        int i2 = i;
        if (getTimeWidth() > TextStyleCategoryInfo.MAX_TEXTSIZE && getTimeHeight() > TextStyleCategoryInfo.MAX_TEXTSIZE) {
            float timeWidth = getTimeWidth();
            float timeHeight = getTimeHeight();
            f = timeHeight;
            region = getClockDepthType();
            f2 = getClockTopRatio();
            f3 = getClockBottomRatio();
            f4 = timeWidth;
        } else {
            AllInOneRectParams computePresetRectParams = computePresetRectParams(context);
            float f5 = computePresetRectParams.timeWidth;
            float f6 = computePresetRectParams.timeHeight;
            f = f6;
            region = computePresetRectParams.clockDepthType;
            f2 = computePresetRectParams.clockTopRatio;
            f3 = computePresetRectParams.clockBottomRatio;
            f4 = f5;
        }
        return AllInOneUtil.INSTANCE.computeRectForConfigurationChanged(context, new AllInOneUtil.ClockLayoutInput(f2, f3, f4, f, region, this.isDoubleRow, i2, isSkipScreenTransform(), this.magazineHeight));
    }

    public final AllInOneRectParams computeInitParamsRect(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AllInOneUtil.RectComputeResult computeLayoutResult = computeLayoutResult(context);
        AllInOneRectParams rectParams = computeLayoutResult != null ? computeLayoutResult.getRectParams() : null;
        if (rectParams != null) {
            return rectParams;
        }
        Log.e("ClockStyleInfo", "computeInitRectParams is null ");
        return convertDpToPx(context, exportDbRectParamsWithPresetFallback(context));
    }

    public final AllInOneRectParams convertDpToPx(Context context, AllInOneRectParams allInOneRectParams) {
        return new AllInOneRectParams(allInOneRectParams.clockDepthType, allInOneRectParams.clockTopRatio, allInOneRectParams.clockBottomRatio, DeviceConfig.dpToPxRounded(allInOneRectParams.timeWidth, context), DeviceConfig.dpToPxRounded(allInOneRectParams.timeHeight, context));
    }

    public final AllInOneRectParams exportDbRectParamsWithPresetFallback(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (getTimeWidth() > TextStyleCategoryInfo.MAX_TEXTSIZE && getTimeHeight() > TextStyleCategoryInfo.MAX_TEXTSIZE) {
            return exportRectParamsFromClockStyleInfo(context);
        }
        return computePresetRectParams(context);
    }

    public final AllInOneRectParams computePresetRectParams(Context context) {
        AllInOneUtil.PresetResult computePresetParams = AllInOneUtil.computePresetParams(context, this.clockStyle, true);
        AllInOneUtil.PresetConfig presetConfig = AllInOneUtil.getPresetConfig(this.clockStyle);
        setClockWeight(computePresetParams.getClockWeight());
        this.isDoubleRow = computePresetParams.isDoubleRow();
        boolean skipScreenTransform = presetConfig.getSkipScreenTransform();
        float timeHeight = computePresetParams.getTimeHeight();
        if (!skipScreenTransform && DeviceConfig.FOLD_DEVICE) {
            float dimenDpValue = DeviceConfig.getDimenDpValue(presetConfig.getHeightResId(), context);
            float dimenDpValue2 = DeviceConfig.getDimenDpValue(R.dimen.miui_all_in_one_base_edit_area_height, context);
            if (dimenDpValue2 > TextStyleCategoryInfo.MAX_TEXTSIZE) {
                int[] foldOuterScreenSize = DeviceConfig.getFoldOuterScreenSize(context);
                if (foldOuterScreenSize != null) {
                    int i = foldOuterScreenSize[1];
                    float f = foldOuterScreenSize[2] / 160.0f;
                    ClockDepthAvoidRuleUtils.SafeBounds safeBoundsForSmallPort = ClockDepthAvoidRuleUtils.getSafeBoundsForSmallPort(context);
                    timeHeight = (dimenDpValue / dimenDpValue2) * (((i - ((safeBoundsForSmallPort != null ? safeBoundsForSmallPort.getTop() : 75.0f) * f)) - ((safeBoundsForSmallPort != null ? safeBoundsForSmallPort.getBottom() : 119.0f) * f)) / f);
                } else {
                    int[] screenWH = DeviceConfig.getScreenWH(context);
                    int min = Math.min(screenWH[0], screenWH[1]);
                    int max = Math.max(screenWH[0], screenWH[1]);
                    if (((DeviceConfig.isQ18() && DeviceConfig.inFoldLargeScreen(context)) ? min : max) == max) {
                        max = min;
                    }
                    int r3 = (DeviceConfig.isQ18() && DeviceConfig.inFoldLargeScreen(context)) ? min : max;
                    timeHeight = (dimenDpValue / dimenDpValue2) * DeviceConfig.pxToDp(ClockDepthAvoidRuleUtils.createEditRect(context, max, r3, ClockDepthAvoidRuleUtils.DEFAULT_CONFIG, null, null).height(), context);
                }
            }
        }
        setSkipScreenTransform(skipScreenTransform);
        return new AllInOneRectParams(presetConfig.getRegion(), computePresetParams.getTopRatio(), computePresetParams.getBottomRatio(), (int) computePresetParams.getTimeWidth(), (int) timeHeight);
    }

    public final void setRectParams(Context context, AllInOneRectParams allInOneRectParams, boolean z) {
        this.rectParamsOrNull = allInOneRectParams;
        if (!z || allInOneRectParams == null || context == null) {
            return;
        }
        Log.d(this.CONVERT_TAG, "setRectParams, Prepare for storage: width: " + allInOneRectParams.timeWidth + ", height: " + allInOneRectParams.timeHeight + ", topRatio: " + allInOneRectParams.clockTopRatio + ", bottomRatio: " + allInOneRectParams.clockBottomRatio + ", isDoubleRow: " + this.isDoubleRow);
        AllInOneUtil.ClockLayoutInput convertToStorageFormat = AllInOneUtil.INSTANCE.convertToStorageFormat(allInOneRectParams, context, this.isDoubleRow, isSkipScreenTransform());
        if (convertToStorageFormat == null) {
            return;
        }
        Log.d(this.CONVERT_TAG, "storage end; convertParams: " + convertToStorageFormat);
        setClockDepthType(convertToStorageFormat.getDepthLayer());
        setClockTopRatio(convertToStorageFormat.getTopRatio());
        setClockBottomRatio(convertToStorageFormat.getBottomRatio());
        setTimeWidth(convertToStorageFormat.getTimeWidth());
        setTimeHeight(convertToStorageFormat.getTimeHeight());
    }

    public final void setRectParams(Context context, AllInOneRectParams allInOneRectParams) {
        setRectParams(context, allInOneRectParams, false);
    }

    public final AllInOneAodLinkageUtils.AodLinkedResult getAllInOneAodLinkedResult(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AllInOneAodLinkageUtils.computeAodLinkedResult(context, this);
    }

    private final void parseClockBean(ClockBean clockBean) {
        if (clockBean == null) {
            return;
        }
        this.clockStyle = clockBean.getStyle();
        this.isDoubleRow = clockBean.isDoubleRow();
    }

    @Override // com.miui.clock.module.ClockStyleInfo
    public int getSecondaryColor() {
        if (this.secondaryColor == 0) {
            return -1;
        }
        return super.getSecondaryColor();
    }

    @Override // com.miui.clock.module.MiuiClassicClockInfoBase
    public int getDateColor() {
        return ClockStyleInfo.isFullAODType(((MiuiClassicClockInfoBase) this).displayType) ? getFullAodPrimaryColor() : ClockStyleInfo.isAODType(((MiuiClassicClockInfoBase) this).displayType) ? getAodPrimaryColor() : getPrimaryColor();
    }

    @Override // com.miui.clock.module.ClockStyleInfo
    public int getInfoAreaColor() {
        if (this.isSuperSaveOpen) {
            return Companion.covertWeekTextColor(-1);
        }
        return super.getInfoAreaColor();
    }

    public final void updateInfoColors() {
        int i = this.primaryColor;
        if (ClockEffectUtils.isBlurMixType(getClockEffect()) || ClockEffectUtils.isDifferenceType(getClockEffect())) {
            i = this.blendColor;
        }
        int covertWeekTextColor = Companion.covertWeekTextColor(i);
        this.infoAreaColor = covertWeekTextColor;
        this.aodInfoColor = covertWeekTextColor;
        this.fullAodInfoColor = covertWeekTextColor;
    }

    @Override // com.miui.clock.module.ClockStyleInfo
    public void updateAodHighTextColors() {
        updateInfoColors();
        if (this.aodPrimaryColor == 0 || this.aodSecondaryColor == 0) {
            this.aodPrimaryColor = -1;
            this.aodSecondaryColor = -1;
            int covertWeekTextColor = Companion.covertWeekTextColor(-1);
            this.infoAreaColor = covertWeekTextColor;
            this.aodInfoColor = covertWeekTextColor;
            this.fullAodInfoColor = covertWeekTextColor;
        }
    }

    /* compiled from: AllInOneBaseInfo.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final int covertWeekTextColor(int i) {
            if (i == 0) {
                i = -1;
            }
            return GlobalColorUtils.transformWithTone(i, Hct.fromInt(i).getTone() >= 75.0d ? 20 : 98);
        }
    }
}
