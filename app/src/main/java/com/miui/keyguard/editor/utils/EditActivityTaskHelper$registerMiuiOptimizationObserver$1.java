package com.miui.keyguard.editor.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditActivityTaskHelper.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.utils.EditActivityTaskHelper$registerMiuiOptimizationObserver$1", f = "EditActivityTaskHelper.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class EditActivityTaskHelper$registerMiuiOptimizationObserver$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public int label;
    public final /* synthetic */ EditActivityTaskHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditActivityTaskHelper$registerMiuiOptimizationObserver$1(EditActivityTaskHelper editActivityTaskHelper, Context context, Continuation continuation) {
        super(2, continuation);
        this.this$0 = editActivityTaskHelper;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditActivityTaskHelper$registerMiuiOptimizationObserver$1(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EditActivityTaskHelper$registerMiuiOptimizationObserver$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = false;
        ContentObserver contentObserver;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                z = this.this$0.isCanRegisterObserver;
            } catch (Exception unused) {
                Log.e("Keyguard-Editor-:EditActivityTaskHelper", "registerContentObserver for Optimization failure !");
            }
            if (!z) {
                return Unit.INSTANCE;
            }
            ContentResolver contentResolver = this.$context.getContentResolver();
            Uri uriFor = Settings.Secure.getUriFor("background_blur_enable");
            contentObserver = this.this$0.miuiOptimizationObserver;
            contentResolver.registerContentObserver(uriFor, false, contentObserver);
            this.this$0.isRegisteredMiuiOpObserver = true;
            Log.i("Keyguard-Editor-:EditActivityTaskHelper", "registerMiuiOptimizationObserver in worker thread");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
