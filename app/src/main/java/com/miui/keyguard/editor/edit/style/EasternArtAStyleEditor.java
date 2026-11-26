package com.miui.keyguard.editor.edit.style;

import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.BaseClockView;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.view.EditorDialogTitleView;
import com.miui.keyguard.editor.edit.view.StyleSelectorAdapter;
import com.miui.keyguard.editor.utils.DeviceUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EasternArtAStyleEditor.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class EasternArtAStyleEditor extends ViewStyleEditor {
    public final int containerWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasternArtAStyleEditor(BaseClockView templateView, EditCallback editCallback, int i, FontStyleEditCallback fontStyleEditCallback) {
        super(i, templateView, editCallback, true, fontStyleEditCallback);
        int width;
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        EditorDialogTitleView container = getContainer();
        String string = getContext().getString(R.string.kg_title_clock_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        container.setTitle(string, getContext().getString(R.string.kg_title_font_name), 1);
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPhone() || deviceUtil.isFoldSmallScreen(getContext())) {
            width = deviceUtil.currentDisplaySize(getContext()).width();
        } else {
            width = getContext().getResources().getDimensionPixelSize(R.dimen.kg_editor_container_pad_width);
        }
        this.containerWidth = width;
        setBaseTemplateView(templateView);
        setSelectorViewVisible(8);
    }

    @Override // com.miui.keyguard.editor.edit.style.ViewStyleEditor
    public StyleSelectorAdapter createDrawableAdapter(int i) {
        List list;
        List list2;
        super.createDrawableAdapter(i);
        list = EasternArtAStyleEditorKt.EASTERN_ART_A_STYLE_LIST;
        EasternArtAStyleEditor$createDrawableAdapter$1 easternArtAStyleEditor$createDrawableAdapter$1 = new EasternArtAStyleEditor$createDrawableAdapter$1(this, list);
        list2 = EasternArtAStyleEditorKt.EASTERN_ART_A_STYLE_LIST;
        easternArtAStyleEditor$createDrawableAdapter$1.setSelectedIndex(list2.indexOf(Integer.valueOf(i)));
        return easternArtAStyleEditor$createDrawableAdapter$1;
    }
}
