package com.miui.keyguard.editor.edit.style;

import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.BaseClockView;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.view.EditorDialogTitleView;
import com.miui.keyguard.editor.edit.view.StyleSelectorAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EasternArtBStyleEditor.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class EasternArtBStyleEditor extends ViewStyleEditor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasternArtBStyleEditor(BaseClockView templateView, EditCallback editCallback, int i, FontStyleEditCallback fontStyleEditCallback) {
        super(i, templateView, editCallback, true, fontStyleEditCallback);
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        EditorDialogTitleView container = getContainer();
        String string = getContext().getString(R.string.kg_title_clock_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        container.setTitle(string, getContext().getString(R.string.kg_title_font_name), 1);
        setBaseTemplateView(templateView);
        setSelectorViewVisible(8);
    }

    @Override // com.miui.keyguard.editor.edit.style.ViewStyleEditor
    public StyleSelectorAdapter createDrawableAdapter(int i) {
        List list;
        List list2;
        super.createDrawableAdapter(i);
        list = EasternArtBStyleEditorKt.EASTERN_ART_B_STYLE_LIST;
        EasternArtBStyleEditor$createDrawableAdapter$1 easternArtBStyleEditor$createDrawableAdapter$1 = new EasternArtBStyleEditor$createDrawableAdapter$1(this, list);
        list2 = EasternArtBStyleEditorKt.EASTERN_ART_B_STYLE_LIST;
        easternArtBStyleEditor$createDrawableAdapter$1.setSelectedIndex(list2.indexOf(Integer.valueOf(i)));
        return easternArtBStyleEditor$createDrawableAdapter$1;
    }
}
