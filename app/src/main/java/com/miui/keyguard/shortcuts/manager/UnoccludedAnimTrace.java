package com.miui.keyguard.shortcuts.manager;

import android.os.Trace;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* compiled from: TraceTagManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class UnoccludedAnimTrace {
    public static final UnoccludedAnimTrace INSTANCE = new UnoccludedAnimTrace();
    public static final int TRACE_COOKIE_UNOCCLUDED_LEASH_HIDE = -1538566676;
    public static final AtomicBoolean traceStartedForLeashHide = new AtomicBoolean(false);

    public final void startForLeashHide() {
        if (traceStartedForLeashHide.getAndSet(true)) {
            return;
        }
        Trace.beginAsyncSection("KeyguardAnim-ShortcutUnocc-leashHide", TRACE_COOKIE_UNOCCLUDED_LEASH_HIDE);
    }

    public final void endForLeashHide() {
        if (traceStartedForLeashHide.getAndSet(false)) {
            Trace.endAsyncSection("KeyguardAnim-ShortcutUnocc-leashHide", TRACE_COOKIE_UNOCCLUDED_LEASH_HIDE);
        }
    }
}
