package com.miui.keyguard.editor.edit.wallpaper;

import android.graphics.Matrix;
import kotlin.Metadata;

/* compiled from: GestureManager.kt */
@Metadata
/* loaded from: classes2.dex */
public interface GestureListener {
    void onApply(Matrix matrix, Boolean bool, Matrix matrix2);

    /* compiled from: GestureManager.kt */
    @Metadata
    public static final class DefaultImpls {
        public static /* synthetic */ void onApply$default(GestureListener gestureListener, Matrix matrix, Boolean bool, Matrix matrix2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onApply");
            }
            if ((i & 2) != 0) {
                bool = null;
            }
            if ((i & 4) != 0) {
                matrix2 = null;
            }
            gestureListener.onApply(matrix, bool, matrix2);
        }
    }
}
