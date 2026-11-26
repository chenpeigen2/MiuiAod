package com.miui.keyguard.editor.edit.base;

import android.content.Context;
import android.net.Uri;
import com.miui.keyguard.editor.edit.base.FastPlayerManager;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.video.VideoCheckForDepthInterceptor;
import com.miui.keyguard.editor.video.VideoCheckUtils;
import com.miui.keyguard.editor.viewmodel.EditFragmentViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: BaseTemplateView.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.base.BaseTemplateView$checkVideoValid$1", f = "BaseTemplateView.kt", l = {1574}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class BaseTemplateView$checkVideoValid$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FastPlayerManager.VideoMetaData $metaData;
    public final /* synthetic */ String $originResourcePath;
    public Object L$0;
    public int label;
    public final /* synthetic */ BaseTemplateView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTemplateView$checkVideoValid$1(BaseTemplateView baseTemplateView, String str, FastPlayerManager.VideoMetaData videoMetaData, Continuation continuation) {
        super(2, continuation);
        this.this$0 = baseTemplateView;
        this.$originResourcePath = str;
        this.$metaData = videoMetaData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BaseTemplateView$checkVideoValid$1(this.this$0, this.$originResourcePath, this.$metaData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BaseTemplateView$checkVideoValid$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        BaseClockView baseClockView;
        EditFragmentViewModel viewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(objectRef2, this.this$0, this.$originResourcePath, this.$metaData, null);
            this.L$0 = objectRef2;
            this.label = 1;
            if (BuildersKt.withContext(io2, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (!Intrinsics.areEqual(objectRef.element, VideoCheckUtils.CheckVideoResult.Success.INSTANCE) && !Intrinsics.areEqual(objectRef.element, VideoCheckUtils.CheckVideoResult.Compression.INSTANCE) && DeviceUtil.INSTANCE.isSupportHierarchyDevices() && (baseClockView = (BaseClockView) this.this$0.getClockLayer()) != null && baseClockView.supportHierarchy() && (viewModel = EditFragmentViewModel.Companion.getViewModel(this.this$0.getEditFragment())) != null) {
            viewModel.updateHierarchyStatus(0, false, true, false);
        }
        return Unit.INSTANCE;
    }

    /* compiled from: BaseTemplateView.kt */
    @Metadata
    @DebugMetadata(c = "com.miui.keyguard.editor.edit.base.BaseTemplateView$checkVideoValid$1$1", f = "BaseTemplateView.kt", l = {1575}, m = "invokeSuspend")
    /* renamed from: com.miui.keyguard.editor.edit.base.BaseTemplateView$checkVideoValid$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef $isValidVideoSource;
        public final /* synthetic */ FastPlayerManager.VideoMetaData $metaData;
        public final /* synthetic */ String $originResourcePath;
        public Object L$0;
        public int label;
        public final /* synthetic */ BaseTemplateView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef objectRef, BaseTemplateView baseTemplateView, String str, FastPlayerManager.VideoMetaData videoMetaData, Continuation continuation) {
            super(2, continuation);
            this.$isValidVideoSource = objectRef;
            this.this$0 = baseTemplateView;
            this.$originResourcePath = str;
            this.$metaData = videoMetaData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$isValidVideoSource, this.this$0, this.$originResourcePath, this.$metaData, continuation);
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
            Ref.ObjectRef objectRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef2 = this.$isValidVideoSource;
                Context context = this.this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                VideoCheckForDepthInterceptor videoCheckForDepthInterceptor = new VideoCheckForDepthInterceptor(context, false, false);
                Uri parse = Uri.parse(this.$originResourcePath);
                int width = this.$metaData.getWidth();
                int height = this.$metaData.getHeight();
                int duration = this.$metaData.getDuration();
                int rotation = this.$metaData.getRotation();
                float frameRate = this.$metaData.getFrameRate();
                this.L$0 = objectRef2;
                this.label = 1;
                Object checkVideo = videoCheckForDepthInterceptor.checkVideo(parse, width, height, duration, rotation, frameRate, this);
                if (checkVideo == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = checkVideo;
                objectRef = objectRef2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            objectRef.element = obj;
            return Unit.INSTANCE;
        }
    }
}
