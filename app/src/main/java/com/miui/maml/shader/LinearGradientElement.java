package com.miui.maml.shader;

import android.graphics.LinearGradient;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.aod.components.view.BaseStyleSelectView;
import com.miui.maml.ScreenElementRoot;
import com.miui.maml.data.Expression;
import org.w3c.dom.Element;

/* loaded from: classes2.dex */
public class LinearGradientElement extends ShaderElement {
    public static final String TAG_NAME = "LinearGradient";
    private float mEndX;
    private Expression mEndXExp;
    private float mEndY;
    private Expression mEndYExp;

    public LinearGradientElement(Element element, ScreenElementRoot screenElementRoot) {
        super(element, screenElementRoot);
        this.mEndXExp = Expression.build(screenElementRoot.getVariables(), element.getAttribute("x1"));
        this.mEndYExp = Expression.build(screenElementRoot.getVariables(), element.getAttribute("y1"));
        this.mGradientStops.update();
    }

    @Override // com.miui.maml.shader.ShaderElement
    public void onGradientStopsChanged() {
        this.mX = TextStyleCategoryInfo.MAX_TEXTSIZE;
        this.mY = TextStyleCategoryInfo.MAX_TEXTSIZE;
        this.mEndX = 1.0f;
        this.mEndY = 1.0f;
        this.mShader = new LinearGradient(TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, 1.0f, 1.0f, this.mGradientStops.getColors(), this.mGradientStops.getPositions(), this.mTileMode);
    }

    @Override // com.miui.maml.shader.ShaderElement
    public boolean updateShaderMatrix() {
        float x = getX();
        float y = getY();
        float endX = getEndX();
        float endY = getEndY();
        if (x == this.mX && y == this.mY && endX == this.mEndX && endY == this.mEndY) {
            return false;
        }
        this.mX = x;
        this.mY = y;
        this.mEndX = endX;
        this.mEndY = endY;
        this.mShaderMatrix.reset();
        this.mShaderMatrix.setPolyToPoly(new float[]{TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, 1.0f, 1.0f}, 0, new float[]{x, y, endX, endY}, 0, 2);
        return true;
    }

    private final float getEndX() {
        Expression expression = this.mEndXExp;
        return (float) ((expression != null ? expression.evaluate() : BaseStyleSelectView.COLLAPSE_SLIDE_VALUE) * this.mRoot.getScale());
    }

    private final float getEndY() {
        Expression expression = this.mEndYExp;
        return (float) ((expression != null ? expression.evaluate() : BaseStyleSelectView.COLLAPSE_SLIDE_VALUE) * this.mRoot.getScale());
    }
}
