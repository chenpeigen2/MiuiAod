package com.miui.keyguard.editor.edit.base;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: CombineEditView.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.base.CombineEditView$init$2", f = "CombineEditView.kt", l = {276}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class CombineEditView$init$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ CombineEditView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineEditView$init$2(CombineEditView combineEditView, Continuation continuation) {
        super(2, continuation);
        this.this$0 = combineEditView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CombineEditView$init$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CombineEditView$init$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(400L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.loadingTimeStamp = System.currentTimeMillis();
        BaseTemplateView lockTemplateView = this.this$0.getLockTemplateView();
        if (lockTemplateView != null) {
            lockTemplateView.showLoading();
        }
        HomeTemplateView homeTemplateView = this.this$0.getHomeTemplateView();
        if (homeTemplateView != null) {
            homeTemplateView.showLoading();
        }
        return Unit.INSTANCE;
    }
}
