package com.miui.keyguard.editor.edit.base;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import com.miui.keyguard.editor.edit.color.ColorData;
import com.miui.keyguard.editor.edit.color.picker.ColorPickerCache;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: BaseTemplateView.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.base.BaseTemplateView$startPickColorFromWallpaper$1", f = "BaseTemplateView.kt", l = {1704}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class BaseTemplateView$startPickColorFromWallpaper$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ Rect $colorPickupRect;
    public final /* synthetic */ boolean $fromStyleChanged;
    public final /* synthetic */ boolean $needCache;
    public final /* synthetic */ boolean $wallpaperChanged;
    public int label;
    public final /* synthetic */ BaseTemplateView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTemplateView$startPickColorFromWallpaper$1(boolean z, BaseTemplateView baseTemplateView, boolean z2, Bitmap bitmap, Rect rect, boolean z3, Continuation continuation) {
        super(2, continuation);
        this.$needCache = z;
        this.this$0 = baseTemplateView;
        this.$wallpaperChanged = z2;
        this.$bitmap = bitmap;
        this.$colorPickupRect = rect;
        this.$fromStyleChanged = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BaseTemplateView$startPickColorFromWallpaper$1(this.$needCache, this.this$0, this.$wallpaperChanged, this.$bitmap, this.$colorPickupRect, this.$fromStyleChanged, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BaseTemplateView$startPickColorFromWallpaper$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
            BaseTemplateView$startPickColorFromWallpaper$1$data$1 baseTemplateView$startPickColorFromWallpaper$1$data$1 = new BaseTemplateView$startPickColorFromWallpaper$1$data$1(this.this$0, this.$bitmap, this.$wallpaperChanged, this.$colorPickupRect, this.$fromStyleChanged, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcher, baseTemplateView$startPickColorFromWallpaper$1$data$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ColorData colorData = (ColorData) obj;
        if (colorData != null) {
            if (this.$needCache) {
                ColorPickerCache.INSTANCE.cacheMyColorData(colorData);
            }
            z = this.this$0.editable;
            if (z) {
                ColorPickerCache colorPickerCache = ColorPickerCache.INSTANCE;
                colorPickerCache.cacheAodColorData(colorData);
                colorPickerCache.cacheEditableColorData(colorData);
            }
            this.this$0.onColorPickComplete(colorData, this.$wallpaperChanged);
        } else {
            Boxing.boxInt(Log.w("Keyguard-Editor-BaseTemplateView", "startPickColorFromWallpaper: data is null"));
        }
        this.this$0.onFirstColorPickComplete();
        return Unit.INSTANCE;
    }
}
