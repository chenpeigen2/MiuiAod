package com.miui.keyguard.editor.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.ContextCompat;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GestureSlideUpHelper.kt */
@Metadata
/* loaded from: classes2.dex */
public final class GestureSlideUpHelper extends BroadcastReceiver {
    public static final Companion Companion = new Companion(null);
    public static ArrayDeque gestureSlideUpCallbackStack;
    public static boolean isReceiverReady;

    /* compiled from: GestureSlideUpHelper.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public final void register(Context context, GestureSlideUpCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!isReceiverReady) {
            ArrayDeque arrayDeque = gestureSlideUpCallbackStack;
            if (arrayDeque != null) {
                arrayDeque.clear();
            }
            gestureSlideUpCallbackStack = new ArrayDeque();
            try {
                ContextCompat.registerReceiver(context, this, new IntentFilter("com.miui.home.fullScreenGesture.actionUp"), 2);
                isReceiverReady = true;
                Unit unit = Unit.INSTANCE;
            } catch (Exception e) {
                Log.e("GestureSlideUpHelper", "register: " + e);
            }
        }
        addCallback(callback);
    }

    public final void unregister(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isReceiverReady || hasAvailableCallback()) {
            return;
        }
        try {
            try {
                context.unregisterReceiver(this);
                isReceiverReady = false;
                ArrayDeque arrayDeque = gestureSlideUpCallbackStack;
                if (arrayDeque != null) {
                    arrayDeque.clear();
                }
                gestureSlideUpCallbackStack = null;
            } catch (Exception e) {
                Log.e("GestureSlideUpHelper", "unregister: " + e);
                isReceiverReady = false;
                ArrayDeque arrayDeque2 = gestureSlideUpCallbackStack;
                if (arrayDeque2 != null) {
                    arrayDeque2.clear();
                }
                gestureSlideUpCallbackStack = null;
            }
        } catch (Throwable th) {
            isReceiverReady = false;
            ArrayDeque arrayDeque3 = gestureSlideUpCallbackStack;
            if (arrayDeque3 != null) {
                arrayDeque3.clear();
            }
            gestureSlideUpCallbackStack = null;
            throw th;
        }
    }

    public final boolean hasAvailableCallback() {
        WeakReference weakReference;
        while (true) {
            if (gestureSlideUpCallbackStack == null || !(!gestureSlideUpCallbackStack.isEmpty())) {
                break;
            }
            ArrayDeque arrayDeque = gestureSlideUpCallbackStack;
            GestureSlideUpCallback gestureSlideUpCallback = (arrayDeque == null || (weakReference = (WeakReference) arrayDeque.firstOrNull()) == null) ? null : (GestureSlideUpCallback) weakReference.get();
            if (gestureSlideUpCallback != null && gestureSlideUpCallback.isAvailable()) {
                return true;
            }
            ArrayDeque arrayDeque2 = gestureSlideUpCallbackStack;
            if (arrayDeque2 != null) {
            }
        }
        return false;
    }

    public final void addCallback(GestureSlideUpCallback gestureSlideUpCallback) {
        ArrayDeque arrayDeque = gestureSlideUpCallbackStack;
        Log.d("GestureSlideUpHelper", "addCallback: callback=" + gestureSlideUpCallback + " size=" + (arrayDeque != null ? Integer.valueOf(arrayDeque.size()) : null));
        ArrayDeque arrayDeque2 = gestureSlideUpCallbackStack;
        if (arrayDeque2 != null) {
            arrayDeque2.addFirst(new WeakReference(gestureSlideUpCallback));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x002e, code lost:
    
        r1 = null;
     */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceive(Context context, Intent intent) {
        WeakReference weakReference;
        GestureSlideUpCallback gestureSlideUpCallback;
        GestureSlideUpCallback gestureSlideUpCallback2;
        if (intent == null || !TextUtils.equals("com.miui.home.fullScreenGesture.actionUp", intent.getAction())) {
            return;
        }
        int intExtra = intent.getIntExtra("actionUpSpeedAndDirection", -1);
        if (intExtra != 5 && intExtra != 10) {
            return;
        }
        ArrayDeque arrayDeque = gestureSlideUpCallbackStack;
        if (arrayDeque != null) {
            weakReference = (WeakReference) arrayDeque.firstOrNull();
            while (true) {
                if (gestureSlideUpCallbackStack == null || !(!gestureSlideUpCallbackStack.isEmpty()) || weakReference == null || (gestureSlideUpCallback2 = (GestureSlideUpCallback) weakReference.get()) == null || gestureSlideUpCallback2.isAvailable()) {
                    break;
                }
                ArrayDeque arrayDeque2 = gestureSlideUpCallbackStack;
                if (arrayDeque2 != null) {
                }
                ArrayDeque arrayDeque3 = gestureSlideUpCallbackStack;
                if (arrayDeque3 != null) {
                    weakReference = (WeakReference) arrayDeque3.firstOrNull();
                }
            }
            Log.d("GestureSlideUpHelper", "peekCallback=" + weakReference);
            if (weakReference == null || (gestureSlideUpCallback = (GestureSlideUpCallback) weakReference.get()) == null) {
                return;
            }
            gestureSlideUpCallback.onGestureSlideUp();
            return;
        }
        weakReference = null;
    }
}
