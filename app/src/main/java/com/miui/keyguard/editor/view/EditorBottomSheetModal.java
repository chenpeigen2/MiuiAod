package com.miui.keyguard.editor.view;

import android.app.Activity;
import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import miuix.bottomsheet.BottomSheetModal;

/* compiled from: AutoBottomSheet.kt */
@Metadata
/* loaded from: classes2.dex */
public final class EditorBottomSheetModal extends BottomSheetModal {
    public BottomSheetModal.OnDismissListener onBeforeDismissListener;
    public BottomSheetModal.OnShowListener onBeforeShowListener;
    public boolean showing;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorBottomSheetModal(Activity activity, boolean z) {
        super(activity, z);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // miuix.bottomsheet.BottomSheetModal
    public void show() {
        this.showing = true;
        BottomSheetModal.OnShowListener onShowListener = this.onBeforeShowListener;
        if (onShowListener != null) {
            onShowListener.onShow();
        }
        super.show();
    }

    @Override // miuix.bottomsheet.BottomSheetModal
    public void dismiss() {
        Log.d("AutoBottomSheet", "dismiss: EditorBottomSheetModal = " + this);
        this.showing = false;
        BottomSheetModal.OnDismissListener onDismissListener = this.onBeforeDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        super.dismiss();
    }

    public final void setBeforeDismissListener(BottomSheetModal.OnDismissListener onDismissListener) {
        this.onBeforeDismissListener = onDismissListener;
    }

    public final void setBeforeShowListener(BottomSheetModal.OnShowListener onShowListener) {
        this.onBeforeShowListener = onShowListener;
    }

    public final boolean isShowing() {
        return this.showing;
    }
}
