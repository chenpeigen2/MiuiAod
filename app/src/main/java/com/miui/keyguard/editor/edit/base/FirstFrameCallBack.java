package com.miui.keyguard.editor.edit.base;

import android.content.Context;
import android.view.View;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: BaseTemplateView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FirstFrameCallBack {
    public final WeakReference ctxWeak;
    public final WeakReference foregroundWeak;
    public final WeakReference templateWeak;

    public FirstFrameCallBack(WeakReference ctxWeak, WeakReference foregroundWeak, WeakReference templateWeak) {
        Intrinsics.checkNotNullParameter(ctxWeak, "ctxWeak");
        Intrinsics.checkNotNullParameter(foregroundWeak, "foregroundWeak");
        Intrinsics.checkNotNullParameter(templateWeak, "templateWeak");
        this.ctxWeak = ctxWeak;
        this.foregroundWeak = foregroundWeak;
        this.templateWeak = templateWeak;
    }

    public final void onFirstFrame(String str) {
        BaseTemplateView baseTemplateView = (BaseTemplateView) this.templateWeak.get();
        View view = (View) this.foregroundWeak.get();
        if (baseTemplateView != null) {
            baseTemplateView.setNeedRemoveBackground(true);
        }
        Context context = (Context) this.ctxWeak.get();
        if (context != null) {
            BuildersKt.launch(EditorActivityViewModel.Companion.getCoroutineScope(context), Dispatchers.getMain(), null, new FirstFrameCallBack$onFirstFrame$1$1(view, baseTemplateView, str, null));
        }
    }
}
