package com.miui.clock.palette;

import com.miui.clock.module.ClockStyleInfo;
import com.miui.clock.palette.ColorConfig;
import com.miui.clock.pets.DepthPetsClockPaletteStrategy;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClockPaletteManager.kt */
@Metadata
/* loaded from: classes.dex */
public final class ClockPaletteManager {
    public ColorConfig colorConfig;
    public final ClockPaletteStrategy strategy;

    public ClockPaletteManager(String clockType) {
        Intrinsics.checkNotNullParameter(clockType, "clockType");
        this.strategy = ClockPaletteStrategyFactory.INSTANCE.getStrategy(clockType);
    }

    public final ColorConfig getColorConfig() {
        return this.colorConfig;
    }

    /* compiled from: ClockPaletteManager.kt */
    @Metadata
    public static final class ClockPaletteStrategyFactory {
        public static final ClockPaletteStrategyFactory INSTANCE = new ClockPaletteStrategyFactory();

        public final ClockPaletteStrategy getStrategy(String clockType) {
            Intrinsics.checkNotNullParameter(clockType, "clockType");
            if (Intrinsics.areEqual(clockType, "depth_pets")) {
                return new DepthPetsClockPaletteStrategy();
            }
            return null;
        }
    }

    public final void setClockPalette(SystemState systemState, ClockStyleInfo clockInfo, boolean z, Map map) {
        Intrinsics.checkNotNullParameter(systemState, "systemState");
        Intrinsics.checkNotNullParameter(clockInfo, "clockInfo");
        ClockPaletteStrategy clockPaletteStrategy = this.strategy;
        Intrinsics.checkNotNull(clockPaletteStrategy);
        ColorConfig.Companion companion = ColorConfig.Companion;
        ColorConfig determineColors = clockPaletteStrategy.determineColors(systemState, companion.fromClockStyleInfo(clockInfo, z), map);
        this.colorConfig = determineColors;
        companion.updateClockStyleInfo(clockInfo, determineColors);
    }
}
