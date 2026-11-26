package com.miui.maml.elements;

import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.maml.RendererController;
import com.miui.maml.ScreenElementRoot;
import com.miui.maml.util.Utils;
import org.w3c.dom.Element;

/* loaded from: classes2.dex */
public abstract class ElementGroupRC extends ElementGroup {
    protected RendererController mController;
    private float mFrameRate;

    public abstract void onControllerCreated(RendererController rendererController);

    public ElementGroupRC(Element element, ScreenElementRoot screenElementRoot) {
        super(element, screenElementRoot);
        float attrAsFloat = Utils.getAttrAsFloat(element, "frameRate", TextStyleCategoryInfo.MAX_TEXTSIZE);
        this.mFrameRate = attrAsFloat;
        if (attrAsFloat >= TextStyleCategoryInfo.MAX_TEXTSIZE) {
            RendererController rendererController = new RendererController();
            this.mController = rendererController;
            onControllerCreated(rendererController);
            this.mController.init();
        }
    }

    @Override // com.miui.maml.elements.ElementGroup, com.miui.maml.elements.AnimatedScreenElement, com.miui.maml.elements.ScreenElement
    public void init() {
        super.init();
        requestFramerate(this.mFrameRate);
    }

    @Override // com.miui.maml.elements.ScreenElement
    public RendererController getRendererController() {
        RendererController rendererController = this.mController;
        return rendererController != null ? rendererController : super.getRendererController();
    }
}
