package com.miui.keyguard.shortcuts.manager;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ShortcutOverlayManager.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.shortcuts.manager.ShortcutOverlayManager$attachShortcut$1", f = "ShortcutOverlayManager.kt", l = {103}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class ShortcutOverlayManager$attachShortcut$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.BooleanRef $forceNotify;
    public final /* synthetic */ boolean $isLeft;
    public int label;
    public final /* synthetic */ ShortcutOverlayManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutOverlayManager$attachShortcut$1(ShortcutOverlayManager shortcutOverlayManager, boolean z, Ref.BooleanRef booleanRef, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shortcutOverlayManager;
        this.$isLeft = z;
        this.$forceNotify = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShortcutOverlayManager$attachShortcut$1(this.this$0, this.$isLeft, this.$forceNotify, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ShortcutOverlayManager$attachShortcut$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateShortcutOverlayFromRemote;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ShortcutOverlayManager shortcutOverlayManager = this.this$0;
            boolean z = this.$isLeft;
            boolean z2 = this.$forceNotify.element;
            this.label = 1;
            updateShortcutOverlayFromRemote = shortcutOverlayManager.updateShortcutOverlayFromRemote(z, z2, this);
            if (updateShortcutOverlayFromRemote == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
