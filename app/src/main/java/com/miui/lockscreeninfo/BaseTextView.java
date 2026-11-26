package com.miui.lockscreeninfo;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TypefaceSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.lockscreeninfo.model.SignatureInfo;
import com.miui.lockscreeninfo.utils.FontUtils;
import java.math.BigDecimal;
import java.math.RoundingMode;
import miuix.os.Build;

/* loaded from: classes2.dex */
public class BaseTextView extends AppCompatTextView {
    public float currentLineSpace;
    public float currentTextSize;
    public boolean isFirst;
    public boolean isSuperSaveOpen;
    public boolean isSystemUI;
    public SignatureInfo mInfo;

    public final float getLineHeightMultiply(boolean z) {
        float f = ((z ? 608 : 500) * 1.0f) / 547;
        if (f < 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public final float getLineSpaceMultiply(boolean z) {
        return z ? 0.85f : 0.8f;
    }

    public BaseTextView(Context context) {
        this(context, null);
    }

    public BaseTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isSuperSaveOpen = false;
        this.mInfo = null;
        this.isFirst = true;
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        VerticalTextViewUtils.setUseBoundsForWidthCompat(this, false);
        this.currentTextSize = getDimen(R.dimen.textsize_b);
        this.currentLineSpace = TextStyleCategoryInfo.MAX_TEXTSIZE;
    }

    public boolean isSystemUI() {
        return this.isSystemUI;
    }

    public void setIsSystemUI(boolean z) {
        this.isSystemUI = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0088, code lost:
    
        if (r4 <= (-1.0f)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0058, code lost:
    
        if (r4 <= (-200.0f)) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void init(SignatureInfo signatureInfo) {
        String str;
        Typeface defaultFromStyle;
        SignatureInfo signatureInfo2;
        setEllipsize(TextUtils.TruncateAt.END);
        if (signatureInfo == null) {
            Log.d("BaseTextView", "model is null");
            return;
        }
        if (this.mInfo != null) {
            updateCurrentLineInfo();
        }
        this.mInfo = signatureInfo;
        float textsize = signatureInfo.getTextsize();
        boolean z = signatureInfo.getTemplateFontType() == 0;
        float lineSpaceValue = signatureInfo.getLineSpaceValue();
        float letterSpaceValue = signatureInfo.getLetterSpaceValue();
        BigDecimal add = BigDecimal.valueOf(lineSpaceValue).add(BigDecimal.valueOf(signatureInfo.getLineSpaceUnit()));
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        float floatValue = add.setScale(2, roundingMode).floatValue();
        float f = floatValue < 200.0f ? -200.0f : 200.0f;
        floatValue = f;
        setLineSpacing(floatValue, getLineSpaceMultiply(z));
        float floatValue2 = BigDecimal.valueOf(letterSpaceValue).add(BigDecimal.valueOf(signatureInfo.getLetterSpaceUnit())).setScale(2, roundingMode).floatValue();
        float f2 = floatValue2 < 1.0f ? -1.0f : 1.0f;
        floatValue2 = f2;
        setLetterSpacing(floatValue2);
        if (textsize <= TextStyleCategoryInfo.MAX_TEXTSIZE) {
            textsize = getDimen(R.dimen.textsize_b);
        }
        setTextSize(0, Math.min(BigDecimal.valueOf(textsize).add(BigDecimal.valueOf(signatureInfo.getTextSizeState())).setScale(2, roundingMode).floatValue(), getMaxTextSize()));
        setGravity(81);
        signatureInfo.setTextSizeState(0);
        signatureInfo.setLetterSpaceUnit(TextStyleCategoryInfo.MAX_TEXTSIZE);
        signatureInfo.setLineSpaceUnit(TextStyleCategoryInfo.MAX_TEXTSIZE);
        if (signatureInfo.getTemplateFontType() == 0) {
            setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getDimen(R.dimen.padding_bottom_b));
            str = "miclock-qinghe-75w";
        } else {
            str = "miclock-inter-scaled-medium";
        }
        try {
            defaultFromStyle = Typeface.create(str, 0);
        } catch (Exception unused) {
            defaultFromStyle = Typeface.defaultFromStyle(0);
        }
        Typeface miSans = FontUtils.Companion.getMiSans(430);
        if (Build.IS_INTERNATIONAL_BUILD) {
            setTypeface(miSans);
        }
        if (miSans == null) {
            miSans = Typeface.defaultFromStyle(0);
        }
        SpannableString spannableString = new SpannableString(signatureInfo.getContent());
        char[] charArray = signatureInfo.getContent().toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            if (!VerticalTextViewUtils.isUyghurChar(charArray[i]) && !VerticalTextViewUtils.isTibetanChar(charArray[i]) && !VerticalTextViewUtils.isEmojiCharacter(charArray[i])) {
                if (VerticalTextViewUtils.isChinese(charArray[i])) {
                    if (signatureInfo.getTemplateFontType() == 1) {
                        spannableString.setSpan(new TypefaceSpan(miSans), i, i + 1, 33);
                    } else {
                        spannableString.setSpan(new TypefaceSpan(defaultFromStyle), i, i + 1, 33);
                    }
                } else if (VerticalTextViewUtils.isEnglishChar(charArray[i])) {
                    spannableString.setSpan(new TypefaceSpan(defaultFromStyle), i, i + 1, 33);
                }
            }
        }
        setText(spannableString);
        if (getLineHeight() < 0) {
            setTextSize(0, this.currentTextSize);
            setLineSpacing(this.currentLineSpace, getLineSpaceMultiply(z));
        }
        updateCurrentLineInfo();
        if (this.isFirst && (signatureInfo2 = this.mInfo) != null && Build.IS_INTERNATIONAL_BUILD) {
            this.isFirst = false;
            init(signatureInfo2);
        }
        constraintTextStyle(this.mInfo);
    }

    public final void updateCurrentLineInfo() {
        if (getLineHeight() > 0) {
            this.currentLineSpace = getLineSpacingExtra();
            this.currentTextSize = getTextSize();
        }
    }

    public final void constraintTextStyle(SignatureInfo signatureInfo) {
        int lines = signatureInfo.getLines();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (getLineHeight() > 0) {
            float paddingTop = (layoutParams.height - getPaddingTop()) - getPaddingBottom();
            int lineHeight = (int) (paddingTop / getLineHeight());
            if (lineHeight > 1) {
                boolean z = signatureInfo.getTemplateFontType() == 0;
                lines = ((int) (paddingTop - ((((getLineHeight() - getLineSpacingExtra()) / getLineSpaceMultiply(z)) * getLineHeightMultiply(z)) - getLineHeight()))) / getLineHeight();
            } else {
                lines = lineHeight;
            }
        }
        if (lines <= 0) {
            lines = signatureInfo.getLines();
        }
        setMaxLines(lines);
        setText(getText());
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        if (getLayout() != null && !VerticalTextViewUtils.isGlobalRom()) {
            canvas.translate(TextStyleCategoryInfo.MAX_TEXTSIZE, getLayout().getBottomPadding());
        }
        super.onDraw(canvas);
        canvas.restore();
    }

    public void setSuperSaveOpen(boolean z) {
        this.isSuperSaveOpen = z;
    }

    public int getMaxTextSize() {
        return getDimen(R.dimen.textsize_max_b);
    }

    public int getDimen(int i) {
        return Math.round(getContext().getResources().getDimensionPixelSize(i) * VerticalTextViewUtils.calculateScale(getContext().getApplicationContext() == null ? getContext() : getContext().getApplicationContext()));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        if (this.isSuperSaveOpen) {
            i = -1;
        }
        super.setTextColor(i);
    }

    public float getInitTextSize() {
        return this.mInfo.getTextsize() <= TextStyleCategoryInfo.MAX_TEXTSIZE ? getDimen(R.dimen.textsize_b) : this.mInfo.getTextsize();
    }
}
