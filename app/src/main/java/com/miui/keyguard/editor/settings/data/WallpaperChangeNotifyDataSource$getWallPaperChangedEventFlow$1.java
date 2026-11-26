package com.miui.keyguard.editor.settings.data;

import android.app.WallpaperColors;
import android.content.Context;
import android.util.Log;
import com.miui.keyguard.editor.data.bean.WallpaperWhich;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.keyguard.editor.settings.data.CurrentTemplateDataSource;
import com.miui.miwallpaper.IMiuiWallpaperManagerCallback;
import com.miui.miwallpaper.MiuiWallpaperManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: WallpaperChangeNotifyDataSource.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.settings.data.WallpaperChangeNotifyDataSource$getWallPaperChangedEventFlow$1", f = "WallpaperChangeNotifyDataSource.kt", l = {50}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class WallpaperChangeNotifyDataSource$getWallPaperChangedEventFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super String>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ WallpaperChangeNotifyDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WallpaperChangeNotifyDataSource$getWallPaperChangedEventFlow$1(WallpaperChangeNotifyDataSource wallpaperChangeNotifyDataSource, Continuation continuation) {
        super(2, continuation);
        this.this$0 = wallpaperChangeNotifyDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WallpaperChangeNotifyDataSource$getWallPaperChangedEventFlow$1 wallpaperChangeNotifyDataSource$getWallPaperChangedEventFlow$1 = new WallpaperChangeNotifyDataSource$getWallPaperChangedEventFlow$1(this.this$0, continuation);
        wallpaperChangeNotifyDataSource$getWallPaperChangedEventFlow$1.L$0 = obj;
        return wallpaperChangeNotifyDataSource$getWallPaperChangedEventFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((ProducerScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(ProducerScope producerScope, Continuation continuation) {
        return ((WallpaperChangeNotifyDataSource$getWallPaperChangedEventFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* SendChannel.trySend-JP2dKIU has a '-' in its name, not callable from Java. */
    private static Object trySend(kotlinx.coroutines.channels.SendChannel channel, Object value) {
        try {
            java.lang.reflect.Method m = kotlinx.coroutines.channels.SendChannel.class.getMethod("trySend-JP2dKIU", Object.class);
            return m.invoke(channel, value);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.miui.keyguard.editor.settings.data.IMiuiWallpaperManagerCallback.Stub, com.miui.miwallpaper.IMiuiWallpaperManagerCallback] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context context;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            final IMiuiWallpaperManagerCallback r1 = new IMiuiWallpaperManagerCallback.Stub() { // from class: com.miui.keyguard.editor.settings.data.IMiuiWallpaperManagerCallback.Stub
                @Override // com.miui.miwallpaper.IMiuiWallpaperManagerCallback
                public void onWallpaperChanged(WallpaperColors wallpaperColors, String str, int i2) {
                    CurrentTemplateDataSource.Companion companion = CurrentTemplateDataSource.Companion;
                    Log.i("WallpaperChangeNotifyDataSource", "onWallpaperChanged which=" + i2 + " applyingMaml=" + companion.getApplyingMaml());
                    if (i2 == WallpaperWhich.HomeWhich.INSTANCE.getWhich() && companion.getApplyingMaml()) {
                        return;
                    }
                    trySend(producerScope, "wallpaperChanged");
                }

                @Override // com.miui.miwallpaper.IMiuiWallpaperManagerCallback
                public void onPartColorComputeComplete(Map map, Map map2, int i2) {
                    Log.i("WallpaperChangeNotifyDataSource", "onPartColorComputeComplete");
                }

                @Override // com.miui.miwallpaper.IMiuiWallpaperManagerCallback
                public void onWallpaperFirstFrameRendered(int i2) {
                    Log.i("WallpaperChangeNotifyDataSource", "onWallpaperFirstFrameRendered");
                }

                @Override // com.miui.miwallpaper.IMiuiWallpaperManagerCallback
                public void onDrawFrameEnd() {
                    Log.i("WallpaperChangeNotifyDataSource", "onDrawFrameEnd");
                }
            };
            WallpaperController.Companion companion = WallpaperController.Companion;
            context = this.this$0.context;
            companion.getInstance(context).registerWallpaperChangedListener(r1, MiuiWallpaperManager.MI_WALLPAPER_WHICH_ALL);
            final WallpaperChangeNotifyDataSource wallpaperChangeNotifyDataSource = this.this$0;
            Function0 function0 = new Function0() { // from class: com.miui.keyguard.editor.settings.data.IMiuiWallpaperManagerCallback.Stub
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = invokeSuspend$lambda$0(wallpaperChangeNotifyDataSource, r1);
                    return invokeSuspend$lambda$0;
                }
            };
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public static final Unit invokeSuspend$lambda$0(WallpaperChangeNotifyDataSource wallpaperChangeNotifyDataSource, IMiuiWallpaperManagerCallback listener) {
        Context context;
        WallpaperController.Companion companion = WallpaperController.Companion;
        context = wallpaperChangeNotifyDataSource.context;
        companion.getInstance(context).unregisterWallpaperChangedListener(listener);
        return Unit.INSTANCE;
    }
}
