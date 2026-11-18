package com.miui.aod.widget;

import com.miui.aod.category.BigTimeCategoryInfo;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ClockSVGTimeView.kt */
@Metadata
/* loaded from: classes.dex */
public enum ClockTimeStyle {
    CLOCK_TIME_STYLE_1(BigTimeCategoryInfo.STYLE_1),
    CLOCK_TIME_STYLE_2(BigTimeCategoryInfo.STYLE_2),
    CLOCK_TIME_STYLE_3(BigTimeCategoryInfo.STYLE_3),
    CLOCK_TIME_STYLE_4(BigTimeCategoryInfo.STYLE_4);

    public final String value;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    ClockTimeStyle(String value) {
        this.value = value;
    }

    public static EnumEntries<ClockTimeStyle> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
