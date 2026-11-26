package com.miui.keyguard.editor.settings.data;

import android.content.Context;
import com.miui.keyguard.editor.utils.CommonUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: HomeColumnDataSource.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.settings.data.HomeColumnDataSource$getHomeColumns$1$columnNums$1", f = "HomeColumnDataSource.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class HomeColumnDataSource$getHomeColumns$1$columnNums$1 extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {
    public final /* synthetic */ Context $context;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeColumnDataSource$getHomeColumns$1$columnNums$1(Context context, Continuation continuation) {
        super(1, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new HomeColumnDataSource$getHomeColumns$1$columnNums$1(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function1

    public Object invoke(Object p0) {
        return invokeSpecialised((Continuation) p0);
    }
    public final Object invokeSpecialised(Continuation continuation) {
        return ((HomeColumnDataSource$getHomeColumns$1$columnNums$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return CommonUtils.INSTANCE.obtainHomeColumnNums(this.$context);
    }
}
