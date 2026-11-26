package com.miui.clock.palette;

import kotlin.Metadata;

/* compiled from: ClockPaletteStrategy.kt */
@Metadata
/* loaded from: classes.dex */
public final class SystemState {
    public final boolean advancedVisualEnabled;
    public final boolean advancedVisualEnabled3;
    public final boolean highContrastEnabled;
    public final boolean powerSavingEnabled;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemState)) {
            return false;
        }
        SystemState systemState = (SystemState) obj;
        return this.advancedVisualEnabled == systemState.advancedVisualEnabled && this.highContrastEnabled == systemState.highContrastEnabled && this.powerSavingEnabled == systemState.powerSavingEnabled && this.advancedVisualEnabled3 == systemState.advancedVisualEnabled3;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.advancedVisualEnabled) * 31) + Boolean.hashCode(this.highContrastEnabled)) * 31) + Boolean.hashCode(this.powerSavingEnabled)) * 31) + Boolean.hashCode(this.advancedVisualEnabled3);
    }

    public String toString() {
        return "SystemState(advancedVisualEnabled=" + this.advancedVisualEnabled + ", highContrastEnabled=" + this.highContrastEnabled + ", powerSavingEnabled=" + this.powerSavingEnabled + ", advancedVisualEnabled3=" + this.advancedVisualEnabled3 + ')';
    }

    public SystemState(boolean z, boolean z2, boolean z3, boolean z4) {
        this.advancedVisualEnabled = z;
        this.highContrastEnabled = z2;
        this.powerSavingEnabled = z3;
        this.advancedVisualEnabled3 = z4;
    }

    public final boolean getAdvancedVisualEnabled() {
        return this.advancedVisualEnabled;
    }
}
