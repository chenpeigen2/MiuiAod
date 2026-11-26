package com.miui.keyguard.editor.edit.style;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.miui.clock.eastern.b.EasternArtBClockPreviewView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.view.PopupLayerView;
import com.miui.keyguard.editor.edit.view.StyleSelectorAdapter;
import com.miui.keyguard.editor.utils.DeviceUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EasternArtBStyleEditor.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class EasternArtBStyleEditor$createDrawableAdapter$1 extends StyleSelectorAdapter<Integer> {
    /* javac needs a non-synthetic RecyclerView.Adapter bridge; the one
       in StyleSelectorAdapter is ACC_SYNTHETIC. */
    @Override
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder holder, int position) {
        onBindViewHolder((StyleSelectorAdapter.ItemViewHolder) holder, position);
    }

    public final /* synthetic */ EasternArtBStyleEditor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasternArtBStyleEditor$createDrawableAdapter$1(EasternArtBStyleEditor easternArtBStyleEditor, List list) {
        super(list);
        this.this$0 = easternArtBStyleEditor;
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public int itemLayoutId() {
        return R.layout.kg_layout_drawable_selector_item_eastern_b;
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public void onBind(View view, int i) {
        EasternArtBClockPreviewView easternArtBClockPreviewView;
        int dimensionPixelSize;
        List list;
        super.onBind(view, i);
        if (view == null || (easternArtBClockPreviewView = (EasternArtBClockPreviewView) view.findViewById(R.id.eastern_b_style_preview_view)) == null) {
            return;
        }
        EasternArtBStyleEditor easternArtBStyleEditor = this.this$0;
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (!deviceUtil.isPad()) {
            Context context = easternArtBClockPreviewView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!deviceUtil.isFoldLargeScreen(context)) {
                Context context2 = easternArtBClockPreviewView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                dimensionPixelSize = deviceUtil.currentDisplaySize(context2).width();
                ViewGroup.LayoutParams layoutParams = easternArtBClockPreviewView.getLayoutParams();
                int dimensionPixelSize2 = dimensionPixelSize - (easternArtBClockPreviewView.getResources().getDimensionPixelSize(R.dimen.kg_eastern_a_style2_frame_extra_padding) * 2);
                list = EasternArtBStyleEditorKt.EASTERN_ART_B_STYLE_LIST;
                layoutParams.width = dimensionPixelSize2 / list.size();
                easternArtBClockPreviewView.setStyle(((Number) getData().get(i)).intValue());
                easternArtBClockPreviewView.setCalendar(easternArtBStyleEditor.getMiuiXCalendar());
                easternArtBClockPreviewView.updateTimeView();
            }
        }
        dimensionPixelSize = easternArtBClockPreviewView.getResources().getDimensionPixelSize(R.dimen.kg_bottom_sheet_width);
        ViewGroup.LayoutParams layoutParams2 = easternArtBClockPreviewView.getLayoutParams();
        int dimensionPixelSize22 = dimensionPixelSize - (easternArtBClockPreviewView.getResources().getDimensionPixelSize(R.dimen.kg_eastern_a_style2_frame_extra_padding) * 2);
        list = EasternArtBStyleEditorKt.EASTERN_ART_B_STYLE_LIST;
        layoutParams2.width = dimensionPixelSize22 / list.size();
        easternArtBClockPreviewView.setStyle(((Number) getData().get(i)).intValue());
        easternArtBClockPreviewView.setCalendar(easternArtBStyleEditor.getMiuiXCalendar());
        easternArtBClockPreviewView.updateTimeView();
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public void onItemSelect(View view, int i) {
        EditCallback editCallback;
        List list;
        super.onItemSelect(view, i);
        editCallback = this.this$0.getEditCallback();
        list = EasternArtBStyleEditorKt.EASTERN_ART_B_STYLE_LIST;
        editCallback.onEdited(180, list.get(i));
        final PopupLayerView popupLayerView = this.this$0.popupLayerView();
        popupLayerView.post(new Runnable() { // from class: com.miui.keyguard.editor.edit.style.EasternArtBStyleEditor$createDrawableAdapter$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                popupLayerView.updateLayout(null);
            }
        });
    }
}
