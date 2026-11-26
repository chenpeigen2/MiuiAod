package com.miui.keyguard.editor.utils;

import com.miui.keyguard.editor.view.LockScreenTransformerLayer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: MultiDeviceAdaptHelper.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.utils.MultiDeviceAdaptHelper$processConfigurationChangedWhenEntering$1", f = "MultiDeviceAdaptHelper.kt", l = {230}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class MultiDeviceAdaptHelper$processConfigurationChangedWhenEntering$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MultiDeviceAdaptHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiDeviceAdaptHelper$processConfigurationChangedWhenEntering$1(MultiDeviceAdaptHelper multiDeviceAdaptHelper, Continuation continuation) {
        super(2, continuation);
        this.this$0 = multiDeviceAdaptHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MultiDeviceAdaptHelper$processConfigurationChangedWhenEntering$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((MultiDeviceAdaptHelper$processConfigurationChangedWhenEntering$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: MultiDeviceAdaptHelper.kt */
    @Metadata
    @DebugMetadata(c = "com.miui.keyguard.editor.utils.MultiDeviceAdaptHelper$processConfigurationChangedWhenEntering$1$1", f = "MultiDeviceAdaptHelper.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.miui.keyguard.editor.utils.MultiDeviceAdaptHelper$processConfigurationChangedWhenEntering$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ MultiDeviceAdaptHelper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MultiDeviceAdaptHelper multiDeviceAdaptHelper, Continuation continuation) {
            super(2, continuation);
            this.this$0 = multiDeviceAdaptHelper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
            LockScreenTransformerLayer lockScreenTransformerLayer;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                lockScreenTransformerLayer = this.this$0.transformerLayer;
                if (lockScreenTransformerLayer == null) {
                    return null;
                }
                lockScreenTransformerLayer.reloadCurrentTemplateWallpaper();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LockScreenTransformerLayer lockScreenTransformerLayer;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(io2, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        lockScreenTransformerLayer = this.this$0.transformerLayer;
        if (lockScreenTransformerLayer != null) {
            lockScreenTransformerLayer.onScreenConfigurationChanged(true);
        }
        return Unit.INSTANCE;
    }
}
