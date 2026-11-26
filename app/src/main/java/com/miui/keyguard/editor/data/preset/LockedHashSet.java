package com.miui.keyguard.editor.data.preset;

import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: FontFilter.kt */
@Metadata
/* loaded from: classes2.dex */
public final class LockedHashSet<T> extends LinkedHashSet<T> {
    public final Mutex mutexLock = MutexKt.Mutex(false);

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return getSize();
    }

    public final Mutex getMutexLock() {
        return this.mutexLock;
    }
}
