package com.miui.keyguard.editor.edit.base;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbstractEditor.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class AbstractEditor {
    public final EditCallback editCallback;

    public AbstractEditor(EditCallback editCallback) {
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        this.editCallback = editCallback;
    }

    public final EditCallback getEditCallback() {
        return this.editCallback;
    }
}
