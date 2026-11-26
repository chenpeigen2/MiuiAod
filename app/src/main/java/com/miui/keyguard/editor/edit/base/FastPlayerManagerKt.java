package com.miui.keyguard.editor.edit.base;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FastPlayerManager.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class FastPlayerManagerKt {
    public static final Lazy playerThread$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.edit.base.FastPlayerManagerKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            HandlerThread playerThread_delegate$lambda$1;
            playerThread_delegate$lambda$1 = FastPlayerManagerKt.playerThread_delegate$lambda$1();
            return playerThread_delegate$lambda$1;
        }
    });
    public static final Lazy playerHandler$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.edit.base.FastPlayerManagerKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Handler playerHandler_delegate$lambda$2;
            playerHandler_delegate$lambda$2 = FastPlayerManagerKt.playerHandler_delegate$lambda$2();
            return playerHandler_delegate$lambda$2;
        }
    });

    public static final HandlerThread getPlayerThread() {
        return (HandlerThread) playerThread$delegate.getValue();
    }

    public static final HandlerThread playerThread_delegate$lambda$1() {
        HandlerThread handlerThread = new HandlerThread("FastPlayerThread");
        handlerThread.start();
        return handlerThread;
    }

    public static final Handler getPlayerHandler() {
        return (Handler) playerHandler$delegate.getValue();
    }

    public static final Handler playerHandler_delegate$lambda$2() {
        return new Handler(getPlayerThread().getLooper());
    }

    public static final void runOnPlayerThread(final Function0 function0) {
        if (Looper.myLooper() == getPlayerThread().getLooper()) {
            function0.invoke();
        } else {
            getPlayerHandler().post(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.FastPlayerManagerKt$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
    }
}
