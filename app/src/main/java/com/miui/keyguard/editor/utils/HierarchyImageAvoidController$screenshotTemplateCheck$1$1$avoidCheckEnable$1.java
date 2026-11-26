package com.miui.keyguard.editor.utils;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: HierarchyImageAvoidController.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.utils.HierarchyImageAvoidController$screenshotTemplateCheck$1$1$avoidCheckEnable$1", f = "HierarchyImageAvoidController.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class HierarchyImageAvoidController$screenshotTemplateCheck$1$1$avoidCheckEnable$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ CalculateWorker $worker;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HierarchyImageAvoidController$screenshotTemplateCheck$1$1$avoidCheckEnable$1(CalculateWorker calculateWorker, Continuation continuation) {
        super(2, continuation);
        this.$worker = calculateWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HierarchyImageAvoidController$screenshotTemplateCheck$1$1$avoidCheckEnable$1(this.$worker, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HierarchyImageAvoidController$screenshotTemplateCheck$1$1$avoidCheckEnable$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Boolean bool = this.$worker.get();
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }
}
