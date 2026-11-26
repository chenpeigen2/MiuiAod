package com.miui.keyguard.editor.edit.base;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.edit.wallpaper.GestureManager;
import com.miui.keyguard.editor.edit.wallpaper.IWallpaperLayer;
import com.miui.keyguard.editor.utils.BitmapUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BaseTemplateView.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.base.BaseTemplateView$getCurCropWallpaper$2", f = "BaseTemplateView.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class BaseTemplateView$getCurCropWallpaper$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public int label;
    public final /* synthetic */ BaseTemplateView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTemplateView$getCurCropWallpaper$2(BaseTemplateView baseTemplateView, Continuation continuation) {
        super(2, continuation);
        this.this$0 = baseTemplateView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BaseTemplateView$getCurCropWallpaper$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BaseTemplateView$getCurCropWallpaper$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GestureManager gestureManager;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WallpaperInfo currentWallpaperInfo = this.this$0.getCurrentWallpaperInfo();
        Bitmap currentWallpaper = currentWallpaperInfo != null ? currentWallpaperInfo.getCurrentWallpaper() : null;
        IWallpaperLayer wallpaperLayer = this.this$0.getWallpaperLayer();
        RectF positionRect = (wallpaperLayer == null || (gestureManager = wallpaperLayer.getGestureManager()) == null) ? null : gestureManager.getPositionRect(currentWallpaper);
        if (currentWallpaper == null || positionRect == null) {
            return null;
        }
        return BitmapUtil.INSTANCE.cropBitmap(currentWallpaper, (int) positionRect.left, (int) positionRect.right, (int) positionRect.top, (int) positionRect.bottom);
    }
}
