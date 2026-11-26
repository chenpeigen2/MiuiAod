package com.miui.maml.shader;

import android.graphics.SweepGradient;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.maml.ScreenElementRoot;
import com.miui.maml.data.Expression;
import com.miui.maml.folme.AnimatedProperty;
import org.w3c.dom.Element;

/* loaded from: classes2.dex */
public class SweepGradientElement extends ShaderElement {
    public static final String TAG_NAME = "SweepGradient";
    private float mAngle;
    private Expression mAngleExp;

    public SweepGradientElement(Element element, ScreenElementRoot screenElementRoot) {
        super(element, screenElementRoot);
        this.mAngleExp = Expression.build(getVariables(), element.getAttribute(AnimatedProperty.PROPERTY_NAME_ROTATION));
        this.mGradientStops.update();
    }

    @Override // com.miui.maml.shader.ShaderElement
    public void onGradientStopsChanged() {
        this.mX = TextStyleCategoryInfo.MAX_TEXTSIZE;
        this.mY = TextStyleCategoryInfo.MAX_TEXTSIZE;
        this.mAngle = TextStyleCategoryInfo.MAX_TEXTSIZE;
        this.mShader = new SweepGradient(TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, this.mGradientStops.getColors(), this.mGradientStops.getPositions());
    }

    @Override // com.miui.maml.shader.ShaderElement
    public boolean updateShaderMatrix() {
        float x = getX();
        float y = getY();
        float angle = getAngle();
        if (x == this.mX && y == this.mY && angle == this.mAngle) {
            return false;
        }
        this.mX = x;
        this.mY = y;
        this.mAngle = angle;
        this.mShaderMatrix.reset();
        this.mShaderMatrix.preTranslate(-x, -y);
        this.mShaderMatrix.setRotate(angle);
        this.mShaderMatrix.postTranslate(x, y);
        return true;
    }

    private final float getAngle() {
        Expression expression = this.mAngleExp;
        return expression != null ? (float) expression.evaluate() : TextStyleCategoryInfo.MAX_TEXTSIZE;
    }
}
