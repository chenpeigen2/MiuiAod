package com.miui.keyguard.editor.edit.base;

import android.content.Context;
import com.miui.keyguard.editor.edit.wallpaper.FashionGalleryHelper;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BaseTemplateView.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.base.BaseTemplateView$loadGalleryOpenedIfNeed$1", f = "BaseTemplateView.kt", l = {439}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class BaseTemplateView$loadGalleryOpenedIfNeed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ BaseTemplateView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTemplateView$loadGalleryOpenedIfNeed$1(BaseTemplateView baseTemplateView, Continuation continuation) {
        super(2, continuation);
        this.this$0 = baseTemplateView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BaseTemplateView$loadGalleryOpenedIfNeed$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BaseTemplateView$loadGalleryOpenedIfNeed$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BaseTemplateView baseTemplateView;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BaseTemplateView baseTemplateView2 = this.this$0;
            FashionGalleryHelper fashionGalleryHelper = FashionGalleryHelper.INSTANCE;
            Context context = baseTemplateView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.L$0 = baseTemplateView2;
            this.label = 1;
            Object isFashionGalleryOpened = fashionGalleryHelper.isFashionGalleryOpened(context, this);
            if (isFashionGalleryOpened == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = isFashionGalleryOpened;
            baseTemplateView = baseTemplateView2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            baseTemplateView = (BaseTemplateView) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        baseTemplateView.setGalleryOpened(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }
}
