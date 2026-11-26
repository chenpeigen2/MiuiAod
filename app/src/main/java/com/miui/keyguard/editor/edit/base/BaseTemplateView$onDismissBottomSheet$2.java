package com.miui.keyguard.editor.edit.base;

import android.widget.FrameLayout;
import com.miui.keyguard.editor.view.AutoBottomSheet;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: BaseTemplateView.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.base.BaseTemplateView$onDismissBottomSheet$2", f = "BaseTemplateView.kt", l = {2753}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class BaseTemplateView$onDismissBottomSheet$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BaseTemplateView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTemplateView$onDismissBottomSheet$2(BaseTemplateView baseTemplateView, Continuation continuation) {
        super(2, continuation);
        this.this$0 = baseTemplateView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BaseTemplateView$onDismissBottomSheet$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BaseTemplateView$onDismissBottomSheet$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FrameLayout root;
        AutoBottomSheet wallpaperFilterAutoBottomSheet;
        FrameLayout root2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(150L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (this.this$0.getWallpaperFilterAutoBottomSheet() != null && (wallpaperFilterAutoBottomSheet = this.this$0.getWallpaperFilterAutoBottomSheet()) != null && !wallpaperFilterAutoBottomSheet.isShowing()) {
            TemplateButtonBar primaryButtonBar = this.this$0.getPrimaryButtonBar();
            if (primaryButtonBar != null && (root2 = primaryButtonBar.getRoot()) != null) {
                root2.setVisibility(0);
            }
        } else {
            TemplateButtonBar primaryButtonBar2 = this.this$0.getPrimaryButtonBar();
            if (primaryButtonBar2 != null && (root = primaryButtonBar2.getRoot()) != null) {
                root.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }
}
