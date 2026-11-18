package com.miui.aod.monitor.policy;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VisibilityPolicy.kt */
@Metadata
/* loaded from: classes.dex */
public abstract class ViewSelector {
    public /* synthetic */ ViewSelector(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: VisibilityPolicy.kt */
    @Metadata
    public static final class ByIdName extends ViewSelector {
        public final String idName;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ByIdName) && Intrinsics.areEqual(this.idName, ((ByIdName) obj).idName);
        }

        public int hashCode() {
            return this.idName.hashCode();
        }

        public String toString() {
            return "ByIdName(idName=" + this.idName + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ByIdName(String idName) {
            super(null);
            Intrinsics.checkNotNullParameter(idName, "idName");
            this.idName = idName;
        }

        public final String getIdName() {
            return this.idName;
        }
    }

    public ViewSelector() {
    }
}
