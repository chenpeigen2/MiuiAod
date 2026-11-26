package com.miui.keyguard.editor.edit.base;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CombineEditView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class EditData {
    public final Object data;
    public final int eventType;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditData)) {
            return false;
        }
        EditData editData = (EditData) obj;
        return this.eventType == editData.eventType && Intrinsics.areEqual(this.data, editData.data);
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.eventType) * 31;
        Object obj = this.data;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "EditData(eventType=" + this.eventType + ", data=" + this.data + ")";
    }

    public EditData(int i, Object obj) {
        this.eventType = i;
        this.data = obj;
    }

    public final int getEventType() {
        return this.eventType;
    }

    public final Object getData() {
        return this.data;
    }
}
