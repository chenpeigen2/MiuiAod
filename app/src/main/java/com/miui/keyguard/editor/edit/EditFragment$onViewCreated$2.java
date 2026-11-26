package com.miui.keyguard.editor.edit;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.miui.keyguard.editor.edit.EditFragment;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: EditFragment.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.EditFragment$onViewCreated$2", f = "EditFragment.kt", l = {177}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class EditFragment$onViewCreated$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bundle $clockExtras;
    public final /* synthetic */ String $configPath;
    public final /* synthetic */ int $hideFlag;
    public final /* synthetic */ boolean $historyIsThirdPartyWallpaper;
    public final /* synthetic */ boolean $isAutoDownload;
    public final /* synthetic */ long $templateSource;
    public final /* synthetic */ View $view;
    public int label;
    public final /* synthetic */ EditFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditFragment$onViewCreated$2(EditFragment editFragment, View view, long j, String str, boolean z, Bundle bundle, boolean z2, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = editFragment;
        this.$view = view;
        this.$templateSource = j;
        this.$configPath = str;
        this.$historyIsThirdPartyWallpaper = z;
        this.$clockExtras = bundle;
        this.$isAutoDownload = z2;
        this.$hideFlag = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditFragment$onViewCreated$2(this.this$0, this.$view, this.$templateSource, this.$configPath, this.$historyIsThirdPartyWallpaper, this.$clockExtras, this.$isAutoDownload, this.$hideFlag, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EditFragment$onViewCreated$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            EditFragment$onViewCreated$2$data$1 editFragment$onViewCreated$2$data$1 = new EditFragment$onViewCreated$2$data$1(this.this$0, this.$view, this.$templateSource, this.$configPath, this.$historyIsThirdPartyWallpaper, this.$clockExtras, this.$isAutoDownload, this.$hideFlag, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, editFragment$onViewCreated$2$data$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Log.d("EditFragment", "start init template");
        this.this$0.attachTemplateView((EditFragment.TemplateData) obj);
        this.this$0.afterTemplateViewAttach();
        return Unit.INSTANCE;
    }
}
