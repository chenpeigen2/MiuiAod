package com.miui.aod;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.util.Log;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.miui.keyguard.editor.utils.ProcessKillScheduler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeCycleObserver.kt */
@Metadata
/* loaded from: classes.dex */
public final class LifeCycleObserver implements DefaultLifecycleObserver {
    public static final LifeCycleObserver INSTANCE = new LifeCycleObserver();
    public static String TAG = "AODLifeCycleObserver";
    public static final ProcessKillScheduler killScheduler = new ProcessKillScheduler("AODLifeCycleObserver", 60000L, new Function0() { // from class: com.miui.aod.LifeCycleObserver$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return Boolean.TRUE;
        }
    }, new Function0() { // from class: com.miui.aod.LifeCycleObserver$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return Unit.INSTANCE;
        }
    });
    public static int sActivityVisibilityCount;
    public static int sReceiverCount;

    private LifeCycleObserver() {
    }

    public final ProcessKillScheduler getKillScheduler() {
        return killScheduler;
    }

    public final boolean isFrontState() {
        return sActivityVisibilityCount > 0 || sReceiverCount > 0;
    }

    public final boolean isActivity(LifecycleOwner lifecycleOwner) {
        return lifecycleOwner instanceof Activity;
    }

    public final boolean isReceiver(LifecycleOwner lifecycleOwner) {
        return lifecycleOwner instanceof BroadcastReceiver;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (isActivity(owner)) {
            sActivityVisibilityCount++;
        } else if (isReceiver(owner)) {
            sReceiverCount++;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (isActivity(owner) || isFrontState()) {
            killScheduler.cancel();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (isActivity(owner)) {
            sActivityVisibilityCount--;
        } else if (isReceiver(owner)) {
            sReceiverCount--;
        }
        if (isFrontState()) {
            return;
        }
        Log.i(TAG, "onStopped: killing settings process after 1 minute");
        killScheduler.schedule();
    }
}
