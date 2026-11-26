package com.miui.keyguard.editor.edit.style;

import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.BaseClockView;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.view.EditorDialogTitleView;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.view.ColorModificationTarget;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PadAStyleEditor.kt */
@Metadata
/* loaded from: classes2.dex */
public final class PadAStyleEditor extends ViewStyleEditor {
    public final int containerWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadAStyleEditor(BaseClockView templateView, EditCallback editCallback, int i, FontStyleEditCallback fontStyleEditCallback) {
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
    }

    @Override // com.miui.keyguard.editor.edit.style.ViewStyleEditor
    public ColorModificationTarget getColorModificationTarget() {
        return ColorModificationTarget.PRIMARY_PART;
    }
}
