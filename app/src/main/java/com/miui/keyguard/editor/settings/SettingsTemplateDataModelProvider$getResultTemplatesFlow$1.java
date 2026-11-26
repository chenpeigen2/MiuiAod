package com.miui.keyguard.editor.settings;

import com.miui.keyguard.editor.homepage.bean.TemplateItemBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* compiled from: SettingsTemplateDataProvider.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.settings.SettingsTemplateDataModelProvider$getResultTemplatesFlow$1", f = "SettingsTemplateDataProvider.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class SettingsTemplateDataModelProvider$getResultTemplatesFlow$1 extends SuspendLambda implements Function4<TemplateItemBean, TemplateItemBean, List<? extends TemplateItemBean>, Continuation<? super List<? extends TemplateItemBean>>, Object> {
    public final /* synthetic */ int $applyPosition;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public /* synthetic */ Object L$2;
    public int label;
    public final /* synthetic */ SettingsTemplateDataModelProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsTemplateDataModelProvider$getResultTemplatesFlow$1(SettingsTemplateDataModelProvider settingsTemplateDataModelProvider, int i, Continuation continuation) {
        super(4, continuation);
        this.this$0 = settingsTemplateDataModelProvider;
        this.$applyPosition = i;
    }

    public final Object invoke(TemplateItemBean templateItemBean, TemplateItemBean templateItemBean2, List list, Continuation continuation) {
        SettingsTemplateDataModelProvider$getResultTemplatesFlow$1 settingsTemplateDataModelProvider$getResultTemplatesFlow$1 = new SettingsTemplateDataModelProvider$getResultTemplatesFlow$1(this.this$0, this.$applyPosition, continuation);
        settingsTemplateDataModelProvider$getResultTemplatesFlow$1.L$0 = templateItemBean;
        settingsTemplateDataModelProvider$getResultTemplatesFlow$1.L$1 = templateItemBean2;
        settingsTemplateDataModelProvider$getResultTemplatesFlow$1.L$2 = list;
        return settingsTemplateDataModelProvider$getResultTemplatesFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    public Object invoke(Object obj0, Object obj1, Object obj2, Object obj3) {
        return invoke((TemplateItemBean) obj0, (TemplateItemBean) obj1, (List) obj2, (Continuation) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List composeAllInternal;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            composeAllInternal = this.this$0.composeAllInternal(this.$applyPosition, (TemplateItemBean) this.L$0, (TemplateItemBean) this.L$1, (List) this.L$2);
            return composeAllInternal;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
