package com.miui.keyguard.shortcuts.manager;

import com.miui.keyguard.shortcuts.data.ShortcutEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MiuiShortcutManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MiuiShortcutManager extends ShortcutManager {
    public static final MiuiShortcutManager INSTANCE = new MiuiShortcutManager();

    /* compiled from: MiuiShortcutManager.kt */
    @Metadata
    public interface PackageChangedCallback {

        /* compiled from: MiuiShortcutManager.kt */
        @Metadata
        public static final class DefaultImpls {
            public static void onPackageDataCleared(PackageChangedCallback packageChangedCallback, String packageName) {
                Intrinsics.checkNotNullParameter(packageName, "packageName");
            }
        }

        void onPackageAdded(String str, List list);

        void onPackageDataCleared(String str);

        void onPackageRemoved(String str);

        void onPackageUpdate(String str, List list);
    }

    /* compiled from: MiuiShortcutManager.kt */
    @Metadata
    public interface ShortcutDataCallback {

        /* compiled from: MiuiShortcutManager.kt */
        @Metadata
        public static final class DefaultImpls {
        }

        void onShortcutDataChanged(ShortcutEntity shortcutEntity, boolean z);
    }

    /* compiled from: MiuiShortcutManager.kt */
    @Metadata
    public interface WhiteListChangedCallback {

        /* compiled from: MiuiShortcutManager.kt */
        @Metadata
        public static final class DefaultImpls {
        }

        void onWhiteListChanged(List list);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MiuiShortcutManager.kt */
    @Metadata
    public enum OccludedMovedShortcut {
    NONE,
    LEFT,
    RIGHT;

        public static final /* synthetic */ OccludedMovedShortcut[] $values() {
            return new OccludedMovedShortcut[]{NONE, LEFT, RIGHT};
        }

    
}
}
