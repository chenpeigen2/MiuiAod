package com.miui.keyguard.editor.edit.color;

import android.animation.LayoutTransition;
import kotlin.Metadata;

/* compiled from: ColorLayoutTransition.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ColorLayoutTransition extends LayoutTransition {
    public boolean interceptCancel;

    public void cancel(int i) {
        if (this.interceptCancel && i == 2) {
            return;
        }
        super.cancel(i);
    }
}
