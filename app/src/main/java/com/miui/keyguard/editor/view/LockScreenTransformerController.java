package com.miui.keyguard.editor.view;

import kotlin.Metadata;

/* compiled from: LockScreenTransformerLayer.kt */
@Metadata
/* loaded from: classes2.dex */
public interface LockScreenTransformerController {
    void onApplyCompleted(boolean z, TransformerInfo transformerInfo);

    void onDataLoadCompleted(TransformerInfo transformerInfo, boolean z);

    void onDisMissApplyLoading();
}
