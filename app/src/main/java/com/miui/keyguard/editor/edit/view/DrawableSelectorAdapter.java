package com.miui.keyguard.editor.edit.view;

import android.view.View;
import android.widget.ImageView;
import com.miui.keyguard.editor.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DrawableSelectorAdapter.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class DrawableSelectorAdapter extends StyleSelectorAdapter<Integer> {
    public void onBindDrawable(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawableSelectorAdapter(List data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* Kotlin-generated bridge is ACC_SYNTHETIC so javac does not treat it as
       implementing RecyclerView.Adapter.onBindViewHolder(VH,int); provide an
       explicit non-synthetic override so concrete subclasses compile. */
    @Override
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder holder, int position) {
        onBindViewHolder((StyleSelectorAdapter.ItemViewHolder) holder, position);
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public int itemLayoutId() {
        return R.layout.kg_layout_drawable_selector_item;
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public void onBind(View view, int i) {
        super.onBind(view, i);
        if (view == null) {
            return;
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.drawable_selector_item_icon);
        imageView.setImageResource(((Number) getData().get(i)).intValue());
        Intrinsics.checkNotNull(imageView);
        onBindDrawable(imageView);
        imageView.setContentDescription(view.getContext().getString(R.string.kg_typesetting_string) + (i + 1));
    }
}
