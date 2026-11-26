package com.miui.keyguard.editor.edit.aiwapper;

import android.os.Bundle;
import com.miui.keyguard.editor.data.bean.WallpaperTypeInfo;
import kotlin.Metadata;
import kotlin.Triple;

/* compiled from: IAIWallPaperChangeListener.kt */
@Metadata
/* loaded from: classes2.dex */
public interface IAIWallPaperChangeListener {

    /* compiled from: IAIWallPaperChangeListener.kt */
    @Metadata
    public static final class DefaultImpls {
        public static void handleGenerateFailed(IAIWallPaperChangeListener iAIWallPaperChangeListener, Triple triple, int i) {
        }

        public static void onWallPaperChange(IAIWallPaperChangeListener iAIWallPaperChangeListener, Bundle bundle) {
        }

        public static void onWallPaperReset(IAIWallPaperChangeListener iAIWallPaperChangeListener, WallpaperTypeInfo wallpaperTypeInfo) {
        }
    }

    void handleGenerateFailed(Triple triple, int i);

    void onWallPaperChange(Bundle bundle);

    void onWallPaperReset(WallpaperTypeInfo wallpaperTypeInfo);
}
