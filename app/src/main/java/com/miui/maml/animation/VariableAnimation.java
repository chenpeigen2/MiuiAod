package com.miui.maml.animation;

import android.animation.ArgbEvaluator;
import com.miui.maml.animation.BaseAnimation;
import com.miui.maml.elements.ScreenElement;
import com.miui.maml.util.ColorUtils;
import org.w3c.dom.Element;

/* loaded from: classes2.dex */
public class VariableAnimation extends BaseAnimation {
    public static final String INNER_TAG_NAME = "AniFrame";
    public static final String TAG_NAME = "VariableAnimation";
    private ArgbEvaluator mArgbEvaluator;
    private String[] mCurValuesStr;

    public VariableAnimation(Element element, ScreenElement screenElement) {
        super(element, INNER_TAG_NAME, screenElement);
        if ("color".equals(this.mType)) {
            this.mCurValuesStr = new String[this.mAttrs.length];
            this.mArgbEvaluator = new ArgbEvaluator();
        }
    }

    public static class Color extends BaseAnimation.AnimationItem {
        public String color;

        public Color(BaseAnimation baseAnimation, Element element) {
            super(baseAnimation, element);
            this.color = element.getAttribute("color");
        }
    }

    @Override // com.miui.maml.animation.BaseAnimation
    public BaseAnimation.AnimationItem onCreateItem(BaseAnimation baseAnimation, Element element) {
        if ("color".equals(this.mType)) {
            return new Color(baseAnimation, element);
        }
        return new BaseAnimation.AnimationItem(baseAnimation, element);
    }

    @Override // com.miui.maml.animation.BaseAnimation
    public void onTick(BaseAnimation.AnimationItem animationItem, BaseAnimation.AnimationItem animationItem2, float f) {
        if (!"color".equals(this.mType)) {
            super.onTick(animationItem, animationItem2, f);
            return;
        }
        if (animationItem == null || animationItem2 == null) {
            return;
        }
        int length = this.mAttrs.length;
        for (int i = 0; i < length; i++) {
            this.mCurValuesStr[i] = ColorUtils.ColorToHex(((Integer) this.mArgbEvaluator.evaluate(f, Integer.valueOf(android.graphics.Color.parseColor(((Color) animationItem).color)), Integer.valueOf(android.graphics.Color.parseColor(((Color) animationItem2).color)))).intValue());
        }
    }

    public final double getValue() {
        return getCurValue(0);
    }

    public final String getValueStr() {
        String[] strArr = this.mCurValuesStr;
        if (strArr != null && strArr.length > 0) {
            return strArr[0];
        }
        return "";
    }
}
