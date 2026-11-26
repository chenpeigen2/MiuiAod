package com.miui.keyguard.editor.edit.color;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.keyguard.editor.edit.view.decoration.BaseItemDecoration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ColorItemDecoration.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ColorItemDecoration extends BaseItemDecoration {
    public final int firstOrLastSpace = 0;
    public final int horizontalSpace = 0;
    public final int verticalSpace = 0;

    @Override // com.miui.keyguard.editor.edit.view.decoration.BaseItemDecoration
    public void setItemOffsets(View view, RecyclerView parent, Rect outRect, RecyclerView.LayoutManager layoutManager, int i, int i2, Resources resources) {
        int i3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(resources, "resources");
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            if (gridLayoutManager.getOrientation() != 0) {
                return;
            }
            int spanCount = gridLayoutManager.getSpanCount();
            int i4 = i / spanCount;
            int i5 = i % spanCount;
            if (i4 > 0) {
                i3 = this.horizontalSpace;
            } else {
                i3 = this.firstOrLastSpace;
            }
            setItemOffsetsInternal(outRect, i3, i5 > 0 ? this.verticalSpace : 0, i4 + 1 == i2 / spanCount ? this.firstOrLastSpace : 0, 0, resources);
        }
    }
}
