package com.miui.keyguard.editor.viewmodel;

import kotlin.Metadata;

/* compiled from: EditFragmentViewModel.kt */
@Metadata
/* loaded from: classes2.dex */
public final class IntWrapper {
    public int intValue;
    public boolean onlySet;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntWrapper)) {
            return false;
        }
        IntWrapper intWrapper = (IntWrapper) obj;
        return this.intValue == intWrapper.intValue && this.onlySet == intWrapper.onlySet;
    }

    public int hashCode() {
        return (Integer.hashCode(this.intValue) * 31) + Boolean.hashCode(this.onlySet);
    }

    public String toString() {
        return "IntWrapper(intValue=" + this.intValue + ", onlySet=" + this.onlySet + ")";
    }

    public IntWrapper(int i, boolean z) {
        this.intValue = i;
        this.onlySet = z;
    }

    public final int getIntValue() {
        return this.intValue;
    }

    public final void setIntValue(int i) {
        this.intValue = i;
    }

    public final boolean getOnlySet() {
        return this.onlySet;
    }
}
