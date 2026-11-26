package com.miui.keyguard.editor.history;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.keyguard.editor.utils.DeviceUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GridSpaceItemDecoration.kt */
@Metadata
/* loaded from: classes2.dex */
public final class GridSpaceItemDecoration extends RecyclerView.ItemDecoration {
    public final boolean includeEdge;
    public final int spacing;
    public final int spanCount;

    public GridSpaceItemDecoration(int i, int i2, boolean z) {
        this.spanCount = i;
        this.spacing = i2;
        this.includeEdge = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition < 0) {
            childAdapterPosition = 0;
        }
        int i = this.spanCount;
        int i2 = childAdapterPosition % i;
        if (this.includeEdge) {
            int i3 = this.spacing;
            int i4 = i3 - ((i2 * i3) / i);
            int i5 = ((i2 + 1) * i3) / i;
            DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            outRect.left = deviceUtil.isRtl(context) ? i5 : i4;
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (!deviceUtil.isRtl(context2)) {
                i4 = i5;
            }
            outRect.right = i4;
            if (childAdapterPosition < this.spanCount) {
                outRect.top = this.spacing;
            }
            outRect.bottom = this.spacing;
            return;
        }
        int i6 = this.spacing;
        int i7 = (i2 * i6) / i;
        int i8 = i6 - (((i2 + 1) * i6) / i);
        DeviceUtil deviceUtil2 = DeviceUtil.INSTANCE;
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        outRect.left = deviceUtil2.isRtl(context3) ? i8 : i7;
        Context context4 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        if (!deviceUtil2.isRtl(context4)) {
            i7 = i8;
        }
        outRect.right = i7;
        if (childAdapterPosition >= this.spanCount) {
            outRect.top = this.spacing;
        }
    }
}
