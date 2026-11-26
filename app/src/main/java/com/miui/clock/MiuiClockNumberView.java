package com.miui.clock;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.clock.module.BaseFontStyle;
import com.miui.clock.module.ClockStyleInfo;
import com.miui.clock.module.DiffusionType;
import com.miui.clock.module.FontMiSansNormal;
import com.miui.clock.utils.DeviceConfig;
import java.lang.reflect.Method;
import java.util.Arrays;

/* loaded from: classes.dex */
public class MiuiClockNumberView extends View {
    public float leftExtra;
    public float mBoxBothEmptySidesWidth;
    public int mCenterOffsetX;
    public int mCenterOffsetY;
    public Context mContext;
    public DiffusionType mDiffusionType;
    public int mDisplayType;
    public final Matrix mDrawMatrix;
    public BaseFontStyle mFontStyle;
    public float mFullDiffusionTextBoxWidth;
    public boolean mHasUserDefined;
    public int mIndex;
    public float mOriginAngel;
    public int mOriginImageHeight;
    public int mOriginImageWidth;
    public int mOriginLeftEmpty;
    public int mOriginRightEmpty;
    public int mOriginTextWidth;
    public final float[] mPercentages;
    public float mScale;
    public float mScaleRadio;
    public int mTargetCenterX;
    public int mTargetCenterY;
    public int mTextBoxHeight;
    public int mTextBoxWidth;
    public int mTextColor;
    public float mTranslateX;
    public float mTranslateY;
    public float mUserDefineAngel;
    public Drawable mVectorDrawable;
    public float rightExtra;
    public boolean svgAnimation;

    public MiuiClockNumberView setDiffusionType(DiffusionType diffusionType) {
        return this;
    }

    public MiuiClockNumberView(Context context) {
        super(context);
        this.mDiffusionType = DiffusionType.NONE;
        this.mFontStyle = new FontMiSansNormal();
        this.mDrawMatrix = new Matrix();
        this.mPercentages = new float[]{TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE};
        this.svgAnimation = false;
        this.mScaleRadio = -1.0f;
        this.mHasUserDefined = false;
        init(context);
    }

