package com.miui.keyguard.editor.edit.base;

import android.content.res.Configuration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseTemplateView.kt */
@Metadata
/* loaded from: classes2.dex */
public interface CombineEditListener {
    int getCurrentSelect();

    int getDialogOffset();

    void onDismissBottomSheet();

    void onDismissBottomSheetForScreenChange(Configuration configuration);

    void onDismissKeyboard();

    void onPreviewChanged(boolean z, boolean z2);

    void onScrolledChanged(boolean z, boolean z2);

    void onShowBottomSheet();

    void onTemplateReady(int i);

    /* compiled from: BaseTemplateView.kt */
    @Metadata
    public static final class DefaultImpls {
        public static int getCurrentSelect(CombineEditListener combineEditListener) {
            return 0;
        }

        public static int getDialogOffset(CombineEditListener combineEditListener) {
            return 0;
        }

        public static void onDismissBottomSheet(CombineEditListener combineEditListener) {
        }

        public static void onDismissBottomSheetForScreenChange(CombineEditListener combineEditListener, Configuration newConfig) {
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        }

        public static void onDismissKeyboard(CombineEditListener combineEditListener) {
        }

        public static void onPreviewChanged(CombineEditListener combineEditListener, boolean z, boolean z2) {
        }

        public static void onScrolledChanged(CombineEditListener combineEditListener, boolean z, boolean z2) {
        }

        public static void onShowBottomSheet(CombineEditListener combineEditListener) {
        }

        public static void onTemplateReady(CombineEditListener combineEditListener, int i) {
        }

        public static /* synthetic */ void onPreviewChanged$default(CombineEditListener combineEditListener, boolean z, boolean z2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPreviewChanged");
            }
            if ((i & 2) != 0) {
                z2 = false;
            }
            combineEditListener.onPreviewChanged(z, z2);
        }
    }
}
