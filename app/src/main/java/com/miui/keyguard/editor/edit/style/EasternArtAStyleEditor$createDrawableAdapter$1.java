package com.miui.keyguard.editor.edit.style;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.miui.clock.aesthetics.MiuiAestheticsAPreviewView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.view.PopupLayerView;
import com.miui.keyguard.editor.edit.view.StyleSelectorAdapter;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.ViewUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EasternArtAStyleEditor.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class EasternArtAStyleEditor$createDrawableAdapter$1 extends StyleSelectorAdapter<Integer> {
    /* javac needs a non-synthetic RecyclerView.Adapter bridge; the one
       in StyleSelectorAdapter is ACC_SYNTHETIC. */
    @Override
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder holder, int position) {
        onBindViewHolder((StyleSelectorAdapter.ItemViewHolder) holder, position);
    }

    public final /* synthetic */ EasternArtAStyleEditor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasternArtAStyleEditor$createDrawableAdapter$1(EasternArtAStyleEditor easternArtAStyleEditor, List list) {
        super(list);
        this.this$0 = easternArtAStyleEditor;
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public int itemLayoutId() {
        return R.layout.kg_layout_drawable_selector_item_eastern_a;
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public void onBind(View view, int i) {
        MiuiAestheticsAPreviewView miuiAestheticsAPreviewView;
        int dimensionPixelSize;
        List list;
        List list2;
        super.onBind(view, i);
        if (view == null || (miuiAestheticsAPreviewView = (MiuiAestheticsAPreviewView) view.findViewById(R.id.eastern_a_style_preview_view)) == null) {
            return;
        }
        EasternArtAStyleEditor easternArtAStyleEditor = this.this$0;
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (!deviceUtil.isPad()) {
            Context context = miuiAestheticsAPreviewView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!deviceUtil.isFoldLargeScreen(context)) {
                Context context2 = miuiAestheticsAPreviewView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                dimensionPixelSize = deviceUtil.currentDisplaySize(context2).width();
                ViewGroup.LayoutParams layoutParams = miuiAestheticsAPreviewView.getLayoutParams();
                int dimensionPixelSize2 = dimensionPixelSize - (miuiAestheticsAPreviewView.getResources().getDimensionPixelSize(R.dimen.kg_eastern_a_style2_frame_extra_padding) * 2);
                list = EasternArtAStyleEditorKt.EASTERN_ART_A_STYLE_LIST;
                layoutParams.width = dimensionPixelSize2 / list.size();
                miuiAestheticsAPreviewView.setStyle(((Number) getData().get(i)).intValue());
                miuiAestheticsAPreviewView.setCalendar(easternArtAStyleEditor.getMiuiXCalendar());
                miuiAestheticsAPreviewView.updateTimeView();
                ViewUtil viewUtil = ViewUtil.INSTANCE;
                Context context3 = miuiAestheticsAPreviewView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                miuiAestheticsAPreviewView.setClockDarkMode(viewUtil.getDarkMode(context3));
                Context context4 = miuiAestheticsAPreviewView.getContext();
                list2 = EasternArtAStyleEditorKt.EASTERN_ART_A_STYLE_NAME;
                miuiAestheticsAPreviewView.setContentDescription(context4.getString(((Number) list2.get(i)).intValue()));
            }
        }
        dimensionPixelSize = miuiAestheticsAPreviewView.getResources().getDimensionPixelSize(R.dimen.kg_bottom_sheet_width);
        ViewGroup.LayoutParams layoutParams2 = miuiAestheticsAPreviewView.getLayoutParams();
        int dimensionPixelSize22 = dimensionPixelSize - (miuiAestheticsAPreviewView.getResources().getDimensionPixelSize(R.dimen.kg_eastern_a_style2_frame_extra_padding) * 2);
        list = EasternArtAStyleEditorKt.EASTERN_ART_A_STYLE_LIST;
        layoutParams2.width = dimensionPixelSize22 / list.size();
        miuiAestheticsAPreviewView.setStyle(((Number) getData().get(i)).intValue());
        miuiAestheticsAPreviewView.setCalendar(easternArtAStyleEditor.getMiuiXCalendar());
        miuiAestheticsAPreviewView.updateTimeView();
        ViewUtil viewUtil2 = ViewUtil.INSTANCE;
        Context context32 = miuiAestheticsAPreviewView.getContext();
        Intrinsics.checkNotNullExpressionValue(context32, "getContext(...)");
        miuiAestheticsAPreviewView.setClockDarkMode(viewUtil2.getDarkMode(context32));
        Context context42 = miuiAestheticsAPreviewView.getContext();
        list2 = EasternArtAStyleEditorKt.EASTERN_ART_A_STYLE_NAME;
        miuiAestheticsAPreviewView.setContentDescription(context42.getString(((Number) list2.get(i)).intValue()));
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public void onItemSelect(View view, int i) {
        EditCallback editCallback;
        List list;
        super.onItemSelect(view, i);
        editCallback = this.this$0.getEditCallback();
        list = EasternArtAStyleEditorKt.EASTERN_ART_A_STYLE_LIST;
        editCallback.onEdited(170, list.get(i));
        final PopupLayerView popupLayerView = this.this$0.popupLayerView();
        popupLayerView.post(new Runnable() { // from class: com.miui.keyguard.editor.edit.style.EasternArtAStyleEditor$createDrawableAdapter$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                popupLayerView.updateLayout(null);
            }
        });
    }
}
