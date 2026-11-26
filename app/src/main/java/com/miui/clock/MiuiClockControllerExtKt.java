package com.miui.clock;

import com.miui.clock.allInOne.AllInOneClockStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MiuiClockControllerExt.kt */
@Metadata
/* loaded from: classes.dex */
public final class MiuiClockControllerExtKt {
    public static /* synthetic */ void setAllInOneClockRectParamsOptional$default(MiuiClockView miuiClockView, AllInOneClockStyle.Region region, float f, float f2, int i, int i2, int i3, Boolean bool, Boolean bool2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            region = null;
        }
        if ((i4 & 2) != 0) {
            f = -1.0f;
        }
        if ((i4 & 4) != 0) {
            f2 = -1.0f;
        }
        if ((i4 & 8) != 0) {
            i = -1;
        }
        if ((i4 & 16) != 0) {
            i2 = -1;
        }
        if ((i4 & 32) != 0) {
            i3 = -1;
        }
        if ((i4 & 64) != 0) {
            bool = null;
        }
        if ((i4 & 128) != 0) {
            bool2 = null;
        }
        setAllInOneClockRectParamsOptional(miuiClockView, region, f, f2, i, i2, i3, bool, bool2);
    }

    public static final void setAllInOneClockRectParamsOptional(MiuiClockView miuiClockView, AllInOneClockStyle.Region region, float f, float f2, int i, int i2, int i3, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(miuiClockView, "<this>");
        if (bool != null) {
            miuiClockView.setAllInOneClockRectParams(region, f, f2, i, i2, i3, bool.booleanValue(), bool2);
        } else {
            miuiClockView.setAllInOneClockRectParams(region, f, f2, i, i2, i3);
        }
    }
}
