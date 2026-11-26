package com.miui.keyguard.editor.guidance;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GuidanceAdapter.kt */
@Metadata
/* loaded from: classes2.dex */
public final class GuidanceItem {
    public final String text = null;
    public final Uri uri = null;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuidanceItem)) {
            return false;
        }
        GuidanceItem guidanceItem = (GuidanceItem) obj;
        return Intrinsics.areEqual(this.uri, guidanceItem.uri) && Intrinsics.areEqual(this.text, guidanceItem.text);
    }

    public int hashCode() {
        return (this.uri.hashCode() * 31) + this.text.hashCode();
    }

    public String toString() {
        return "GuidanceItem(uri=" + this.uri + ", text=" + this.text + ")";
    }

    public final String getText() {
        return this.text;
    }

    public final Uri getUri() {
        return this.uri;
    }
}
