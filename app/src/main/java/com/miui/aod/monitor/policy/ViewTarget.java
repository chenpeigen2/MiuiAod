package com.miui.aod.monitor.policy;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VisibilityPolicy.kt */
@Metadata
/* loaded from: classes.dex */
public final class ViewTarget {
    public final String label;
    public final ViewSelector selector;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewTarget)) {
            return false;
        }
        ViewTarget viewTarget = (ViewTarget) obj;
        return Intrinsics.areEqual(this.label, viewTarget.label) && Intrinsics.areEqual(this.selector, viewTarget.selector);
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + this.selector.hashCode();
    }

    public String toString() {
        return "ViewTarget(label=" + this.label + ", selector=" + this.selector + ")";
    }

    public ViewTarget(String label, ViewSelector selector) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(selector, "selector");
        this.label = label;
        this.selector = selector;
    }

    public final String getLabel() {
        return this.label;
    }

    public final ViewSelector getSelector() {
        return this.selector;
    }
}
