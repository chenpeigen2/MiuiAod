package com.miui.keyguard.editor.edit.base;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.miui.keyguard.editor.edit.style.FontStyleEditCallback;
import com.miui.keyguard.editor.edit.view.EditorDialogTitleView;
import com.miui.keyguard.editor.edit.view.PopupLayerView;
import com.miui.keyguard.editor.utils.DensityUtils;
import com.miui.keyguard.editor.utils.ViewUtil;
import com.miui.keyguard.editor.view.FontFilterView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbstractPopupEditor.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class AbstractPopupEditor extends AbstractEditor implements PopupLayerView.OnPopupListener {
    public final Context context;
    public FontFilterView fontFilterView;
    public final FontStyleEditCallback fontStyleEditCallback;
    public final Lazy popupLayerView;
    public final FrameLayout templateView;

    public EditorDialogTitleView editorViewContainer() {
        return null;
    }

    public void onTemplateRemoved() {
    }

    public /* synthetic */ AbstractPopupEditor(FrameLayout frameLayout, EditCallback editCallback, FontStyleEditCallback fontStyleEditCallback, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(frameLayout, editCallback, (i & 4) != 0 ? null : fontStyleEditCallback);
    }

    public final FrameLayout getTemplateView() {
        return this.templateView;
    }

    public final FontStyleEditCallback getFontStyleEditCallback() {
        return this.fontStyleEditCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractPopupEditor(FrameLayout templateView, EditCallback editCallback, FontStyleEditCallback fontStyleEditCallback) {
        super(editCallback);
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        this.templateView = templateView;
        this.fontStyleEditCallback = fontStyleEditCallback;
        Context context = templateView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.context = context;
        templateView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.miui.keyguard.editor.edit.base.AbstractPopupEditor.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                AbstractPopupEditor.this.onTemplateRemoved();
            }
        });
        this.popupLayerView = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.edit.base.AbstractPopupEditor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PopupLayerView popupLayerView$lambda$1;
                popupLayerView$lambda$1 = AbstractPopupEditor.popupLayerView$lambda$1(AbstractPopupEditor.this);
                return popupLayerView$lambda$1;
            }
        });
    }

    public final Context getContext() {
        return this.context;
    }

    public final FontFilterView getFontFilterView() {
        return this.fontFilterView;
    }

    public final void setFontFilterView(FontFilterView fontFilterView) {
        this.fontFilterView = fontFilterView;
    }

    public View createFontEditorContent() {
        return new View(this.context);
    }

    public View loadFontEditorContentView() {
        View fontStyleView;
        FontStyleEditCallback fontStyleEditCallback = this.fontStyleEditCallback;
        return (fontStyleEditCallback == null || (fontStyleView = fontStyleEditCallback.getFontStyleView()) == null) ? createFontEditorContent() : fontStyleView;
    }

    public static final PopupLayerView popupLayerView$lambda$1(AbstractPopupEditor abstractPopupEditor) {
        PopupLayerView popupLayerView = new PopupLayerView(abstractPopupEditor.context);
        ViewUtil.INSTANCE.setBackgroundBlurModeWhenBlurEnabled(popupLayerView, DensityUtils.dp2Px(100), com.miui.keyguard.editor.utils.BlurMode.MODE1.getMode());
        popupLayerView.setPopupListener(abstractPopupEditor);
        return popupLayerView;
    }

    public final PopupLayerView popupLayerView() {
        return (PopupLayerView) this.popupLayerView.getValue();
    }
}
