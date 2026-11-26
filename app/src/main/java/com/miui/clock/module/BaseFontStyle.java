package com.miui.clock.module;

import com.miui.aod.category.TextStyleCategoryInfo;
import java.lang.reflect.Array;

/* loaded from: classes.dex */
public abstract class BaseFontStyle {
    public final float[][][] mHourRotateDegree;
    public final int[] mLargeClockHeight;
    public final int[] mLargeClockWidth;
    public final float[][][] mMinuteRotateDegree;
    public int mUserDefinedColonResource;
    public int[] mUserDefinedResources;
    public int mUserDefinedSmallColonResource;
    public final float[] mCenterXOffset = {TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE};
    public final float[] mNotificationCenterXOffset = {TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE};

    public enum Style {
        BodoniModa,
        DryBrush9,
        FoundryGridnik,
        MiCamera,
        MiSansNormal,
        MiSansDemiBold,
        MiSansExtraLight,
        MiSansRoundLock,
        NeumaticCompressed,
        Salome,
        SilkSerif,
        SKPupok,
        Copperplate,
        NeueMatic,
        NeumaticCompressedBlack,
        HeadingNowMono
    }

    public boolean enableRotate() {
        return false;
    }

    public int getAodDateMarginTop() {
        return 0;
    }

    public float getColonInterval() {
        return TextStyleCategoryInfo.MAX_TEXTSIZE;
    }

    public abstract int getColonResource();

    public abstract float getColonSize();

    public int[] getFontRotateValue(int i, float f) {
        return null;
    }

    public abstract Style getFontStyle();

    public abstract int[][][] getHourOffset();

    public int getLargeClockHeight() {
        return 0;
    }

    public float getMaxRotateDegree() {
        return TextStyleCategoryInfo.MAX_TEXTSIZE;
    }

    public abstract int[][][] getMinuteOffset();

    public abstract float[] getPercentages();

    public int getSmallClockInnerHeight() {
        return 0;
    }

    public int getSmallClockInnerMarginOffset() {
        return 0;
    }

    public abstract int getSmallColonResource();

    public int getSmallColonResourceHeight() {
        return 0;
    }

    public abstract int[] getSvgResource();

    public abstract int getTextBoxWidth();

    public BaseFontStyle() {
        Class cls = Float.TYPE;
        this.mHourRotateDegree = (float[][][]) Array.newInstance((Class<?>) cls, 10, 10, 10);
        this.mMinuteRotateDegree = (float[][][]) Array.newInstance((Class<?>) cls, 10, 10, 10);
        this.mLargeClockWidth = new int[10];
        this.mLargeClockHeight = new int[10];
    }

    public float[] getCHSPercentages() {
        return getPercentages();
    }

    public float[][][] getHourRotateDegree() {
        return this.mHourRotateDegree;
    }

    public float[][][] getMinuteRotateDegree() {
        return this.mMinuteRotateDegree;
    }

    public float[] getNotificationCenterXOffset() {
        return this.mNotificationCenterXOffset;
    }

    public int[] getLargeClockWidth() {
        return this.mLargeClockWidth;
    }

    public int[] getLargeClockHeights() {
        return this.mLargeClockHeight;
    }

    public void setUserDefinedResource(int[] iArr) {
        this.mUserDefinedResources = iArr;
    }

    public int[] getUserDefinedResources() {
        return this.mUserDefinedResources;
    }

    public void setUserDefinedColonResource(int i) {
        this.mUserDefinedColonResource = i;
    }

    public float[] getLeftEmpty() {
        return new float[100];
    }

    public float[] getRightEmpty() {
        return new float[100];
    }
}
