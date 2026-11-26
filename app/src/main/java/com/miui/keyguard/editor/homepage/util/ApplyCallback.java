package com.miui.keyguard.editor.homepage.util;

import android.graphics.Bitmap;
import kotlin.Metadata;

/* compiled from: TemplateApplyController.kt */
@Metadata
/* loaded from: classes2.dex */
public interface ApplyCallback {
    void onApplyCanceled();

    void onApplyComplete(boolean z, Bitmap bitmap);
}
