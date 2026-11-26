package com.miui.keyguard.editor.view;

import android.view.View;
import kotlin.Metadata;

/* compiled from: WallpaperFilterView.kt */
@Metadata
/* loaded from: classes2.dex */
public interface WallpaperFilterSelectItemCallback {
    void onCreatedItem(int i, View view);

    void onSelectItem(int i, View view, boolean z);

    /* compiled from: WallpaperFilterView.kt */
    @Metadata
    public static final class DefaultImpls {
        public static /* synthetic */ void onSelectItem$default(WallpaperFilterSelectItemCallback wallpaperFilterSelectItemCallback, int i, View view, boolean z, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSelectItem");
            }
            if ((i2 & 4) != 0) {
                z = true;
            }
            wallpaperFilterSelectItemCallback.onSelectItem(i, view, z);
        }
    }
}
