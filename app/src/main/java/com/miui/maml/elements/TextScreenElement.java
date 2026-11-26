package com.miui.maml.elements;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.maml.ScreenElementRoot;
import com.miui.maml.data.Expression;
import com.miui.maml.data.IndexedVariable;
import com.miui.maml.data.Variables;
import com.miui.maml.elements.ScreenElement;
import com.miui.maml.folme.AnimatedProperty;
import com.miui.maml.folme.AnimatedPropertyType;
import com.miui.maml.folme.AnimatedTarget;
import com.miui.maml.folme.PropertyWrapper;
import com.miui.maml.util.ColorParser;
import com.miui.maml.util.HideSdkDependencyUtils;
import com.miui.maml.util.MamlLog;
import com.miui.maml.util.ReflectionHelper;
import com.miui.maml.util.TextFormatter;
import com.miui.maml.util.Utils;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import miuix.animation.property.FloatProperty;
import org.w3c.dom.Element;

/* loaded from: classes2.dex */
public class TextScreenElement extends AnimatedScreenElement {
    private static final String CRLF = "\n";
    private static final int DEFAULT_SIZE = 18;
    private static final String LOG_TAG = "TextScreenElement";
    private static final int MARQUEE_FRAMERATE = 45;
    private static final int PADDING = 50;
    private static final String PROPERTY_NAME_TEXT_COLOR = "textColor";
    private static final String PROPERTY_NAME_TEXT_SHADOW_COLOR = "textShadowColor";
    private static final String PROPERTY_NAME_TEXT_SIZE = "textSize";
    private static final String RAW_CRLF = "\\n";
    public static final String TAG_NAME = "Text";
    public static final AnimatedProperty.AnimatedColorProperty TEXT_COLOR;
    public static final String TEXT_HEIGHT = "text_height";
    public static final AnimatedProperty.AnimatedColorProperty TEXT_SHADOW_COLOR;
    public static final AnimatedProperty TEXT_SIZE;
    public static final String TEXT_WIDTH = "text_width";
    private static final Object mLock = new Object();
    private ColorParser mColorParser;
    private boolean mEllipsis;
    private int mFontPathWeight;
    private boolean mFontScaleEnabled;
    protected TextFormatter mFormatter;
    private float mLayoutWidth;
    private int mLineClamp;
    private Expression mLineClampExp;
    private int mMarqueeGap;
    private float mMarqueePos;
    private int mMarqueeSpeed;
    private boolean mMultiLine;
    private final TextPaint mPaint;
    private long mPreviousTime;
    private String mSetText;
    private ColorParser mShadowColorParser;
    private float mShadowDx;
    private float mShadowDy;
    private float mShadowRadius;
    private boolean mShouldMarquee;
    private float mSpacingAdd;
    private Expression mSpacingAddExp;
    private float mSpacingMult;
    private Expression mSpacingMultExp;
    private String mText;
    private PropertyWrapper mTextColorProperty;

    @Nullable
    private String mTextFontName;

    @Nullable
    private IndexedVariable mTextFontVar;
    private float mTextHeight;
    private IndexedVariable mTextHeightVar;
    private StaticLayout mTextLayout;
    private PropertyWrapper mTextShadowColorProperty;
    private float mTextSize;
    private PropertyWrapper mTextSizeProperty;
    private float mTextWidth;
    private IndexedVariable mTextWidthVar;

