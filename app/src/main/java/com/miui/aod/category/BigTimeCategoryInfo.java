package com.miui.aod.category;

import android.content.Context;
import android.view.ViewGroup;
import com.google.gson.annotations.SerializedName;
import com.miui.aod.Utils;
import com.miui.aod.widget.BigTimeClock;
import com.miui.aod.widget.IAodClock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BigTimeCategoryInfo.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class BigTimeCategoryInfo extends CategoryInfo {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String STYLE_1 = "clock_time_style_1";

    @NotNull
    public static final String STYLE_2 = "clock_time_style_2";

    @NotNull
    public static final String STYLE_3 = "clock_time_style_3";

    @NotNull
    public static final String STYLE_4 = "clock_time_style_4";

    @NotNull
    public static final String STYLE_5 = "clock_time_style_5";

    @NotNull
    public static final String STYLE_6 = "clock_time_style_6";

    @NotNull
    public static final String STYLE_7 = "clock_time_style_7";

    @NotNull
    public static final String STYLE_8 = "clock_time_style_8";
    public static final int UPDATE_POSITION_INTERVAL_IN_MILLIS = 30000;
    private int alpha;

    @SerializedName("title")
    @NotNull
    private String title;

    @Override // com.miui.aod.common.StyleInfo
    public boolean dealNotificationWidgetLayoutParams() {
        return true;
    }

    @Override // com.miui.aod.common.StyleInfo
    public boolean isLeftGravity() {
        return true;
    }

    @Override // com.miui.aod.common.StyleInfo
    public boolean needInflateNotification() {
        return false;
    }

    @Override // com.miui.aod.common.StyleInfo
    public boolean supportDateAndTime() {
        return true;
    }

    public BigTimeCategoryInfo() {
        super(CategoryConstants.CATEGORY_BIG_TIME);
        this.title = "";
        this.alpha = 76;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final int getAlpha() {
        return this.alpha;
    }

    public final void setAlpha(int i) {
        this.alpha = i;
    }

    @Override // com.miui.aod.common.StyleInfo
    @NotNull
    public IAodClock createAodClock(boolean z, int i) {
        return new BigTimeClock(z, i);
    }

    @Override // com.miui.aod.common.StyleInfo
    public void dealAodContainerLayoutParam(@Nullable ViewGroup.LayoutParams layoutParams, int i, @Nullable Context context, boolean z) {
        if (layoutParams == null || i != 3) {
            return;
        }
        layoutParams.width = -1;
        layoutParams.height = -1;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, 0, 0);
        }
    }

    @Override // com.miui.aod.common.StyleInfo
    public void dealAodContentContainerLayoutParams(@Nullable ViewGroup.LayoutParams layoutParams, int i) {
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -1;
        }
    }

    @Override // com.miui.aod.common.StyleInfo
    public void dealClockContentContainerLayoutParams(@Nullable ViewGroup.LayoutParams layoutParams, int i) {
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -1;
        }
    }

    public final boolean isPreviewEnable(@Nullable Context context) {
        return Utils.isAodEnable(context);
    }

    /* compiled from: BigTimeCategoryInfo.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
