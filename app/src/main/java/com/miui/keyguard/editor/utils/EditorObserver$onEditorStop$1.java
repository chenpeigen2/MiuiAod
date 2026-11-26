package com.miui.keyguard.editor.utils;

import android.app.KeyguardManager;
import android.util.Log;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditorObserver.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.utils.EditorObserver$onEditorStop$1", f = "EditorObserver.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class EditorObserver$onEditorStop$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ EditorObserver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorObserver$onEditorStop$1(EditorObserver editorObserver, Continuation continuation) {
        super(2, continuation);
        this.this$0 = editorObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditorObserver$onEditorStop$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EditorObserver$onEditorStop$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x003d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(false)) != false) goto L8;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            bool = this.this$0.startByEditor;
            Log.i("Keyguard-Editor-EditorObserver", "onActivityStop startByEditor = " + bool);
            bool2 = this.this$0.startByEditor;
            if (bool2 != null) {
                bool4 = this.this$0.startByEditor;
            }
            Object systemService = this.this$0.getActivity().getSystemService("keyguard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
            ((KeyguardManager) systemService).requestDismissKeyguard(this.this$0.getActivity(), null);
            bool3 = this.this$0.startByEditor;
            if (Intrinsics.areEqual(bool3, Boxing.boxBoolean(true))) {
                this.this$0.startByEditor = Boxing.boxBoolean(false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
