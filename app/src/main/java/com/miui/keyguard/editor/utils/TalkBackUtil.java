package com.miui.keyguard.editor.utils;

import android.view.accessibility.AccessibilityManager;
import kotlin.Metadata;

/* compiled from: TalkBackUtil.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TalkBackUtil {
    public static final TalkBackUtil INSTANCE = new TalkBackUtil();

    public final boolean isTalkBackEnabled(AccessibilityManager accessibilityManager) {
        return accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }
}
