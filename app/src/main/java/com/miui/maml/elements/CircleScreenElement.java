package com.miui.maml.elements;

import android.graphics.Canvas;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.aod.components.view.BaseStyleSelectView;
import com.miui.maml.ScreenElementRoot;
import com.miui.maml.data.Expression;
import com.miui.maml.elements.GeometryScreenElement;
import com.miui.maml.elements.ScreenElement;
import com.miui.maml.folme.AnimatedProperty;
import com.miui.maml.folme.AnimatedTarget;
import com.miui.maml.folme.PropertyWrapper;
import org.w3c.dom.Element;

/* loaded from: classes2.dex */
public class CircleScreenElement extends GeometryScreenElement {
    private static final String PROPERTY_NAME_R = "r";
    public static final AnimatedProperty R;
    public static final String TAG_NAME = "Circle";
    private PropertyWrapper mRadiusProperty;

    static {
        AnimatedProperty animatedProperty = new AnimatedProperty(PROPERTY_NAME_R) { // from class: com.miui.maml.elements.CircleScreenElement.1
            @Override // com.miui.maml.folme.IAnimatedProperty
            public void setVelocityValue(AnimatedScreenElement animatedScreenElement, float f) {
                if (animatedScreenElement instanceof CircleScreenElement) {
                    ((CircleScreenElement) animatedScreenElement).mRadiusProperty.setVelocity(f);
                }
            }

            @Override // miuix.animation.property.FloatProperty
            public void setValue(AnimatedScreenElement animatedScreenElement, float f) {
                if (animatedScreenElement instanceof CircleScreenElement) {
                    ((CircleScreenElement) animatedScreenElement).mRadiusProperty.setValue(f);
                }
            }

            @Override // miuix.animation.property.FloatProperty
            public float getValue(AnimatedScreenElement animatedScreenElement) {
                return animatedScreenElement instanceof CircleScreenElement ? (float) ((CircleScreenElement) animatedScreenElement).mRadiusProperty.getValue() : TextStyleCategoryInfo.MAX_TEXTSIZE;
            }
        };
        R = animatedProperty;
        AnimatedProperty.sPropertyNameMap.put(PROPERTY_NAME_R, animatedProperty);
        AnimatedTarget.sPropertyMap.put(1001, animatedProperty);
        AnimatedTarget.sPropertyTypeMap.put(animatedProperty, 1001);
    }

    public CircleScreenElement(Element element, ScreenElementRoot screenElementRoot) {
        super(element, screenElementRoot);
        Expression build = Expression.build(screenElementRoot.getVariables(), getAttr(element, PROPERTY_NAME_R));
        this.mAlign = ScreenElement.Align.CENTER;
        this.mAlignV = ScreenElement.AlignV.CENTER;
        this.mRadiusProperty = new PropertyWrapper(this.mName + ".r", screenElementRoot.getVariables(), build, isInFolmeMode(), BaseStyleSelectView.COLLAPSE_SLIDE_VALUE);
    }

    @Override // com.miui.maml.elements.GeometryScreenElement, com.miui.maml.elements.AnimatedScreenElement
    public void initProperties() {
        super.initProperties();
        this.mRadiusProperty.init();
    }

    @Override // com.miui.maml.elements.GeometryScreenElement
    public void onDraw(Canvas canvas, GeometryScreenElement.DrawMode drawMode) {
        float radius = getRadius();
        if (drawMode == GeometryScreenElement.DrawMode.STROKE_OUTER) {
            radius += this.mWeight / 2.0f;
        } else if (drawMode == GeometryScreenElement.DrawMode.STROKE_INNER) {
            radius -= this.mWeight / 2.0f;
        }
        canvas.drawCircle(TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, radius, ((GeometryScreenElement) this).mPaint);
    }

    private final float getRadius() {
        return scale(this.mRadiusProperty.getValue());
    }
}
