package com.miui.keyguard.editor.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ViewStyler.kt */
@Metadata
/* loaded from: classes2.dex */
public enum BlurMode {
    CLEAR(0),
    MODE1(1),
    MODE2(2);

    public final int mode;

    public static final /* synthetic */ BlurMode[] $values() {
        return new BlurMode[]{CLEAR, MODE1, MODE2};
    }

    BlurMode(int i2) {
        this.mode = i2;
    }

    public final int getMode() {
        return this.mode;
    }
}
