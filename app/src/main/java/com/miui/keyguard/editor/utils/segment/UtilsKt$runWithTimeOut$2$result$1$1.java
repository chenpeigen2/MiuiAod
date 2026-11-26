package com.miui.keyguard.editor.utils.segment;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: Utils.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.utils.segment.UtilsKt$runWithTimeOut$2$result$1$1", f = "Utils.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class UtilsKt$runWithTimeOut$2$result$1$1 extends SuspendLambda implements Function2<Object, Continuation<Object>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public UtilsKt$runWithTimeOut$2$result$1$1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UtilsKt$runWithTimeOut$2$result$1$1 utilsKt$runWithTimeOut$2$result$1$1 = new UtilsKt$runWithTimeOut$2$result$1$1(continuation);
        utilsKt$runWithTimeOut$2$result$1$1.L$0 = obj;
        return utilsKt$runWithTimeOut$2$result$1$1;
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((Object) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(Object obj, Continuation continuation) {
        return ((UtilsKt$runWithTimeOut$2$result$1$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.L$0;
    }
}
