package com.miui.keyguard.editor.viewmodel;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.miui.keyguard.editor.homepage.bean.FloorItemBean;
import com.miui.keyguard.editor.homepage.bean.TemplateItemBean;
import com.miui.keyguard.editor.homepage.model.CrossListDataModel;
import com.miui.keyguard.editor.homepage.view.generator.BaseItemViewFactoryImpl;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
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

/* compiled from: EditHistoryViewModel.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.viewmodel.EditHistoryViewModel$loadHistoryData$1", f = "EditHistoryViewModel.kt", l = {75}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class EditHistoryViewModel$loadHistoryData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public int label;
    public final /* synthetic */ EditHistoryViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditHistoryViewModel$loadHistoryData$1(EditHistoryViewModel editHistoryViewModel, Context context, Continuation continuation) {
        super(2, continuation);
        this.this$0 = editHistoryViewModel;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditHistoryViewModel$loadHistoryData$1(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EditHistoryViewModel$loadHistoryData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: EditHistoryViewModel.kt */
    @Metadata
    @DebugMetadata(c = "com.miui.keyguard.editor.viewmodel.EditHistoryViewModel$loadHistoryData$1$1", f = "EditHistoryViewModel.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.miui.keyguard.editor.viewmodel.EditHistoryViewModel$loadHistoryData$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public Object invoke(Object p0, Object p1) {
            return invoke((CoroutineScope) p0, (Continuation) p1);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            new BaseItemViewFactoryImpl(this.$context, false).initBaseItemCache();
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CrossListDataModel crossListDataModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, null);
            this.label = 1;
            if (BuildersKt.withContext(io2, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.ensureDataModel(this.$context);
        crossListDataModel = this.this$0.mDataModel;
        if (crossListDataModel != null) {
            final EditHistoryViewModel editHistoryViewModel = this.this$0;
            crossListDataModel.getAllHistoryList(new Consumer() { // from class: com.miui.keyguard.editor.viewmodel.EditHistoryViewModel$loadHistoryData$1$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj2) {
                    com.miui.keyguard.editor.viewmodel.EditHistoryViewModel$loadHistoryData$1.invokeSuspend$lambda$1(editHistoryViewModel, (List) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final void invokeSuspend$lambda$1(EditHistoryViewModel editHistoryViewModel, List list) {
        CrossListDataModel crossListDataModel;
        List filterSpecialWallpapers;
        MutableLiveData mutableLiveData;
        List items;
        MutableLiveData mutableLiveData2;
        crossListDataModel = editHistoryViewModel.mDataModel;
        if (crossListDataModel == null || (filterSpecialWallpapers = crossListDataModel.filterSpecialWallpapers(list)) == null) {
            return;
        }
        mutableLiveData = editHistoryViewModel._historyListLiveData;
        mutableLiveData.setValue(filterSpecialWallpapers);
        int i = 0;
        FloorItemBean floorItemBean = (FloorItemBean) filterSpecialWallpapers.get(0);
        if (floorItemBean == null || (items = floorItemBean.getItems()) == null) {
            return;
        }
        Iterator it = items.iterator();
        while (it.hasNext()) {
            if (((TemplateItemBean) it.next()).getItemType() == 2) {
                i++;
            }
        }
        mutableLiveData2 = editHistoryViewModel.historyCountLiveData;
        mutableLiveData2.setValue(Integer.valueOf(i));
    }
}
