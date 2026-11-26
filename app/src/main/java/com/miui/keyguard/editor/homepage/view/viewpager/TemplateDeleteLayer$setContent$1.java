package com.miui.keyguard.editor.homepage.view.viewpager;

import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* compiled from: TemplateDeleteLayer.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.homepage.view.viewpager.TemplateDeleteLayer$setContent$1", f = "TemplateDeleteLayer.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class TemplateDeleteLayer$setContent$1 extends SuspendLambda implements Function4<Bitmap, Integer, Bitmap, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ImageView $content;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateDeleteLayer$setContent$1(ImageView imageView, Continuation continuation) {
        super(4, continuation);
        this.$content = imageView;
    }

    public final Object invoke(Bitmap bitmap, int i, Bitmap bitmap2, Continuation continuation) {
        TemplateDeleteLayer$setContent$1 templateDeleteLayer$setContent$1 = new TemplateDeleteLayer$setContent$1(this.$content, continuation);
        templateDeleteLayer$setContent$1.L$0 = bitmap;
        return templateDeleteLayer$setContent$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return invoke((Bitmap) obj, ((Number) obj2).intValue(), (Bitmap) obj3, (Continuation) obj4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$content.setImageBitmap((Bitmap) this.L$0);
        return Unit.INSTANCE;
    }
}
