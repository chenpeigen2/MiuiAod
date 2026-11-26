package com.miui.keyguard.editor.edit.style;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.magazineclock.MagazineATemplateView;
import com.miui.keyguard.editor.edit.view.EditorDialogTitleView;
import com.miui.keyguard.editor.edit.view.StyleSelectorAdapter;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.view.ColorModificationTarget;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import miuix.core.util.WindowUtils;

/* compiled from: MagazineAStyleEditor.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class MagazineAStyleEditor extends ViewStyleEditor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagazineAStyleEditor(MagazineATemplateView templateView, EditCallback editCallback, int i, FontStyleEditCallback fontStyleEditCallback) {
        super(i, templateView, editCallback, true, fontStyleEditCallback);
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        EditorDialogTitleView container = getContainer();
        String string = getContext().getString(R.string.kg_title_clock_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        container.setTitle(string, getContext().getString(R.string.kg_title_font_name), 1);
        setBaseTemplateView(templateView);
        View findViewById = getEditorFontContainer().findViewById(R.id.drawable_selector_view);
        if (findViewById != null) {
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = 0;
                findViewById.setLayoutParams(marginLayoutParams);
            }
        }
        TextView textView = (TextView) getEditorFontContainer().findViewById(R.id.drawable_selector_view_title);
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    @Override // com.miui.keyguard.editor.edit.style.ViewStyleEditor
    public StyleSelectorAdapter createDrawableAdapter(int i) {
        List list;
        List list2;
        super.createDrawableAdapter(i);
        list = MagazineAStyleEditorKt.MAGAZINE_A_STYLE_LIST;
        MagazineAStyleEditor$createDrawableAdapter$1 magazineAStyleEditor$createDrawableAdapter$1 = new MagazineAStyleEditor$createDrawableAdapter$1(this, list);
        list2 = MagazineAStyleEditorKt.MAGAZINE_A_STYLE_LIST;
        magazineAStyleEditor$createDrawableAdapter$1.setSelectedIndex(list2.indexOf(Integer.valueOf(i)));
        return magazineAStyleEditor$createDrawableAdapter$1;
    }

    public final void updateImageAlignment(ImageView imageView, int i, boolean z) {
        ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.gravity = i;
        }
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams2);
        }
        if (imageView != null) {
            imageView.setScaleType(z ? ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_END);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setItemWidth(View view) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        List list;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowUtils.getWindowManager(getContext()).getDefaultDisplay().getMetrics(displayMetrics);
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPhone() || deviceUtil.isFoldSmallScreen(getContext())) {
            i = displayMetrics.widthPixels;
        } else {
            i = getContext().getResources().getDimensionPixelSize(R.dimen.kg_editor_container_pad_width);
        }
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        int dimensionPixelSize = i - (getContext().getResources().getDimensionPixelSize(R.dimen.kg_editor_first_and_last_item_offset) * 2);
        list = MagazineAStyleEditorKt.MAGAZINE_A_STYLE_LIST;
        layoutParams.width = dimensionPixelSize / list.size();
    }

    @Override // com.miui.keyguard.editor.edit.style.ViewStyleEditor
    public ColorModificationTarget getColorModificationTarget() {
        return ColorModificationTarget.PRIMARY_PART;
    }
}
