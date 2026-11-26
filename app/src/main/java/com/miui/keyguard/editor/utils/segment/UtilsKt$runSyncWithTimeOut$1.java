package com.miui.keyguard.editor.utils.segment;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: Utils.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.utils.segment.UtilsKt$runSyncWithTimeOut$1", f = "Utils.kt", l = {53}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class UtilsKt$runSyncWithTimeOut$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {
    public final /* synthetic */ Function1 $b;
    public final /* synthetic */ Object $defaultValue;
    public final /* synthetic */ CoroutineDispatcher $dispatcher;
    public final /* synthetic */ long $timeOut;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtilsKt$runSyncWithTimeOut$1(CoroutineDispatcher coroutineDispatcher, long j, Object obj, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$dispatcher = coroutineDispatcher;
        this.$timeOut = j;
        this.$defaultValue = obj;
        this.$b = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UtilsKt$runSyncWithTimeOut$1(this.$dispatcher, this.$timeOut, this.$defaultValue, this.$b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((UtilsKt$runSyncWithTimeOut$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        CoroutineDispatcher coroutineDispatcher = this.$dispatcher;
        long j = this.$timeOut;
        Object obj2 = this.$defaultValue;
        Function1 function1 = this.$b;
        this.label = 1;
        Object runWithTimeOut = UtilsKt.runWithTimeOut(coroutineDispatcher, j, obj2, function1, this);
        return runWithTimeOut == coroutine_suspended ? coroutine_suspended : runWithTimeOut;
    }
}
