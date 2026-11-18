package com.miui.aod.gemini;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: $AodDeviceStateSetter_AppFunctionInvoker.kt */
@Metadata
@DebugMetadata(c = "com.miui.aod.gemini.$AodDeviceStateSetter_AppFunctionInvoker", f = "$AodDeviceStateSetter_AppFunctionInvoker.kt", l = {30}, m = "unsafeInvoke")
/* renamed from: com.miui.aod.gemini.$AodDeviceStateSetter_AppFunctionInvoker$unsafeInvoke$1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C$AodDeviceStateSetter_AppFunctionInvoker$unsafeInvoke$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C$AodDeviceStateSetter_AppFunctionInvoker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C$AodDeviceStateSetter_AppFunctionInvoker$unsafeInvoke$1(C$AodDeviceStateSetter_AppFunctionInvoker c$AodDeviceStateSetter_AppFunctionInvoker, Continuation<? super C$AodDeviceStateSetter_AppFunctionInvoker$unsafeInvoke$1> continuation) {
        super(continuation);
        this.this$0 = c$AodDeviceStateSetter_AppFunctionInvoker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.unsafeInvoke(null, null, null, this);
    }
}
