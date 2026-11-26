package com.android.systemui.plugins.miui.keyguard;

import android.os.Bundle;

/**
 * Stub for the platform-private plugin interface
 * {@code com.android.systemui.plugins.miui.keyguard.MiuiShortcutPlugin}.
 *
 * <p>Provided by the device's SystemUI at runtime; compile-time stub only.
 */
public interface MiuiShortcutPlugin {
    void onShortcutPluginCallback(String event, Bundle data);

    interface ShortcutPluginCallback {
        void onShortcutPluginCallback(String event, Bundle data);
    }
}
