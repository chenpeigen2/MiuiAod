package com.miui.keyguard.editor.edit.style;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.miui.clock.eastern.c.MiuiEasternArtCPreviewView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.view.PopupLayerView;
import com.miui.keyguard.editor.edit.view.StyleSelectorAdapter;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.ViewUtil;
import com.miui.keyguard.editor.view.FilterIconLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EasternArtCStyleEditor.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class EasternArtCStyleEditor$createDrawableAdapter$1 extends StyleSelectorAdapter<Integer> {
    /* javac needs a non-synthetic RecyclerView.Adapter bridge; the one
       in StyleSelectorAdapter is ACC_SYNTHETIC. */
    @Override
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder holder, int position) {
        onBindViewHolder((StyleSelectorAdapter.ItemViewHolder) holder, position);
    }

    public final /* synthetic */ EasternArtCStyleEditor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasternArtCStyleEditor$createDrawableAdapter$1(EasternArtCStyleEditor easternArtCStyleEditor, List list) {
        super(list);
        this.this$0 = easternArtCStyleEditor;
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public int itemLayoutId() {
        return R.layout.kg_layout_drawable_selector_item_eastern_c;
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public void onBind(View view, int i) {
        List list;
        String string;
        MiuiEasternArtCPreviewView miuiEasternArtCPreviewView;
        int dimensionPixelSize;
        List list2;
        super.onBind(view, i);
        if (view != null && (miuiEasternArtCPreviewView = (MiuiEasternArtCPreviewView) view.findViewById(R.id.eastern_c_style_preview_view)) != null) {
            EasternArtCStyleEditor easternArtCStyleEditor = this.this$0;
            DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
            if (!deviceUtil.isPad()) {
                Context context = miuiEasternArtCPreviewView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (!deviceUtil.isFoldLargeScreen(context)) {
                    Context context2 = miuiEasternArtCPreviewView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    dimensionPixelSize = deviceUtil.currentDisplaySize(context2).width();
                    ViewGroup.LayoutParams layoutParams = miuiEasternArtCPreviewView.getLayoutParams();
                    int dimensionPixelSize2 = dimensionPixelSize - (miuiEasternArtCPreviewView.getResources().getDimensionPixelSize(R.dimen.kg_eastern_c_style1_frame_extra_padding) * 3);
                    list2 = EasternArtCStyleEditorKt.EASTERN_ART_C_STYLE_LIST;
                    layoutParams.width = dimensionPixelSize2 / list2.size();
                    miuiEasternArtCPreviewView.setStyle(((Number) getData().get(i)).intValue());
                    miuiEasternArtCPreviewView.setCalendar(easternArtCStyleEditor.getMiuiXCalendar());
                    miuiEasternArtCPreviewView.updateTimeView();
                    ViewUtil viewUtil = ViewUtil.INSTANCE;
                    Context context3 = miuiEasternArtCPreviewView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    miuiEasternArtCPreviewView.setClockDarkMode(viewUtil.getDarkMode(context3));
                    miuiEasternArtCPreviewView.setImportantForAccessibility(4);
                }
            }
            dimensionPixelSize = miuiEasternArtCPreviewView.getResources().getDimensionPixelSize(R.dimen.kg_bottom_sheet_width);
            ViewGroup.LayoutParams layoutParams2 = miuiEasternArtCPreviewView.getLayoutParams();
            int dimensionPixelSize22 = dimensionPixelSize - (miuiEasternArtCPreviewView.getResources().getDimensionPixelSize(R.dimen.kg_eastern_c_style1_frame_extra_padding) * 3);
            list2 = EasternArtCStyleEditorKt.EASTERN_ART_C_STYLE_LIST;
            layoutParams2.width = dimensionPixelSize22 / list2.size();
            miuiEasternArtCPreviewView.setStyle(((Number) getData().get(i)).intValue());
            miuiEasternArtCPreviewView.setCalendar(easternArtCStyleEditor.getMiuiXCalendar());
            miuiEasternArtCPreviewView.updateTimeView();
            ViewUtil viewUtil2 = ViewUtil.INSTANCE;
            Context context32 = miuiEasternArtCPreviewView.getContext();
            Intrinsics.checkNotNullExpressionValue(context32, "getContext(...)");
            miuiEasternArtCPreviewView.setClockDarkMode(viewUtil2.getDarkMode(context32));
            miuiEasternArtCPreviewView.setImportantForAccessibility(4);
        }
        if (view != null) {
            FilterIconLayout filterIconLayout = view instanceof FilterIconLayout ? (FilterIconLayout) view : null;
            if (filterIconLayout != null) {
                filterIconLayout.setRadius(view.getContext().getResources().getDimensionPixelSize(R.dimen.kg_eastern_c_style1_clock_font_select_radius));
            }
            Context context4 = view.getContext();
            list = EasternArtCStyleEditorKt.EASTERN_ART_C_STYLE_NAME;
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
        list = EasternArtCStyleEditorKt.EASTERN_ART_C_STYLE_LIST;
        editCallback.onEdited(190, list.get(i));
        final PopupLayerView popupLayerView = this.this$0.popupLayerView();
        popupLayerView.post(new Runnable() { // from class: com.miui.keyguard.editor.edit.style.EasternArtCStyleEditor$createDrawableAdapter$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                popupLayerView.updateLayout(null);
            }
        });
    }
}
