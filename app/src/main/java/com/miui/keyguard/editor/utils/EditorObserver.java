package com.miui.keyguard.editor.utils;

import android.app.Activity;
import android.util.Log;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: EditorObserver.kt */
@Metadata
/* loaded from: classes2.dex */
public final class EditorObserver {
    public final Activity activity;
    public boolean callFromKeyguard;
    public boolean shouldTryDismissKeyguardWhenStop;
    public Boolean startByEditor;

    public EditorObserver(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.shouldTryDismissKeyguardWhenStop = true;
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final void setShouldTryDismissKeyguardWhenStop(boolean z) {
        this.shouldTryDismissKeyguardWhenStop = z;
    }

    public final void onCreate(boolean z) {
        this.callFromKeyguard = z;
    }

    public final void onStartActivity() {
        Log.i("Keyguard-Editor-EditorObserver", "startActivityForResult " + this);
        this.startByEditor = Boolean.TRUE;
    }

    public final void onEditorStop() {
        Log.i("Keyguard-Editor-EditorObserver", "onActivityStop shouldTryDismissKg = " + this.shouldTryDismissKeyguardWhenStop);
        if (!this.shouldTryDismissKeyguardWhenStop || !this.callFromKeyguard || this.activity.isFinishing()) {
            this.shouldTryDismissKeyguardWhenStop = true;
            return;
        }
        Log.i("Keyguard-Editor-EditorObserver", "onActivityStop " + this);
        BuildersKt.launch(EditorActivityViewModel.Companion.getCoroutineScope(this.activity), null, null, new EditorObserver$onEditorStop$1(this, null));
    }

    public final void onEditorDestroy() {
        if (this.activity.isDestroyed()) {
            CoroutineScopeKt.cancel(EditorActivityViewModel.Companion.getCoroutineScope(this.activity), null);
        }
    }
}
