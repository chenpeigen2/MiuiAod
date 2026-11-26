package com.miui.keyguard.editor.edit.style;

import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.magazineclock.MagazineBTemplateView;
import com.miui.keyguard.editor.edit.view.EditorDialogTitleView;
import com.miui.keyguard.editor.view.ColorModificationTarget;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MagazineBStyleEditor.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MagazineBStyleEditor extends ViewStyleEditor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagazineBStyleEditor(MagazineBTemplateView templateView, EditCallback editCallback, int i, FontStyleEditCallback fontStyleEditCallback) {
        super(i, templateView, editCallback, true, fontStyleEditCallback);
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        EditorDialogTitleView container = getContainer();
        String string = getContext().getString(R.string.kg_title_clock_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        container.setTitle(string, getContext().getString(R.string.kg_title_font_name), 1);
        setSelectorViewVisible(8);
    }

    @Override // com.miui.keyguard.editor.edit.style.ViewStyleEditor
    public ColorModificationTarget getColorModificationTarget() {
        return ColorModificationTarget.PRIMARY_PART;
    }
}
