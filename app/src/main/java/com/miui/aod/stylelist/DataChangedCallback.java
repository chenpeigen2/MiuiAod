package com.miui.aod.stylelist;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataChangedCallback.kt */
@Metadata
/* loaded from: classes.dex */
public final class DataChangedCallback {
    public final WeakReference weakAdapter;

    public DataChangedCallback(RecyclerView.Adapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.weakAdapter = new WeakReference(adapter);
    }

    public final void onDataChanged(int i, boolean z) {
        RecyclerView.Adapter adapter;
        RecyclerView.Adapter adapter2 = (RecyclerView.Adapter) this.weakAdapter.get();
        if (adapter2 != null) {
            adapter2.notifyItemChanged(i, Boolean.TRUE);
        }
        if (z && (adapter = (RecyclerView.Adapter) this.weakAdapter.get()) != null) {
            adapter.notifyItemChanged(i, 1);
        }
        RecyclerView.Adapter adapter3 = (RecyclerView.Adapter) this.weakAdapter.get();
        if (adapter3 != null) {
            adapter3.notifyItemChanged(i, 2);
        }
    }
}
