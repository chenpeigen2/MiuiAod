package com.miui.keyguard.editor.settings;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.miui.keyguard.editor.data.bean.TemplateHistoryConfig;
import com.miui.keyguard.editor.homepage.bean.TemplateItemBean;
import com.miui.keyguard.editor.homepage.view.CrossViewPagerCallback;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SettingsTemplateAdapterAndHoldImpl.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.settings.TemplateHistoryViewHolder$loadLockAndHomeBitmap$1", f = "SettingsTemplateAdapterAndHoldImpl.kt", l = {489}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class TemplateHistoryViewHolder$loadLockAndHomeBitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ TemplateItemBean $data;
    public final /* synthetic */ TemplateHistoryConfig $history;
    public int label;
    public final /* synthetic */ TemplateHistoryViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateHistoryViewHolder$loadLockAndHomeBitmap$1(TemplateHistoryViewHolder templateHistoryViewHolder, TemplateItemBean templateItemBean, TemplateHistoryConfig templateHistoryConfig, Continuation continuation) {
        super(2, continuation);
        this.this$0 = templateHistoryViewHolder;
        this.$data = templateItemBean;
        this.$history = templateHistoryConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TemplateHistoryViewHolder$loadLockAndHomeBitmap$1(this.this$0, this.$data, this.$history, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TemplateHistoryViewHolder$loadLockAndHomeBitmap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0052  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TemplateHistoryViewHolder$loadLockAndHomeBitmap$1 templateHistoryViewHolder$loadLockAndHomeBitmap$1;
        Pair pair;
        int i;
        int i2;
        ImageView imageView;
        ImageView imageView2;
        CrossViewPagerCallback crossViewPagerCallback;
        Bitmap bitmap;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        Bitmap bitmap2 = null;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            SettingsTemplateDataModelProvider dataModelProvider = this.this$0.getDataModelProvider();
            if (dataModelProvider != null) {
                Context context = this.this$0.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                TemplateItemBean templateItemBean = this.$data;
                i = this.this$0.previewWidth;
                i2 = this.this$0.previewHeight;
                this.label = 1;
                templateHistoryViewHolder$loadLockAndHomeBitmap$1 = this;
                obj = dataModelProvider.getHistoryLockAndHomeBitmap(context, templateItemBean, i, i2, templateHistoryViewHolder$loadLockAndHomeBitmap$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                templateHistoryViewHolder$loadLockAndHomeBitmap$1 = this;
                pair = null;
                templateHistoryViewHolder$loadLockAndHomeBitmap$1.$history.setScreenshotImage(pair == null ? (Bitmap) pair.getFirst() : null);
                templateHistoryViewHolder$loadLockAndHomeBitmap$1.$history.setHomeScreenshot(pair == null ? (Bitmap) pair.getSecond() : null);
                templateHistoryViewHolder$loadLockAndHomeBitmap$1.$history.setLoadCompleted(true);
                imageView = templateHistoryViewHolder$loadLockAndHomeBitmap$1.this$0.keyguardPreviewView;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keyguardPreviewView");
                    imageView = null;
                }
                imageView.setImageBitmap(pair == null ? (Bitmap) pair.getFirst() : null);
                imageView2 = templateHistoryViewHolder$loadLockAndHomeBitmap$1.this$0.desktopPreviewView;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("desktopPreviewView");
                    imageView2 = null;
                }
                if (pair == null && (bitmap = (Bitmap) pair.getSecond()) != null) {
                    bitmap2 = bitmap;
                } else if (pair != null) {
                    bitmap2 = (Bitmap) pair.getFirst();
                }
                imageView2.setImageBitmap(bitmap2);
                crossViewPagerCallback = (CrossViewPagerCallback) templateHistoryViewHolder$loadLockAndHomeBitmap$1.this$0.getCallback();
                if (crossViewPagerCallback != null) {
                    crossViewPagerCallback.onHistoryTemplateReady();
                }
                return Unit.INSTANCE;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            templateHistoryViewHolder$loadLockAndHomeBitmap$1 = this;
        }
        pair = (Pair) obj;
        templateHistoryViewHolder$loadLockAndHomeBitmap$1.$history.setScreenshotImage(pair == null ? (Bitmap) pair.getFirst() : null);
        templateHistoryViewHolder$loadLockAndHomeBitmap$1.$history.setHomeScreenshot(pair == null ? (Bitmap) pair.getSecond() : null);
        templateHistoryViewHolder$loadLockAndHomeBitmap$1.$history.setLoadCompleted(true);
        imageView = templateHistoryViewHolder$loadLockAndHomeBitmap$1.this$0.keyguardPreviewView;
        if (imageView == null) {
        }
        imageView.setImageBitmap(pair == null ? (Bitmap) pair.getFirst() : null);
        imageView2 = templateHistoryViewHolder$loadLockAndHomeBitmap$1.this$0.desktopPreviewView;
        if (imageView2 == null) {
        }
        if (pair == null) {
        }
        if (pair != null) {
        }
        imageView2.setImageBitmap(bitmap2);
        crossViewPagerCallback = (CrossViewPagerCallback) templateHistoryViewHolder$loadLockAndHomeBitmap$1.this$0.getCallback();
        if (crossViewPagerCallback != null) {
        }
        return Unit.INSTANCE;
    }
}
