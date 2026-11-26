package com.miui.clock.palette;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ClockPaletteStrategy.kt */
@Metadata
/* loaded from: classes.dex */
public enum ClockColorMode {
    OVERLAY,
    PURE,
    BLUR_BLEND;

    public static final Companion Companion = new Companion(null);

    public static final /* synthetic */ ClockColorMode[] $values() {
        return new ClockColorMode[]{OVERLAY, PURE, BLUR_BLEND};
    }

    /* compiled from: ClockPaletteStrategy.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final ClockColorMode parseEffect(int i) {
            if (i == 0) {
                return ClockColorMode.PURE;
            }
            if (i == 1) {
                return ClockColorMode.BLUR_BLEND;
            }
            if (i == 2) {
                return ClockColorMode.OVERLAY;
            }
            return ClockColorMode.PURE;
        }
    }
}
