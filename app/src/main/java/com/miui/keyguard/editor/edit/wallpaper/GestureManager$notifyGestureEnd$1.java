package com.miui.keyguard.editor.edit.wallpaper;

import android.graphics.Bitmap;
import android.view.KeyEvent;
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

/* compiled from: GestureManager.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.wallpaper.GestureManager$notifyGestureEnd$1", f = "GestureManager.kt", l = {138}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class GestureManager$notifyGestureEnd$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ GestureManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureManager$notifyGestureEnd$1(GestureManager gestureManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = gestureManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureManager$notifyGestureEnd$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((GestureManager$notifyGestureEnd$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
            GestureManager$notifyGestureEnd$1$cropWallpaper$1 gestureManager$notifyGestureEnd$1$cropWallpaper$1 = new GestureManager$notifyGestureEnd$1$cropWallpaper$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcher, gestureManager$notifyGestureEnd$1$cropWallpaper$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        KeyEvent.Callback targetView = this.this$0.getTargetView();
        Intrinsics.checkNotNull(targetView, "null cannot be cast to non-null type com.miui.keyguard.editor.edit.wallpaper.IWallpaperLayer");
        WallpaperCallback wallpaperCallback = ((IWallpaperLayer) targetView).getWallpaperCallback();
        if (wallpaperCallback != null) {
            wallpaperCallback.onGestureWallpaperEnd(bitmap);
        }
        return Unit.INSTANCE;
    }
}
