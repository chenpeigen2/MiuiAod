package com.miui.keyguard.editor.utils;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Animator.kt */
@Metadata
/* loaded from: classes2.dex */
public final class UpdateTransitionListener extends DefaultTransitionListener {
    public final Function0 callback;
    public final Function2 updateCallback;

    public /* synthetic */ UpdateTransitionListener(Function0 function0, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i & 2) != 0 ? null : function2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateTransitionListener(Function0 callback, Function2 function2) {
        super(callback);
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.updateCallback = function2;
    }

    @Override // miuix.animation.listener.TransitionListener
    public void onUpdate(Object obj, Collection collection) {
        super.onUpdate(obj, collection);
        Function2 function2 = this.updateCallback;
        if (function2 != null) {
            function2.invoke(obj, collection);
        }
    }
}
