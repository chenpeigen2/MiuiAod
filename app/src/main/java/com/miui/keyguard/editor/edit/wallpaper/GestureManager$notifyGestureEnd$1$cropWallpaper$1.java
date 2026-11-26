package com.miui.keyguard.editor.edit.wallpaper;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GestureManager.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.wallpaper.GestureManager$notifyGestureEnd$1$cropWallpaper$1", f = "GestureManager.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class GestureManager$notifyGestureEnd$1$cropWallpaper$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public int label;
    public final /* synthetic */ GestureManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureManager$notifyGestureEnd$1$cropWallpaper$1(GestureManager gestureManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = gestureManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureManager$notifyGestureEnd$1$cropWallpaper$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((GestureManager$notifyGestureEnd$1$cropWallpaper$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.getCurCropWallpaper(null);
    }
}
