package com.miui.keyguard.editor.edit.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.utils.DeviceUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FontSelectAdapter.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FontSelectAdapter extends StyleSelectorAdapter<Integer> {
    /* javac needs a non-synthetic RecyclerView.Adapter bridge; the one
       in StyleSelectorAdapter is ACC_SYNTHETIC. */
    @Override
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder holder, int position) {
        onBindViewHolder((StyleSelectorAdapter.ItemViewHolder) holder, position);
    }

    public final int containerWidth;
    public Context context;
    public final EditCallback editCallback;
    public List fontTypeList;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    /* jadx cannot hoist the list computation above super(); reproduce it here. */
    private static List computeFontList(String templateId) {
        if (Intrinsics.areEqual("magazine_a", templateId)) {
            return FontSelectAdapterKt.FONT_DRAWABLE_LIST;
        }
        return CollectionsKt.reversed(FontSelectAdapterKt.FONT_DRAWABLE_LIST);
    }

    public FontSelectAdapter(EditCallback editCallback, int i, String templateId, Context context) {
        super(computeFontList(templateId));
        List list;
        List reversed;
        int width;
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual("magazine_a", templateId)) {
            reversed = FontSelectAdapterKt.FONT_DRAWABLE_LIST;
        } else {
            list = FontSelectAdapterKt.FONT_DRAWABLE_LIST;
            reversed = CollectionsKt.reversed(list);
        }
        this.editCallback = editCallback;
        this.context = context;
        this.fontTypeList = CollectionsKt.listOf((Object[]) new Integer[]{0, 1});
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPhone() || deviceUtil.isFoldSmallScreen(this.context)) {
            width = deviceUtil.currentDisplaySize(this.context).width();
        } else {
            width = this.context.getResources().getDimensionPixelSize(R.dimen.kg_editor_container_pad_width);
        }
        this.containerWidth = width;
        setSelectedIndex(getSelectedIndex(i, templateId));
    }

    public final int getSelectedIndex(int i, String str) {
        List fontTypeList = getFontTypeList(str);
        this.fontTypeList = fontTypeList;
        return fontTypeList.indexOf(Integer.valueOf(i));
    }

    public final List getFontTypeList(String str) {
        if (Intrinsics.areEqual(str, "magazine_a")) {
            return this.fontTypeList;
        }
        return CollectionsKt.reversed(this.fontTypeList);
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public int itemLayoutId() {
        return R.layout.kg_layout_font_style_selector_item;
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public void onBind(View view, int i) {
        String str;
        List list;
        super.onBind(view, i);
        if (view == null) {
            return;
        }
        setItemWidth(view);
        ((ImageView) view.findViewById(R.id.drawable_selector_item_icon)).setImageResource(((Number) getData().get(i)).intValue());
        Context context = view.getContext();
        if (context != null) {
            list = FontSelectAdapterKt.FONT_DRAWABLE_LIST_NAMES;
            str = context.getString(((Number) list.get(i)).intValue());
        } else {
            str = null;
        }
        view.setContentDescription(str);
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public void onItemSelect(View view, int i) {
        super.onItemSelect(view, i);
        this.editCallback.onEdited(62, this.fontTypeList.get(i));
    }

    private final void setItemWidth(View view) {
        ViewGroup.LayoutParams layoutParams;
        List list;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        int dimensionPixelSize = this.containerWidth - (this.context.getResources().getDimensionPixelSize(R.dimen.kg_magazine_b_signature_font_style_width) * 2);
        list = FontSelectAdapterKt.FONT_DRAWABLE_LIST;
        layoutParams.width = dimensionPixelSize / list.size();
    }
}
