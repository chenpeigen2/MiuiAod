package com.miui.clock.allInOne;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AllInOneClockStyle.kt */
@Metadata
/* loaded from: classes.dex */
public final class AllInOneClockStyle {
    public static final AllInOneClockStyle INSTANCE = new AllInOneClockStyle();

    /* compiled from: AllInOneClockStyle.kt */
    @Metadata
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface ClockStyle {
    }

    /* compiled from: AllInOneClockStyle.kt */
    @Metadata
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface RegionInt {
    }

    /* compiled from: AllInOneClockStyle.kt */
    @Metadata
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Region.values().length];
            try {
                iArr[Region.REGION_2.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Region.REGION_3.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Region.REGION_1.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final Region toRegion(int i) {
        if (i == 0) {
            return Region.REGION_1;
        }
        if (i == 1) {
            return Region.REGION_2;
        }
        if (i == 2) {
            return Region.REGION_3;
        }
        return Region.REGION_1;
    }

    public static final int toRegionInt(Region region) {
        if (region == null) {
            return 0;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[region.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 0;
            }
        }
        return i2;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AllInOneClockStyle.kt */
    @Metadata
    public enum LayoutMode {
    SINGLE_LINE,
    DOUBLE_LINE;

        public static final /* synthetic */ LayoutMode[] $values() {
            return new LayoutMode[]{SINGLE_LINE, DOUBLE_LINE};
        }

    
}

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AllInOneClockStyle.kt */
    @Metadata
    public enum Region {
    REGION_1,
    REGION_2,
    REGION_3;

        public static final /* synthetic */ Region[] $values() {
            return new Region[]{REGION_1, REGION_2, REGION_3};
        }

    
}
}
