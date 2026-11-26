package com.miui.clock;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.clock.module.BaseFontStyle;
import com.miui.clock.module.DiffusionType;
import com.miui.clock.module.FontMiSansNormal;
import com.miui.clock.utils.DeviceConfig;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class MiuiTextGlassView extends TextView {
    public boolean centerIsNumber;
    public boolean enableDiffusion;
    public float leftEmpty;
    public boolean leftIsNumber;
    public float leftTextMeasureWidth;
    public int leftTextWidth;
    public final Rect mBoundRect;
    public int mCenterTextBoxWidth;
    public int mCustomTextDirection;
    public DiffusionType mDiffusionType;
    public BaseFontStyle mFontStyle;
    public int mLeftTextBoxWidth;
    public int mRightTextBoxWidth;
    public int mTextBoxWidthChs;
    public int mTextBoxWidthNumber;
    public float rightEmpty;
    public boolean rightIsNumber;
    public float rightTextMeasureWidth;
    public int rightTextWidth;

    public MiuiTextGlassView(Context context) {
        super(context);
        this.mDiffusionType = DiffusionType.NONE;
        this.mFontStyle = new FontMiSansNormal();
        this.mBoundRect = new Rect();
        this.mCustomTextDirection = -1;
        init();
    }

    public MiuiTextGlassView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDiffusionType = DiffusionType.NONE;
        this.mFontStyle = new FontMiSansNormal();
        this.mBoundRect = new Rect();
        this.mCustomTextDirection = -1;
        init();
    }

    public MiuiTextGlassView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDiffusionType = DiffusionType.NONE;
        this.mFontStyle = new FontMiSansNormal();
        this.mBoundRect = new Rect();
        this.mCustomTextDirection = -1;
        init();
    }

    public void setEnableDiffusion(boolean z) {
        updateDiffusionResource();
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        updateTextDirection();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        updateDiffusionResource();
    }

    public void setClockDarkMode(boolean z) {
        setTextColor(z ? -1 : -16777216);
    }

    public final void updateDiffusionResource() {
        boolean z;
        boolean z2;
        boolean z3;
        String charSequence = getText().toString();
        int length = getText().length();
        checkDiffusionType(isCenter(), DeviceConfig.isRTL() || isEnd(), length);
        int i = AnonymousClass1.$SwitchMap$com$miui$clock$module$DiffusionType[this.mDiffusionType.ordinal()];
        if (i == 1) {
            z = false;
            z2 = false;
            z3 = true;
        } else if (i == 2) {
            z3 = false;
            z2 = false;
            z = true;
        } else {
            if (i != 3) {
                return;
            }
            if (length == 1) {
                z3 = false;
                z = false;
                z2 = true;
            } else {
                z2 = false;
                z3 = true;
                z = true;
            }
        }
        TextPaint paint = getPaint();
        if (z3) {
            String substring = charSequence.substring(0, 1);
            this.leftIsNumber = isNumber(substring);
            paint.getTextBounds(substring, 0, 1, this.mBoundRect);
            this.leftTextMeasureWidth = paint.measureText(substring);
            Rect rect = this.mBoundRect;
            this.leftEmpty = rect.left;
            this.leftTextWidth = rect.width();
            this.mLeftTextBoxWidth = this.leftIsNumber ? this.mTextBoxWidthNumber : this.mTextBoxWidthChs;
        }
        if (z) {
            String substring2 = charSequence.substring(length - 1, length);
            this.rightIsNumber = isNumber(substring2);
            paint.getTextBounds(substring2, 0, 1, this.mBoundRect);
            float measureText = paint.measureText(substring2);
            this.rightTextMeasureWidth = measureText;
            Rect rect2 = this.mBoundRect;
            this.rightEmpty = measureText - rect2.right;
            this.rightTextWidth = rect2.width();
            this.mRightTextBoxWidth = this.rightIsNumber ? this.mTextBoxWidthNumber : this.mTextBoxWidthChs;
        }
        if (z2) {
            paint.getTextBounds(charSequence, 0, 1, this.mBoundRect);
            this.leftEmpty = this.mBoundRect.left;
            float measureText2 = paint.measureText(charSequence);
            this.rightTextMeasureWidth = measureText2;
            this.leftTextMeasureWidth = measureText2;
            Rect rect3 = this.mBoundRect;
            this.rightEmpty = measureText2 - rect3.right;
            int width = rect3.width();
            this.rightTextWidth = width;
            this.leftTextWidth = width;
            boolean isNumber = isNumber(charSequence);
            this.centerIsNumber = isNumber;
            this.mCenterTextBoxWidth = isNumber ? this.mTextBoxWidthNumber : this.mTextBoxWidthChs;
        }
        requestLayout();
    }

    /* renamed from: com.miui.clock.MiuiTextGlassView$1, reason: invalid class name */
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

    public final boolean isEnd() {
        return (getGravity() & 8388613) == 8388613;
    }

    public final boolean isNumber(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        float slideExtraWidth;
        super.onMeasure(i, i2);
        String charSequence = getText().toString();
        if (TextUtils.isEmpty(charSequence) || this.mDiffusionType == DiffusionType.NONE) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        float f = measuredWidth;
        if (f == getPaint().measureText(charSequence)) {
            int i3 = AnonymousClass1.$SwitchMap$com$miui$clock$module$DiffusionType[this.mDiffusionType.ordinal()];
            if (i3 == 1) {
                slideExtraWidth = getSlideExtraWidth(this.leftTextMeasureWidth, this.mLeftTextBoxWidth, this.leftIsNumber);
            } else if (i3 == 2) {
                slideExtraWidth = getSlideExtraWidth(this.rightTextMeasureWidth, this.mRightTextBoxWidth, this.rightIsNumber);
            } else if (i3 != 3) {
                slideExtraWidth = TextStyleCategoryInfo.MAX_TEXTSIZE;
            } else if (charSequence.length() == 1) {
                float[] percentages = this.centerIsNumber ? this.mFontStyle.getPercentages() : this.mFontStyle.getCHSPercentages();
                slideExtraWidth = (this.mCenterTextBoxWidth * (((((percentages[0] + percentages[1]) + percentages[2]) + percentages[3]) * 2.0f) - 1.0f)) - f;
            } else {
                slideExtraWidth = getSlideExtraWidth(this.leftTextMeasureWidth, this.mLeftTextBoxWidth, this.leftIsNumber) + getSlideExtraWidth(this.rightTextMeasureWidth, this.mRightTextBoxWidth, this.rightIsNumber);
            }
            setMeasuredDimension(measuredWidth + ((int) (slideExtraWidth + 0.5f)), getMeasuredHeightAndState());
        }
    }

    public final float getSlideExtraWidth(float f, int i, boolean z) {
        BaseFontStyle baseFontStyle = this.mFontStyle;
        float[] percentages = z ? baseFontStyle.getPercentages() : baseFontStyle.getCHSPercentages();
        float f2 = i;
        return (((((percentages[0] + percentages[1]) + percentages[2]) + percentages[3]) * f2) - f) - ((f2 - f) / 2.0f);
    }

    public final void init() {
        setMaxLines(1);
        updateBoxWidth();
        updateTextDirection();
    }

    public final boolean isCenter() {
        return (getGravity() & 8388615) == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        char c;
        int i;
        float f;
        char c2;
        float f2;
        int i2;
        float f3;
        float f4;
        String str;
        int i3;
        float f5;
        String charSequence = getText().toString();
        int length = charSequence.length();
        boolean z = DeviceConfig.isRTL() || isEnd();
        boolean isCenter = isCenter();
        checkDiffusionType(isCenter, z, length);
        if (this.mDiffusionType == DiffusionType.NONE) {
            super.onDraw(canvas);
            return;
        }
        TextPaint paint = getPaint();
        paint.setColor(getCurrentTextColor());
        float measureText = paint.measureText(charSequence);
        int width = getWidth();
        int height = getHeight();
        float f6 = isCenter ? (width - measureText) / 2.0f : z ? width - measureText : TextStyleCategoryInfo.MAX_TEXTSIZE;
        int baseline = getBaseline();
        DiffusionType diffusionType = this.mDiffusionType;
        DiffusionType diffusionType2 = DiffusionType.LEFT;
        if (diffusionType == diffusionType2 || diffusionType == DiffusionType.BOTH) {
            float[] percentages = this.leftIsNumber ? this.mFontStyle.getPercentages() : this.mFontStyle.getCHSPercentages();
            float f7 = this.leftTextMeasureWidth;
            int i4 = this.mLeftTextBoxWidth;
            float f8 = percentages[0];
            float f9 = percentages[1];
            float f10 = percentages[2];
            float f11 = percentages[3];
            float f12 = ((f6 + f7) + ((i4 - f7) / 2.0f)) - (i4 * (((f8 + f9) + f10) + f11));
            float f13 = (i4 * f11) + f12;
            float f14 = (i4 * f10) + f13;
            float f15 = (i4 * f9) + f14;
            String substring = charSequence.substring(0, 1);
            if (this.mDiffusionType == diffusionType2) {
                canvas.save();
                c = 0;
                canvas.clipRect(f15, TextStyleCategoryInfo.MAX_TEXTSIZE, f6 + measureText, height);
                canvas.drawText(charSequence, f6, baseline, paint);
                canvas.restore();
            } else {
                c = 0;
            }
            i = baseline;
            f = f6;
            c2 = 1;
            drawLeftDiffusion(canvas, f15, f14, f13, f12, baseline, substring, height, paint, this.leftTextWidth, this.leftEmpty, percentages);
            f2 = f15;
        } else {
            c2 = 1;
            i = baseline;
            c = 0;
            f2 = TextStyleCategoryInfo.MAX_TEXTSIZE;
            f = f6;
        }
        DiffusionType diffusionType3 = this.mDiffusionType;
        DiffusionType diffusionType4 = DiffusionType.RIGHT;
        if (diffusionType3 == diffusionType4 || diffusionType3 == DiffusionType.BOTH) {
            float[] percentages2 = this.rightIsNumber ? this.mFontStyle.getPercentages() : this.mFontStyle.getCHSPercentages();
            float f16 = this.rightTextMeasureWidth;
            int i5 = this.mRightTextBoxWidth;
            float f17 = ((f + measureText) - f16) - ((i5 - f16) / 2.0f);
            float f18 = percentages2[c];
            float f19 = percentages2[c2];
            float f20 = percentages2[2];
            float f21 = percentages2[3];
            float f22 = f17 + (i5 * (f18 + f19 + f20 + f21));
            float f23 = f22 - (i5 * f21);
            float f24 = f23 - (i5 * f20);
            float f25 = f24 - (i5 * f19);
            String substring2 = charSequence.substring(length - 1, length);
            if (this.mDiffusionType == diffusionType4) {
                canvas.save();
                canvas.clipRect(f, TextStyleCategoryInfo.MAX_TEXTSIZE, f25, height);
                i2 = i;
                canvas.drawText(charSequence, f, i2, paint);
                canvas.restore();
            } else {
                i2 = i;
            }
            f3 = f;
            f4 = f2;
            str = charSequence;
            i3 = i2;
            drawRightDiffusion(canvas, f25, f24, f23, f22, i2, substring2, height, paint, this.rightTextWidth, this.rightEmpty, percentages2, this.rightTextMeasureWidth);
            f5 = f25;
        } else {
            str = charSequence;
            f3 = f;
            i3 = i;
            f4 = f2;
            f5 = TextStyleCategoryInfo.MAX_TEXTSIZE;
        }
        if (this.mDiffusionType == DiffusionType.BOTH) {
            canvas.save();
            canvas.clipRect(f4, TextStyleCategoryInfo.MAX_TEXTSIZE, f5, height);
            canvas.drawText(str, f3, i3, paint);
            canvas.restore();
        }
    }

    public final void drawLeftDiffusion(Canvas canvas, float f, float f2, float f3, float f4, float f5, String str, int i, Paint paint, float f6, float f7, float[] fArr) {
        canvas.save();
        float f8 = i;
        canvas.clipRect(f2, TextStyleCategoryInfo.MAX_TEXTSIZE, f, f8);
        canvas.drawText(str, (f - (fArr[4] * f6)) - f7, f5, paint);
        canvas.restore();
        canvas.save();
        canvas.clipRect(f3, TextStyleCategoryInfo.MAX_TEXTSIZE, f2, f8);
        canvas.drawText(str, (f2 - (fArr[5] * f6)) - f7, f5, paint);
        canvas.restore();
        canvas.save();
        canvas.clipRect(f4, TextStyleCategoryInfo.MAX_TEXTSIZE, f3, f8);
        canvas.drawText(str, (f3 - (f6 * fArr[6])) - f7, f5, paint);
        canvas.restore();
    }

    public final void drawRightDiffusion(Canvas canvas, float f, float f2, float f3, float f4, float f5, String str, int i, Paint paint, float f6, float f7, float[] fArr, float f8) {
        canvas.save();
        float f9 = i;
        canvas.clipRect(f, TextStyleCategoryInfo.MAX_TEXTSIZE, f2, f9);
        canvas.drawText(str, ((f + (fArr[4] * f6)) + f7) - f8, f5, paint);
        canvas.restore();
        canvas.save();
        canvas.clipRect(f3, TextStyleCategoryInfo.MAX_TEXTSIZE, f2, f9);
        canvas.drawText(str, ((f2 + (fArr[5] * f6)) + f7) - f8, f5, paint);
        canvas.restore();
        canvas.save();
        canvas.clipRect(f4, TextStyleCategoryInfo.MAX_TEXTSIZE, f3, f9);
        canvas.drawText(str, ((f3 + (f6 * fArr[6])) + f7) - f8, f5, paint);
        canvas.restore();
    }

    public final void checkDiffusionType(boolean z, boolean z2, int i) {
        if (i < 1 || !this.enableDiffusion) {
            this.mDiffusionType = DiffusionType.NONE;
            return;
        }
        if (z) {
            this.mDiffusionType = DiffusionType.BOTH;
        } else if (z2) {
            this.mDiffusionType = DiffusionType.LEFT;
        } else {
            this.mDiffusionType = DiffusionType.RIGHT;
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        updateBoxWidth();
    }

    public MiuiTextGlassView setFontStyle(BaseFontStyle baseFontStyle) {
        this.mFontStyle = baseFontStyle;
        updateBoxWidth();
        return this;
    }

    public void setTimeLayoutDirection(int i) {
        this.mCustomTextDirection = i;
        updateTextDirection();
    }

    public final void updateTextDirection() {
        int i = this.mCustomTextDirection;
        if (i > 0) {
            setTextDirection(i);
        } else {
            setTextDirection(DeviceConfig.isRTL() ? 4 : 3);
        }
    }

    public final void updateBoxWidth() {
        TextPaint paint = getPaint();
        this.mTextBoxWidthChs = (int) Math.ceil(paint.measureText("时"));
        this.mTextBoxWidthNumber = (int) Math.ceil(paint.measureText("0"));
    }

    public void setSameNumberWidth(boolean z) {
        setFontFeatureSettings(z ? "tnum" : "");
    }
}
