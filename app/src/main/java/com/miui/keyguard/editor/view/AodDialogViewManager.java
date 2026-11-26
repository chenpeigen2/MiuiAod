package com.miui.keyguard.editor.view;

import android.view.View;
import com.miui.keyguard.editor.edit.base.BaseTemplateView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* compiled from: AlertDialogsKt.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AodDialogViewManager {
    public final List aodClockViews = new ArrayList();
    public View aodPreview;
    public BaseTemplateView lockscreenPreview;
    public View rootView;

    public final View getRootView() {
        return this.rootView;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    public final void setAodPreview(View view) {
        this.aodPreview = view;
    }

    public final List getAodClockViews() {
        return this.aodClockViews;
    }

    public final void onDismiss() {
        this.rootView = null;
        BaseTemplateView baseTemplateView = this.lockscreenPreview;
        if (baseTemplateView != null) {
            baseTemplateView.onDestroy();
        }
        this.lockscreenPreview = null;
        this.aodPreview = null;
        this.aodClockViews.clear();
    }
}
