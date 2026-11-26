package com.miui.keyguard.editor.edit.style;

import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.BaseClockView;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.view.EditorDialogTitleView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PetsStyleEditor.kt */
@Metadata
/* loaded from: classes2.dex */
public final class PetsStyleEditor extends ViewStyleEditor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PetsStyleEditor(BaseClockView clockView, EditCallback editCallback, int i, FontStyleEditCallback fontStyleEditCallback) {
        super(i, clockView, editCallback, true, fontStyleEditCallback);
        Intrinsics.checkNotNullParameter(clockView, "clockView");
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        EditorDialogTitleView container = getContainer();
        String string = getContext().getString(R.string.kg_title_clock_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        container.setTitle(string, getContext().getString(R.string.kg_title_font_name), 1);
        setBaseTemplateView(clockView);
        setSelectorViewVisible(8);
    }
}
