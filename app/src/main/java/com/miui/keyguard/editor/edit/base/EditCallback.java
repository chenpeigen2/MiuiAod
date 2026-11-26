package com.miui.keyguard.editor.edit.base;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbstractEditor.kt */
@Metadata
/* loaded from: classes2.dex */
public interface EditCallback {

    /* compiled from: AbstractEditor.kt */
    @Metadata
    public static final class DefaultImpls {
        public static Object getData(EditCallback editCallback, String key, Object... params) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(params, "params");
            return null;
        }
    }

    Object getData(String str, Object... objArr);

    void onEdited(int i, Object obj);
}
