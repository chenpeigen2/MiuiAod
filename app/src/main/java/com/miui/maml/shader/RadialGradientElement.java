package com.miui.maml.shader;

import android.graphics.RadialGradient;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.aod.components.view.BaseStyleSelectView;
import com.miui.maml.ScreenElementRoot;
import com.miui.maml.data.Expression;
import org.w3c.dom.Element;

/* loaded from: classes2.dex */
public class RadialGradientElement extends ShaderElement {
    public static final String TAG_NAME = "RadialGradient";
    private float mRx;
    private Expression mRxExp;
    private float mRy;
    private Expression mRyExp;

    public RadialGradientElement(Element element, ScreenElementRoot screenElementRoot) {
        super(element, screenElementRoot);
        this.mRxExp = Expression.build(getVariables(), element.getAttribute("rX"));
        this.mRyExp = Expression.build(getVariables(), element.getAttribute("rY"));
        this.mGradientStops.update();
    }

    @Override // com.miui.maml.shader.ShaderElement
    public void onGradientStopsChanged() {
        this.mX = TextStyleCategoryInfo.MAX_TEXTSIZE;
        this.mY = TextStyleCategoryInfo.MAX_TEXTSIZE;
        this.mRx = 1.0f;
        this.mRy = 1.0f;
        this.mShader = new RadialGradient(TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, 1.0f, this.mGradientStops.getColors(), this.mGradientStops.getPositions(), this.mTileMode);
    }

    @Override // com.miui.maml.shader.ShaderElement
    public boolean updateShaderMatrix() {
        float x = getX();
        float y = getY();
        float rx = getRx();
        float ry = getRy();
        if (x == this.mX && y == this.mY && rx == this.mRx && ry == this.mRy) {
            return false;
        }
        this.mX = x;
        this.mY = y;
        this.mRx = rx;
        this.mRy = ry;
        this.mShaderMatrix.reset();
        this.mShaderMatrix.preTranslate(-x, -y);
        this.mShaderMatrix.setScale(rx, ry);
        this.mShaderMatrix.postTranslate(x, y);
        return true;
    }

    private final float getRx() {
        Expression expression = this.mRxExp;
        return (float) ((expression != null ? expression.evaluate() : BaseStyleSelectView.COLLAPSE_SLIDE_VALUE) * this.mRoot.getScale());
    }

    private final float getRy() {
        Expression expression = this.mRyExp;
        return (float) ((expression != null ? expression.evaluate() : BaseStyleSelectView.COLLAPSE_SLIDE_VALUE) * this.mRoot.getScale());
    }
}
