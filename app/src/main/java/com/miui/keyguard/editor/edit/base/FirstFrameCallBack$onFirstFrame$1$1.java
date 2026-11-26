package com.miui.keyguard.editor.edit.base;

import android.util.Log;
import android.view.View;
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

/* compiled from: BaseTemplateView.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.base.FirstFrameCallBack$onFirstFrame$1$1", f = "BaseTemplateView.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class FirstFrameCallBack$onFirstFrame$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ View $foreground;
    public final /* synthetic */ String $originResourcePath;
    public final /* synthetic */ BaseTemplateView $template;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirstFrameCallBack$onFirstFrame$1$1(View view, BaseTemplateView baseTemplateView, String str, Continuation continuation) {
        super(2, continuation);
        this.$foreground = view;
        this.$template = baseTemplateView;
        this.$originResourcePath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FirstFrameCallBack$onFirstFrame$1$1(this.$foreground, this.$template, this.$originResourcePath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FirstFrameCallBack$onFirstFrame$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Log.d("Keyguard-Editor-BaseTemplateView", "BaseTemplateView::startForcePlayerWithNormalVideo:EVENT_FIRST_FRAME");
        View view = this.$foreground;
        if (view != null) {
            view.setVisibility(8);
        }
        BaseTemplateView baseTemplateView = this.$template;
        if (!(baseTemplateView instanceof HomeTemplateView) && baseTemplateView != null) {
            baseTemplateView.checkVideoValid(Boxing.boxInt(0), this.$originResourcePath);
        }
        return Unit.INSTANCE;
    }
}
