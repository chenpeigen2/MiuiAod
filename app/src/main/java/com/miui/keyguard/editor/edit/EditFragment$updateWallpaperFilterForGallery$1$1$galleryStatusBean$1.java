package com.miui.keyguard.editor.edit;

import android.content.Context;
import com.miui.keyguard.editor.edit.wallpaper.FashionGalleryHelper;
import com.miui.keyguard.editor.homepage.bean.GalleryStatusBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditFragment.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.EditFragment$updateWallpaperFilterForGallery$1$1$galleryStatusBean$1", f = "EditFragment.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class EditFragment$updateWallpaperFilterForGallery$1$1$galleryStatusBean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GalleryStatusBean>, Object> {
    public final /* synthetic */ Context $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditFragment$updateWallpaperFilterForGallery$1$1$galleryStatusBean$1(Context context, Continuation continuation) {
        super(2, continuation);
        this.$it = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditFragment$updateWallpaperFilterForGallery$1$1$galleryStatusBean$1(this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EditFragment$updateWallpaperFilterForGallery$1$1$galleryStatusBean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return FashionGalleryHelper.INSTANCE.getGalleryStatus(this.$it, true);
    }
}
