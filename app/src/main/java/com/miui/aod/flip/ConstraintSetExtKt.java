package com.miui.aod.flip;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.miui.aod.widget.Direction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConstraintSetExt.kt */
@Metadata
/* loaded from: classes.dex */
public final class ConstraintSetExtKt {
    public static final void splicing(ConstraintSet constraintSet, Ids ids, Direction direction, ConstraintLayout layout) {
        Intrinsics.checkNotNullParameter(constraintSet, "<this>");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(layout, "layout");
        constraintSet.clone(layout);
        if (direction == Direction.CAMERA_CUTOUT_ON_THE_LEFT) {
            constraintSet.clear(ids.getClockInfoContainerId(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 2);
            constraintSet.connect(ids.getClockInfoContainerId(), 1, ids.getParent(), 1);
            constraintSet.connect(ids.getClockInfoContainerId(), 2, ids.getParent(), 2);
        } else if (direction == Direction.CAMERA_CUTOUT_ON_THE_RIGHT) {
            constraintSet.clear(ids.getClockInfoContainerId(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 2);
            constraintSet.connect(ids.getClockInfoContainerId(), 1, ids.getParent(), 1);
            constraintSet.connect(ids.getClockInfoContainerId(), 2, ids.getGideLineVerticalId(), 2);
        }
        constraintSet.applyTo(layout);
    }

    public static final void classic(ConstraintSet constraintSet, Ids ids, Direction direction, ConstraintLayout layout) {
        Intrinsics.checkNotNullParameter(constraintSet, "<this>");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(layout, "layout");
        constraintSet.clone(layout);
        if (direction == Direction.CAMERA_CUTOUT_ON_THE_LEFT) {
            constraintSet.clear(ids.getClockInfoContainerId(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 2);
            constraintSet.connect(ids.getClockInfoContainerId(), 1, ids.getGideLineVerticalId(), 1);
            constraintSet.connect(ids.getClockInfoContainerId(), 2, ids.getParent(), 2);
            constraintSet.clear(ids.getClockContainerId(), 1);
            constraintSet.clear(ids.getClockContainerId(), 2);
            constraintSet.connect(ids.getClockContainerId(), 2, ids.getParent(), 2);
        } else if (direction == Direction.CAMERA_CUTOUT_ON_THE_RIGHT) {
            constraintSet.clear(ids.getClockInfoContainerId(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 2);
            constraintSet.connect(ids.getClockInfoContainerId(), 1, ids.getParent(), 1);
            constraintSet.connect(ids.getClockInfoContainerId(), 2, ids.getGideLineVerticalId(), 2);
            constraintSet.clear(ids.getClockContainerId(), 1);
            constraintSet.clear(ids.getClockContainerId(), 2);
            constraintSet.connect(ids.getClockContainerId(), 1, ids.getParent(), 1);
        }
        constraintSet.applyTo(layout);
    }

    public static final void doodle(ConstraintSet constraintSet, Ids ids, Direction direction, ConstraintLayout layout) {
        Intrinsics.checkNotNullParameter(constraintSet, "<this>");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(layout, "layout");
        constraintSet.clone(layout);
        if (direction == Direction.CAMERA_CUTOUT_ON_THE_LEFT) {
            constraintSet.clear(ids.getClockInfoContainerId(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 2);
            constraintSet.connect(ids.getClockInfoContainerId(), 1, ids.getGideLineVerticalId(), 1);
            constraintSet.connect(ids.getClockInfoContainerId(), 2, ids.getParent(), 2);
            constraintSet.clear(ids.getClockContainerId(), 1);
            constraintSet.clear(ids.getClockContainerId(), 2);
            constraintSet.connect(ids.getClockContainerId(), 1, ids.getGideLineVerticalId(), 1);
            constraintSet.connect(ids.getClockContainerId(), 2, ids.getParent(), 2);
        } else if (direction == Direction.CAMERA_CUTOUT_ON_THE_RIGHT) {
            constraintSet.clear(ids.getClockInfoContainerId(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 2);
            constraintSet.connect(ids.getClockInfoContainerId(), 1, ids.getParent(), 1);
            constraintSet.connect(ids.getClockInfoContainerId(), 2, ids.getGideLineVerticalId(), 2);
            constraintSet.clear(ids.getClockContainerId(), 1);
            constraintSet.clear(ids.getClockContainerId(), 2);
            constraintSet.connect(ids.getClockContainerId(), 1, ids.getParent(), 1);
            constraintSet.connect(ids.getClockContainerId(), 2, ids.getGideLineVerticalId(), 2);
        }
        constraintSet.applyTo(layout);
    }

    public static final void pets(ConstraintSet constraintSet, Ids ids, Direction direction, ConstraintLayout layout) {
        Intrinsics.checkNotNullParameter(constraintSet, "<this>");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(layout, "layout");
        constraintSet.clone(layout);
        if (direction == Direction.CAMERA_CUTOUT_ON_THE_LEFT) {
            constraintSet.clear(ids.getClockContainerId(), 1);
            constraintSet.clear(ids.getClockContainerId(), 2);
            constraintSet.connect(ids.getClockContainerId(), 2, ids.getParent(), 2);
            constraintSet.clear(ids.getClockInfoContainerId(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 2);
            constraintSet.connect(ids.getClockInfoContainerId(), 1, ids.getClockContainerId(), 1);
            constraintSet.connect(ids.getClockInfoContainerId(), 2, ids.getParent(), 2);
        } else if (direction == Direction.CAMERA_CUTOUT_ON_THE_RIGHT) {
            constraintSet.clear(ids.getClockContainerId(), 1);
            constraintSet.clear(ids.getClockContainerId(), 2);
            constraintSet.connect(ids.getClockContainerId(), 1, ids.getParent(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 2);
            constraintSet.connect(ids.getClockInfoContainerId(), 1, ids.getClockContainerId(), 1);
            constraintSet.connect(ids.getClockInfoContainerId(), 2, ids.getGideLineVerticalId(), 2);
        }
        constraintSet.applyTo(layout);
    }

    public static final void bubble(ConstraintSet constraintSet, Ids ids, Direction direction, ConstraintLayout layout) {
        Intrinsics.checkNotNullParameter(constraintSet, "<this>");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(layout, "layout");
        constraintSet.clone(layout);
        if (direction == Direction.CAMERA_CUTOUT_ON_THE_LEFT) {
            constraintSet.clear(ids.getClockInfoContainerId(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 2);
            constraintSet.connect(ids.getClockInfoContainerId(), 1, ids.getGideLineVerticalId(), 1);
            constraintSet.connect(ids.getClockInfoContainerId(), 2, ids.getParent(), 2);
            constraintSet.clear(ids.getClockContainerId(), 1);
            constraintSet.clear(ids.getClockContainerId(), 2);
            constraintSet.connect(ids.getClockContainerId(), 1, ids.getGideLineVerticalId(), 1);
            constraintSet.connect(ids.getClockContainerId(), 2, ids.getParent(), 2);
        } else if (direction == Direction.CAMERA_CUTOUT_ON_THE_RIGHT) {
            constraintSet.clear(ids.getClockInfoContainerId(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 2);
            constraintSet.connect(ids.getClockInfoContainerId(), 1, ids.getParent(), 1);
            constraintSet.connect(ids.getClockInfoContainerId(), 2, ids.getGideLineVerticalId(), 2);
            constraintSet.clear(ids.getClockContainerId(), 1);
            constraintSet.clear(ids.getClockContainerId(), 2);
            constraintSet.connect(ids.getClockContainerId(), 1, ids.getParent(), 1);
            constraintSet.connect(ids.getClockContainerId(), 2, ids.getGideLineVerticalId(), 2);
        }
        constraintSet.applyTo(layout);
    }

    public static final void interactive_Pets(ConstraintSet constraintSet, Ids ids, Direction direction, ConstraintLayout layout) {
        Intrinsics.checkNotNullParameter(constraintSet, "<this>");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(layout, "layout");
        constraintSet.clone(layout);
        if (direction == Direction.CAMERA_CUTOUT_ON_THE_LEFT) {
            constraintSet.clear(ids.getClockInfoContainerId(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 2);
            constraintSet.connect(ids.getClockInfoContainerId(), 1, ids.getGideLineVerticalId(), 1);
            constraintSet.connect(ids.getClockInfoContainerId(), 2, ids.getParent(), 2);
            constraintSet.clear(ids.getClockContainerId(), 1);
            constraintSet.clear(ids.getClockContainerId(), 2);
            constraintSet.connect(ids.getClockContainerId(), 1, ids.getGideLineVerticalId(), 1);
            constraintSet.connect(ids.getClockContainerId(), 2, ids.getParent(), 2);
        } else if (direction == Direction.CAMERA_CUTOUT_ON_THE_RIGHT) {
            constraintSet.clear(ids.getClockInfoContainerId(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 2);
            constraintSet.connect(ids.getClockInfoContainerId(), 1, ids.getParent(), 1);
            constraintSet.connect(ids.getClockInfoContainerId(), 2, ids.getGideLineVerticalId(), 2);
            constraintSet.clear(ids.getClockContainerId(), 1);
            constraintSet.clear(ids.getClockContainerId(), 2);
            constraintSet.connect(ids.getClockContainerId(), 1, ids.getParent(), 1);
            constraintSet.connect(ids.getClockContainerId(), 2, ids.getGideLineVerticalId(), 2);
        }
        constraintSet.applyTo(layout);
    }

    public static final void ai_Pets(ConstraintSet constraintSet, Ids ids, Direction direction, ConstraintLayout layout) {
        Intrinsics.checkNotNullParameter(constraintSet, "<this>");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(layout, "layout");
        constraintSet.clone(layout);
        if (direction == Direction.CAMERA_CUTOUT_ON_THE_LEFT) {
            constraintSet.clear(ids.getClockInfoContainerId(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 2);
            constraintSet.connect(ids.getClockInfoContainerId(), 1, ids.getGideLineVerticalId(), 1);
            constraintSet.connect(ids.getClockInfoContainerId(), 2, ids.getParent(), 2);
            constraintSet.clear(ids.getClockContainerId(), 1);
            constraintSet.clear(ids.getClockContainerId(), 2);
            constraintSet.connect(ids.getClockContainerId(), 1, ids.getGideLineVerticalId(), 1);
            constraintSet.connect(ids.getClockContainerId(), 2, ids.getParent(), 2);
        } else if (direction == Direction.CAMERA_CUTOUT_ON_THE_RIGHT) {
            constraintSet.clear(ids.getClockInfoContainerId(), 1);
            constraintSet.clear(ids.getClockInfoContainerId(), 2);
            constraintSet.connect(ids.getClockInfoContainerId(), 1, ids.getParent(), 1);
            constraintSet.connect(ids.getClockInfoContainerId(), 2, ids.getGideLineVerticalId(), 2);
            constraintSet.clear(ids.getClockContainerId(), 1);
            constraintSet.clear(ids.getClockContainerId(), 2);
            constraintSet.connect(ids.getClockContainerId(), 1, ids.getParent(), 1);
            constraintSet.connect(ids.getClockContainerId(), 2, ids.getGideLineVerticalId(), 2);
        }
        constraintSet.applyTo(layout);
    }
}
