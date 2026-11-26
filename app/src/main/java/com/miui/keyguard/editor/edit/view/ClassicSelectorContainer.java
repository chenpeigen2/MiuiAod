package com.miui.keyguard.editor.edit.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.miui.keyguard.editor.R;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ClassicSelectorContainer.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ClassicSelectorContainer extends FrameLayout {
    public final int containerMaxHeight;
    public final int containerMinHeight;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ClassicSelectorContainer(@NotNull Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ClassicSelectorContainer(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ClassicSelectorContainer(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ClassicSelectorContainer);
        this.containerMaxHeight = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.ClassicSelectorContainer_containerMaxHeight, 0);
        this.containerMinHeight = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.ClassicSelectorContainer_containerMinHeight, 0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (getChildCount() > 1) {
            throw new IllegalArgumentException("only one child !!!");
        }
        if ((this.containerMaxHeight == 0 && this.containerMinHeight == 0) || getChildCount() == 0) {
            super.onMeasure(i, i2);
            return;
        }
        View childAt = getChildAt(0);
        childAt.measure(i, View.MeasureSpec.makeMeasureSpec(this.containerMaxHeight, Integer.MIN_VALUE));
        setMeasuredDimension(childAt.getMeasuredWidth(), Math.max(childAt.getMeasuredHeight(), this.containerMinHeight));
    }
}
