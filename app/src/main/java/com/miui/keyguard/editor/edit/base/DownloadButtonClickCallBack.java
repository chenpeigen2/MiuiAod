package com.miui.keyguard.editor.edit.base;

import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DepthPresetDownloadButton.kt */
@Metadata
/* loaded from: classes2.dex */
public class DownloadButtonClickCallBack {
    public final WeakReference templateViewWeak;

    public DownloadButtonClickCallBack(WeakReference templateViewWeak) {
        Intrinsics.checkNotNullParameter(templateViewWeak, "templateViewWeak");
        this.templateViewWeak = templateViewWeak;
    }

    public void onClick(int i) {
        BaseTemplateView baseTemplateView = (BaseTemplateView) this.templateViewWeak.get();
        if (baseTemplateView != null) {
            baseTemplateView.updateDownloadStatus(i);
        }
    }
}
