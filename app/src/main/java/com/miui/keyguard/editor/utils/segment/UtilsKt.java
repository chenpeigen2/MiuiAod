package com.miui.keyguard.editor.utils.segment;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: Utils.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class UtilsKt {
    public static final Lazy getDefaultDelayJob$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.utils.segment.UtilsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            CoroutineContext defaultDelayJob_delegate$lambda$1;
            defaultDelayJob_delegate$lambda$1 = UtilsKt.getDefaultDelayJob_delegate$lambda$1();
            return defaultDelayJob_delegate$lambda$1;
        }
    });
    public static final Lazy getDefaultWorkJob$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.utils.segment.UtilsKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            CoroutineContext defaultWorkJob_delegate$lambda$3;
            defaultWorkJob_delegate$lambda$3 = UtilsKt.getDefaultWorkJob_delegate$lambda$3();
            return defaultWorkJob_delegate$lambda$3;
        }
    });

    public static final CoroutineScope getDefaultCoroutineScope() {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob(null)));
    }

    public static final CoroutineContext getGetDefaultDelayJob() {
        return (CoroutineContext) getDefaultDelayJob$delegate.getValue();
    }

    public static final CoroutineContext getDefaultDelayJob_delegate$lambda$1() {
        return SupervisorKt.SupervisorJob(null).plus(Dispatchers.getDefault()).plus(new UtilsKt$getDefaultDelayJob_delegate$lambda$1$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key));
    }

    public static final CoroutineContext getGetDefaultWorkJob() {
        return (CoroutineContext) getDefaultWorkJob$delegate.getValue();
    }

    public static final CoroutineContext getDefaultWorkJob_delegate$lambda$3() {
        return SupervisorKt.SupervisorJob(null).plus(new UtilsKt$getDefaultWorkJob_delegate$lambda$3$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key));
    }

    @lombok.SneakyThrows
    public static final void waitingFinish(Deferred deferred) {
        Intrinsics.checkNotNullParameter(deferred, "<this>");
        BuildersKt.runBlocking(null, new UtilsKt$waitingFinish$1(deferred, null));
    }

    @lombok.SneakyThrows
    public static final Object runSyncWithTimeOut(CoroutineDispatcher dispatcher, long j, Object obj, Function1 b) {
        Object runBlocking$default;
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(b, "b");
        runBlocking$default = BuildersKt.runBlocking(null, new UtilsKt$runSyncWithTimeOut$1(dispatcher, j, obj, b, null));
        return runBlocking$default;
    }

    public static final Object runWithTimeOut(CoroutineDispatcher coroutineDispatcher, long j, Object obj, Function1 function1, Continuation continuation) {
        CoroutineContext plus = getGetDefaultWorkJob().plus(coroutineDispatcher);
        return BuildersKt.withContext(plus, new UtilsKt$runWithTimeOut$2(j, function1, plus, obj, null), continuation);
    }
}