    public MiuiClockNumberView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDiffusionType = DiffusionType.NONE;
        this.mFontStyle = new FontMiSansNormal();
        this.mDrawMatrix = new Matrix();
        this.mPercentages = new float[]{TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE};
        this.svgAnimation = false;
        this.mScaleRadio = -1.0f;
        this.mHasUserDefined = false;
        init(context);
    }

    public MiuiClockNumberView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDiffusionType = DiffusionType.NONE;
        this.mFontStyle = new FontMiSansNormal();
        this.mDrawMatrix = new Matrix();
        this.mPercentages = new float[]{TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE};
        this.svgAnimation = false;
        this.mScaleRadio = -1.0f;
        this.mHasUserDefined = false;
        init(context);
    }

    public final void init(Context context) {
        this.mContext = context;
    }

    public MiuiClockNumberView setFontStyle(BaseFontStyle baseFontStyle) {
        this.mFontStyle = baseFontStyle;
        return this;
    }

    public MiuiClockNumberView setTextColor(int i) {
        this.mTextColor = i;
        return this;
    }

    public MiuiClockNumberView setIndex(int i) {
        this.mIndex = i;
        return this;
    }

    public MiuiClockNumberView setAngel(float f) {
        this.mOriginAngel = f;
        return this;
    }

    public float getUserDefineAngel() {
        return this.mUserDefineAngel;
    }

    public MiuiClockNumberView setCenterPoint(int i, int i2) {
        this.mTargetCenterX = i;
        this.mTargetCenterY = i2;
        return this;
    }

    public MiuiClockNumberView setCenterOffset(int i, int i2) {
        this.mCenterOffsetX = i;
        this.mCenterOffsetY = i2;
        return this;
    }

    public MiuiClockNumberView setScaleRadio(float f) {
        this.mScaleRadio = f;
        return this;
    }

    public MiuiClockNumberView setDisplayType(int i) {
        this.mDisplayType = i;
        return this;
    }

    public int getTargetCenterX() {
        return this.mTargetCenterX;
    }

    public int getTargetCenterY() {
        return this.mTargetCenterY;
    }

    public int getCenterOffsetX() {
        return this.mCenterOffsetX;
    }

    public int getCenterOffsetY() {
        return this.mCenterOffsetY;
    }

    public boolean isUserDefinedResources() {
        int[] userDefinedResources = this.mFontStyle.getUserDefinedResources();
        return (userDefinedResources == null || userDefinedResources.length == 0) ? false : true;
    }

    private Drawable getDrawableByUserDefinedResources() {
        int[] userDefinedResources = this.mFontStyle.getUserDefinedResources();
        if (!isUserDefinedResources()) {
            userDefinedResources = this.mFontStyle.getSvgResource();
        }
        return ContextCompat.getDrawable(this.mContext, userDefinedResources[this.mIndex]);
    }

    public MiuiClockNumberView updateColor() {
        updateColor(this.mVectorDrawable);
        invalidate();
        return this;
    }

    public final void updateColor(Drawable drawable) {
        Object invoke;
        if (drawable == null) {
            return;
        }
        boolean z = drawable instanceof AnimatedVectorDrawable;
        if (!z && !(drawable instanceof VectorDrawable)) {
            Log.e("GlassNumberView", "set svgRes is invalid");
            return;
        }
        if (this.mFontStyle.getFontStyle() == BaseFontStyle.Style.SKPupok && z) {
            try {
                VectorDrawable vectorDrawable = (VectorDrawable) AnimatedVectorDrawable.class.getMethod("getVectorDrawable", new Class[0]).invoke(drawable, new Object[0]);
                if (vectorDrawable != null) {
                    Method declaredMethod = VectorDrawable.class.getDeclaredMethod("getTargetByName", String.class);
                    declaredMethod.setAccessible(true);
                    Object invoke2 = declaredMethod.invoke(vectorDrawable, "_R_G_L_0_G_D_1_P_0");
                    Class cls = Integer.TYPE;
                    if (invoke2 != null) {
                        Method declaredMethod2 = invoke2.getClass().getDeclaredMethod("setStrokeColor", cls);
                        declaredMethod2.setAccessible(true);
                        declaredMethod2.invoke(invoke2, Integer.valueOf(this.mTextColor));
                    }
                    if (!ClockStyleInfo.isAODType(this.mDisplayType) && !isSvgAnimation()) {
                        Object invoke3 = declaredMethod.invoke(vectorDrawable, "_R_G_L_0_G_D_0_P_0");
                        if (invoke3 != null) {
                            Method declaredMethod3 = invoke2.getClass().getDeclaredMethod("setFillColor", cls);
                            declaredMethod3.setAccessible(true);
                            declaredMethod3.invoke(invoke3, Integer.valueOf(this.mTextColor));
                            return;
                        }
                        return;
                    }
                    if (!ClockStyleInfo.isAODType(this.mDisplayType) || (invoke = declaredMethod.invoke(vectorDrawable, "_R_G_L_0_G_D_0_P_0")) == null) {
                        return;
                    }
                    Method declaredMethod4 = invoke2.getClass().getDeclaredMethod("setFillColor", cls);
                    declaredMethod4.setAccessible(true);
                    declaredMethod4.invoke(invoke, -16777216);
                    return;
                }
                return;
            } catch (Exception e) {
                Log.e("GlassNumberView", "AnimatedVectorDrawable reflect fail", e);
                return;
            }
        }
        int i = this.mTextColor;
        if (i != 0) {
            drawable.setTint(i);
        }
    }

    public void build() {
        Drawable drawableByUserDefinedResources = getDrawableByUserDefinedResources();
        if (!(drawableByUserDefinedResources instanceof AnimatedVectorDrawable) && !(drawableByUserDefinedResources instanceof VectorDrawable)) {
            Log.e("GlassNumberView", "set svgRes is invalid");
            return;
        }
        updateColor(drawableByUserDefinedResources);
        float[] percentages = this.mFontStyle.getPercentages();
        System.arraycopy(percentages, 0, this.mPercentages, 0, percentages.length);
        this.mOriginImageWidth = drawableByUserDefinedResources.getIntrinsicWidth();
        int intrinsicHeight = drawableByUserDefinedResources.getIntrinsicHeight();
        this.mOriginImageHeight = intrinsicHeight;
        this.mVectorDrawable = drawableByUserDefinedResources;
        drawableByUserDefinedResources.setBounds(0, 0, this.mOriginImageWidth, intrinsicHeight);
        this.mOriginLeftEmpty = dp2px(this.mFontStyle.getLeftEmpty()[this.mIndex]);
        int dp2px = dp2px(this.mFontStyle.getRightEmpty()[this.mIndex]);
        this.mOriginRightEmpty = this.mOriginImageWidth - dp2px;
        int dp2px2 = dp2px(this.mFontStyle.getTextBoxWidth());
        this.mTextBoxWidth = dp2px2;
        float[] fArr = this.mPercentages;
        this.mFullDiffusionTextBoxWidth = (dp2px2 * (fArr[1] + fArr[2] + fArr[3]) * 2.0f) + (dp2px2 * (1.0f - ((1.0f - fArr[0]) * 2.0f)));
        this.mTextBoxHeight = this.mOriginImageHeight;
        this.mOriginTextWidth = dp2px - this.mOriginLeftEmpty;
        Log.i("GlassNumberView", "mZeroTextWidth = " + this.mOriginTextWidth + ", density = " + Resources.getSystem().getDisplayMetrics().density);
        if (isCopperplateStyle()) {
            float f = (this.mFullDiffusionTextBoxWidth - this.mOriginTextWidth) / 2.0f;
            this.leftExtra = f - this.mOriginLeftEmpty;
            this.rightExtra = f - this.mOriginRightEmpty;
            Log.i("GlassNumberView", "isCopperplateStyle leftExtra = " + this.leftExtra + ", rightExtra = " + this.rightExtra + ", mIndex = " + this.mIndex);
        }
        this.mBoxBothEmptySidesWidth = (this.mTextBoxWidth - this.mOriginImageWidth) / 2.0f;
        Log.i("GlassNumberView", "setPercentages, percentages = " + Arrays.toString(this.mPercentages));
        requestLayout();
    }

    public Drawable getVectorDrawable() {
        return this.mVectorDrawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0140  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        float f;
        float f2;
        float f3;
        int i5;
        int i6;
        int i7;
        boolean z;
        if (this.mVectorDrawable == null) {
            i3 = 0;
            i4 = 0;
            f = 0.0f;
        } else {
            int i8 = AnonymousClass1.$SwitchMap$com$miui$clock$module$DiffusionType[this.mDiffusionType.ordinal()];
            if (i8 == 1 || i8 == 2) {
                i3 = this.mTextBoxHeight;
                float f4 = this.mTextBoxWidth;
                float[] fArr = this.mPercentages;
                i4 = (int) ((f4 * (((fArr[0] + fArr[1]) + fArr[2]) + fArr[3])) - this.mBoxBothEmptySidesWidth);
            } else if (i8 == 3) {
                i3 = this.mTextBoxHeight;
                if (isCopperplateStyle()) {
                    f2 = this.mOriginImageWidth;
                    f3 = Math.max(Math.max(this.leftExtra, TextStyleCategoryInfo.MAX_TEXTSIZE), Math.max(this.rightExtra, TextStyleCategoryInfo.MAX_TEXTSIZE)) * 2.0f;
                } else {
                    f2 = this.mFullDiffusionTextBoxWidth;
                    f3 = 0.5f;
                }
                i4 = (int) (f2 + f3);
            } else {
                i3 = this.mOriginImageHeight;
                i4 = this.mOriginImageWidth;
            }
            if (i4 <= 0) {
                i4 = 1;
            }
            if (i3 <= 0) {
                i3 = 1;
            }
            f = i4 / i3;
        }
        Log.i("GlassNumberView", "setMeasuredDimension 111 w = " + i4 + ", h = " + i3 + ", index = " + this.mIndex);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        boolean z2 = mode != 1073741824;
        boolean z3 = mode2 != 1073741824;
        if (z2 || z3) {
            int resolveAdjustedSize3 = 0;
            int resolveAdjustedSize = resolveAdjustedSize(i4 + paddingLeft + paddingRight, Integer.MAX_VALUE, i);
            int resolveAdjustedSize2 = resolveAdjustedSize(i3 + paddingTop + paddingBottom, Integer.MAX_VALUE, i2);
            if (f != TextStyleCategoryInfo.MAX_TEXTSIZE) {
                i5 = resolveAdjustedSize2;
                float f5 = (resolveAdjustedSize2 - paddingTop) - paddingBottom;
                boolean z4 = z2;
                if (Math.abs((((resolveAdjustedSize - paddingLeft) - paddingRight) / f5) - f) > 1.0E-7d) {
                    if (z4) {
                        int i9 = ((int) (f * f5)) + paddingLeft + paddingRight;
                        if (!z3) {
                            resolveAdjustedSize = resolveAdjustedSize(i9, Integer.MAX_VALUE, i);
                        }
                        if (i9 <= resolveAdjustedSize) {
                            resolveAdjustedSize = i9;
                            z = true;
                            if (!z && z3) {
                                int i10 = ((int) (((resolveAdjustedSize - paddingLeft) - paddingRight) / f)) + paddingTop + paddingBottom;
                                resolveAdjustedSize3 = z4 ? resolveAdjustedSize(i10, Integer.MAX_VALUE, i2) : i5;
                                i7 = i10 > resolveAdjustedSize3 ? i10 : resolveAdjustedSize3;
                                i6 = resolveAdjustedSize;
                            }
                        }
                    }
                    z = false;
                    if (!z) {
                        int i102 = ((int) (((resolveAdjustedSize - paddingLeft) - paddingRight) / f)) + paddingTop + paddingBottom;
                        if (z4) {
                        }
                        if (i102 > resolveAdjustedSize3) {
                        }
                        i6 = resolveAdjustedSize;
                    }
                }
            } else {
                i5 = resolveAdjustedSize2;
            }
            i6 = resolveAdjustedSize;
            i7 = i5;
        } else {
            int max = Math.max(i4 + paddingLeft + paddingRight, getSuggestedMinimumWidth());
            int max2 = Math.max(i3 + paddingTop + paddingBottom, getSuggestedMinimumHeight());
            i6 = View.resolveSizeAndState(max, i, 0);
            i7 = View.resolveSizeAndState(max2, i2, 0);
        }
        Log.i("GlassNumberView", "setMeasuredDimension w = " + i6 + ", h = " + i7 + ", index = " + this.mIndex);
        setMeasuredDimension(i6, i7);
        configureImageMatrix();
    }

    /* renamed from: com.miui.clock.MiuiClockNumberView$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$miui$clock$module$DiffusionType;

        static {
            int[] iArr = new int[DiffusionType.values().length];
            $SwitchMap$com$miui$clock$module$DiffusionType = iArr;
            try {
                iArr[DiffusionType.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$miui$clock$module$DiffusionType[DiffusionType.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$miui$clock$module$DiffusionType[DiffusionType.BOTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$miui$clock$module$DiffusionType[DiffusionType.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public final boolean isCopperplateStyle() {
        return this.mFontStyle.getFontStyle() == BaseFontStyle.Style.Copperplate;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        float f5;
        float f6;
        float f7;
        DiffusionType diffusionType;
        float min = 0.0f;
        float f8 = 0.0f;
        float f9;
        float f10;
        float f11;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14;
        float f15;
        DiffusionType diffusionType2;
        DiffusionType diffusionType3;
        int i2;
        float f16 = 0.0f;
        float f17;
        float f18 = 0.0f;
        super.draw(canvas);
        if (this.mVectorDrawable == null) {
            return;
        }
        if (this.mHasUserDefined) {
            f = this.mUserDefineAngel;
        } else {
            f = this.mOriginAngel;
        }
        canvas.save();
        canvas.translate(this.mTranslateX, this.mTranslateY);
        float f19 = this.mScale;
        canvas.scale(f19, f19);
        Log.i("GlassNumberView", "mDrawMatrix = " + this.mDrawMatrix + " index = " + this.mIndex);
        float f20 = ((float) this.mOriginImageWidth) / 2.0f;
        float f21 = ((float) this.mOriginImageHeight) / 2.0f;
        if (this.mDiffusionType == DiffusionType.NONE) {
            canvas.rotate(f, f20, f21);
            this.mVectorDrawable.draw(canvas);
            canvas.restore();
            return;
        }
        if (f != TextStyleCategoryInfo.MAX_TEXTSIZE && this.mFontStyle.enableRotate()) {
            int[] fontRotateValue = this.mFontStyle.getFontRotateValue(this.mIndex, f);
            if (fontRotateValue != null && fontRotateValue.length >= 2) {
                double radians = Math.toRadians(Math.abs(f));
                float sin = (float) ((Math.sin(radians) * this.mOriginImageHeight) + (Math.cos(radians) * this.mOriginImageWidth));
                f2 = dp2px(fontRotateValue[0] / 2.75f);
                float dp2px = dp2px(fontRotateValue[1] / 2.75f);
                int i3 = this.mOriginImageWidth;
                f3 = (dp2px - f2) - ((sin - i3) / 2.0f);
                f4 = (sin - ((sin - i3) / 2.0f)) - dp2px;
                int width = getWidth();
                int i4 = this.mTextBoxWidth;
                float[] fArr = this.mPercentages;
                f5 = i4 * fArr[3];
                float f22 = i4 * fArr[2];
                f6 = i4 * fArr[1];
                f7 = fArr[4] * f2;
                float f23 = fArr[5] * f2;
                float f24 = fArr[6] * f2;
                diffusionType = this.mDiffusionType;
                if (diffusionType != DiffusionType.LEFT || diffusionType == DiffusionType.BOTH) {
                    if (!isCopperplateStyle()) {
                        min = f5 - this.leftExtra;
                        f8 = TextStyleCategoryInfo.MAX_TEXTSIZE;
                    } else {
                        float f25 = (this.mFullDiffusionTextBoxWidth / 2.0f) - (this.mOriginImageWidth / 2.0f);
                        min = Math.min(this.mTranslateX, TextStyleCategoryInfo.MAX_TEXTSIZE) + f5;
                        f8 = f25;
                    }
                    f9 = f7;
                    float f26 = min + f22;
                    f10 = f6;
                    float f27 = f26 + f10;
                    f11 = f4;
                    if (this.mTargetCenterX == 0) {
                        canvas.save();
                        f12 = f3;
                        canvas.translate(-f8, TextStyleCategoryInfo.MAX_TEXTSIZE);
                    } else {
                        f12 = f3;
                    }
                    if (this.mDiffusionType == DiffusionType.BOTH) {
                        canvas.save();
                        f13 = f23;
                        canvas.clipRect(f27, TextStyleCategoryInfo.MAX_TEXTSIZE, Math.max(f2, this.mOriginImageWidth) + f27, this.mOriginImageHeight);
                        canvas.translate(f8, TextStyleCategoryInfo.MAX_TEXTSIZE);
                        canvas.rotate(f, f20, f21);
                        this.mVectorDrawable.draw(canvas);
                        canvas.restore();
                    } else {
                        f13 = f23;
                    }
                    canvas.save();
                    canvas.clipRect(f26, TextStyleCategoryInfo.MAX_TEXTSIZE, f27, this.mOriginImageHeight);
                    canvas.translate((((f27 - f26) - f9) - f12) + f26, TextStyleCategoryInfo.MAX_TEXTSIZE);
                    canvas.rotate(f, f20, f21);
                    this.mVectorDrawable.draw(canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.clipRect(min, TextStyleCategoryInfo.MAX_TEXTSIZE, f26, this.mOriginImageHeight);
                    canvas.translate((((f26 - min) - f13) - f12) + min, TextStyleCategoryInfo.MAX_TEXTSIZE);
                    canvas.rotate(f, f20, f21);
                    this.mVectorDrawable.draw(canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.clipRect(min - f5, TextStyleCategoryInfo.MAX_TEXTSIZE, min, this.mOriginImageHeight);
                    canvas.translate((min - f24) - f12, TextStyleCategoryInfo.MAX_TEXTSIZE);
                    canvas.rotate(f, f20, f21);
                    this.mVectorDrawable.draw(canvas);
                    canvas.restore();
                    f14 = f8;
                    f15 = f27;
                } else {
                    f9 = f7;
                    f10 = f6;
                    f11 = f4;
                    f13 = f23;
                    f15 = TextStyleCategoryInfo.MAX_TEXTSIZE;
                    f14 = TextStyleCategoryInfo.MAX_TEXTSIZE;
                }
                diffusionType2 = this.mDiffusionType;
                diffusionType3 = DiffusionType.RIGHT;
                if (diffusionType2 != diffusionType3 || diffusionType2 == DiffusionType.BOTH) {
                    i2 = this.mTargetCenterX;
                    if (i2 == 0) {
                        f16 = (i2 + (this.mFullDiffusionTextBoxWidth / 2.0f)) - this.mTranslateX;
                    } else if (isCopperplateStyle()) {
                        f16 = this.rightExtra + this.mOriginImageWidth;
                    } else {
                        f16 = width;
                    }
                    float f28 = f16 - f5;
                    float f29 = f28 - f22;
                    f17 = f29 - f10;
                    if (this.mDiffusionType == diffusionType3) {
                        canvas.save();
                        canvas.clipRect(f17 - Math.max(f2, this.mOriginImageWidth), TextStyleCategoryInfo.MAX_TEXTSIZE, f17, this.mOriginImageHeight);
                        canvas.rotate(f, f20, f21);
                        this.mVectorDrawable.draw(canvas);
                        canvas.restore();
                    }
                    canvas.save();
                    canvas.clipRect(f17, TextStyleCategoryInfo.MAX_TEXTSIZE, f29, this.mOriginImageHeight);
                    canvas.translate(((f17 + f9) + f11) - this.mOriginImageWidth, TextStyleCategoryInfo.MAX_TEXTSIZE);
                    canvas.rotate(f, f20, f21);
                    this.mVectorDrawable.draw(canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.clipRect(f29, TextStyleCategoryInfo.MAX_TEXTSIZE, f28, this.mOriginImageHeight);
                    canvas.translate(((f29 + f13) + f11) - this.mOriginImageWidth, TextStyleCategoryInfo.MAX_TEXTSIZE);
                    canvas.rotate(f, f20, f21);
                    this.mVectorDrawable.draw(canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.clipRect(f28, TextStyleCategoryInfo.MAX_TEXTSIZE, f5 + f28, this.mOriginImageHeight);
                    canvas.translate(((f24 + f28) + f11) - this.mOriginImageWidth, TextStyleCategoryInfo.MAX_TEXTSIZE);
                    canvas.rotate(f, f20, f21);
                    this.mVectorDrawable.draw(canvas);
                    canvas.restore();
                } else {
                    f17 = TextStyleCategoryInfo.MAX_TEXTSIZE;
                }
                if (this.mDiffusionType != DiffusionType.BOTH) {
                    canvas.save();
                    float f30 = this.mOriginImageHeight;
                    f18 = TextStyleCategoryInfo.MAX_TEXTSIZE;
                    canvas.clipRect(f15, TextStyleCategoryInfo.MAX_TEXTSIZE, f17, f30);
                    canvas.translate(f14, TextStyleCategoryInfo.MAX_TEXTSIZE);
                    canvas.rotate(f, f20, f21);
                    this.mVectorDrawable.draw(canvas);
                    canvas.restore();
                } else {
                    f18 = TextStyleCategoryInfo.MAX_TEXTSIZE;
                }
                if (f14 != f18 && this.mTargetCenterX != 0) {
                    canvas.restore();
                }
                canvas.restore();
            }
            f2 = this.mOriginTextWidth;
            f3 = this.mOriginLeftEmpty;
            i = this.mOriginRightEmpty;
        } else {
            f2 = this.mOriginTextWidth;
            f3 = this.mOriginLeftEmpty;
            i = this.mOriginRightEmpty;
        }
        f4 = i;
        int width2 = getWidth();
        int i42 = this.mTextBoxWidth;
        float[] fArr2 = this.mPercentages;
        f5 = i42 * fArr2[3];
        float f222 = i42 * fArr2[2];
        f6 = i42 * fArr2[1];
        f7 = fArr2[4] * f2;
        float f232 = fArr2[5] * f2;
        float f242 = fArr2[6] * f2;
        diffusionType = this.mDiffusionType;
        if (diffusionType != DiffusionType.LEFT) {
        }
        if (!isCopperplateStyle()) {
        }
        f9 = f7;
        float f262 = min + f222;
        f10 = f6;
        float f272 = f262 + f10;
        f11 = f4;
        if (this.mTargetCenterX == 0) {
        }
        if (this.mDiffusionType == DiffusionType.BOTH) {
        }
        canvas.save();
        canvas.clipRect(f262, TextStyleCategoryInfo.MAX_TEXTSIZE, f272, this.mOriginImageHeight);
        canvas.translate((((f272 - f262) - f9) - f12) + f262, TextStyleCategoryInfo.MAX_TEXTSIZE);
        canvas.rotate(f, f20, f21);
        this.mVectorDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(min, TextStyleCategoryInfo.MAX_TEXTSIZE, f262, this.mOriginImageHeight);
        canvas.translate((((f262 - min) - f13) - f12) + min, TextStyleCategoryInfo.MAX_TEXTSIZE);
        canvas.rotate(f, f20, f21);
        this.mVectorDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(min - f5, TextStyleCategoryInfo.MAX_TEXTSIZE, min, this.mOriginImageHeight);
        canvas.translate((min - f242) - f12, TextStyleCategoryInfo.MAX_TEXTSIZE);
        canvas.rotate(f, f20, f21);
        this.mVectorDrawable.draw(canvas);
        canvas.restore();
        f14 = f8;
        f15 = f272;
        diffusionType2 = this.mDiffusionType;
        diffusionType3 = DiffusionType.RIGHT;
        if (diffusionType2 != diffusionType3) {
        }
        i2 = this.mTargetCenterX;
        if (i2 == 0) {
        }
        float f282 = f16 - f5;
        float f292 = f282 - f222;
        f17 = f292 - f10;
        if (this.mDiffusionType == diffusionType3) {
        }
        canvas.save();
        canvas.clipRect(f17, TextStyleCategoryInfo.MAX_TEXTSIZE, f292, this.mOriginImageHeight);
        canvas.translate(((f17 + f9) + f11) - this.mOriginImageWidth, TextStyleCategoryInfo.MAX_TEXTSIZE);
        canvas.rotate(f, f20, f21);
        this.mVectorDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(f292, TextStyleCategoryInfo.MAX_TEXTSIZE, f282, this.mOriginImageHeight);
        canvas.translate(((f292 + f13) + f11) - this.mOriginImageWidth, TextStyleCategoryInfo.MAX_TEXTSIZE);
        canvas.rotate(f, f20, f21);
        this.mVectorDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(f282, TextStyleCategoryInfo.MAX_TEXTSIZE, f5 + f282, this.mOriginImageHeight);
        canvas.translate(((f242 + f282) + f11) - this.mOriginImageWidth, TextStyleCategoryInfo.MAX_TEXTSIZE);
        canvas.rotate(f, f20, f21);
        this.mVectorDrawable.draw(canvas);
        canvas.restore();
        if (this.mDiffusionType != DiffusionType.BOTH) {
        }
        if (f14 != f18) {
            canvas.restore();
        }
        canvas.restore();
    }

    public final int resolveAdjustedSize(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(Math.min(i, size), i2);
        }
        if (mode != 0) {
            return mode != 1073741824 ? i : size;
        }
        return Math.min(i, i2);
    }

    public void configureImageMatrix() {
        float round;
        int round2;
        int[] rectSize = getRectSize();
        int i = rectSize[0];
        int i2 = rectSize[1];
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        float f = this.mScaleRadio;
        if (f <= TextStyleCategoryInfo.MAX_TEXTSIZE) {
            f = (i > measuredWidth || i2 > measuredHeight) ? Math.min(measuredWidth / i, measuredHeight / i2) : 1.0f;
        }
        if (this.mScaleRadio > TextStyleCategoryInfo.MAX_TEXTSIZE) {
            f *= DeviceConfig.calculateScale(this.mContext);
        }
        if (this.mTargetCenterX == 0 && this.mTargetCenterY == 0) {
            round = Math.round((measuredWidth - (i * f)) * 0.5f);
            round2 = Math.round((measuredHeight - (i2 * f)) * 0.5f);
        } else {
            round = Math.round((this.mTargetCenterX + this.mCenterOffsetX) - ((this.mOriginImageWidth * 0.5f) * f));
            round2 = Math.round((this.mTargetCenterY + this.mCenterOffsetY) - ((i2 * 0.5f) * f));
        }
        float f2 = round2;
        this.mScale = f;
        this.mTranslateX = round;
        this.mTranslateY = f2;
    }

    public int[] getRectSize() {
        int i;
        float f;
        int i2 = 0;
        int i3 = AnonymousClass1.$SwitchMap$com$miui$clock$module$DiffusionType[this.mDiffusionType.ordinal()];
        if (i3 == 1 || i3 == 2) {
            i = this.mTextBoxHeight;
            float f2 = this.mTextBoxWidth;
            float[] fArr = this.mPercentages;
            f = (f2 * (((fArr[0] + fArr[1]) + fArr[2]) + fArr[3])) - this.mBoxBothEmptySidesWidth;
        } else {
            if (i3 == 3) {
                i = this.mTextBoxHeight;
                if (isCopperplateStyle()) {
                    i2 = this.mOriginImageWidth;
                } else {
                    float f3 = this.mTextBoxWidth;
                    float[] fArr2 = this.mPercentages;
                    f = f3 * ((1.0f - ((1.0f - fArr2[0]) * 2.0f)) + ((fArr2[1] + fArr2[2] + fArr2[3]) * 2.0f));
                }
            } else {
                i = this.mOriginImageHeight;
                i2 = this.mOriginImageWidth;
            }
            return new int[]{i2, i};
        }
        i2 = (int) f;
        return new int[]{i2, i};
    }

    public int getRealWidth() {
        return (int) ((this.mOriginImageWidth * DeviceConfig.calculateScale(getContext())) - this.mCenterOffsetX);
    }

    public int getRealHeight() {
        return (int) (this.mOriginImageHeight * DeviceConfig.calculateScale(getContext()));
    }

    public int getLeftPosition() {
        float f = this.mScaleRadio;
        if (f > TextStyleCategoryInfo.MAX_TEXTSIZE) {
            return (int) ((this.mTargetCenterX / f) - (getRealWidth() / 2));
        }
        return this.mTargetCenterX - (getRealWidth() / 2);
    }

    public int getTopPosition() {
        float f = this.mScaleRadio;
        if (f > TextStyleCategoryInfo.MAX_TEXTSIZE) {
            return (int) ((this.mTargetCenterY / f) - (this.mOriginImageHeight / 2));
        }
        return this.mTargetCenterY - (this.mOriginImageHeight / 2);
    }

    public int getIndex() {
        return this.mIndex;
    }

    public int getTextColor() {
        return this.mTextColor;
    }

    public static int dp2px(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public boolean isSvgAnimation() {
        return this.svgAnimation;
    }

    public void setSvgAnimation(boolean z) {
        this.svgAnimation = z;
    }
}
