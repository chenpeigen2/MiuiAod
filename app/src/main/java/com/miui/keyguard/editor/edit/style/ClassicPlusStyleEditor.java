package com.miui.keyguard.editor.edit.style;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.clock.classic.ClassicPlusClockPreviewView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.view.StyleSelectorAdapter;
import com.miui.keyguard.editor.utils.ViewUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ClassicPlusStyleEditor.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class ClassicPlusStyleEditor extends ViewStyleEditor {
    public ClassicPlusStyleEditor() { super(0, null, null, false, null); }
    public int currentFontStyle;

    @Override // com.miui.keyguard.editor.edit.style.ViewStyleEditor
    public StyleSelectorAdapter createDrawableAdapter(int i) {
        final List list;
        List list2;
        super.createDrawableAdapter(i);
        list = ClassicPlusStyleEditorKt.CLOCK_STYLES;
        StyleSelectorAdapter<Integer> styleSelectorAdapter = new StyleSelectorAdapter<Integer>(list) {
            @Override
            public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder holder, int position) {
                onBindViewHolder((StyleSelectorAdapter.ItemViewHolder) holder, position);
            } // from class: com.miui.keyguard.editor.edit.style.ClassicPlusStyleEditor$createDrawableAdapter$1
            @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
            public int itemLayoutId() {
                return R.layout.kg_layout_drawable_selector_item_classic_plus;
            }

            @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
            public void onBind(View view, int i2) {
                ClassicPlusClockPreviewView classicPlusClockPreviewView;
                int i3;
                List list3;
                super.onBind(view, i2);
                if (view == null || (classicPlusClockPreviewView = (ClassicPlusClockPreviewView) view.findViewById(R.id.classic_plus_style_preview_view)) == null) {
                    return;
                }
                ClassicPlusStyleEditor classicPlusStyleEditor = ClassicPlusStyleEditor.this;
                i3 = classicPlusStyleEditor.currentFontStyle;
                classicPlusClockPreviewView.setFontStyle(i3);
                classicPlusClockPreviewView.setStyle(((Number) getData().get(i2)).intValue());
                classicPlusClockPreviewView.setCalendar(classicPlusStyleEditor.getMiuiXCalendar());
                classicPlusClockPreviewView.updateTimeView();
                ViewUtil viewUtil = ViewUtil.INSTANCE;
                Context context = classicPlusClockPreviewView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                classicPlusClockPreviewView.setClockDarkMode(viewUtil.getDarkMode(context));
                Context context2 = classicPlusClockPreviewView.getContext();
                list3 = ClassicPlusStyleEditorKt.CLOCK_STYLES_NAME;
                classicPlusClockPreviewView.setContentDescription(context2.getString(((Number) list3.get(i2)).intValue()));
            }

            @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
            public void onItemSelect(View view, int i2) {
                EditCallback editCallback;
                List list3;
                super.onItemSelect(view, i2);
                editCallback = ClassicPlusStyleEditor.this.getEditCallback();
                list3 = ClassicPlusStyleEditorKt.CLOCK_STYLES;
                editCallback.onEdited(110, list3.get(i2));
            }
        };
        list2 = ClassicPlusStyleEditorKt.CLOCK_STYLES;
        styleSelectorAdapter.setSelectedIndex(list2.indexOf(Integer.valueOf(i)));
        return styleSelectorAdapter;
    }

    @Override // com.miui.keyguard.editor.edit.style.ViewStyleEditor
    public RecyclerView.LayoutManager getLayoutManager() {
        List list;
        Context context = getContext();
        list = ClassicPlusStyleEditorKt.CLOCK_STYLES;
        return new GridLayoutManager(context, list.size());
    }

    @Override // com.miui.keyguard.editor.edit.style.ViewStyleEditor, com.miui.keyguard.editor.edit.style.RealtimeStyleEditor
    public void onTimeUpdate() {
        super.onTimeUpdate();
        StyleSelectorAdapter drawableAdapter = getDrawableAdapter();
        if (drawableAdapter != null) {
            drawableAdapter.notifyDataSetChanged();
        }
    }

    public void updateClockStyle(int i) {
        this.currentFontStyle = i;
        StyleSelectorAdapter drawableAdapter = getDrawableAdapter();
        if (drawableAdapter != null) {
            drawableAdapter.notifyDataSetChanged();
        }
    }
}