    static {
        AnimatedProperty.AnimatedColorProperty animatedColorProperty = new AnimatedProperty.AnimatedColorProperty(PROPERTY_NAME_TEXT_COLOR) { // from class: com.miui.maml.elements.TextScreenElement.1
            @Override // com.miui.maml.folme.IAnimatedProperty
            public void setVelocityValue(AnimatedScreenElement animatedScreenElement, float f) {
                if (animatedScreenElement instanceof TextScreenElement) {
                    ((TextScreenElement) animatedScreenElement).mTextColorProperty.setVelocity(f);
                }
            }

            @Override // miuix.animation.property.ColorProperty, miuix.animation.property.IIntValueProperty
            public int getIntValue(AnimatedScreenElement animatedScreenElement) {
                if (animatedScreenElement instanceof TextScreenElement) {
                    return (int) ((TextScreenElement) animatedScreenElement).mTextColorProperty.getValue();
                }
                return -16777216;
            }

            @Override // miuix.animation.property.ColorProperty, miuix.animation.property.IIntValueProperty
            public void setIntValue(AnimatedScreenElement animatedScreenElement, int i) {
                if (animatedScreenElement instanceof TextScreenElement) {
                    ((TextScreenElement) animatedScreenElement).mTextColorProperty.setValue(i);
                }
            }
        };
        TEXT_COLOR = animatedColorProperty;
        AnimatedProperty animatedProperty = new AnimatedProperty(PROPERTY_NAME_TEXT_SIZE) { // from class: com.miui.maml.elements.TextScreenElement.2
            @Override // com.miui.maml.folme.IAnimatedProperty
            public void setVelocityValue(AnimatedScreenElement animatedScreenElement, float f) {
                if (animatedScreenElement instanceof TextScreenElement) {
                    ((TextScreenElement) animatedScreenElement).mTextSizeProperty.setVelocity(f);
                }
            }

            @Override // miuix.animation.property.FloatProperty
            public float getValue(AnimatedScreenElement animatedScreenElement) {
                if (animatedScreenElement instanceof TextScreenElement) {
                    return (float) ((TextScreenElement) animatedScreenElement).mTextSizeProperty.getValue();
                }
                return 18.0f;
            }

            @Override // miuix.animation.property.FloatProperty
            public void setValue(AnimatedScreenElement animatedScreenElement, float f) {
                if (animatedScreenElement instanceof TextScreenElement) {
                    ((TextScreenElement) animatedScreenElement).mTextSizeProperty.setValue(f);
                }
            }
        };
        TEXT_SIZE = animatedProperty;
        AnimatedProperty.AnimatedColorProperty animatedColorProperty2 = new AnimatedProperty.AnimatedColorProperty(PROPERTY_NAME_TEXT_SHADOW_COLOR) { // from class: com.miui.maml.elements.TextScreenElement.3
            @Override // com.miui.maml.folme.IAnimatedProperty
            public void setVelocityValue(AnimatedScreenElement animatedScreenElement, float f) {
                if (animatedScreenElement instanceof TextScreenElement) {
                    ((TextScreenElement) animatedScreenElement).mTextShadowColorProperty.setVelocity(f);
                }
            }

            @Override // miuix.animation.property.ColorProperty, miuix.animation.property.IIntValueProperty
            public int getIntValue(AnimatedScreenElement animatedScreenElement) {
                if (animatedScreenElement instanceof TextScreenElement) {
                    return (int) ((TextScreenElement) animatedScreenElement).mTextShadowColorProperty.getValue();
                }
                return -16777216;
            }

            @Override // miuix.animation.property.ColorProperty, miuix.animation.property.IIntValueProperty
            public void setIntValue(AnimatedScreenElement animatedScreenElement, int i) {
                if (animatedScreenElement instanceof TextScreenElement) {
                    ((TextScreenElement) animatedScreenElement).mTextShadowColorProperty.setValue(i);
                }
            }
        };
        TEXT_SHADOW_COLOR = animatedColorProperty2;
        AnimatedProperty.sPropertyNameMap.put(PROPERTY_NAME_TEXT_COLOR, animatedColorProperty);
        ConcurrentHashMap<Integer, FloatProperty> concurrentHashMap = AnimatedTarget.sPropertyMap;
        Integer valueOf = Integer.valueOf(AnimatedPropertyType.TEXT_COLOR);
        concurrentHashMap.put(valueOf, animatedColorProperty);
        AnimatedTarget.sPropertyTypeMap.put(animatedColorProperty, valueOf);
        AnimatedProperty.sPropertyNameMap.put(PROPERTY_NAME_TEXT_SIZE, animatedProperty);
        ConcurrentHashMap<Integer, FloatProperty> concurrentHashMap2 = AnimatedTarget.sPropertyMap;
        Integer valueOf2 = Integer.valueOf(AnimatedPropertyType.TEXT_SIZE);
        concurrentHashMap2.put(valueOf2, animatedProperty);
        AnimatedTarget.sPropertyTypeMap.put(animatedProperty, valueOf2);
        AnimatedProperty.sPropertyNameMap.put(PROPERTY_NAME_TEXT_SHADOW_COLOR, animatedColorProperty2);
        ConcurrentHashMap<Integer, FloatProperty> concurrentHashMap3 = AnimatedTarget.sPropertyMap;
        Integer valueOf3 = Integer.valueOf(AnimatedPropertyType.TEXT_SHADOW_COLOR);
        concurrentHashMap3.put(valueOf3, animatedColorProperty2);
        AnimatedTarget.sPropertyTypeMap.put(animatedColorProperty2, valueOf3);
    }

