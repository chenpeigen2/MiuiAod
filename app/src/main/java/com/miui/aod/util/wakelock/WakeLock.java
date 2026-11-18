package com.miui.aod.util.wakelock;

import android.content.Context;
import android.os.PowerManager;
import android.util.Log;
import com.miui.aod.Utils;

/* loaded from: classes.dex */
public interface WakeLock {
    void acquire(String str);

    void release(String str);

    default void setMaxAcquireTime(long j) {
    }

    default Runnable wrap(Runnable runnable) {
        return wrapImpl(this, runnable);
    }

    default Runnable wrapWithLog(Runnable runnable, String str) {
        return wrapImplWithLog(this, runnable, str);
    }

    static WakeLock wrap(Context context, String str) {
        return wrap(context, str, 20000L);
    }

    static WakeLock wrap(Context context, String str, long j) {
        return wrap(createPartialInner(context, str), j);
    }

    static PowerManager.WakeLock createPartialInner(Context context, String str) {
        return ((PowerManager) context.getSystemService(PowerManager.class)).newWakeLock(1, str);
    }

    static PowerManager.WakeLock createPartialInner(PowerManager powerManager, String str) {
        return powerManager.newWakeLock(1, str);
    }

    static PowerManager.WakeLock createDrawInner(Context context, String str) {
        return ((PowerManager) context.getSystemService(PowerManager.class)).newWakeLock(128, str);
    }

    static PowerManager.WakeLock createDrawInner(PowerManager powerManager, String str) {
        return powerManager.newWakeLock(128, str);
    }

    static Runnable wrapImpl(WakeLock wakeLock, Runnable runnable) {
        return wrapImplWithLog(wakeLock, runnable, "wrap");
    }

    static Runnable wrapImplWithLog(final WakeLock wakeLock, final Runnable runnable, final String str) {
        wakeLock.acquire(str);
        return new Runnable() { // from class: com.miui.aod.util.wakelock.WakeLock$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WakeLock.m551$r8$lambda$pwloA2KmxTNlnYfEpU8sMbsta4(runnable, wakeLock, str);
            }
        };
    }

    /* renamed from: $r8$lambda$pwloA2KmxTN-lnYfEpU8sMbsta4, reason: not valid java name */
    static /* synthetic */ void m551$r8$lambda$pwloA2KmxTNlnYfEpU8sMbsta4(Runnable runnable, WakeLock wakeLock, String str) {
        try {
            runnable.run();
        } finally {
            wakeLock.release(str);
        }
    }

    static WakeLock wrapForAnimation(Context context, String str) {
        return wrapForAnimation(context, str, 20000L);
    }

    static WakeLock wrapForAnimation(Context context, String str, long j) {
        return wrapForAnimation(context, str, j, false);
    }

    static WakeLock wrapForAnimation(Context context, String str, long j, boolean z) {
        PowerManager.WakeLock createDrawInner = createDrawInner(context, str + ":draw");
        PowerManager.WakeLock createPartialInner = createPartialInner(context, str + ":cpu");
        createDrawInner.setReferenceCounted(z);
        createPartialInner.setReferenceCounted(z);
        final WakeLock drawLock = wrap(createDrawInner, j);
        final WakeLock cpuLock = wrap(createPartialInner, j);
        return new WakeLock() { // from class: com.miui.aod.util.wakelock.WakeLock.1
            @Override // com.miui.aod.util.wakelock.WakeLock
            public void acquire(String str2) {
                cpuLock.acquire(str2 + ":cpu");
                drawLock.acquire(str2 + ":draw");
            }

            @Override // com.miui.aod.util.wakelock.WakeLock
            public void release(String str2) {
                drawLock.release(str2 + ":draw");
                cpuLock.release(str2 + ":cpu");
            }

            @Override // com.miui.aod.util.wakelock.WakeLock
            public void setMaxAcquireTime(long j2) {
                drawLock.setMaxAcquireTime(j2);
                cpuLock.setMaxAcquireTime(j2);
            }
        };
    }

    static WakeLock wrap(PowerManager.WakeLock wakeLock) {
        return wrap(wakeLock, 20000L);
    }

    static WakeLock wrap(final PowerManager.WakeLock wakeLock, final long j) {
        return new WakeLock() { // from class: com.miui.aod.util.wakelock.WakeLock.2
            public long innerMaxTimeOut = j;

            @Override // com.miui.aod.util.wakelock.WakeLock
            public void acquire(String str) {
                if (Utils.isAodProcess()) {
                    return;
                }
                Log.d("AODWakeLock", "longWakeLock : acquire from:" + str + " inner :" + wakeLock.isHeld());
                wakeLock.acquire(this.innerMaxTimeOut);
            }

            @Override // com.miui.aod.util.wakelock.WakeLock
            public void release(String str) {
                if (Utils.isAodProcess()) {
                    return;
                }
                Log.d("AODWakeLock", "longWakeLock : release from:" + str + " hold:" + wakeLock.isHeld());
                if (wakeLock.isHeld()) {
                    wakeLock.release();
                }
                Log.d("AODWakeLock", "longWakeLock : release after:" + str + " hold:" + wakeLock.isHeld());
            }

            @Override // com.miui.aod.util.wakelock.WakeLock
            public void setMaxAcquireTime(long j2) {
                this.innerMaxTimeOut = j2;
            }
        };
    }
}
