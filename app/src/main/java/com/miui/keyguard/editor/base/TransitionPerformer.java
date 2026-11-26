package com.miui.keyguard.editor.base;

import android.view.View;
import com.miui.keyguard.editor.edit.base.BaseTemplateView;
import com.miui.keyguard.editor.homepage.view.adapter.PreviewHolder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Transition.kt */
@Metadata
/* loaded from: classes2.dex */
public interface TransitionPerformer {
    public static final Companion Companion = TransitionPerformer.Companion.$$INSTANCE;

    /* compiled from: Transition.kt */
    @Metadata
    public static final class DefaultImpls {
    }

    boolean onConfigChanged();

    void performBackwardTransition(BaseTemplateView baseTemplateView, BaseTemplateView baseTemplateView2, Function0 function0);

    void performForwardTransition(View view, View view2, boolean z);

    void performSlideIn();

    void performSlideOut(View view, View view2, View view3);

    void prepareForwardTransition(PreviewHolder previewHolder, TransitionHost transitionHost);

    /* compiled from: Transition.kt */
    @Metadata
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int FORWARD_FREE = 0;

        public final int getFORWARD_FREE() {
            return FORWARD_FREE;
        }

        public final TransitionPerformer getImpl(TransitionLayer transitionLayer) {
            Intrinsics.checkNotNullParameter(transitionLayer, "transitionLayer");
            return new TransitionPerformerImpl(transitionLayer);
        }
    }
}
