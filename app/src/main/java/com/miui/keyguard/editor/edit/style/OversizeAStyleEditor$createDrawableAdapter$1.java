package com.miui.keyguard.editor.edit.style;

import android.content.Context;
import android.view.View;
import com.miui.clock.oversize.a.OversizeAPreviewView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.view.PopupLayerView;
import com.miui.keyguard.editor.edit.view.StyleSelectorAdapter;
import com.miui.keyguard.editor.utils.ViewUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OversizeAStyleEditor.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class OversizeAStyleEditor$createDrawableAdapter$1 extends StyleSelectorAdapter<Integer> {
    /* javac needs a non-synthetic RecyclerView.Adapter bridge; the one
       in StyleSelectorAdapter is ACC_SYNTHETIC. */
    @Override
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder holder, int position) {
        onBindViewHolder((StyleSelectorAdapter.ItemViewHolder) holder, position);
    }

    public final /* synthetic */ OversizeAStyleEditor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OversizeAStyleEditor$createDrawableAdapter$1(OversizeAStyleEditor oversizeAStyleEditor, List list) {
        super(list);
        this.this$0 = oversizeAStyleEditor;
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public int itemLayoutId() {
        return R.layout.kg_layout_drawable_selector_item_oversize_a;
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public void onBind(View view, int i) {
        Context context;
        List list;
        OversizeAPreviewView oversizeAPreviewView;
        super.onBind(view, i);
        if (view != null && (oversizeAPreviewView = (OversizeAPreviewView) view.findViewById(R.id.oversize_a_style_preview_view)) != null) {
            OversizeAStyleEditor oversizeAStyleEditor = this.this$0;
            oversizeAPreviewView.setStyle(((Number) getData().get(i)).intValue());
            oversizeAPreviewView.setCalendar(oversizeAStyleEditor.getMiuiXCalendar());
            oversizeAPreviewView.updateTimeView();
            ViewUtil viewUtil = ViewUtil.INSTANCE;
            Context context2 = oversizeAPreviewView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            oversizeAPreviewView.setClockDarkMode(viewUtil.getDarkMode(context2));
        }
        if (view != null) {
            context = this.this$0.getContext();
            list = OversizeAStyleEditorKt.OVERSIZE_A_STYLE_NAMES;
            view.setContentDescription(context.getString(((Number) list.get(i)).intValue()));
        }
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public void onItemSelect(View view, int i) {
        EditCallback editCallback;
        List list;
        super.onItemSelect(view, i);
        editCallback = this.this$0.getEditCallback();
        list = OversizeAStyleEditorKt.OVERSIZE_A_STYLE_LIST;
        editCallback.onEdited(160, list.get(i));
        final PopupLayerView popupLayerView = this.this$0.popupLayerView();
        popupLayerView.post(new Runnable() { // from class: com.miui.keyguard.editor.edit.style.OversizeAStyleEditor$createDrawableAdapter$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                popupLayerView.updateLayout(null);
            }
        });
    }
}
