package com.miui.keyguard.editor.homepage.bean;

import kotlin.Metadata;

/* compiled from: RemoveInfo.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RemoveInfo {
    public final int position;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RemoveInfo) && this.position == ((RemoveInfo) obj).position;
    }

    public int hashCode() {
        return Integer.hashCode(this.position);
    }

    public String toString() {
        return "RemoveInfo(position=" + this.position + ")";
    }

    public RemoveInfo(int i) {
        this.position = i;
    }

    public final int getPosition() {
        return this.position;
    }
}
