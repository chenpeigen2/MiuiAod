package com.miui.keyguard.editor.utils;

import kotlin.Metadata;

/* compiled from: TemplateSource.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TemplateSource {
    public static final TemplateSource INSTANCE = new TemplateSource();

    public final boolean isFromCurrentTemplate(long j) {
        return j == -1;
    }

    public final boolean isFromHistoryTemplate(long j) {
        return j > 0;
    }

    public final boolean isFromPresetTemplate(long j) {
        return j == -2;
    }
}
