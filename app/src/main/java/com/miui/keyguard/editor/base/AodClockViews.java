package com.miui.keyguard.editor.base;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AodViewFactory.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AodClockViews {
    public final List clockViews;
    public View rootView;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AodClockViews)) {
            return false;
        }
        AodClockViews aodClockViews = (AodClockViews) obj;
        return Intrinsics.areEqual(this.rootView, aodClockViews.rootView) && Intrinsics.areEqual(this.clockViews, aodClockViews.clockViews);
    }

    public int hashCode() {
        View view = this.rootView;
        return ((view == null ? 0 : view.hashCode()) * 31) + this.clockViews.hashCode();
    }

    public String toString() {
        return "AodClockViews(rootView=" + this.rootView + ", clockViews=" + this.clockViews + ")";
    }

    public AodClockViews(View view, List clockViews) {
        Intrinsics.checkNotNullParameter(clockViews, "clockViews");
        this.rootView = view;
        this.clockViews = clockViews;
    }

    public /* synthetic */ AodClockViews(View view, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : view, (i & 2) != 0 ? new ArrayList() : list);
    }

    public final List getClockViews() {
        return this.clockViews;
    }

    public final View getRootView() {
        return this.rootView;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }
}
