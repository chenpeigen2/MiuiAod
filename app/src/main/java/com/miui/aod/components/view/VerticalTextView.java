package com.miui.aod.components.view;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.icu.text.BreakIterator;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.miui.aod.Utils;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.aod.resource.AodDrawables;
import com.miui.aod.util.FrameworkReflectUtils;
import com.miui.aod.util.MiuiPreDrawListener;
import com.miui.aod.util.ShaderUtils;
import com.miui.aod.util.ViewUtilsKt;
import com.miui.aod.utils.CommonUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public class VerticalTextView extends AppCompatTextView {
    private static final String TAG = "com.miui.aod.components.view.VerticalTextView";
    private int[] mAutoSizeTextSizesInPx;
    private float mCJKspacingAdd;
    private float mCJKspacingMult;
    private final Rect mContentRect;

    @DrawableRes
    private int mDrawableMask;
    private final char mEllipsisHint;
    private boolean mIsVerticalMode;
    private Drawable mMaskDrawable;
    private boolean mNeedsAutoFormatText;
    private boolean mNeedsAutoSizeText;
    private MaskInitLayoutChangeListener mOnLayoutChangeListener;
    private float mScale;

    @ShaderUtils.IShaderMode
    private int mShaderMode;
    private float mTMeasuredHeight;
    private float mTMeasuredWidth;
    private TextPaint mTempTextPaint;
    private TextFormat mTextFormat;
    private VerticalStaticLayout mVerticalStaticLayout;
    private static final Map<String, Method> sTextViewMethodByNameCache = new ConcurrentHashMap();
    public static final Rect CONTENT_INITIAL_RECT = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, 0, 0);

    private boolean shouldDrawCharacter(char c) {
        return c != '\n';
    }

    public VerticalTextView(Context context) {
        this(context, null);
    }

    public VerticalTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public VerticalTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsVerticalMode = true;
        this.mEllipsisHint = (char) 65049;
        this.mCJKspacingAdd = 0.0f;
        this.mCJKspacingMult = 1.0f;
        this.mDrawableMask = -1;
        this.mNeedsAutoSizeText = false;
        this.mNeedsAutoFormatText = false;
        this.mScale = -1.0f;
        this.mContentRect = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, 0, 0);
        this.mShaderMode = 0;
        ViewUtilsKt.doOnMiuiPreDraw(this, new Function1() { // from class: com.miui.aod.components.view.VerticalTextView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VerticalTextView.m282$r8$lambda$_Xy0YNlk2Tgb35YQe2_HMBDJo(VerticalTextView.this, (MiuiPreDrawListener) obj);
            }
        });
        FrameworkReflectUtils.setUseBoundsForWidthCompat(this, false);
    }

    /* renamed from: $r8$lambda$_X-y-0YNlk2Tgb35YQe2_HMBDJo, reason: not valid java name */
    public static /* synthetic */ Boolean m282$r8$lambda$_Xy0YNlk2Tgb35YQe2_HMBDJo(VerticalTextView verticalTextView, MiuiPreDrawListener miuiPreDrawListener) {
        verticalTextView.mContentRect.set(Integer.MAX_VALUE, Integer.MAX_VALUE, 0, 0);
        verticalTextView.initDrawMask(verticalTextView.mContentRect);
        miuiPreDrawListener.removeListener();
        return Boolean.TRUE;
    }

    public Rect getContentRect() {
        return this.mContentRect;
    }

    public Rect initDrawMask(@NonNull Rect rect) {
        int i = 0;
        rect.set(Integer.MAX_VALUE, Integer.MAX_VALUE, 0, 0);
        if (!this.mIsVerticalMode) {
            Layout layout = getLayout();
            if (layout == null) {
                rect.set(0, 0, getWidth(), getHeight());
                if (this.mOnLayoutChangeListener == null) {
                    this.mOnLayoutChangeListener = new MaskInitLayoutChangeListener(this);
                }
                this.mOnLayoutChangeListener.setRect(rect);
                addOnLayoutChangeListener(this.mOnLayoutChangeListener);
                invalidate();
                return rect;
            }
            Rect rect2 = new Rect();
            getLineBounds(0, rect2);
            int i2 = rect2.top;
            rect.top = i2;
            rect.bottom = Math.min(i2 + layout.getLineBottom(layout.getLineCount() - 1), getMeasuredHeight());
            while (i < layout.getLineCount()) {
                float paragraphLeft = layout.getParagraphLeft(i);
                float paragraphRight = layout.getParagraphRight(i);
                if (paragraphLeft > paragraphRight) {
                    paragraphRight = paragraphLeft;
                    paragraphLeft = paragraphRight;
                }
                rect.left = Math.min((int) Math.floor(paragraphLeft), rect.left);
                rect.right = Math.max((int) Math.ceil(paragraphRight), rect.right);
                i++;
            }
            Log.d(TAG, "hrect " + rect);
            return rect;
        }
        VerticalStaticLayout verticalStaticLayout = this.mVerticalStaticLayout;
        if (verticalStaticLayout == null) {
            return rect;
        }
        float width = verticalStaticLayout.getWidth(verticalStaticLayout.getShowedLineCount());
        rect.top = getPaddingTop();
        if ((getGravity() & 7) == 5) {
            rect.right = (int) Math.ceil(getWidth() - getPaddingRight());
        } else if ((getGravity() & 7) == 3) {
            rect.right = (int) Math.ceil(getPaddingLeft() + width);
        } else if ((getGravity() & 7) == 1) {
            rect.right = (int) Math.ceil((((getWidth() + getPaddingLeft()) - getPaddingRight()) + width) / 2.0f);
        }
        rect.left = (int) Math.max(rect.right - width, 0.0f);
        while (i < this.mVerticalStaticLayout.getShowedLineCount()) {
            rect.bottom = Math.max((int) Math.ceil(this.mVerticalStaticLayout.getHeight(i)), rect.bottom);
            i++;
        }
        rect.bottom += rect.top;
        Log.d(TAG, "vrect " + rect);
        return rect;
    }

    public boolean isNeedsAutoFormatText() {
        return this.mNeedsAutoFormatText && this.mTextFormat != null;
    }

    public void setAutoFormatText(boolean z, TextFormat textFormat) {
        this.mNeedsAutoFormatText = z;
        this.mTextFormat = textFormat;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    @SuppressLint({"RestrictedApi"})
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (!isVerticalMode()) {
            this.mNeedsAutoSizeText = true;
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float applyDimension = TypedValue.applyDimension(i4, i, displayMetrics);
        float applyDimension2 = TypedValue.applyDimension(i4, i2, displayMetrics);
        float applyDimension3 = TypedValue.applyDimension(i4, i3, displayMetrics);
        int floor = ((int) Math.floor((applyDimension2 - applyDimension) / applyDimension3)) + 1;
        int[] iArr = new int[floor];
        for (int i5 = 0; i5 < floor; i5++) {
            iArr[i5] = Math.round((i5 * applyDimension3) + applyDimension);
        }
        this.mNeedsAutoSizeText = true;
        this.mAutoSizeTextSizesInPx = iArr;
        autoJustTextSize();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (isVerticalMode()) {
            autoJustTextSize();
        }
        if (isVerticalMode() || !isNeedsAutoFormatText()) {
            return;
        }
        TextFormat textFormat = getTextFormat();
        if (textFormat.compareTo(this.mTextFormat) <= 0) {
            if (textFormat.compareTo(this.mTextFormat) < 0) {
                setTextSize(0, getTextSize() + 1.0f);
                return;
            }
            return;
        }
        int ceil = ((int) Math.ceil(getTextSize())) + 1;
        this.mAutoSizeTextSizesInPx = new int[ceil];
        for (int i5 = 0; i5 < ceil; i5++) {
            this.mAutoSizeTextSizesInPx[i5] = i5;
        }
        int[] iArr = this.mAutoSizeTextSizesInPx;
        setTextSize(0, iArr[Math.max(Math.min(autoJustTextFormat(iArr.length - 1, 0), this.mAutoSizeTextSizesInPx.length - 1), 0)]);
    }

    private void autoJustTextSize() {
        if (!this.mNeedsAutoSizeText || this.mAutoSizeTextSizesInPx.length <= 0 || getMeasuredWidth() <= 0 || getMeasuredHeight() <= 0) {
            return;
        }
        int length = this.mAutoSizeTextSizesInPx.length - 1;
        RectF rectF = new RectF(0.0f, 0.0f, (getMeasuredWidth() - getTotalPaddingLeft()) - getTotalPaddingRight(), (getMeasuredHeight() - getExtendedPaddingBottom()) - getExtendedPaddingTop());
        if (rectF.right <= 0.0f || rectF.bottom <= 0.0f) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (i <= length) {
            int i3 = (i + length) / 2;
            if (suggestedSizeFitsInSpace(this.mAutoSizeTextSizesInPx[i3], rectF)) {
                int i4 = i3 + 1;
                i2 = i;
                i = i4;
            } else {
                i2 = i3 - 1;
                length = i2;
            }
        }
        int max = Math.max(0, Math.min(autoJustTextFormat(i2, 0), i2));
        if (max < this.mAutoSizeTextSizesInPx.length) {
            float textSize = getTextSize();
            int i5 = this.mAutoSizeTextSizesInPx[max];
            if (textSize != i5) {
                setRawTextSize(TypedValue.applyDimension(0, i5, getContext().getResources().getDisplayMetrics()));
            }
        }
        this.mNeedsAutoSizeText = true;
    }

    private int autoJustTextFormat(int i, int i2) {
        if (!isNeedsAutoFormatText() || this.mTextFormat == null) {
            return i;
        }
        while (i >= i2) {
            int fitForTextFormat = fitForTextFormat(this.mAutoSizeTextSizesInPx[i]);
            if (fitForTextFormat >= 0) {
                return fitForTextFormat == 0 ? i : i + 1;
            }
            i--;
        }
        return i;
    }

    private void setRawTextSize(float f) {
        if (f != getPaint().getTextSize()) {
            getPaint().setTextSize(f);
            boolean isInLayout = isInLayout();
            reMeasureText(getMeasuredWidth(), getMeasuredHeight());
            if (!isInLayout) {
                requestLayout();
            } else {
                forceLayout();
            }
            invalidate();
        }
    }

    private int fitForTextFormat(int i) {
        if (isVerticalMode()) {
            TextPaint textPaint = this.mTempTextPaint;
            if (textPaint == null) {
                this.mTempTextPaint = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.mTempTextPaint.set(getPaint());
            this.mTempTextPaint.setTextSize(i);
            this.mVerticalStaticLayout = new VerticalStaticLayout(getText(), this.mTempTextPaint, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), getLineSpacingMultiplier(), getLineSpacingExtra(), getCJKVerticalSpacingMultiplier(), getCJKVerticalLineSpacingExtra());
        } else {
            getPaint().setTextSize(i);
            Class cls = Boolean.TYPE;
            Class cls2 = Integer.TYPE;
            Method textViewMethod = getTextViewMethod("makeNewLayout", new Class[]{cls2, cls2, BoringLayout.Metrics.class, BoringLayout.Metrics.class, cls2, cls});
            if (textViewMethod != null) {
                try {
                    textViewMethod.invoke(this, Integer.valueOf((getWidth() - getPaddingLeft()) - getPaddingRight()), 0, null, null, Integer.valueOf((getWidth() - getPaddingLeft()) - getPaddingRight()), Boolean.FALSE);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    Log.e(TAG, "error...", e);
                }
            }
        }
        return Integer.compare(0, getTextFormat().compareTo(this.mTextFormat));
    }

    private boolean suggestedSizeFitsInSpace(int i, RectF rectF) {
        TextPaint textPaint = this.mTempTextPaint;
        if (textPaint == null) {
            this.mTempTextPaint = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.mTempTextPaint.set(getPaint());
        this.mTempTextPaint.setTextSize(i);
        VerticalStaticLayout verticalStaticLayout = new VerticalStaticLayout(getText(), this.mTempTextPaint, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), getLineSpacingMultiplier(), getLineSpacingExtra(), getCJKVerticalSpacingMultiplier(), getCJKVerticalLineSpacingExtra());
        this.mVerticalStaticLayout = verticalStaticLayout;
        return verticalStaticLayout.getShowedLineCount() >= this.mVerticalStaticLayout.getLineCount();
    }

    public void setTextSize(int i, float f, boolean z) {
        super.setTextSize(i, f);
        if (z) {
            this.mNeedsAutoSizeText = false;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        this.mNeedsAutoSizeText = false;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mIsVerticalMode) {
            initDimentionsOnMeasure(i, i2);
            setMeasuredDimension((int) this.mTMeasuredWidth, (int) this.mTMeasuredHeight);
        }
    }

    public void reMeasureText(int i, int i2) {
        this.mVerticalStaticLayout = new VerticalStaticLayout(getText(), getPaint(), (i - getPaddingLeft()) - getPaddingRight(), (i2 - getPaddingTop()) - getPaddingBottom(), getLineSpacingMultiplier(), getLineSpacingExtra(), getCJKVerticalSpacingMultiplier(), getCJKVerticalLineSpacingExtra());
    }

    private void initDimentionsOnMeasure(int i, int i2) {
        float min;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        VerticalStaticLayout verticalStaticLayout = new VerticalStaticLayout(getText(), getPaint(), ((mode == 0 ? Integer.MAX_VALUE : size) - getPaddingLeft()) - getPaddingRight(), ((mode2 != 0 ? size2 : Integer.MAX_VALUE) - getPaddingTop()) - getPaddingBottom(), getLineSpacingMultiplier(), getLineSpacingExtra(), getCJKVerticalSpacingMultiplier(), getCJKVerticalLineSpacingExtra());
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

    public void setCJKVerticalSpace(float f, float f2) {
        this.mCJKspacingAdd = f;
        this.mCJKspacingMult = f2;
        requestLayout();
    }

    private float getCJKVerticalLineSpacingExtra() {
        return this.mCJKspacingAdd;
    }

    private float getCJKVerticalSpacingMultiplier() {
        return this.mCJKspacingMult;
    }

    public String getShowText() {
        if (!isVerticalMode()) {
            return getLayout() != null ? getShowText(getLayout().getLineCount()) : "";
        }
        VerticalStaticLayout verticalStaticLayout = this.mVerticalStaticLayout;
        if (verticalStaticLayout == null) {
            return "";
        }
        int showedLineCount = verticalStaticLayout.getShowedLineCount();
        int lineCount = this.mVerticalStaticLayout.getLineCount();
        if (showedLineCount <= 0) {
            return String.valueOf((char) 65049);
        }
        return showedLineCount < lineCount ? getShowText(showedLineCount) : getText().toString();
    }

    public String getShowText(int i) {
        if (isVerticalMode()) {
            StringBuilder sb = new StringBuilder();
            sb.append(getText().subSequence(0, getText().length() - this.mVerticalStaticLayout.getEllipsisCount()).toString());
            sb.append(this.mVerticalStaticLayout.getEllipsisCount() > 0 ? (char) 65049 : "");
            return sb.toString();
        }
        Layout layout = getLayout();
        if (layout != null) {
            int lineCount = layout.getLineCount();
            if (lineCount > 0) {
                int i2 = lineCount - 1;
                int ellipsisCount = layout.getEllipsisCount(i2);
                if (ellipsisCount > 0) {
                    int lineEnd = layout.getLineEnd(i2) - ellipsisCount;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(lineEnd > 0 ? getText().subSequence(0, lineEnd) : "");
                    sb2.append("…");
                    return sb2.toString();
                }
            } else {
                return getText().toString();
            }
        }
        return getText().toString();
    }

    public int getDrawableMask() {
        return this.mDrawableMask;
    }

    public void setDrawableMask(@DrawableRes int i) {
        setDrawableMask(i, 1);
    }

    public void setDrawableMask(@DrawableRes int i, @ShaderUtils.IShaderMode int i2) {
        if (this.mDrawableMask == i && this.mShaderMode == i2) {
            return;
        }
        this.mShaderMode = i2;
        this.mDrawableMask = i;
        this.mMaskDrawable = null;
        ViewUtilsKt.doOnMiuiPreDraw(this, new Function1() { // from class: com.miui.aod.components.view.VerticalTextView$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VerticalTextView.$r8$lambda$18_jt8iX4exXCAHGVwf_Ufp2MWo(VerticalTextView.this, (MiuiPreDrawListener) obj);
            }
        });
    }

    public static /* synthetic */ Boolean $r8$lambda$18_jt8iX4exXCAHGVwf_Ufp2MWo(VerticalTextView verticalTextView, MiuiPreDrawListener miuiPreDrawListener) {
        verticalTextView.initMaskDrawable();
        miuiPreDrawListener.removeListener();
        return Boolean.TRUE;
    }

    @SuppressLint({"ResourceType"})
    private void initMaskDrawable() {
        if (getDrawableMask() != -1) {
            if (this.mContentRect.equals(CONTENT_INITIAL_RECT)) {
                this.mContentRect.set(0, 0, getWidth(), getHeight());
            }
            int i = this.mShaderMode;
            if (i == 1 && this.mMaskDrawable == null) {
                Drawable drawableForMask = AodDrawables.getDrawableForMask(getContext(), getDrawableMask());
                this.mMaskDrawable = drawableForMask;
                CommonUtils.setXfermodeForDrawable(drawableForMask, new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                this.mMaskDrawable.setBounds(this.mContentRect);
                return;
            }
            if (i == 0) {
                this.mMaskDrawable = null;
                if (AodDrawables.isPureColor(this.mDrawableMask)) {
                    setTextColor(getContext().getColor(this.mDrawableMask));
                } else {
                    getPaint().setShader(ShaderUtils.getShader(getContext(), this.mDrawableMask, getContentRect()));
                }
            }
        }
    }

    public Drawable getGradientOverlayDrawable() {
        return this.mMaskDrawable;
    }

    public void setScale(float f) {
        this.mScale = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e6 A[SYNTHETIC] */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        int scaleSave = 0;
        if (this.mScale != -1.0f) {
            scaleSave = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
            if (Utils.isLayoutRtl()) {
                canvas.scale(this.mScale, this.mScale, getWidth(), 0.0f);
            } else {
                canvas.scale(this.mScale, this.mScale);
            }
        }
        initMaskDrawable();
        TextPaint paint = getPaint();
        if (!this.mIsVerticalMode) {
            super.onDraw(canvas);
        } else {
            int showedLineCount = this.mVerticalStaticLayout.getShowedLineCount();
            int lineCount = this.mVerticalStaticLayout.getLineCount();
            if (lineCount == 0) {
                return;
            }
            paint.setColor(getCurrentTextColor());
            paint.drawableState = getDrawableState();
            Paint.FontMetricsInt fontMetrics = paint.getFontMetricsInt();
            String showText = getShowText();
            char[] chars = showText.toCharArray();
            canvas.save();
            float contentWidth = this.mVerticalStaticLayout.getWidth(showedLineCount);
            float lineMaxWidth = this.mVerticalStaticLayout.getLineMaxWidth();
            int gravity = getGravity() & 7;
            float x;
            if (gravity == 5) {
                x = (getWidth() - getPaddingRight()) - lineMaxWidth;
            } else if (gravity == 3) {
                x = (contentWidth + getPaddingLeft()) - lineMaxWidth;
            } else if (gravity == 1) {
                x = ((((getWidth() + getPaddingLeft()) - getPaddingRight()) + contentWidth) / 2.0f) - lineMaxWidth;
            } else {
                x = 0.0f;
            }
            float curLineBeginY = getCurLineBeginY(0);
            float lineSpacing = ((getLineSpacingMultiplier() - 1.0f) * lineMaxWidth) + getLineSpacingExtra();
            BreakIterator breakIterator = BreakIterator.getCharacterInstance();
            breakIterator.setText(showText);
            int line = 0;
            int index = 0;
            while (index < chars.length) {
                int clusterStep = getClusterStep(breakIterator, index, chars.length);
                boolean needRotate = this.mVerticalStaticLayout.needRotate(showText, index, clusterStep);
                int save = canvas.save();
                if (needRotate) {
                    canvas.rotate(90.0f, x, curLineBeginY);
                }
                float[] charWH = this.mVerticalStaticLayout.getCharWH(showText, index);
                float charWidth = charWH[0];
                float charHeight = charWH[1];
                float drawX = needRotate ? Math.max(0.0f, x) : Math.max(0.0f, ((lineMaxWidth - charWidth) / 2.0f) + x);
                float baseline = curLineBeginY - (needRotate ? fontMetrics.descent : fontMetrics.ascent);
                if (shouldDrawCharacter(chars[index])) {
                    canvas.drawText(chars, index, clusterStep, drawX, baseline, paint);
                }
                canvas.restoreToCount(save);
                int next = index + clusterStep;
                if (next < chars.length) {
                    if (index + 1 <= this.mVerticalStaticLayout.getLineBreak(line) || line + 1 >= lineCount) {
                        int nextStep = getClusterStep(breakIterator, next, chars.length);
                        float extra = ((this.mVerticalStaticLayout.getCharSpacingMultiplier() - 1.0f) * charHeight) + this.mVerticalStaticLayout.getCharSpacingExtra(needRotate);
                        if (needRotate == this.mVerticalStaticLayout.needRotate(showText, next, nextStep)) {
                            charHeight = extra + charHeight;
                        }
                        curLineBeginY += charHeight;
                    } else {
                        if (line + 1 >= showedLineCount) {
                            break;
                        }
                        x -= lineSpacing + lineMaxWidth;
                        curLineBeginY = getCurLineBeginY(line + 1);
                        line++;
                    }
                }
                index = next;
            }
            canvas.restore();
        }
        Drawable drawable = this.mMaskDrawable;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        if (this.mScale != -1.0f) {
            canvas.restoreToCount(scaleSave);
        }
        canvas.restoreToCount(saveLayer);
    }

    private float getCurLineBeginY(int i) {
        if ((getGravity() & 112) == 48) {
            return getPaddingTop();
        }
        if ((getGravity() & 112) == 80) {
            return (getHeight() - getPaddingBottom()) - this.mVerticalStaticLayout.getHeight(i);
        }
        return (getGravity() & 112) == 16 ? (((getHeight() - getPaddingBottom()) + getPaddingTop()) - this.mVerticalStaticLayout.getHeight(i)) / 2.0f : 0.0f;
    }

    private int getClusterStep(@NonNull BreakIterator breakIterator, int i, int i2) {
        int following = breakIterator.following(i);
        if (following == -1 || following <= i) {
            following = Math.min(i + 1, i2);
        }
        return Math.max(1, following - i);
    }

    public void setVerticalMode(boolean z) {
        this.mIsVerticalMode = z;
        requestLayout();
    }

    public boolean isVerticalMode() {
        return this.mIsVerticalMode;
    }

    public static class TextFormat implements Comparable<TextFormat> {
        public int lineCount;
        public int[] lineEnds;

        @Override // java.lang.Comparable
        public int compareTo(TextFormat textFormat) {
            int i = this.lineCount;
            int i2 = textFormat.lineCount;
            if (i < i2) {
                return -1;
            }
            if (i > i2) {
                return 1;
            }
            int i3 = 0;
            while (true) {
                int[] iArr = this.lineEnds;
                if (i3 >= iArr.length) {
                    return 0;
                }
                int i4 = iArr[i3];
                int i5 = textFormat.lineEnds[i3];
                if (i4 < i5) {
                    return 1;
                }
                if (i4 > i5) {
                    return -1;
                }
                i3++;
            }
        }
    }

    public TextFormat getTextFormat() {
        int i;
        TextFormat textFormat = new TextFormat();
        if (!isVerticalMode()) {
            Layout layout = getLayout();
            if (layout != null) {
                int lineCount = layout.getLineCount();
                textFormat.lineEnds = new int[lineCount];
                int i2 = lineCount - 1;
                int ellipsisCount = layout.getEllipsisCount(i2);
                layout.getLineEnd(i2);
                int r2 = 0;
                while (r2 < lineCount) {
                    textFormat.lineEnds[r2] = layout.getLineEnd(r2);
                    r2++;
                }
                if (ellipsisCount > 0) {
                    textFormat.lineEnds[i2] = layout.getLineStart(i2) + layout.getEllipsisStart(i2) + 1;
                }
                textFormat.lineCount = lineCount;
                return textFormat;
            }
        } else {
            int showedLineCount = this.mVerticalStaticLayout.getShowedLineCount();
            textFormat.lineCount = showedLineCount;
            if (showedLineCount > 0) {
                textFormat.lineEnds = new int[showedLineCount];
                int i3 = 0;
                while (true) {
                    i = textFormat.lineCount;
                    if (i3 >= i) {
                        break;
                    }
                    textFormat.lineEnds[i3] = this.mVerticalStaticLayout.getLineBreak(i3);
                    i3++;
                }
                textFormat.lineEnds[i - 1] = getText().length() - (this.mVerticalStaticLayout.getEllipsisCount() > 0 ? 1 : 0);
            }
        }
        return textFormat;
    }

    @Nullable
    private Method getTextViewMethod(@NonNull String str, Class<?>[] clsArr) {
        try {
            Map<String, Method> map = sTextViewMethodByNameCache;
            Method method = map.get(str);
            if (method != null) {
                return method;
            }
            Method declaredMethod = TextView.class.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            map.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    public static class MaskInitLayoutChangeListener implements View.OnLayoutChangeListener {
        private Rect mRect;
        private final WeakReference<VerticalTextView> mRefs;

        public MaskInitLayoutChangeListener(VerticalTextView verticalTextView) {
            this.mRefs = new WeakReference<>(verticalTextView);
        }

        public void setRect(Rect rect) {
            this.mRect = rect;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            VerticalTextView verticalTextView = this.mRefs.get();
            if (verticalTextView != null) {
                verticalTextView.initDrawMask(this.mRect);
            }
        }
    }
}
