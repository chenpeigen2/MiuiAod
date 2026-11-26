package com.miui.keyguard.shortcuts.manager;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ShortcutOverlayManager.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.shortcuts.manager.ShortcutOverlayManager$shortcutObserver$1$onChange$1", f = "ShortcutOverlayManager.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class ShortcutOverlayManager$shortcutObserver$1$onChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ShortcutOverlayManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutOverlayManager$shortcutObserver$1$onChange$1(ShortcutOverlayManager shortcutOverlayManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shortcutOverlayManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ShortcutOverlayManager$shortcutObserver$1$onChange$1 shortcutOverlayManager$shortcutObserver$1$onChange$1 = new ShortcutOverlayManager$shortcutObserver$1$onChange$1(this.this$0, continuation);
        shortcutOverlayManager$shortcutObserver$1$onChange$1.L$0 = obj;
        return shortcutOverlayManager$shortcutObserver$1$onChange$1;
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ShortcutOverlayManager$shortcutObserver$1$onChange$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: ShortcutOverlayManager.kt */
    @Metadata
    @DebugMetadata(c = "com.miui.keyguard.shortcuts.manager.ShortcutOverlayManager$shortcutObserver$1$onChange$1$1", f = "ShortcutOverlayManager.kt", l = {44}, m = "invokeSuspend")
    /* renamed from: com.miui.keyguard.shortcuts.manager.ShortcutOverlayManager$shortcutObserver$1$onChange$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ ShortcutOverlayManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShortcutOverlayManager shortcutOverlayManager, Continuation continuation) {
            super(2, continuation);
            this.this$0 = shortcutOverlayManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public Object invoke(Object p0, Object p1) {
            return invoke((CoroutineScope) p0, (Continuation) p1);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShortcutOverlayManager shortcutOverlayManager = this.this$0;
                this.label = 1;
                if (shortcutOverlayManager.updateShortcutOverlayFromRemote(true, false, this) == coroutine_suspended) {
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            BuildersKt.launch(coroutineScope, null, null, new AnonymousClass1(this.this$0, null));
            BuildersKt.launch(coroutineScope, null, null, new AnonymousClass2(this.this$0, null));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /* compiled from: ShortcutOverlayManager.kt */
    @Metadata
    @DebugMetadata(c = "com.miui.keyguard.shortcuts.manager.ShortcutOverlayManager$shortcutObserver$1$onChange$1$2", f = "ShortcutOverlayManager.kt", l = {47}, m = "invokeSuspend")
    /* renamed from: com.miui.keyguard.shortcuts.manager.ShortcutOverlayManager$shortcutObserver$1$onChange$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ ShortcutOverlayManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ShortcutOverlayManager shortcutOverlayManager, Continuation continuation) {
            super(2, continuation);
            this.this$0 = shortcutOverlayManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public Object invoke(Object p0, Object p1) {
            return invoke((CoroutineScope) p0, (Continuation) p1);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShortcutOverlayManager shortcutOverlayManager = this.this$0;
                this.label = 1;
                if (shortcutOverlayManager.updateShortcutOverlayFromRemote(false, false, this) == coroutine_suspended) {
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
}
