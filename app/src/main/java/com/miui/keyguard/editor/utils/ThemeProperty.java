package com.miui.keyguard.editor.utils;

import kotlin.Metadata;

/* compiled from: Constants.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ThemeProperty {
    public static final ThemeProperty INSTANCE = new ThemeProperty();
    public static Boolean isSupportDownload;

    public final Boolean isSupportDownload() {
        return isSupportDownload;
    }

    public final void setSupportDownload(Boolean bool) {
        isSupportDownload = bool;
    }
}
