package com.miui.clock.tiny.utils;

import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TaskManager.kt */
@Metadata
/* loaded from: classes.dex */
public final class TaskManager {
    public static final int CORE_POOL_SIZE;
    public static final int CPU_COUNT;
    public static final Companion Companion = new Companion(null);
    public static HandlerThread handlerThread;
    public static final AtomicInteger idAtomicInteger;
    public static volatile TaskManager sManager;
    public final ScheduledExecutorService pool;

    public /* synthetic */ TaskManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public TaskManager() {
        ScheduledExecutorService newScheduledThreadPool = java.util.concurrent.Executors.newScheduledThreadPool(CORE_POOL_SIZE, new ThreadFactory() { // from class: com.miui.clock.tiny.utils.TaskManager$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread pool$lambda$0;
                pool$lambda$0 = TaskManager.pool$lambda$0(runnable);
                return pool$lambda$0;
            }
        });
        Intrinsics.checkNotNullExpressionValue(newScheduledThreadPool, "newScheduledThreadPool(...)");
        this.pool = newScheduledThreadPool;
    }

    public static final Thread pool$lambda$0(Runnable runnable) {
        return new Thread(runnable, "TMiuiClock #" + idAtomicInteger.getAndIncrement());
    }

    public final void execute(Runnable runnable) {
        this.pool.execute(runnable);
    }

    public final Looper getBgHandlerLooper() {
        if (handlerThread == null) {
            HandlerThread handlerThread2 = new HandlerThread("TMiuiClockBg");
            handlerThread = handlerThread2;
            Intrinsics.checkNotNull(handlerThread2);
            handlerThread2.start();
        }
        HandlerThread handlerThread3 = handlerThread;
        Intrinsics.checkNotNull(handlerThread3);
        Looper looper = handlerThread3.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        return looper;
    }

    /* compiled from: TaskManager.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final TaskManager getInstance() {
            if (TaskManager.sManager == null) {
                synchronized (TaskManager.class) {
                    try {
                        if (TaskManager.sManager == null) {
                            TaskManager.sManager = new TaskManager(null);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            TaskManager taskManager = TaskManager.sManager;
            Intrinsics.checkNotNull(taskManager);
            return taskManager;
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = availableProcessors;
        CORE_POOL_SIZE = (availableProcessors * 2) + 1;
        idAtomicInteger = new AtomicInteger(1);
    }
}
