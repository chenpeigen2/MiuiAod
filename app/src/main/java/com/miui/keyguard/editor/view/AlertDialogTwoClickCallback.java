package com.miui.keyguard.editor.view;

import android.content.Context;
import android.content.DialogInterface;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FashionGalleryDialogs.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AlertDialogTwoClickCallback extends AlertDialogClickCallback {
    public final Context context;
    public final Function2 onNegativeClick;
    public final Function2 onPositiveClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlertDialogTwoClickCallback(Context context, Function2 onPositiveClick, Function2 onNegativeClick) {
        super(context, onNegativeClick);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onPositiveClick, "onPositiveClick");
        Intrinsics.checkNotNullParameter(onNegativeClick, "onNegativeClick");
        this.context = context;
        this.onPositiveClick = onPositiveClick;
        this.onNegativeClick = onNegativeClick;
    }

    @Override // com.miui.keyguard.editor.view.AlertDialogClickCallback, android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        super.onClick(dialogInterface, i);
        if (i != -1) {
            return;
        }
        this.onPositiveClick.invoke(dialogInterface, Integer.valueOf(i));
    }
}
