package com.miui.keyguard.editor.data.util;

import android.util.Log;
import kotlin.Metadata;

/* compiled from: DataUtil.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DataUtilKt {
    public static final void throwIfDebug(String str) {
        Log.i("Editor", "ThrowIfDebug: " + str + "false");
    }
}
