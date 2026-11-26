package com.miui.lockscreeninfo;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.miui.aod.category.TextStyleCategoryInfo;

/* loaded from: classes2.dex */
public class VerticalTextView extends BaseTextView {
    public static final String TAG = "com.miui.lockscreeninfo.VerticalTextView";
    public float mCJKspacingMult;
    public int mGravity;
    public boolean mIsQinghe;
    public boolean mIsVerticalMode;
    public float mTMeasuredHeight;
    public float mTMeasuredWidth;
    public VerticalStaticLayout mVerticalStaticLayout;

    public final boolean shouldDrawCharacter(char c) {
        return c != '\n';
    }

    public VerticalTextView(Context context) {
        this(context, null);
    }

    public VerticalTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.textViewStyle);
    }

    public VerticalTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsVerticalMode = true;
        this.mIsQinghe = false;
        this.mGravity = 0;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mIsVerticalMode) {
            initDimensionsOnMeasure(i, i2);
            setMeasuredDimension((int) this.mTMeasuredWidth, (int) this.mTMeasuredHeight);
        } else {
            setPadding(getPaddingLeft(), getLayout().getTopPadding(), getPaddingRight(), getPaddingBottom());
        }
    }

    public final void initDimensionsOnMeasure(int i, int i2) {
        float min;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        VerticalStaticLayout verticalStaticLayout = new VerticalStaticLayout(getText(), getPaint(), (size - getPaddingLeft()) - getPaddingRight(), (size2 - getPaddingTop()) - getPaddingBottom(), getLineSpacingMultiplier(), getLineSpacingExtra(), getCJKVerticalSpacingMultiplier());
        this.mVerticalStaticLayout = verticalStaticLayout;
        float width = verticalStaticLayout.getWidth();
        float height = this.mVerticalStaticLayout.getHeight();
        float paddingLeft = width + getPaddingLeft() + getPaddingRight();
        float f = 2.1474836E9f;
        if (mode2 == 1073741824) {
            min = size2;
        } else {
            min = mode2 == Integer.MIN_VALUE ? Math.min(height, size2) : 2.1474836E9f;
        }
        if (mode == 1073741824) {
            f = size;
        } else if (mode == Integer.MIN_VALUE) {
            f = Math.min(paddingLeft, size);
        }
        this.mTMeasuredHeight = min;
        this.mTMeasuredWidth = f;
    }

    public void setCJKVerticalSpace(float f) {
        this.mCJKspacingMult = f;
        requestLayout();
    }

    public float getCJKVerticalSpacingMultiplier() {
        return this.mCJKspacingMult;
    }

    public String getShowText() {
        if (isVerticalMode()) {
            VerticalStaticLayout verticalStaticLayout = this.mVerticalStaticLayout;
            if (verticalStaticLayout != null && verticalStaticLayout.getShowedLineCount() > 0) {
                return getText().toString();
            }
        } else if (getLayout() != null) {
            return getText().toString();
        }
        return "";
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        switch (i) {
            case 101:
            case 102:
                this.mGravity = i;
                setVerticalMode(true);
                break;
            case 103:
            case 104:
            case 105:
            case 106:
                this.mGravity = i;
                setVerticalMode(false);
                break;
        }
        super.setGravity(this.mGravity);
    }

    @Override // android.widget.TextView
    public int getGravity() {
        return this.mGravity;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009b  */
    @Override // com.miui.lockscreeninfo.BaseTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        float paddingLeft = 0.0f;
        int i;
        int i2;
        float f;
        int i3;
        int i4;
        Paint.FontMetricsInt fontMetricsInt;
        int i5;
        int saveLayer = canvas.saveLayer(TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, getWidth(), getHeight(), null);
        TextPaint paint = getPaint();
        paint.setColor(getCurrentTextColor());
        paint.drawableState = getDrawableState();
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        String showText = getShowText();
        char[] charArray = showText.toCharArray();
        boolean z = this.mIsVerticalMode;
        float f2 = TextStyleCategoryInfo.MAX_TEXTSIZE;
        if (z) {
            int showedLineCount = this.mVerticalStaticLayout.getShowedLineCount();
            int lineCount = this.mVerticalStaticLayout.getLineCount();
            if (lineCount == 0) {
                return;
            }
            canvas.save();
            VerticalStaticLayout verticalStaticLayout = this.mVerticalStaticLayout;
            float width = verticalStaticLayout.getWidth(verticalStaticLayout.getShowedLineCount());
            float lineMaxWidth = this.mVerticalStaticLayout.getLineMaxWidth();
            if (getGravity() == 102) {
                paddingLeft = getWidth() - getPaddingRight();
            } else {
                if (getGravity() == 101) {
                    paddingLeft = width + getPaddingLeft();
                }
                float curLineBeginY = getCurLineBeginY(0);
                float lineSpacingMultiplier = ((getLineSpacingMultiplier() - 1.0f) * lineMaxWidth) + getLineSpacingExtra();
                float f3 = f2;
                int i6 = 0;
                float f4 = f3;
                i = 0;
                while (i < charArray.length) {
                    int codePointAt = Character.codePointAt(charArray, i);
                    int charCount = Character.charCount(codePointAt);
                    boolean needRotate = needRotate(codePointAt);
                    int save = canvas.save();
                    char[] cArr = charArray;
                    if (needRotate) {
                        canvas.rotate(90.0f, f4, curLineBeginY);
                    }
                    float f5 = this.mVerticalStaticLayout.getCharWH(showText, i)[1];
                    if (needRotate) {
                        i2 = fontMetricsInt2.descent;
                    } else {
                        i2 = fontMetricsInt2.ascent;
                    }
                    float f6 = curLineBeginY - i2;
                    if (shouldDrawCharacter(cArr[i])) {
                        f = curLineBeginY;
                        i3 = i;
                        i4 = charCount;
                        fontMetricsInt = fontMetricsInt2;
                        i5 = i6;
                        charArray = cArr;
                        canvas.drawText(charArray, i3, i4, f4, f6, paint);
                    } else {
                        f = curLineBeginY;
                        i3 = i;
                        i4 = charCount;
                        charArray = cArr;
                        fontMetricsInt = fontMetricsInt2;
                        i5 = i6;
                    }
                    canvas.restoreToCount(save);
                    i = i4 + i3;
                    if (i >= charArray.length) {
                        i6 = i5;
                        curLineBeginY = f;
                    } else if (i3 + 1 > this.mVerticalStaticLayout.getLineBreak(i5) && (i6 = i5 + 1) < lineCount) {
                        if (i6 >= showedLineCount) {
                            break;
                        }
                        f3 -= lineSpacingMultiplier + lineMaxWidth;
                        curLineBeginY = getCurLineBeginY(i6);
                        f4 = f3;
                    } else {
                        curLineBeginY = ((this.mVerticalStaticLayout.getCharSpacingMultiplier() - 1.0f) * f5) + f5 + f;
                        i6 = i5;
                    }
                    fontMetricsInt2 = fontMetricsInt;
                }
            }
            f2 = paddingLeft - lineMaxWidth;
            float curLineBeginY2 = getCurLineBeginY(0);
            float lineSpacingMultiplier2 = ((getLineSpacingMultiplier() - 1.0f) * lineMaxWidth) + getLineSpacingExtra();
            float f32 = f2;
            int i62 = 0;
            float f42 = f32;
            i = 0;
            while (i < charArray.length) {
            }
        } else {
            String charSequence = getText().toString();
            TextPaint textPaint = new TextPaint(getPaint());
            String replaceAll = charSequence.replaceAll(" ", "i");
            getMaxLines();
            int width2 = (getWidth() - getPaddingRight()) - getPaddingLeft();
            StaticLayout.Builder maxLines = StaticLayout.Builder.obtain(replaceAll, 0, replaceAll.length(), textPaint, width2).setLineSpacing(TextStyleCategoryInfo.MAX_TEXTSIZE, getLineSpacingMultiplier()).setAlignment(Layout.Alignment.ALIGN_OPPOSITE).setIncludePad(true).setMaxLines(getMaxLines());
            if (getEllipsize() != null) {
                maxLines.setEllipsizedWidth(width2);
                maxLines.setEllipsize(getEllipsize());
            }
            StaticLayout build = maxLines.build();
            int lineCount2 = build.getLineCount();
            for (int i7 = 0; i7 < lineCount2; i7++) {
                int lineBaseline = build.getLineBaseline(i7) + getPaddingTop() + getHorizontalLineSpace(i7);
                int lineStart = build.getLineStart(i7);
                int lineVisibleEnd = build.getLineVisibleEnd(i7);
                int ellipsisCount = build.getEllipsisCount(i7);
                String replaceAll2 = charSequence.substring(lineStart, lineVisibleEnd).replaceAll("\n", "");
                if (i7 == lineCount2 - 1 && ellipsisCount > 0) {
                    replaceAll2 = replaceAll2.substring(0, build.getEllipsisStart(i7)) + "…";
                }
                float measureText = getPaint().measureText(replaceAll2);
                if (getGravity() == 103) {
                    canvas.drawText(replaceAll2, getPaddingLeft(), lineBaseline + (((int) getLineSpacingExtra()) * i7), getPaint());
                } else if (getGravity() == 105) {
                    canvas.drawText(replaceAll2, (getMeasuredWidth() - getPaddingRight()) - measureText, lineBaseline + (((int) getLineSpacingExtra()) * i7), getPaint());
                } else if (getGravity() == 104) {
                    canvas.drawText(replaceAll2, (getMeasuredWidth() - measureText) / 2.0f, lineBaseline + (((int) getLineSpacingExtra()) * i7), getPaint());
                } else if (getGravity() == 106) {
                    drawJustifyTextForLine(canvas, replaceAll2, measureText, lineBaseline + (((int) getLineSpacingExtra()) * i7));
                }
            }
        }
        canvas.restore();
        canvas.restoreToCount(saveLayer);
    }

    public final void drawJustifyTextForLine(Canvas canvas, String str, float f, int i) {
        Canvas canvas2;
        float paddingLeft = getPaddingLeft();
        char[] charArray = str.toCharArray();
        float measuredWidth = (((getMeasuredWidth() - f) - getPaddingLeft()) - getPaddingRight()) / (charArray.length - 1);
        int i2 = 0;
        float f2 = paddingLeft;
        while (i2 < charArray.length) {
            int charCount = Character.charCount(Character.codePointAt(charArray, i2));
            float desiredWidth = StaticLayout.getDesiredWidth(String.valueOf(charArray[i2]), getPaint());
            if (shouldDrawCharacter(charArray[i2])) {
                canvas2 = canvas;
                canvas2.drawText(charArray, i2, charCount, f2, i, getPaint());
            } else {
                canvas2 = canvas;
            }
            f2 += desiredWidth + measuredWidth;
            i2 += charCount;
            canvas = canvas2;
        }
    }

    public final float getCurLineBeginY(int i) {
        float paddingTop = getPaddingTop();
        if ((getGravity() & 112) == 48) {
            return getPaddingTop();
        }
        if ((getGravity() & 112) == 80) {
            return (getHeight() - getPaddingBottom()) - this.mVerticalStaticLayout.getHeight(i);
        }
        return (getGravity() & 112) == 16 ? (((getHeight() - getPaddingBottom()) + getPaddingTop()) - this.mVerticalStaticLayout.getHeight(i)) / 2.0f : paddingTop;
    }

    public final boolean needRotate(int i) {
        return (VerticalTextViewUtils.isCJKCharacter(i) || VerticalTextViewUtils.isEmojiCharacter(i) || VerticalTextViewUtils.isControlCharactor(i)) ? false : true;
    }

    public void setVerticalMode(boolean z) {
        this.mIsVerticalMode = z;
        requestLayout();
    }

    public boolean isVerticalMode() {
        return this.mIsVerticalMode;
    }

    public void setIsQinghe(boolean z) {
        this.mIsQinghe = z;
    }

    public final int getHorizontalLineSpace(int i) {
        if (i > 0) {
            return ((int) getLineSpacingMultiplier()) * i;
        }
        return 0;
    }
}
