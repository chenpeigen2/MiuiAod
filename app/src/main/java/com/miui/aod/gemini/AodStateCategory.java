package com.miui.aod.gemini;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AodConfig.kt */
@Metadata
/* loaded from: classes.dex */
public enum AodStateCategory {
    UNCATEGORIZED("getUncategorizedDeviceState");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String TAG = "DeviceStateCategory";

    @NotNull
    private final String functionId;

    AodStateCategory(String functionId) {
        this.functionId = functionId;
    }

    @NotNull
    public static EnumEntries<AodStateCategory> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getFunctionId() {
        return this.functionId;
    }

    /* compiled from: AodConfig.kt */
    @Metadata
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Nullable
        public final AodStateCategory fromId(@NotNull String functionId) {
            Intrinsics.checkNotNullParameter(functionId, "functionId");
            for (AodStateCategory category : AodStateCategory.getEntries()) {
                if (Intrinsics.areEqual(category.getFunctionId(), functionId)) {
                    return category;
                }
            }
            return null;
        }
    }
}
