package com.miui.keyguard.editor.edit.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.view.StyleSelectorAdapter;
import com.miui.keyguard.editor.utils.DeviceUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlignSelectAdapter.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AlignSelectAdapter extends StyleSelectorAdapter<Integer> {
    /* javac needs a non-synthetic RecyclerView.Adapter bridge; the one
       in StyleSelectorAdapter is ACC_SYNTHETIC. */
    @Override
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder holder, int position) {
        onBindViewHolder((StyleSelectorAdapter.ItemViewHolder) holder, position);
    }

    public final int alignStyle;
    public final int containerWidth;
    public final Context context;
    public final EditCallback editCallback;
    public final boolean isRtl;
    public static final Companion Companion = new Companion(null);
    public static final List ALIGN_DRAWABLE_LIST = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.kg_ic_align_top_left), Integer.valueOf(R.drawable.kg_ic_align_top_right), Integer.valueOf(R.drawable.kg_ic_align_left), Integer.valueOf(R.drawable.kg_ic_align_center), Integer.valueOf(R.drawable.kg_ic_align_right), Integer.valueOf(R.drawable.kg_ic_align_edge)});
    public static final List ALIGN_STYLE_LIST = CollectionsKt.listOf((Object[]) new Integer[]{101, 102, 103, 104, 105, 106});
    public static final List ALIGN_STYLE_LIST_RTL = CollectionsKt.listOf((Object[]) new Integer[]{102, 101, 105, 104, 103, 106});
    public static final List ALIGN_TEXT_LIST_NAMES = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.kg_magazine_b_signature_type_vertical_row_to_left), Integer.valueOf(R.string.kg_magazine_b_signature_type_vertical_row_to_right), Integer.valueOf(R.string.kg_magazine_b_signature_type_horizontal_row_left), Integer.valueOf(R.string.kg_magazine_b_signature_type_horizontal_row_centered), Integer.valueOf(R.string.kg_magazine_b_signature_type_horizontal_row_right), Integer.valueOf(R.string.kg_magazine_b_signature_type_ends_horizontal_row_aligned)});

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public int itemLayoutId() {
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlignSelectAdapter(Context context, EditCallback editCallback, int i) {
        super(ALIGN_DRAWABLE_LIST);
        int width;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        this.context = context;
        this.editCallback = editCallback;
        this.alignStyle = i;
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        boolean isRtl = deviceUtil.isRtl(context);
        this.isRtl = isRtl;
        setSelectedIndex((isRtl ? ALIGN_STYLE_LIST_RTL : ALIGN_STYLE_LIST).indexOf(Integer.valueOf(i)));
        if (deviceUtil.isPhone() || deviceUtil.isFoldSmallScreen(context)) {
            width = deviceUtil.currentDisplaySize(context).width();
        } else {
            width = context.getResources().getDimensionPixelSize(R.dimen.kg_editor_container_pad_width);
        }
        this.containerWidth = width;
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public StyleSelectorAdapter.ItemViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.kg_layout_drawable_selector_item_align, parent, false);
        Intrinsics.checkNotNull(inflate);
        return new StyleSelectorAdapter.ItemViewHolder(inflate);
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public void onBind(View view, int i) {
        if (view == null) {
            return;
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.align_image);
        imageView.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.kg_background_align_select_view));
        Drawable drawable = ContextCompat.getDrawable(imageView.getContext(), ((Number) getData().get(i)).intValue());
        if (drawable != null) {
            drawable.setLayoutDirection(1);
            drawable.setAutoMirrored(true);
        } else {
            drawable = null;
        }
        imageView.setImageDrawable(drawable);
        imageView.setContentDescription(view.getContext().getString(((Number) ALIGN_TEXT_LIST_NAMES.get(i)).intValue()));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (this.alignStyle == 106) {
            this.editCallback.onEdited(61, Integer.valueOf(selectedData()));
        }
        setItemWidth(view);
        super.onBind(view, i);
    }

    @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
    public void onItemSelect(View view, int i) {
        super.onItemSelect(view, i);
        this.editCallback.onEdited(61, Integer.valueOf(selectedData()));
    }

    public final int selectedData() {
        return ((Number) (this.isRtl ? ALIGN_STYLE_LIST_RTL : ALIGN_STYLE_LIST).get(getSelectedIndex())).intValue();
    }

    public final void setItemWidth(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = (this.containerWidth - (this.context.getResources().getDimensionPixelSize(R.dimen.kg_editor_first_and_last_item_offset) * 2)) / ALIGN_STYLE_LIST.size();
    }

    /* compiled from: AlignSelectAdapter.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
