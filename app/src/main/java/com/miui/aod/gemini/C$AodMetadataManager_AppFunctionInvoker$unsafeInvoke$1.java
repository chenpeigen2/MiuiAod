package com.miui.aod.gemini;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: $AodMetadataManager_AppFunctionInvoker.kt */
@Metadata
@DebugMetadata(c = "com.miui.aod.gemini.$AodMetadataManager_AppFunctionInvoker", f = "$AodMetadataManager_AppFunctionInvoker.kt", l = {30}, m = "unsafeInvoke")
/* renamed from: com.miui.aod.gemini.$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C$AodMetadataManager_AppFunctionInvoker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1(C$AodMetadataManager_AppFunctionInvoker c$AodMetadataManager_AppFunctionInvoker, Continuation<? super C$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1> continuation) {
        super(continuation);
        this.this$0 = c$AodMetadataManager_AppFunctionInvoker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.unsafeInvoke(null, null, null, this);
    }
}
