package com.miui.keyguard.editor.utils;

import java.util.Set;

import android.content.Context;
import android.util.Log;
import com.miui.keyguard.editor.edit.wallpaper.HierarchyImageView;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: HierarchyImageAvoidController.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.utils.HierarchyImageAvoidController$screenshotTemplateCheck$1", f = "HierarchyImageAvoidController.kt", l = {138}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class HierarchyImageAvoidController$screenshotTemplateCheck$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ HierarchyImageAvoidController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HierarchyImageAvoidController$screenshotTemplateCheck$1(HierarchyImageAvoidController hierarchyImageAvoidController, Continuation continuation) {
        super(1, continuation);
        this.this$0 = hierarchyImageAvoidController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new HierarchyImageAvoidController$screenshotTemplateCheck$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1

    public Object invoke(Object p0) {
        return invokeSpecialised((Continuation) p0);
    }
    public final Object invokeSpecialised(Continuation continuation) {
        return ((HierarchyImageAvoidController$screenshotTemplateCheck$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map map;
        Map map2;
        Map map3;
        HierarchyImageView hierarchyImageView;
        Object notifyScreenshotCheckListener;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                map = this.this$0.screenshotCheckResult;
                map.clear();
                map2 = this.this$0.calculateWorkers;
                if (!map2.isEmpty()) {
                    map3 = this.this$0.calculateWorkers;
                    for (Map.Entry entry : (Set<Map.Entry>) map3.entrySet()) {
                        EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
                        hierarchyImageView = this.this$0.bindHierarchyImageView;
                        Context context = hierarchyImageView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        BuildersKt.launch(companion.getCoroutineScope(context), null, null, new AnonymousClass1(entry, this.this$0, null));
                    }
                } else {
                    HierarchyImageAvoidController hierarchyImageAvoidController = this.this$0;
                    this.label = 1;
                    notifyScreenshotCheckListener = hierarchyImageAvoidController.notifyScreenshotCheckListener(this);
                    if (notifyScreenshotCheckListener == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            Log.e("HierarchyImageAvoidCutController", "screenshotTemplateCheck: error", e);
            try {
                KeyguardEditorMiSightUtil.INSTANCE.reportHierarchyInvisible("HierarchyImageAvoidController.screenshotTemplateCheck_exception", null);
            } catch (Exception unused) {
            }
        }
        return Unit.INSTANCE;
    }

    /* compiled from: HierarchyImageAvoidController.kt */
    @Metadata
    @DebugMetadata(c = "com.miui.keyguard.editor.utils.HierarchyImageAvoidController$screenshotTemplateCheck$1$1", f = "HierarchyImageAvoidController.kt", l = {144, 153}, m = "invokeSuspend")
    /* renamed from: com.miui.keyguard.editor.utils.HierarchyImageAvoidController$screenshotTemplateCheck$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Map.Entry $calculateWorker;
        public Object L$0;
        public int label;
        public final /* synthetic */ HierarchyImageAvoidController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Map.Entry entry, HierarchyImageAvoidController hierarchyImageAvoidController, Continuation continuation) {
            super(2, continuation);
            this.$calculateWorker = entry;
            this.this$0 = hierarchyImageAvoidController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$calculateWorker, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public Object invoke(Object p0, Object p1) {
            return invoke((CoroutineScope) p0, (Continuation) p1);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x00c2, code lost:
        
            if (r8 == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x00c4, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
        
            if (r9 == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String str;
            Map map;
            Map map2;
            Map map3;
            Map map4;
            Map map5;
            Object notifyScreenshotCheckListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                str = (String) this.$calculateWorker.getKey();
                CalculateWorker calculateWorker = (CalculateWorker) this.$calculateWorker.getValue();
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                HierarchyImageAvoidController$screenshotTemplateCheck$1$1$avoidCheckEnable$1 hierarchyImageAvoidController$screenshotTemplateCheck$1$1$avoidCheckEnable$1 = new HierarchyImageAvoidController$screenshotTemplateCheck$1$1$avoidCheckEnable$1(calculateWorker, null);
                this.L$0 = str;
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcher, hierarchyImageAvoidController$screenshotTemplateCheck$1$1$avoidCheckEnable$1, this);
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            boolean booleanValue = ((Boolean) obj).booleanValue();
            Boolean boxBoolean = Boxing.boxBoolean(booleanValue);
            map = this.this$0.screenshotCheckResult;
            map.put(str, boxBoolean);
            map2 = this.this$0.screenshotCheckResult;
            int size = map2.size();
            map3 = this.this$0.calculateWorkers;
            Log.i("HierarchyImageAvoidCutController", "screenshot template avoid check type " + str + " result " + booleanValue + " resultSize=" + size + " workerSize=" + map3.size());
            map4 = this.this$0.screenshotCheckResult;
            int size2 = map4.size();
            map5 = this.this$0.calculateWorkers;
            if (size2 == map5.size()) {
                HierarchyImageAvoidController hierarchyImageAvoidController = this.this$0;
                this.L$0 = null;
                this.label = 2;
                notifyScreenshotCheckListener = hierarchyImageAvoidController.notifyScreenshotCheckListener(this);
            }
            return Unit.INSTANCE;
        }
    }
}
