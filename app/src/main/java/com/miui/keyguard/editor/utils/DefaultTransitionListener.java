package com.miui.keyguard.editor.utils;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import miuix.animation.listener.TransitionListener;

/* compiled from: Animator.kt */
@Metadata
/* loaded from: classes2.dex */
public class DefaultTransitionListener extends TransitionListener {
    public final Function0 callback;

    public DefaultTransitionListener(Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    @Override // miuix.animation.listener.TransitionListener
    public void onComplete(Object obj) {
        super.onComplete(obj);
        this.callback.invoke();
    }

    @Override // miuix.animation.listener.TransitionListener
    public void onCancel(Object obj) {
        super.onCancel(obj);
        this.callback.invoke();
    }
}
