package com.miui.keyguard.editor.utils;

import android.content.Context;
import android.util.Log;
import com.miui.keyguard.editor.R;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CommonUtils.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.utils.CommonUtils$obtainHomeLayoutDrawable$1", f = "CommonUtils.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class CommonUtils$obtainHomeLayoutDrawable$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Ref.IntRef $drawable;
    public final /* synthetic */ boolean $isDark;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonUtils$obtainHomeLayoutDrawable$1(Context context, Ref.IntRef intRef, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
        this.$drawable = intRef;
        this.$isDark = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommonUtils$obtainHomeLayoutDrawable$1(this.$context, this.$drawable, this.$isDark, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CommonUtils$obtainHomeLayoutDrawable$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Object runSyncWithTimeOut = UtilsKt.runSyncWithTimeOut(Dispatchers.getIO(), 100L, Boxing.boxBoolean(true), new CommonUtils$obtainHomeLayoutDrawable$1$columnNums$1(this.$context, null));
        if (runSyncWithTimeOut != null) {
            Ref.IntRef intRef = this.$drawable;
            boolean z = this.$isDark;
            str2 = CommonUtils.TAG;
            Log.d(str2, "column number is " + runSyncWithTimeOut);
            if (Intrinsics.areEqual(runSyncWithTimeOut, Boxing.boxInt(5))) {
                str3 = CommonUtils.TAG;
                Log.d(str3, "obtainHomeLayoutDrawable end2");
                intRef.element = !z ? R.drawable.kg_miui_home_desktop_five_black : R.drawable.kg_miui_home_desktop_five_white;
                return Unit.INSTANCE;
            }
        }
        str = CommonUtils.TAG;
        Log.d(str, "obtainHomeLayoutDrawable end1");
        return Unit.INSTANCE;
    }
}
