package com.miui.keyguard.editor.edit.base;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: BaseTemplateView.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.base.BaseTemplateView$onWallpaperReady$1", f = "BaseTemplateView.kt", l = {705}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class BaseTemplateView$onWallpaperReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $darkBitmap;
    public int label;
    public final /* synthetic */ BaseTemplateView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTemplateView$onWallpaperReady$1(BaseTemplateView baseTemplateView, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.this$0 = baseTemplateView;
        this.$darkBitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BaseTemplateView$onWallpaperReady$1(this.this$0, this.$darkBitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BaseTemplateView$onWallpaperReady$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
            BaseTemplateView$onWallpaperReady$1$dark$1 baseTemplateView$onWallpaperReady$1$dark$1 = new BaseTemplateView$onWallpaperReady$1$dark$1(this.$darkBitmap, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcher, baseTemplateView$onWallpaperReady$1$dark$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (!this.this$0.isAttachedToWindow()) {
            return Unit.INSTANCE;
        }
        this.this$0.setDarkWallpaper(booleanValue);
        this.this$0.onWallpaperDarkResultReady();
        Function1<Boolean, Unit> onWallpaperDarkResultReadyListener = this.this$0.getOnWallpaperDarkResultReadyListener();
        if (onWallpaperDarkResultReadyListener != null) {
            onWallpaperDarkResultReadyListener.invoke(Boxing.boxBoolean(booleanValue));
        }
        return Unit.INSTANCE;
    }
}
