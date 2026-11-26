package com.miui.keyguard.shortcuts.manager;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: ShortcutOverlayRepository.kt */
@Metadata
/* loaded from: classes2.dex */
public interface ShortcutOverlayRepository {
    Object getShortcuts(String str, Continuation continuation);

    /* compiled from: ShortcutOverlayRepository.kt */
    @Metadata
    public static final class DefaultImpls {
        public static /* synthetic */ Object getShortcuts$default(ShortcutOverlayRepository shortcutOverlayRepository, String str, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getShortcuts");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            return shortcutOverlayRepository.getShortcuts(str, continuation);
        }
    }
}
