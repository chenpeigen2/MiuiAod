package com.miui.keyguard.editor.view;

import android.content.Context;
import android.content.DialogInterface;
import com.miui.keyguard.editor.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import miuix.appcompat.app.AlertDialog;
import org.jetbrains.annotations.NotNull;

/* compiled from: FashionGalleryDialogs.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FashionGalleryDialogsKt {
    @NotNull
    public static final AlertDialog createFashionGalleryDialog(@NotNull Context context, @NotNull Function2<? super DialogInterface, ? super Integer, Unit> onDialogPositiveClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onDialogPositiveClick, "onDialogPositiveClick");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        AlertDialogClickCallback alertDialogClickCallback = new AlertDialogClickCallback(applicationContext, onDialogPositiveClick);
        AlertDialogBuilder alertDialogBuilder = new AlertDialogBuilder(context, 0, 2, null);
        alertDialogBuilder.setTitle(R.string.kg_dialog_fashion_gallery_title);
        alertDialogBuilder.setMessage(R.string.kg_dialog_fashion_gallery_message);
        alertDialogBuilder.setNegativeButton(R.string.kg_dialog_fashion_gallery_button_negative, alertDialogClickCallback);
        alertDialogBuilder.setPositiveButton(R.string.kg_dialog_fashion_gallery_button_positive, alertDialogClickCallback);
        AlertDialog create = alertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }

    @NotNull
    public static final AlertDialog createDepthVideoDownloadDialog(@NotNull Context context, @NotNull Function2<? super DialogInterface, ? super Integer, Unit> onDialogPositiveClick, @NotNull Function2<? super DialogInterface, ? super Integer, Unit> onDialogNegativeClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onDialogPositiveClick, "onDialogPositiveClick");
        Intrinsics.checkNotNullParameter(onDialogNegativeClick, "onDialogNegativeClick");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        AlertDialogTwoClickCallback alertDialogTwoClickCallback = new AlertDialogTwoClickCallback(applicationContext, onDialogPositiveClick, onDialogNegativeClick);
        AlertDialogBuilder alertDialogBuilder = new AlertDialogBuilder(context, 0, 2, null);
        alertDialogBuilder.setTitle(R.string.kg_depth_preset_dialog_title);
        alertDialogBuilder.setMessage(R.string.kg_depth_preset_dialog_content);
        alertDialogBuilder.setNegativeButton(R.string.kg_depth_preset_dialog_image_button, alertDialogTwoClickCallback);
        alertDialogBuilder.setPositiveButton(R.string.kg_depth_preset_dialog_download_button, alertDialogTwoClickCallback);
        AlertDialog create = alertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }
}
