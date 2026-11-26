package com.miui.keyguard.editor.homepage.view.generator;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: BaseItemViewFactoryImpl.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FactoryParams {
    public final boolean isHistory;
    public final boolean isPreset;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FactoryParams)) {
            return false;
        }
        FactoryParams factoryParams = (FactoryParams) obj;
        return this.isPreset == factoryParams.isPreset && this.isHistory == factoryParams.isHistory;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isPreset) * 31) + Boolean.hashCode(this.isHistory);
    }

    public String toString() {
        return "FactoryParams(isPreset=" + this.isPreset + ", isHistory=" + this.isHistory + ")";
    }

    public FactoryParams(boolean z, boolean z2) {
        this.isPreset = z;
        this.isHistory = z2;
    }

    public /* synthetic */ FactoryParams(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? false : z2);
    }

    public final boolean isPreset() {
        return this.isPreset;
    }

    public final boolean isHistory() {
        return this.isHistory;
    }
}
