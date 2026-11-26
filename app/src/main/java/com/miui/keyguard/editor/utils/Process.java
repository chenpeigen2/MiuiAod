package com.miui.keyguard.editor.utils;

import android.app.Application;
import android.text.TextUtils;
import kotlin.Metadata;

/* compiled from: Constants.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Process {
    public static final Process INSTANCE = new Process();

    public final boolean isKeyguardeditorProcess() {
        return TextUtils.equals("com.miui.aod:keyguardeditor", Application.getProcessName());
    }

    public final boolean isThemeManagerProcess() {
        return TextUtils.equals("com.android.thememanager", Application.getProcessName());
    }

    public final boolean isAodProcess() {
        return TextUtils.equals("com.miui.aod", Application.getProcessName());
    }
}
