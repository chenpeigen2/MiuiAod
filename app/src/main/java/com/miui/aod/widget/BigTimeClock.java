package com.miui.aod.widget;

import android.content.Context;
import android.view.View;
import com.miui.aod.R;
import com.miui.aod.common.StyleInfo;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BigTimeClock.kt */
@Metadata
/* loaded from: classes.dex */
public final class BigTimeClock implements IAodClock, OnClockColorChangeListener {
    public static final Companion Companion = new Companion(null);
    public static final Integer[] POSITION_ARRAY = {0, 1, 2};
    public final boolean isDual;
    public BigTimeAodView mBigTimeAodView;
    public Context mContext;
    public int mLastPosition = 2;
    public int mSize = 3;
    public StyleInfo mStyleInfo;
    public TimeZone mTimeZone;
    public TimeZone mTimeZoneDual;
    public final int size;

    @Override // com.miui.aod.widget.IAodClock
    public int getLayoutResource(StyleInfo styleInfo) {
        return R.layout.aod_content_big_time;
    }

    @Override // com.miui.aod.widget.IAodClock
    public boolean isUpdatePositionBySelf() {
        return true;
    }

    public BigTimeClock(boolean z, int i) {
        this.isDual = z;
        this.size = i;
    }

    @Override // com.miui.aod.widget.IAodClock
    public void setTimeZone(TimeZone timeZone) {
        this.mTimeZone = timeZone;
    }

    @Override // com.miui.aod.widget.IAodClock
    public void setTimeZone2(TimeZone timeZone) {
        this.mTimeZoneDual = timeZone;
    }

    @Override // com.miui.aod.widget.IAodClock
    public void bindView(View clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.mContext = clock.getContext();
        this.mBigTimeAodView = (BigTimeAodView) clock.findViewById(R.id.big_time_container);
    }

    @Override // com.miui.aod.components.view.IPreAodView
    public void update(StyleInfo styleInfo, int i) {
        this.mStyleInfo = styleInfo;
        this.mSize = i;
        BigTimeAodView bigTimeAodView = this.mBigTimeAodView;
        if (bigTimeAodView != null) {
            bigTimeAodView.update(styleInfo, i, this.isDual);
        }
        this.mLastPosition = 2;
        updateLayoutPosition(true, false);
    }

    @Override // com.miui.aod.widget.IAodClock
    public void updateTime(boolean z) {
        TimeZone timeZone = this.mTimeZone;
        if (timeZone == null) {
            timeZone = TimeZone.getDefault();
        }
        BigTimeAodView bigTimeAodView = this.mBigTimeAodView;
        if (bigTimeAodView != null) {
            Intrinsics.checkNotNull(timeZone);
            bigTimeAodView.updateTime(z, timeZone, this.mTimeZoneDual);
        }
    }

    @Override // com.miui.aod.widget.IAodClock
    public boolean handleUpdateNotificationIcons(IAodView iAodView) {
        BigTimeAodView bigTimeAodView;
        if (iAodView == null || (bigTimeAodView = this.mBigTimeAodView) == null) {
            return IAodClock.super.handleUpdateNotificationIcons(iAodView);
        }
        Intrinsics.checkNotNull(bigTimeAodView);
        return bigTimeAodView.handleUpdateNotificationIcons(iAodView);
    }

    @Override // com.miui.aod.widget.IAodClock
    public void updateLayoutPosition(boolean z, boolean z2) {
        int i;
        if (this.mSize == 3) {
            i = z ? getNextPosition(this.mLastPosition) : this.mLastPosition;
            if (i != this.mLastPosition) {
                this.mLastPosition = i;
            }
        } else {
            i = 0;
        }
        BigTimeAodView bigTimeAodView = this.mBigTimeAodView;
        if (bigTimeAodView != null) {
            bigTimeAodView.updatePosition(i, z2);
        }
    }

    @Override // com.miui.aod.widget.OnClockColorChangeListener
    public void updateClockColor(int i) {
        BigTimeAodView bigTimeAodView = this.mBigTimeAodView;
        if (bigTimeAodView != null) {
            bigTimeAodView.updateClockColor();
        }
    }

    public final int getNextPosition(int i) {
        Integer[] numArr = POSITION_ARRAY;
        int indexOf = ArraysKt.indexOf(numArr, Integer.valueOf(i));
        if (indexOf == -1) {
            indexOf = numArr.length - 1;
        }
        return numArr[(indexOf + 1) % numArr.length].intValue();
    }

    /* compiled from: BigTimeClock.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
