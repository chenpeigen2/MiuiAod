package com.miui.keyguard.editor.viewmodel;

import android.util.Log;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* compiled from: EditorActivityViewModel.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ApplyStatusManager {
    public static final ApplyStatusManager INSTANCE = new ApplyStatusManager();
    public static volatile int status;

    public final synchronized void updateStatus(int i) {
        if (!ArraysKt.contains(new Integer[]{0, 1, 2}, Integer.valueOf(i))) {
            Log.w("EditorActivityViewModel", "Invalid status value: " + i);
            return;
        }
        Log.d("EditorActivityViewModel", "updateStatus: status=" + i);
        status = i;
    }

    public final synchronized int getStatus() {
        return status;
    }

    public final boolean isApplying() {
        return getStatus() == 1;
    }
}
