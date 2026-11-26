package com.miui.keyguard.editor.base;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.Log;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActivityUIAdapter.kt */
@Metadata
/* loaded from: classes2.dex */
public final class EditorDisplayListener implements DisplayManager.DisplayListener {
    public final WeakReference weakContext;

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i) {
    }

    public EditorDisplayListener(WeakReference weakContext) {
        Intrinsics.checkNotNullParameter(weakContext, "weakContext");
        this.weakContext = weakContext;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int i) {
        Log.d("ActivityUIAdapter", "onDisplayChanged: displayId=" + i);
        ActivityUIAdapter.Companion.correctActivityResource((Context) this.weakContext.get());
    }
}
