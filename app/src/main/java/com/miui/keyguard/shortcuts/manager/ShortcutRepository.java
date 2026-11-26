package com.miui.keyguard.shortcuts.manager;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: ShortcutRepository.kt */
@Metadata
/* loaded from: classes2.dex */
public interface ShortcutRepository {
    StateFlow getLeftShortcut();

    StateFlow getRightShortcut();

    void updateAvailable();

    void updateDrawable();

    void updateName();
}
