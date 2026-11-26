package com.miui.keyguard.editor.edit.view.decoration;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseItemDecoration.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class BaseItemDecoration extends RecyclerView.ItemDecoration {
    public abstract void setItemOffsets(View view, RecyclerView recyclerView, Rect rect, RecyclerView.LayoutManager layoutManager, int i, int i2, Resources resources);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if (layoutManager == null) {
            return;
        }
        int itemCount = layoutManager.getItemCount();
        int position = layoutManager.getPosition(view);
        Resources resources = view.getResources();
        Intrinsics.checkNotNull(resources);
        setItemOffsets(view, parent, outRect, layoutManager, position, itemCount, resources);
    }

    public final void setItemOffsetsInternal(Rect outRect, int i, int i2, int i3, int i4, Resources resources) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(resources, "resources");
        if (resources.getConfiguration().getLayoutDirection() == 1) {
            outRect.set(i3, i2, i, i4);
        } else {
            outRect.set(i, i2, i3, i4);
        }
    }
}
