package com.miui.keyguard.editor.utils.segment;

import android.util.Log;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.selects.SelectImplementation;

/* compiled from: Utils.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.utils.segment.UtilsKt$runWithTimeOut$2", f = "Utils.kt", l = {70, 106}, m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class UtilsKt$runWithTimeOut$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {
    public final /* synthetic */ Function1 $b;
    public final /* synthetic */ CoroutineContext $context;
    public final /* synthetic */ Object $defaultValue;
    public final /* synthetic */ long $timeOut;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtilsKt$runWithTimeOut$2(long j, Function1 function1, CoroutineContext coroutineContext, Object obj, Continuation continuation) {
        super(2, continuation);
        this.$timeOut = j;
        this.$b = function1;
        this.$context = coroutineContext;
        this.$defaultValue = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UtilsKt$runWithTimeOut$2 utilsKt$runWithTimeOut$2 = new UtilsKt$runWithTimeOut$2(this.$timeOut, this.$b, this.$context, this.$defaultValue, continuation);
        utilsKt$runWithTimeOut$2.L$0 = obj;
        return utilsKt$runWithTimeOut$2;
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((UtilsKt$runWithTimeOut$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred async$default;
        CoroutineContext getDefaultDelayJob;
        Deferred async$default2;
        Deferred deferred;
        Deferred deferred2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (this.$timeOut > 0) {
                async$default = BuildersKt.async(coroutineScope, this.$context, null, new AnonymousClass1(this.$b, null));
                getDefaultDelayJob = UtilsKt.getGetDefaultDelayJob();
                async$default2 = BuildersKt.async(coroutineScope, getDefaultDelayJob, null, new AnonymousClass2(this.$timeOut, this.$defaultValue, null));
                SelectImplementation selectImplementation = new SelectImplementation(getContext());
                selectImplementation.invoke(async$default.getOnAwait(), new UtilsKt$runWithTimeOut$2$result$1$1(null));
                selectImplementation.invoke(async$default2.getOnAwait(), new UtilsKt$runWithTimeOut$2$result$1$2(null));
                this.L$0 = async$default;
                this.L$1 = async$default2;
                this.label = 2;
                Object doSelect = selectImplementation.doSelect(this);
                if (doSelect != coroutine_suspended) {
                    obj = doSelect;
                    deferred = async$default;
                    deferred2 = async$default2;
                }
            } else {
                Function1 function1 = this.$b;
                this.label = 1;
                Object invoke = function1.invoke(this);
                if (invoke != coroutine_suspended) {
                    return invoke;
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        deferred2 = (Deferred) this.L$1;
        deferred = (Deferred) this.L$0;
        ResultKt.throwOnFailure(obj);
        deferred2.cancel(null);
        if (!deferred.isCompleted() && deferred.isActive()) {
            Log.w("Keyguard-Editor-Editor", "runWithTimeOut: cancelling workTask after timeout");
            deferred.cancel(null);
        }
        return obj;
    }

    /* compiled from: Utils.kt */
    @Metadata
    @DebugMetadata(c = "com.miui.keyguard.editor.utils.segment.UtilsKt$runWithTimeOut$2$1", f = "Utils.kt", l = {75}, m = "invokeSuspend")
    /* renamed from: com.miui.keyguard.editor.utils.segment.UtilsKt$runWithTimeOut$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {
        public final /* synthetic */ Function1 $b;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$b = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$b, continuation);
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
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function1 function1 = this.$b;
            this.label = 1;
            Object invoke = function1.invoke(this);
            return invoke == coroutine_suspended ? coroutine_suspended : invoke;
        }
    }

    /* compiled from: Utils.kt */
    @Metadata
    @DebugMetadata(c = "com.miui.keyguard.editor.utils.segment.UtilsKt$runWithTimeOut$2$2", f = "Utils.kt", l = {80}, m = "invokeSuspend")
    /* renamed from: com.miui.keyguard.editor.utils.segment.UtilsKt$runWithTimeOut$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {
        public final /* synthetic */ Object $defaultValue;
        public final /* synthetic */ long $timeOut;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, Object obj, Continuation continuation) {
            super(2, continuation);
            this.$timeOut = j;
            this.$defaultValue = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$timeOut, this.$defaultValue, continuation);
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
                long j = this.$timeOut;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Log.i("Keyguard-Editor-Editor", "runWithTimeOut: timed out");
            return this.$defaultValue;
        }
    }
}
