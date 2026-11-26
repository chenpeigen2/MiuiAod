package com.miui.keyguard.editor.edit.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.utils.ViewUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseStyleSelectorView.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class BaseStyleSelectorView<T> extends LinearLayout {
    public final Lazy itemList$delegate;
    public final TextView label;
    public boolean labelVisible;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public BaseStyleSelectorView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public abstract androidx.recyclerview.widget.RecyclerView createItemList();

    public /* synthetic */ BaseStyleSelectorView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseStyleSelectorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.itemList$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.edit.view.BaseStyleSelectorView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                androidx.recyclerview.widget.RecyclerView createItemList;
                createItemList = BaseStyleSelectorView.this.createItemList();
                return createItemList;
            }
        });
        TextView textView = new TextView(context);
        textView.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        Resources resources = textView.getResources();
        int i = R.dimen.kg_editor_container_padding;
        layoutParams.leftMargin = resources.getDimensionPixelSize(i);
        layoutParams.rightMargin = textView.getResources().getDimensionPixelSize(i);
        textView.setLayoutParams(layoutParams);
        textView.setTextAppearance(R.style.KgEditorLabelTextStyle);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextDirection(5);
        this.label = textView;
        this.labelVisible = true;
        setOrientation(1);
        addView(textView);
        addView(getItemList());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.StyleSelectorView);
        this.labelVisible = obtainStyledAttributes.getBoolean(R.styleable.StyleSelectorView_labelVisible, true);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.StyleSelectorView_labelMarginBottom, 0);
        int i2 = obtainStyledAttributes.getInt(R.styleable.StyleSelectorView_layoutManagerType, 0);
        int i3 = obtainStyledAttributes.getInt(R.styleable.StyleSelectorView_layoutManagerOrientation, i2 == 0 ? 0 : 1);
        int integer = obtainStyledAttributes.getInteger(R.styleable.StyleSelectorView_gridLayoutManagerSpanCount, 1);
        obtainStyledAttributes.recycle();
        if (i2 == 0) {
            androidx.recyclerview.widget.RecyclerView itemList = getItemList();
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(i3);
            itemList.setLayoutManager(linearLayoutManager);
        } else {
            androidx.recyclerview.widget.RecyclerView itemList2 = getItemList();
            GridLayoutManager gridLayoutManager = new GridLayoutManager(context, integer);
            gridLayoutManager.setOrientation(i3);
            itemList2.setLayoutManager(gridLayoutManager);
        }
        if (this.labelVisible) {
            textView.setVisibility(0);
            ViewUtil.INSTANCE.setViewMarginBottom(textView, dimensionPixelOffset);
        } else {
            textView.setVisibility(8);
        }
    }

    @NotNull
    public final androidx.recyclerview.widget.RecyclerView getItemList() {
        return (androidx.recyclerview.widget.RecyclerView) this.itemList$delegate.getValue();
    }

    public final int setGridLayoutManagerSpanSizeLookup(GridLayoutManager.SpanSizeLookup spanSizeLookup) {
        if (!(getItemList().getLayoutManager() instanceof GridLayoutManager)) {
            return 0;
        }
        androidx.recyclerview.widget.RecyclerView.LayoutManager layoutManager = getItemList().getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
        gridLayoutManager.setSpanSizeLookup(spanSizeLookup);
        return gridLayoutManager.getSpanCount();
    }

    public final int getGridLayoutManagerSpanCount() {
        androidx.recyclerview.widget.RecyclerView.LayoutManager layoutManager = getItemList().getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager == null) {
            return 0;
        }
        return gridLayoutManager.getSpanCount();
    }

    public final void setLabel(@NotNull String labelStr) {
        Intrinsics.checkNotNullParameter(labelStr, "labelStr");
        this.label.setVisibility(0);
        this.label.setText(labelStr);
    }

    public final void setAdapter(@Nullable StyleSelectorAdapter<T> styleSelectorAdapter) {
        getItemList().setAdapter(styleSelectorAdapter);
    }

    public final void setItemViewCacheSize(int i) {
        getItemList().setItemViewCacheSize(i);
    }

    public final void scrollToPositionWithOffset(int i, int i2) {
        androidx.recyclerview.widget.RecyclerView.LayoutManager layoutManager = getItemList().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(i, i2);
        }
    }

    public final void setLabelMarginBottom(int i) {
        if (this.labelVisible) {
            ViewUtil.INSTANCE.setViewMarginBottom(this.label, i);
        }
    }

    public final void setLabelViewGone() {
        this.label.setVisibility(8);
    }
}
