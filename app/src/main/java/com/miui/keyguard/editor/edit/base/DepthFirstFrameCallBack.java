package com.miui.keyguard.editor.edit.base;

import android.content.Context;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: BaseTemplateView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DepthFirstFrameCallBack {
    public final WeakReference templateWeak;

    public DepthFirstFrameCallBack(WeakReference templateWeak) {
        Intrinsics.checkNotNullParameter(templateWeak, "templateWeak");
        this.templateWeak = templateWeak;
    }

    public final void onFirstFrame() {
        BaseTemplateView baseTemplateView = (BaseTemplateView) this.templateWeak.get();
        if (baseTemplateView != null) {
            EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
            Context context = baseTemplateView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BuildersKt.launch(companion.getCoroutineScope(context), Dispatchers.getMain(), null, new DepthFirstFrameCallBack$onFirstFrame$1$1(baseTemplateView, null));
        }
    }
}
