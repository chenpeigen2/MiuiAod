package com.miui.keyguard.editor.edit.base;

import android.content.Context;
import com.miui.keyguard.editor.EditorActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: CombineEditView.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.base.CombineEditView$combineEditListener$1$onTemplateReady$1", f = "CombineEditView.kt", l = {159}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class CombineEditView$combineEditListener$1$onTemplateReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public int label;
    public final /* synthetic */ CombineEditView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineEditView$combineEditListener$1$onTemplateReady$1(CombineEditView combineEditView, Context context, Continuation continuation) {
        super(2, continuation);
        this.this$0 = combineEditView;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CombineEditView$combineEditListener$1$onTemplateReady$1(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CombineEditView$combineEditListener$1$onTemplateReady$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x005c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long j;
        long j2;
        BaseTemplateView lockTemplateView;
        HomeTemplateView homeTemplateView;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            j = this.this$0.loadingTimeStamp;
            if (j != 0) {
                long currentTimeMillis = System.currentTimeMillis();
                j2 = this.this$0.loadingTimeStamp;
                long j3 = currentTimeMillis - j2;
                if (j3 < 300) {
                    this.label = 1;
                    if (DelayKt.delay(300 - j3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            final CombineEditView combineEditView = this.this$0;
            final Context context = this.$context;
            Function0<Unit> function0 = new Function0() { // from class: com.miui.keyguard.editor.edit.base.CombineEditView$combineEditListener$1$onTemplateReady$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = CombineEditView$combineEditListener$1$onTemplateReady$1.invokeSuspend$lambda$0(combineEditView, context);
                    return invokeSuspend$lambda$0;
                }
            };
            this.this$0.performForwardTransition();
            lockTemplateView = this.this$0.getLockTemplateView();
            if (lockTemplateView != null) {
                lockTemplateView.allReady(function0);
            }
            homeTemplateView = this.this$0.getHomeTemplateView();
            if (homeTemplateView != null) {
                homeTemplateView.allReady(function0);
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.loadingTimeStamp = 0L;
        final CombineEditView combineEditView2 = this.this$0;
        final Context context2 = this.$context;
        Function0<Unit> function02 = new Function0() { // from class: com.miui.keyguard.editor.edit.base.CombineEditView$combineEditListener$1$onTemplateReady$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit invokeSuspend$lambda$0;
                invokeSuspend$lambda$0 = CombineEditView$combineEditListener$1$onTemplateReady$1.invokeSuspend$lambda$0(combineEditView2, context2);
                return invokeSuspend$lambda$0;
            }
        };
        this.this$0.performForwardTransition();
        lockTemplateView = this.this$0.getLockTemplateView();
        if (lockTemplateView != null) {
        }
        homeTemplateView = this.this$0.getHomeTemplateView();
        if (homeTemplateView != null) {
        }
        return Unit.INSTANCE;
    }

    public static final Unit invokeSuspend$lambda$0(CombineEditView combineEditView, Context context) {
        combineEditView.setTemplateStatus(0);
        EditorActivity editorActivity = context instanceof EditorActivity ? (EditorActivity) context : null;
        if (editorActivity != null) {
            editorActivity.setApplyButtonEnabled(true);
        }
        combineEditView.requestLayout();
        return Unit.INSTANCE;
    }
}
