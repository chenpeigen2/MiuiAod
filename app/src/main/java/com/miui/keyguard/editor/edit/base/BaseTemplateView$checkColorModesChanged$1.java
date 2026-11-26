package com.miui.keyguard.editor.edit.base;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: BaseTemplateView.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.base.BaseTemplateView$checkColorModesChanged$1", f = "BaseTemplateView.kt", l = {3442}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class BaseTemplateView$checkColorModesChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ boolean $cropped;
    public int label;
    public final /* synthetic */ BaseTemplateView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTemplateView$checkColorModesChanged$1(BaseTemplateView baseTemplateView, Bitmap bitmap, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = baseTemplateView;
        this.$bitmap = bitmap;
        this.$cropped = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BaseTemplateView$checkColorModesChanged$1(this.this$0, this.$bitmap, this.$cropped, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BaseTemplateView$checkColorModesChanged$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
            BaseTemplateView$checkColorModesChanged$1$data$1 baseTemplateView$checkColorModesChanged$1$data$1 = new BaseTemplateView$checkColorModesChanged$1$data$1(this.this$0, this.$bitmap, this.$cropped, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcher, baseTemplateView$checkColorModesChanged$1$data$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ColorModes colorModes = (ColorModes) obj;
        if (colorModes != null && !Intrinsics.areEqual(colorModes, this.this$0.getColorModes())) {
            this.this$0.setColorModes(colorModes);
            this.this$0.onColorModesChanged(colorModes);
        }
        return Unit.INSTANCE;
    }
}
