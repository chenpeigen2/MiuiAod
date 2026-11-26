package com.miui.keyguard.editor.edit.view;

import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: EditorDialogTitleView.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.view.EditorDialogTitleView$sendAccessibilityEvent$1", f = "EditorDialogTitleView.kt", l = {183}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class EditorDialogTitleView$sendAccessibilityEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ EditorDialogTitleView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorDialogTitleView$sendAccessibilityEvent$1(EditorDialogTitleView editorDialogTitleView, Continuation continuation) {
        super(2, continuation);
        this.this$0 = editorDialogTitleView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditorDialogTitleView$sendAccessibilityEvent$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EditorDialogTitleView$sendAccessibilityEvent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ImageView imageView;
        ImageView imageView2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        imageView = this.this$0.closeView;
        if (imageView != null) {
            Boxing.boxBoolean(imageView.requestFocus());
        }
        imageView2 = this.this$0.closeView;
        if (imageView2 != null) {
            imageView2.sendAccessibilityEvent(128);
        }
        return Unit.INSTANCE;
    }
}