    public TextScreenElement(Element element, ScreenElementRoot screenElementRoot) {
        super(element, screenElementRoot);
        this.mPaint = new TextPaint();
        this.mMarqueePos = Float.MAX_VALUE;
        this.mTextSize = scale(18.0d);
        this.mTextFontName = null;
        load(element);
    }

    private void load(Element element) {
        Typeface typeface;
        if (element == null) {
            return;
        }
        Variables variables = getVariables();
        if (this.mHasName) {
            this.mTextWidthVar = new IndexedVariable(this.mName + "." + TEXT_WIDTH, variables, true);
            this.mTextHeightVar = new IndexedVariable(this.mName + "." + TEXT_HEIGHT, variables, true);
        }
        this.mFormatter = TextFormatter.fromElement(variables, element, this.mStyle);
        this.mColorParser = ColorParser.fromElement(variables, element, this.mStyle);
        this.mMarqueeSpeed = getAttrAsInt(element, "marqueeSpeed", 0);
        this.mSpacingMult = getAttrAsFloat(element, "spacingMult", 1.0f);
        this.mSpacingAdd = getAttrAsFloat(element, "spacingAdd", TextStyleCategoryInfo.MAX_TEXTSIZE);
        this.mSpacingMultExp = Expression.build(variables, getAttr(element, "spacingMultExp"));
        this.mSpacingAddExp = Expression.build(variables, getAttr(element, "spacingAddExp"));
        this.mMarqueeGap = getAttrAsInt(element, "marqueeGap", 2);
        this.mMultiLine = Boolean.parseBoolean(getAttr(element, "multiLine"));
        this.mLineClamp = getAttrAsInt(element, "lineClamp", 1);
        this.mLineClampExp = Expression.build(variables, getAttr(element, "lineClamp"));
        this.mFontScaleEnabled = Boolean.parseBoolean(getAttr(element, "enableFontScale"));
        this.mEllipsis = Boolean.parseBoolean(getAttr(element, "ellipsis"));
        Expression build = Expression.build(variables, getAttr(element, "size"));
        String attr = getAttr(element, "fontFamily");
        String attr2 = getAttr(element, "fontPath");
        this.mFontPathWeight = getAttrAsInt(element, "fontPathWeight", 0);
        if (!TextUtils.isEmpty(attr)) {
            this.mPaint.setTypeface(Typeface.create(attr, parseFontStyle(getAttr(element, "fontStyle"))));
        } else if (!TextUtils.isEmpty(attr2)) {
            try {
                typeface = Typeface.createFromAsset(getContext().mContext.getAssets(), attr2);
            } catch (Exception e) {
                MamlLog.e(LOG_TAG, "create typeface from asset fail :" + e);
                typeface = null;
            }
            if (typeface == null) {
                if (attr2.startsWith("@")) {
                    this.mTextFontVar = new IndexedVariable(attr2.substring(1), variables, false);
                } else {
                    updateTypeface(attr2);
                }
            }
            if (typeface != null) {
                this.mPaint.setTypeface(typeface);
            }
        } else {
            this.mPaint.setFakeBoldText(Boolean.parseBoolean(getAttr(element, "bold")));
            this.mPaint.setTypeface(HideSdkDependencyUtils.TypefaceUtils_replaceTypeface(getContext().mContext, this.mPaint.getTypeface()));
        }
        this.mPaint.setColor(getColor());
        this.mPaint.setTextSize(scale(18.0d));
        this.mPaint.setAntiAlias(true);
        this.mShadowRadius = getAttrAsFloat(element, "shadowRadius", TextStyleCategoryInfo.MAX_TEXTSIZE);
        this.mShadowDx = getAttrAsFloat(element, "shadowDx", TextStyleCategoryInfo.MAX_TEXTSIZE);
        this.mShadowDy = getAttrAsFloat(element, "shadowDy", TextStyleCategoryInfo.MAX_TEXTSIZE);
        this.mShadowColorParser = ColorParser.fromElement(variables, element, "shadowColor", this.mStyle);
        this.mPaint.setShadowLayer(this.mShadowRadius, this.mShadowDx, this.mShadowDy, getShadowColor());
        this.mTextSizeProperty = new PropertyWrapper(this.mName + ".textColor", getVariables(), build, isInFolmeMode(), 18.0d);
        this.mTextColorProperty = new PropertyWrapper(this.mName + ".textSize", getVariables(), null, isInFolmeMode(), this.mColorParser.getColor());
        this.mTextShadowColorProperty = new PropertyWrapper(this.mName + ".textShadowColor", getVariables(), null, isInFolmeMode(), this.mShadowColorParser.getColor());
    }

