package com.miui.keyguard.editor.settings.data;

import com.miui.keyguard.editor.homepage.bean.TemplateItemBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: CurrentTemplateDataSource.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.settings.data.CurrentTemplateDataSource$getCurrentTemplateFlow$3", f = "CurrentTemplateDataSource.kt", l = {34}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class CurrentTemplateDataSource$getCurrentTemplateFlow$3 extends SuspendLambda implements Function2<FlowCollector<? super TemplateItemBean>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public CurrentTemplateDataSource$getCurrentTemplateFlow$3(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CurrentTemplateDataSource$getCurrentTemplateFlow$3 currentTemplateDataSource$getCurrentTemplateFlow$3 = new CurrentTemplateDataSource$getCurrentTemplateFlow$3(continuation);
        currentTemplateDataSource$getCurrentTemplateFlow$3.L$0 = obj;
        return currentTemplateDataSource$getCurrentTemplateFlow$3;
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((FlowCollector) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(FlowCollector flowCollector, Continuation continuation) {
        return ((CurrentTemplateDataSource$getCurrentTemplateFlow$3) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            this.label = 1;
            if (flowCollector.emit(null, this) == coroutine_suspended) {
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
