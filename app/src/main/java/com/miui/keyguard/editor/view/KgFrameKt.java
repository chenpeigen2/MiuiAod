package com.miui.keyguard.editor.view;

import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: KgFrame.kt */
@Metadata
/* loaded from: classes2.dex */
public final class KgFrameKt {
    public static final boolean isInValidParam(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<this>");
        return rect.right - rect.left <= 0 || rect.bottom - rect.top <= 0;
    }
}
