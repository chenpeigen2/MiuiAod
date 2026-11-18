package com.miui.aod.flip;

import android.content.Context;
import android.util.Log;
import com.miui.aod.Utils;
import com.miui.aod.resource.CachedSettings;
import com.miui.aod.widget.Direction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FlipLinkageStyleController.kt */
@Metadata
/* loaded from: classes.dex */
public final class FlipLinkageStyleController {
    public static boolean isFlipped;
    public static final FlipLinkageStyleController INSTANCE = new FlipLinkageStyleController();
    public static Direction orientation = Direction.CAMERA_CUTOUT_ON_NONE;

    public final void setFlipped(boolean z) {
        isFlipped = z;
    }

    public final boolean isFlipped() {
        return isFlipped;
    }

    public final void updateClockOrientation(Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        orientation = direction;
    }

    public final Direction getClockOrientation() {
        return orientation;
    }

    public final void reset() {
        Log.d("FlipLinkageStyleController", "reset");
        isFlipped = false;
        orientation = Direction.CAMERA_CUTOUT_ON_NONE;
    }

    public final boolean isFlipAodEnable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CachedSettings.Secure.getInt(context, "doze_always_on", 0) == 1;
    }

    public final boolean isUsingFlip(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Utils.isFlipDevice() && isFlipAodEnable(context);
    }
}
