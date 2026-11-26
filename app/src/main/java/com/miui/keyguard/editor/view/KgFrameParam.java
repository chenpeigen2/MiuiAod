package com.miui.keyguard.editor.view;

import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: KgFrame.kt */
@Metadata
/* loaded from: classes2.dex */
public final class KgFrameParam {
    public int contentDescriptionResId;
    public int gravity;
    public int id;
    public int layoutDirection;
    public Rect rect;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KgFrameParam)) {
            return false;
        }
        KgFrameParam kgFrameParam = (KgFrameParam) obj;
        return this.id == kgFrameParam.id && Intrinsics.areEqual(this.rect, kgFrameParam.rect) && this.contentDescriptionResId == kgFrameParam.contentDescriptionResId;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + this.rect.hashCode()) * 31) + Integer.hashCode(this.contentDescriptionResId);
    }

    public String toString() {
        return "KgFrameParam(id=" + this.id + ", rect=" + this.rect + ", contentDescriptionResId=" + this.contentDescriptionResId + ")";
    }

    public KgFrameParam(int i, Rect rect, int i2) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.id = i;
        this.rect = rect;
        this.contentDescriptionResId = i2;
        this.layoutDirection = -1;
    }

    public final int getId() {
        return this.id;
    }

    public final Rect getRect() {
        return this.rect;
    }

    public final int getContentDescriptionResId() {
        return this.contentDescriptionResId;
    }

    public final int getGravity() {
        return this.gravity;
    }

    public final int getLayoutDirection() {
        return this.layoutDirection;
    }

    public final void setLayoutDirection(int i) {
        this.layoutDirection = i;
    }
}