    private static int parseFontStyle(String str) {
        if (!TextUtils.isEmpty(str) && !"normal".equals(str)) {
            if ("bold".equals(str)) {
                return 1;
            }
            if ("italic".equals(str)) {
                return 2;
            }
            if ("bold_italic".equals(str)) {
                return 3;
            }
        }
        return 0;
    }

    @Override // com.miui.maml.elements.AnimatedScreenElement
    public void initProperties() {
        super.initProperties();
        this.mTextSizeProperty.init();
        this.mTextColorProperty.init();
        this.mTextShadowColorProperty.init();
    }

    @Override // com.miui.maml.elements.ScreenElement
    public void doRender(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        Canvas canvas2;
        if (TextUtils.isEmpty(this.mText)) {
            return;
        }
        this.mPaint.setColor(getColor());
        TextPaint textPaint = this.mPaint;
        textPaint.setAlpha(Utils.mixAlpha(textPaint.getAlpha(), getAlpha()));
        this.mPaint.setShadowLayer(this.mShadowRadius, this.mShadowDx, this.mShadowDy, getShadowColor());
        float width = getWidth();
        boolean z = width >= TextStyleCategoryInfo.MAX_TEXTSIZE;
        if (width < TextStyleCategoryInfo.MAX_TEXTSIZE || width > this.mTextWidth) {
            width = this.mTextWidth;
        }
        float height = getHeight();
        float textSize = this.mPaint.getTextSize();
        if (height < TextStyleCategoryInfo.MAX_TEXTSIZE) {
            height = this.mTextHeight;
        }
        float left = getLeft(TextStyleCategoryInfo.MAX_TEXTSIZE, width);
        float top = getTop(TextStyleCategoryInfo.MAX_TEXTSIZE, height);
        canvas.save();
        float f5 = this.mShadowRadius;
        if (f5 != TextStyleCategoryInfo.MAX_TEXTSIZE) {
            f = Math.min(TextStyleCategoryInfo.MAX_TEXTSIZE, this.mShadowDx - f5);
            f2 = Math.max(TextStyleCategoryInfo.MAX_TEXTSIZE, this.mShadowDx + this.mShadowRadius);
            f3 = Math.min(TextStyleCategoryInfo.MAX_TEXTSIZE, this.mShadowDy - this.mShadowRadius);
            f4 = Math.max(TextStyleCategoryInfo.MAX_TEXTSIZE, this.mShadowDy + this.mShadowRadius);
        } else {
            f = 0.0f;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
        }
        canvas.translate(left, top);
        if (z) {
            f = 0.0f;
        }
        if (z) {
            f2 = 0.0f;
        }
        canvas.clipRect(f, f3, f2 + width, height + f4);
        StaticLayout staticLayout = this.mTextLayout;
        if (staticLayout == null) {
            canvas2 = canvas;
        } else if (staticLayout.getLineCount() == 1 && this.mShouldMarquee) {
            int lineStart = this.mTextLayout.getLineStart(0);
            int lineEnd = this.mTextLayout.getLineEnd(0);
            int lineTop = this.mTextLayout.getLineTop(0);
            float lineLeft = this.mTextLayout.getLineLeft(0);
            float f6 = textSize + lineTop;
            canvas2 = canvas;
            canvas2.drawText(this.mText, lineStart, lineEnd, lineLeft + this.mMarqueePos, f6, (Paint) this.mPaint);
            float f7 = this.mMarqueePos;
            if (f7 != TextStyleCategoryInfo.MAX_TEXTSIZE) {
                float f8 = f7 + this.mTextWidth + (this.mTextSize * this.mMarqueeGap);
                if (f8 < width) {
                    canvas2.drawText(this.mText, lineLeft + f8, f6, this.mPaint);
                }
            }
        } else {
            canvas2 = canvas;
            this.mTextLayout.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override // com.miui.maml.elements.AnimatedScreenElement, com.miui.maml.elements.ScreenElement
    public void init() {
        super.init();
        updateTextFontIfNeed();
    }

    private void updateTextFontIfNeed() {
        String string;
        IndexedVariable indexedVariable = this.mTextFontVar;
        if (indexedVariable == null || (string = indexedVariable.getString()) == null || string.length() <= 0 || string.equals(this.mTextFontName)) {
            return;
        }
        updateTypeface(string);
    }

    private void updateTypeface(String str) {
        this.mTextFontName = str;
        File extraFile = getContext().mResourceManager.getExtraFile(str);
        if (extraFile != null && extraFile.exists()) {
            try {
                this.mPaint.setTypeface(Typeface.createFromFile(extraFile));
                return;
            } catch (Exception e) {
                MamlLog.e(LOG_TAG, "int. create typeface from PATH failed. " + e);
                return;
            }
        }
        try {
            Typeface.Builder builder = new Typeface.Builder(str);
            if (this.mFontPathWeight != 0) {
                builder.setFontVariationSettings("'wght' " + this.mFontPathWeight);
            }
            this.mPaint.setTypeface(builder.build());
        } catch (Exception e2) {
            MamlLog.e(LOG_TAG, "int. create typeface from PATH failed. " + e2);
        }
    }

    @Override // com.miui.maml.elements.AnimatedScreenElement, com.miui.maml.elements.ScreenElement
    public void finish() {
        super.finish();
        this.mText = null;
        this.mSetText = null;
        this.mMarqueePos = Float.MAX_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:4:0x0003, B:6:0x000c, B:9:0x0011, B:11:0x0022, B:12:0x0028, B:14:0x002a, B:16:0x003b, B:21:0x0047, B:22:0x004a, B:24:0x0052, B:26:0x0056, B:28:0x005c, B:32:0x0065, B:34:0x006f, B:35:0x0073, B:38:0x0084, B:40:0x008a, B:42:0x0090, B:45:0x0101, B:47:0x0109, B:48:0x0137, B:49:0x010c, B:51:0x0113, B:52:0x0115, B:54:0x012d, B:55:0x013b, B:62:0x0096, B:64:0x00c8, B:65:0x00d8, B:67:0x00f3, B:68:0x00fd, B:69:0x0069), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0101 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:4:0x0003, B:6:0x000c, B:9:0x0011, B:11:0x0022, B:12:0x0028, B:14:0x002a, B:16:0x003b, B:21:0x0047, B:22:0x004a, B:24:0x0052, B:26:0x0056, B:28:0x005c, B:32:0x0065, B:34:0x006f, B:35:0x0073, B:38:0x0084, B:40:0x008a, B:42:0x0090, B:45:0x0101, B:47:0x0109, B:48:0x0137, B:49:0x010c, B:51:0x0113, B:52:0x0115, B:54:0x012d, B:55:0x013b, B:62:0x0096, B:64:0x00c8, B:65:0x00d8, B:67:0x00f3, B:68:0x00fd, B:69:0x0069), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c8 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:4:0x0003, B:6:0x000c, B:9:0x0011, B:11:0x0022, B:12:0x0028, B:14:0x002a, B:16:0x003b, B:21:0x0047, B:22:0x004a, B:24:0x0052, B:26:0x0056, B:28:0x005c, B:32:0x0065, B:34:0x006f, B:35:0x0073, B:38:0x0084, B:40:0x008a, B:42:0x0090, B:45:0x0101, B:47:0x0109, B:48:0x0137, B:49:0x010c, B:51:0x0113, B:52:0x0115, B:54:0x012d, B:55:0x013b, B:62:0x0096, B:64:0x00c8, B:65:0x00d8, B:67:0x00f3, B:68:0x00fd, B:69:0x0069), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f3 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:4:0x0003, B:6:0x000c, B:9:0x0011, B:11:0x0022, B:12:0x0028, B:14:0x002a, B:16:0x003b, B:21:0x0047, B:22:0x004a, B:24:0x0052, B:26:0x0056, B:28:0x005c, B:32:0x0065, B:34:0x006f, B:35:0x0073, B:38:0x0084, B:40:0x008a, B:42:0x0090, B:45:0x0101, B:47:0x0109, B:48:0x0137, B:49:0x010c, B:51:0x0113, B:52:0x0115, B:54:0x012d, B:55:0x013b, B:62:0x0096, B:64:0x00c8, B:65:0x00d8, B:67:0x00f3, B:68:0x00fd, B:69:0x0069), top: B:3:0x0003 }] */
    @Override // com.miui.maml.elements.AnimatedScreenElement, com.miui.maml.elements.ScreenElement
    @RequiresApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void doTick(long j) {
        boolean z;
        boolean z2 = false;
        float f = 0.0f;
        float spacingMult;
        float spacingAdd;
        synchronized (mLock) {
            try {
                super.doTick(j);
                if (isVisible()) {
                    this.mShouldMarquee = false;
                    String str = this.mText;
                    String text = getText();
                    this.mText = text;
                    if (TextUtils.isEmpty(text)) {
                        this.mTextLayout = null;
                        updateTextWidth();
                        return;
                    }
                    float f2 = this.mTextSize;
                    updateTextSize();
                    updateTextFontIfNeed();
                    if (TextUtils.equals(str, this.mText) && f2 == this.mTextSize) {
                        z = false;
                        if (z) {
                            updateTextWidth();
                        }
                        float width = getWidth();
                        boolean z3 = this.mMultiLine;
                        z2 = z3 && this.mMarqueeSpeed > 0 && this.mTextWidth > width && !this.mEllipsis;
                        f = ((!z3 || this.mEllipsis) && width <= this.mTextWidth) ? width : this.mTextWidth;
                        spacingMult = getSpacingMult();
                        spacingAdd = getSpacingAdd();
                        if (this.mTextLayout != null || z || this.mLayoutWidth != f || this.mSpacingMult != spacingMult || this.mSpacingAdd != spacingAdd) {
                            this.mLayoutWidth = f;
                            this.mSpacingMult = spacingMult;
                            this.mSpacingAdd = spacingAdd;
                            String str2 = this.mText;
                            StaticLayout.Builder includePad = StaticLayout.Builder.obtain(str2, 0, str2.length(), this.mPaint, (int) Math.ceil(this.mLayoutWidth)).setAlignment(getAlignment()).setLineSpacing(this.mSpacingAdd, this.mSpacingMult).setIncludePad(false);
                            if (this.mEllipsis) {
                                includePad.setMaxLines(getLineClamp());
                                includePad.setEllipsize(TextUtils.TruncateAt.END);
                                includePad.setEllipsizedWidth((int) width);
                            }
                            includePad.setUseLineSpacingFromFallbacks(true);
                            HideSdkDependencyUtils.StaticLayoutBuilder_setUseBoundsForWidth(includePad, false);
                            StaticLayout build = includePad.build();
                            this.mTextLayout = build;
                            float lineTop = build.getLineTop(build.getLineCount());
                            this.mTextHeight = lineTop;
                            if (this.mHasName) {
                                this.mTextHeightVar.set(descale(lineTop));
                            }
                            this.mMarqueePos = Float.MAX_VALUE;
                        }
                        if (z2) {
                            float f3 = this.mMarqueePos;
                            if (f3 == Float.MAX_VALUE) {
                                this.mMarqueePos = 50.0f;
                            } else {
                                if (f3 < (-this.mLayoutWidth)) {
                                    this.mMarqueePos = 50.0f;
                                }
                                float f4 = this.mMarqueePos - ((this.mMarqueeSpeed * (j - this.mPreviousTime)) / 1000.0f);
                                this.mMarqueePos = f4;
                                float f5 = this.mTextWidth;
                                if (f4 < (-f5)) {
                                    this.mMarqueePos = f4 + f5 + (this.mTextSize * this.mMarqueeGap);
                                }
                            }
                            this.mPreviousTime = j;
                            this.mShouldMarquee = true;
                        }
                        requestFramerate(!this.mShouldMarquee ? 45.0f : TextStyleCategoryInfo.MAX_TEXTSIZE);
                    }
                    z = true;
                    if (z) {
                    }
                    float width2 = getWidth();
                    boolean z32 = this.mMultiLine;
                    if (z32) {
                    }
                    if (z32) {
                    }
                    spacingMult = getSpacingMult();
                    spacingAdd = getSpacingAdd();
                    if (this.mTextLayout != null) {
                    }
                    this.mLayoutWidth = f;
                    this.mSpacingMult = spacingMult;
                    this.mSpacingAdd = spacingAdd;
                    String str22 = this.mText;
                    StaticLayout.Builder includePad2 = StaticLayout.Builder.obtain(str22, 0, str22.length(), this.mPaint, (int) Math.ceil(this.mLayoutWidth)).setAlignment(getAlignment()).setLineSpacing(this.mSpacingAdd, this.mSpacingMult).setIncludePad(false);
                    if (this.mEllipsis) {
                    }
                    includePad2.setUseLineSpacingFromFallbacks(true);
                    HideSdkDependencyUtils.StaticLayoutBuilder_setUseBoundsForWidth(includePad2, false);
                    StaticLayout build2 = includePad2.build();
                    this.mTextLayout = build2;
                    float lineTop2 = build2.getLineTop(build2.getLineCount());
                    this.mTextHeight = lineTop2;
                    if (this.mHasName) {
                    }
                    this.mMarqueePos = Float.MAX_VALUE;
                    if (z2) {
                    }
                    requestFramerate(!this.mShouldMarquee ? 45.0f : TextStyleCategoryInfo.MAX_TEXTSIZE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void updateTextWidth() {
        this.mTextWidth = TextStyleCategoryInfo.MAX_TEXTSIZE;
        if (!TextUtils.isEmpty(this.mText)) {
            if (this.mMultiLine) {
                for (String str : this.mText.split(CRLF)) {
                    float measureText = this.mPaint.measureText(str);
                    if (measureText > this.mTextWidth) {
                        this.mTextWidth = measureText;
                    }
                }
            } else {
                this.mTextWidth = this.mPaint.measureText(this.mText);
            }
        }
        if (this.mHasName) {
            this.mTextWidthVar.set(descale(this.mTextWidth));
        }
    }

    private void updateTextSize() {
        float scale = scale(this.mTextSizeProperty.getValue());
        this.mTextSize = scale;
        if (this.mFontScaleEnabled) {
            this.mTextSize = scale * this.mRoot.getFontScale();
        }
        this.mPaint.setTextSize(this.mTextSize);
    }

    /* renamed from: com.miui.maml.elements.TextScreenElement$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$miui$maml$elements$ScreenElement$Align;

        static {
            int[] iArr = new int[ScreenElement.Align.values().length];
            $SwitchMap$com$miui$maml$elements$ScreenElement$Align = iArr;
            try {
                iArr[ScreenElement.Align.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$miui$maml$elements$ScreenElement$Align[ScreenElement.Align.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$miui$maml$elements$ScreenElement$Align[ScreenElement.Align.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private Layout.Alignment getAlignment() {
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        int i = AnonymousClass4.$SwitchMap$com$miui$maml$elements$ScreenElement$Align[this.mAlign.ordinal()];
        if (i == 1) {
            try {
                return (Layout.Alignment) ReflectionHelper.getFieldValue(alignment.getClass(), alignment, "ALIGN_LEFT");
            } catch (Exception e) {
                MamlLog.e(LOG_TAG, "Invoke | getAlignment_ALIGN_LEFT occur EXCEPTION: " + e.getMessage());
            }
        } else {
            if (i == 2) {
                return Layout.Alignment.ALIGN_CENTER;
            }
            if (i == 3) {
                try {
                    return (Layout.Alignment) ReflectionHelper.getFieldValue(alignment.getClass(), alignment, "ALIGN_RIGHT");
                } catch (Exception e2) {
                    MamlLog.e(LOG_TAG, "Invoke | getAlignment_ALIGN_RIGHT occur EXCEPTION: " + e2.getMessage());
                }
            }
        }
        return alignment;
    }

    @Override // com.miui.maml.elements.AnimatedScreenElement, com.miui.maml.elements.ScreenElement
    public void onVisibilityChange(boolean z) {
        super.onVisibilityChange(z);
        requestFramerate((this.mShouldMarquee && z) ? 45.0f : TextStyleCategoryInfo.MAX_TEXTSIZE);
    }

    public String getFormat() {
        return this.mFormatter.getFormat();
    }

    public void setParams(Object... objArr) {
        this.mFormatter.setParams(objArr);
    }

    public void setText(String str) {
        this.mSetText = str;
    }

    public String getText() {
        String str = this.mSetText;
        if (str != null) {
            return str;
        }
        String text = this.mFormatter.getText();
        if (text != null) {
            text = text.replace(RAW_CRLF, CRLF);
            if (!this.mMultiLine) {
                return text.replace(CRLF, " ");
            }
        }
        return text;
    }

    public int getColor() {
        if (isInFolmeMode()) {
            return (int) this.mTextColorProperty.getValue();
        }
        return this.mColorParser.getColor();
    }

    public int getShadowColor() {
        if (isInFolmeMode()) {
            return (int) this.mTextShadowColorProperty.getValue();
        }
        return this.mShadowColorParser.getColor();
    }

    @Override // com.miui.maml.elements.AnimatedScreenElement
    public float getWidth() {
        float width = super.getWidth();
        return width <= TextStyleCategoryInfo.MAX_TEXTSIZE ? this.mTextWidth : width;
    }

    @Override // com.miui.maml.elements.AnimatedScreenElement
    public float getHeight() {
        float height = super.getHeight();
        return height <= TextStyleCategoryInfo.MAX_TEXTSIZE ? this.mTextHeight : height;
    }

    @Override // com.miui.maml.elements.AnimatedScreenElement, com.miui.maml.elements.ScreenElement
    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        TextPaint textPaint = this.mPaint;
        if (textPaint != null) {
            textPaint.setColorFilter(colorFilter);
        }
    }

    private float getSpacingMult() {
        Expression expression = this.mSpacingMultExp;
        if (expression != null) {
            return (float) expression.evaluate();
        }
        return this.mSpacingMult;
    }

    private float getSpacingAdd() {
        Expression expression = this.mSpacingAddExp;
        if (expression != null) {
            return (float) expression.evaluate();
        }
        return this.mSpacingAdd;
    }

    private int getLineClamp() {
        Expression expression = this.mLineClampExp;
        if (expression != null) {
            return (int) expression.evaluate();
        }
        return this.mLineClamp;
    }
}
