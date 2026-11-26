package com.miui.keyguard.editor.settings.data;

import android.util.Log;
import com.miui.keyguard.editor.homepage.bean.TemplateItemBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: CurrentTemplateDataSource.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.settings.data.CurrentTemplateDataSource$getCurrentTemplateFlow$2", f = "CurrentTemplateDataSource.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class CurrentTemplateDataSource$getCurrentTemplateFlow$2 extends SuspendLambda implements Function3<FlowCollector<? super TemplateItemBean>, Throwable, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public CurrentTemplateDataSource$getCurrentTemplateFlow$2(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3

    public Object invoke(Object p0, Object p1, Object p2) {
        return invokeSpecialised((FlowCollector) p0, (Throwable) p1, (Continuation) p2);
    }
    public final Object invokeSpecialised(FlowCollector flowCollector, Throwable th, Continuation continuation) {
        CurrentTemplateDataSource$getCurrentTemplateFlow$2 currentTemplateDataSource$getCurrentTemplateFlow$2 = new CurrentTemplateDataSource$getCurrentTemplateFlow$2(continuation);
        currentTemplateDataSource$getCurrentTemplateFlow$2.L$0 = th;
        return currentTemplateDataSource$getCurrentTemplateFlow$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Log.e("CurrentTemplateDataSource", "currentTemplateTask error: " + ((Throwable) this.L$0));
        return Unit.INSTANCE;
    }
}
