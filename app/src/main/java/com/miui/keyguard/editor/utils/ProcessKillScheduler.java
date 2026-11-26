package com.miui.keyguard.editor.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProcessKillScheduler.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ProcessKillScheduler {
    public final Function0 beforeKill;
    public final long delayMs;
    public final Lazy handler$delegate;
    public volatile boolean isBackupOrRestoreInProgress;
    public final Runnable killRunnable;
    public final Function0 shouldKill;
    public final String tag;

    public static final boolean _init_$lambda$0() {
        return true;
    }

    public ProcessKillScheduler(String tag, long j, Function0 shouldKill, Function0 beforeKill) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(shouldKill, "shouldKill");
        Intrinsics.checkNotNullParameter(beforeKill, "beforeKill");
        this.tag = tag;
        this.delayMs = j;
        this.shouldKill = shouldKill;
        this.beforeKill = beforeKill;
        this.handler$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.utils.ProcessKillScheduler$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Handler handler_delegate$lambda$2;
                handler_delegate$lambda$2 = ProcessKillScheduler.handler_delegate$lambda$2(ProcessKillScheduler.this);
                return handler_delegate$lambda$2;
            }
        });
        this.killRunnable = new Runnable() { // from class: com.miui.keyguard.editor.utils.ProcessKillScheduler$killRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                Function0 function0;
                Function0 function02;
                String str;
                String str2;
                Handler handler;
                long j2;
                String str3;
                Handler handler2;
                long j3;
                if (ProcessKillScheduler.this.isBackupOrRestoreInProgress()) {
                    str3 = ProcessKillScheduler.this.tag;
                    Log.i(str3, "backup or restore in progress, delay killing");
                    handler2 = ProcessKillScheduler.this.getHandler();
                    j3 = ProcessKillScheduler.this.delayMs;
                    handler2.postDelayed(this, j3);
                    return;
                }
                function0 = ProcessKillScheduler.this.shouldKill;
                if (!((Boolean) function0.invoke()).booleanValue()) {
                    str2 = ProcessKillScheduler.this.tag;
                    Log.i(str2, "should not kill now, retry later");
                    handler = ProcessKillScheduler.this.getHandler();
                    j2 = ProcessKillScheduler.this.delayMs;
                    handler.postDelayed(this, j2);
                    return;
                }
                function02 = ProcessKillScheduler.this.beforeKill;
                function02.invoke();
                str = ProcessKillScheduler.this.tag;
                Log.i(str, "killing process pid=" + android.os.Process.myPid());
                android.os.Process.killProcess(android.os.Process.myPid());
            }
        };
    }

    public /* synthetic */ ProcessKillScheduler(String str, long j, Function0 function0, Function0 function02, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, (i & 4) != 0 ? new Function0() { // from class: com.miui.keyguard.editor.utils.ProcessKillScheduler$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean _init_$lambda$0;
                _init_$lambda$0 = ProcessKillScheduler._init_$lambda$0();
                return Boolean.valueOf(_init_$lambda$0);
            }
        } : function0, (i & 8) != 0 ? new Function0() { // from class: com.miui.keyguard.editor.utils.ProcessKillScheduler$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function02);
    }

    public final boolean isBackupOrRestoreInProgress() {
        return this.isBackupOrRestoreInProgress;
    }

    public final void setBackupOrRestoreInProgress(boolean z) {
        Log.i(this.tag, "setBackupOrRestoreInProgress: " + z);
        this.isBackupOrRestoreInProgress = z;
    }

    public final Handler getHandler() {
        return (Handler) this.handler$delegate.getValue();
    }

    public static final Handler handler_delegate$lambda$2(ProcessKillScheduler processKillScheduler) {
        HandlerThread handlerThread = new HandlerThread("KillScheduler-" + processKillScheduler.tag);
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    public final void schedule() {
        Log.i(this.tag, "schedule kill after " + this.delayMs + "ms");
        getHandler().removeCallbacks(this.killRunnable);
        getHandler().postDelayed(this.killRunnable, this.delayMs);
    }

    public final void cancel() {
        Log.i(this.tag, "cancel scheduled kill");
        getHandler().removeCallbacks(this.killRunnable);
    }
}
