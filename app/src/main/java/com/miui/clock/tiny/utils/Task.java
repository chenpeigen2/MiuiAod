package com.miui.clock.tiny.utils;

import android.os.Handler;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Task.kt */
@Metadata
/* loaded from: classes.dex */
public final class Task {
    public static final Companion Companion = new Companion(null);
    public static Handler mBgHandler;

    /* compiled from: Task.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void postBgTask(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            if (Task.mBgHandler == null) {
                Task.mBgHandler = new Handler(TaskManager.Companion.getInstance().getBgHandlerLooper());
            }
            Handler handler = Task.mBgHandler;
            Intrinsics.checkNotNull(handler);
            handler.post(runnable);
        }

        public final void removeBgTask(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            if (Task.mBgHandler == null) {
                Task.mBgHandler = new Handler(TaskManager.Companion.getInstance().getBgHandlerLooper());
            }
            Handler handler = Task.mBgHandler;
            Intrinsics.checkNotNull(handler);
            handler.removeCallbacks(runnable);
        }

        public final void run(Runnable runnable) {
            TaskManager.Companion.getInstance().execute(runnable);
        }
    }
}
