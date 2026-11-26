package com.miui.keyguard.editor.settings.data;

import android.content.Context;
import android.util.Log;
import com.miui.keyguard.editor.utils.segment.UtilsKt;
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
import kotlinx.coroutines.Dispatchers;

/* compiled from: HomeColumnDataSource.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.settings.data.HomeColumnDataSource$getHomeColumns$1", f = "HomeColumnDataSource.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class HomeColumnDataSource$getHomeColumns$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeColumnDataSource$getHomeColumns$1(Context context, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeColumnDataSource$getHomeColumns$1(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeColumnDataSource$getHomeColumns$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Log.d("HomeColumnDataSource", "getHomeColumns start");
        Object runSyncWithTimeOut = UtilsKt.runSyncWithTimeOut(Dispatchers.getIO(), 100L, Boxing.boxBoolean(true), new HomeColumnDataSource$getHomeColumns$1$columnNums$1(this.$context, null));
        if (runSyncWithTimeOut != null) {
            Log.d("HomeColumnDataSource", "getHomeColumns column number is " + runSyncWithTimeOut);
            HomeColumnDataSource homeColumnDataSource = HomeColumnDataSource.INSTANCE;
            Integer num = runSyncWithTimeOut instanceof Integer ? (Integer) runSyncWithTimeOut : null;
            HomeColumnDataSource.homeColumns = num != null ? num.intValue() : 0;
            return Unit.INSTANCE;
        }
        Log.d("HomeColumnDataSource", "getHomeColumns end");
        return Unit.INSTANCE;
    }
}
