package com.miui.keyguard.editor.edit.style;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.view.PopupLayerView;
import com.miui.keyguard.editor.edit.view.StyleSelectorAdapter;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.view.FilterIconLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MagazineAStyleEditor.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class MagazineAStyleEditor$createDrawableAdapter$1 extends StyleSelectorAdapter<Integer> {
    /* javac needs a non-synthetic RecyclerView.Adapter bridge; the one
       in StyleSelectorAdapter is ACC_SYNTHETIC. */
    @Override
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder holder, int position) {
        onBindViewHolder((StyleSelectorAdapter.ItemViewHolder) holder, position);
    }

    public final /* synthetic */ MagazineAStyleEditor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagazineAStyleEditor$createDrawableAdapter$1(MagazineAStyleEditor magazineAStyleEditor, List list) {
        super(list);
        this.this$0 = magazineAStyleEditor;
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public int itemLayoutId() {
        return R.layout.kg_layout_drawable_selector_item_magazine_a;
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public void onBind(View view, int i) {
        Context context;
        List list;
        String string;
        Context context2;
        List list2;
        super.onBind(view, i);
        ImageView imageView = view != null ? (ImageView) view.findViewById(R.id.magazine_a_style_preview_view) : null;
        if (imageView != null) {
            Intrinsics.checkNotNull(view);
            imageView.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.kg_background_align_select_view));
        }
        if (imageView != null) {
            Context context3 = imageView.getContext();
            list2 = MagazineAStyleEditorKt.MAGAZINE_A_STYLE_ALIGN_DRAWABLE_LIST;
            Drawable drawable = ContextCompat.getDrawable(context3, ((Number) list2.get(i)).intValue());
            if (drawable != null) {
                drawable.setAutoMirrored(true);
            } else {
                drawable = null;
            }
            imageView.setImageDrawable(drawable);
        }
        if (imageView != null) {
            imageView.setImportantForAccessibility(4);
        }
        int intValue = ((Number) getData().get(i)).intValue();
        if (intValue == 1) {
            MagazineAStyleEditor magazineAStyleEditor = this.this$0;
            DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
            context = magazineAStyleEditor.getContext();
            magazineAStyleEditor.updateImageAlignment(imageView, 3, true ^ deviceUtil.isRtl(context));
        } else if (intValue == 3) {
            MagazineAStyleEditor magazineAStyleEditor2 = this.this$0;
            DeviceUtil deviceUtil2 = DeviceUtil.INSTANCE;
            context2 = magazineAStyleEditor2.getContext();
            magazineAStyleEditor2.updateImageAlignment(imageView, 5, deviceUtil2.isRtl(context2));
        }
        this.this$0.setItemWidth(view);
        if (view != null) {
            FilterIconLayout filterIconLayout = view instanceof FilterIconLayout ? (FilterIconLayout) view : null;
            if (filterIconLayout != null) {
                filterIconLayout.setRadius(((FilterIconLayout) view).getContext().getResources().getDimensionPixelSize(R.dimen.kg_filter_drawable_selector_item_radius));
            }
            Context context4 = view.getContext();
            list = MagazineAStyleEditorKt.MAGAZINE_A_STYLE_NAMES;
            String string2 = context4.getString(((Number) list.get(i)).intValue());
            if (i == getSelectedIndex()) {
                string = view.getContext().getString(R.string.kg_talkback_selected);
            } else {
                string = view.getContext().getString(R.string.kg_talkback_not_selected);
            }
            view.setContentDescription(string + ", " + string2);
        }
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public void onItemSelect(View view, int i) {
        EditCallback editCallback;
        List list;
        super.onItemSelect(view, i);
        notifyDataSetChanged();
        editCallback = this.this$0.getEditCallback();
        list = MagazineAStyleEditorKt.MAGAZINE_A_STYLE_LIST;
        editCallback.onEdited(130, list.get(i));
        final PopupLayerView popupLayerView = this.this$0.popupLayerView();
        popupLayerView.post(new Runnable() { // from class: com.miui.keyguard.editor.edit.style.MagazineAStyleEditor$createDrawableAdapter$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                popupLayerView.updateLayout(null);
            }
        });
    }
}
