package com.miui.keyguard.editor.homepage.view.adapter;

import android.view.View;
import kotlin.Metadata;

/* compiled from: BaseAdapterAndHolder.kt */
@Metadata
/* loaded from: classes2.dex */
public interface PreviewHolder {
    View getCustomButton();

    View getHomePreview();

    View getItemView();

    View getLockPreview();

    Object getPreviewData();

    void switchHome(boolean z, boolean z2);

    /* compiled from: BaseAdapterAndHolder.kt */
    @Metadata
    public static final class DefaultImpls {
        public static /* synthetic */ void switchHome$default(PreviewHolder previewHolder, boolean z, boolean z2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switchHome");
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            previewHolder.switchHome(z, z2);
        }
    }
}
