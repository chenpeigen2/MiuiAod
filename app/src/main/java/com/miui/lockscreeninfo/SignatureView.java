package com.miui.lockscreeninfo;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.lockscreeninfo.model.SignatureInfo;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* loaded from: classes2.dex */
public class SignatureView extends VerticalTextView {
    public boolean isFirst;

    public SignatureView(Context context) {
        this(context, null);
    }

    public SignatureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SignatureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isFirst = true;
    }

    @Override // com.miui.lockscreeninfo.BaseTextView
    public void init(SignatureInfo signatureInfo) {
        String str;
        Typeface defaultFromStyle;
        setEllipsize(TextUtils.TruncateAt.END);
        this.mInfo = signatureInfo;
        int dimen = getDimen(signatureInfo.isVerticalMode() ? R.dimen.textsize_a_v : R.dimen.textsize_a_h);
        int dimen2 = getDimen(R.dimen.textsize_a_v);
        boolean z = signatureInfo.getTemplateFontType() == 0;
        boolean z2 = signatureInfo.getAlignment() == 106;
        setIsQinghe(z);
        float f = -200.0f;
        float f2 = -1.0f;
        if ((this.isFirst && this.mInfo != null) || isSystemUI()) {
            this.isFirst = false;
            if (signatureInfo.getTextsize() <= TextStyleCategoryInfo.MAX_TEXTSIZE) {
                if (!VerticalTextViewUtils.isGlobalRom() && VerticalTextViewUtils.isRedmiBrand()) {
                    dimen = dimen2;
                }
                setTextSize(0, dimen);
            } else {
                setTextSize(0, signatureInfo.getTextsize());
            }
            float letterSpaceValue = signatureInfo.getLetterSpaceValue();
            if (signatureInfo.isVerticalMode()) {
                float floatValue = BigDecimal.valueOf(signatureInfo.getLetterSpaceUnit()).add(new BigDecimal(letterSpaceValue)).setScale(2, RoundingMode.HALF_UP).floatValue();
                if (floatValue >= 1.0f) {
                    f2 = 1.0f;
                } else if (floatValue > -1.0f) {
                    f2 = floatValue;
                }
                setCJKVerticalSpace(f2);
            } else if (z2) {
                setLetterSpacing(TextStyleCategoryInfo.MAX_TEXTSIZE);
            } else {
                setWillNotDraw(false);
                float floatValue2 = BigDecimal.valueOf((letterSpaceValue == TextStyleCategoryInfo.MAX_TEXTSIZE && signatureInfo.getLetterSpaceUnit() == TextStyleCategoryInfo.MAX_TEXTSIZE && !z) ? -0.05f : letterSpaceValue).add(BigDecimal.valueOf(signatureInfo.getLetterSpaceUnit())).setScale(2, RoundingMode.HALF_UP).floatValue();
                if (floatValue2 >= 1.0f) {
                    f2 = 1.0f;
                } else if (floatValue2 > -1.0f) {
                    f2 = floatValue2;
                }
                setLetterSpacing(f2);
            }
            float floatValue3 = BigDecimal.valueOf(signatureInfo.getLineSpaceValue()).add(BigDecimal.valueOf(signatureInfo.getLineSpaceUnit())).setScale(2, RoundingMode.HALF_UP).floatValue();
            if (floatValue3 >= 200.0f) {
                f = 200.0f;
            } else if (floatValue3 > -200.0f) {
                f = floatValue3;
            }
            setLineSpacing(f, z ? 1.0f : 0.85f);
        } else if (signatureInfo.getTextsize() <= TextStyleCategoryInfo.MAX_TEXTSIZE && signatureInfo.getTextSizeState() == 0 && signatureInfo.getLetterSpaceValue() == TextStyleCategoryInfo.MAX_TEXTSIZE && signatureInfo.getLetterSpaceUnit() == TextStyleCategoryInfo.MAX_TEXTSIZE && signatureInfo.getLineSpaceValue() == TextStyleCategoryInfo.MAX_TEXTSIZE && signatureInfo.getLineSpaceUnit() == TextStyleCategoryInfo.MAX_TEXTSIZE) {
            if (!VerticalTextViewUtils.isGlobalRom() && VerticalTextViewUtils.isRedmiBrand()) {
                dimen = dimen2;
            }
            setTextSize(0, dimen);
            setLetterSpacing((z || z2) ? 0.0f : -0.05f);
            setLineSpacing(TextStyleCategoryInfo.MAX_TEXTSIZE, z ? 1.0f : 0.85f);
        } else {
            float textSize = getTextSize();
            if (signatureInfo.getTextsize() <= TextStyleCategoryInfo.MAX_TEXTSIZE) {
                setTextSize(0, getInitTextSize());
            } else {
                float floatValue4 = BigDecimal.valueOf(signatureInfo.getTextsize()).setScale(2, RoundingMode.HALF_UP).floatValue();
                if (floatValue4 >= getMaxTextSize()) {
                    floatValue4 = getMaxTextSize();
                } else if (floatValue4 <= 10.0f) {
                    floatValue4 = 10.0f;
                }
                setTextSize(0, floatValue4);
            }
            signatureInfo.setTextSizeState(0);
            float lineSpacingExtra = getLineSpacingExtra();
            BigDecimal add = BigDecimal.valueOf(getLineSpacingExtra()).add(BigDecimal.valueOf(signatureInfo.getLineSpaceUnit()));
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            float floatValue5 = add.setScale(2, roundingMode).floatValue();
            setLineSpacing(floatValue5 >= 200.0f ? 200.0f : floatValue5 <= -200.0f ? -200.0f : floatValue5, z ? 1.0f : 0.85f);
            if (getLineHeight() < 0) {
                setTextSize(0, textSize);
                setLineSpacing(lineSpacingExtra, z ? 1.0f : 0.85f);
            }
            updateLetterSpacing(signatureInfo);
            if (signatureInfo.isVerticalMode()) {
                float floatValue6 = BigDecimal.valueOf(signatureInfo.getLetterSpaceUnit()).add(new BigDecimal(getCJKVerticalSpacingMultiplier())).setScale(2, roundingMode).floatValue();
                if (floatValue6 >= 1.0f) {
                    f2 = 1.0f;
                } else if (floatValue6 > -1.0f) {
                    f2 = floatValue6;
                }
                setCJKVerticalSpace(f2);
            } else if (z2) {
                setLetterSpacing(TextStyleCategoryInfo.MAX_TEXTSIZE);
            } else {
                setWillNotDraw(false);
                float floatValue7 = BigDecimal.valueOf(getLetterSpacing()).add(BigDecimal.valueOf(signatureInfo.getLetterSpaceUnit())).setScale(2, roundingMode).floatValue();
                if (floatValue7 >= 1.0f) {
                    f2 = 1.0f;
                } else if (floatValue7 > -1.0f) {
                    f2 = floatValue7;
                }
                setLetterSpacing(f2);
            }
        }
        setText(signatureInfo.getContent());
        setGravity(signatureInfo.getAlignment());
        signatureInfo.setLetterSpaceUnit(TextStyleCategoryInfo.MAX_TEXTSIZE);
        signatureInfo.setLineSpaceUnit(TextStyleCategoryInfo.MAX_TEXTSIZE);
        setFontFeatureSettings("'liga' off");
        if (signatureInfo.getTemplateFontType() == 0) {
            str = "miclock-qinghe-75w";
        } else {
            str = "miclock-inter-scaled-medium";
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                defaultFromStyle = Typeface.create(str, 0);
            } catch (Exception e) {
                Log.i(VerticalTextView.TAG, "init: " + e);
                defaultFromStyle = Typeface.defaultFromStyle(0);
            }
        } else {
            defaultFromStyle = Typeface.defaultFromStyle(0);
        }
        setTypeface(defaultFromStyle);
        int lines = signatureInfo.getLines();
        if (getHeight() > 0 && getLineHeight() > 0) {
            lines = signatureInfo.getTemplateFontType() == 0 ? (getHeight() / getLineHeight()) + 1 : getHeight() / getLineHeight();
        }
        if (lines <= 0) {
            lines = signatureInfo.getLines();
        }
        setLines(lines);
    }

    @Override // com.miui.lockscreeninfo.BaseTextView
    public float getInitTextSize() {
        int dimen = getDimen(this.mInfo.isVerticalMode() ? R.dimen.textsize_a_v : R.dimen.textsize_a_h);
        int dimen2 = getDimen(R.dimen.textsize_a_v);
        if (this.mInfo.getTextsize() <= TextStyleCategoryInfo.MAX_TEXTSIZE) {
            if (VerticalTextViewUtils.isGlobalRom()) {
                return dimen;
            }
            if (VerticalTextViewUtils.isRedmiBrand()) {
                dimen = dimen2;
            }
            return dimen;
        }
        return this.mInfo.getTextsize();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        init(this.mInfo);
    }

    @Override // com.miui.lockscreeninfo.BaseTextView
    public int getMaxTextSize() {
        return getDimen(R.dimen.textsize_max_a);
    }

    public final void updateLetterSpacing(SignatureInfo signatureInfo) {
        if (signatureInfo.isVerticalMode()) {
            setCJKVerticalSpace(signatureInfo.getLetterSpaceValue());
        } else {
            setLetterSpacing(signatureInfo.getLetterSpaceValue());
        }
    }
}
