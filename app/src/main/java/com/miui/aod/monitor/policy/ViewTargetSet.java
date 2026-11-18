package com.miui.aod.monitor.policy;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VisibilityPolicy.kt */
@Metadata
/* loaded from: classes.dex */
public final class ViewTargetSet {
    public final List<ViewTarget> viewTargets;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ViewTargetSet) && Intrinsics.areEqual(this.viewTargets, ((ViewTargetSet) obj).viewTargets);
    }

    public int hashCode() {
        return this.viewTargets.hashCode();
    }

    public String toString() {
        return "ViewTargetSet(viewTargets=" + this.viewTargets + ")";
    }

    public ViewTargetSet(List viewTargets) {
        Intrinsics.checkNotNullParameter(viewTargets, "viewTargets");
        this.viewTargets = (List<ViewTarget>) viewTargets;
    }

    public final List<ViewTarget> getViewTargets() {
        return this.viewTargets;
    }
}
