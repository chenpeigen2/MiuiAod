package com.miui.keyguard.editor.edit.view.decoration;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlignItemDecoration.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AlignItemDecoration extends BaseItemDecoration {
    public final int firstAndLastItemOffset = 0;
    public final Integer otherItemOffset = null;

    @Override // com.miui.keyguard.editor.edit.view.decoration.BaseItemDecoration
    public void setItemOffsets(View view, RecyclerView parent, Rect outRect, RecyclerView.LayoutManager layoutManager, int i, int i2, Resources resources) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Integer num = this.otherItemOffset;
        int dimensionPixelOffset = num != null ? resources.getDimensionPixelOffset(num.intValue()) : 0;
        if (i != 0 && i == i2 - 1) {
            dimensionPixelOffset = resources.getDimensionPixelOffset(this.firstAndLastItemOffset);
        }
        setItemOffsetsInternal(outRect, 0, 0, dimensionPixelOffset, 0, resources);
    }
}
