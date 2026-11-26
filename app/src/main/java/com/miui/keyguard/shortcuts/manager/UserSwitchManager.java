package com.miui.keyguard.shortcuts.manager;

import android.annotation.SuppressLint;
import android.app.IActivityManager;
import android.app.UserSwitchObserver;
import android.content.Context;
import android.os.RemoteException;
import com.miui.aod.utils.UserHandleUtils;
import com.miui.keyguard.shortcuts.utils.LogUtils;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UserSwitchManager.kt */
@Metadata
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class UserSwitchManager {
    public static final UserSwitchManager INSTANCE = new UserSwitchManager();
    public static Context context;
    public static IActivityManager iActivityManager;
    public static UserSwitchObserver userSwitchObserver;

    public final void init(Context sysuiContext) {
        Intrinsics.checkNotNullParameter(sysuiContext, "sysuiContext");
        context = sysuiContext;
        registerUserSwitchObserver();
    }

    public final void release() {
        IActivityManager iActivityManager2;
        UserSwitchObserver userSwitchObserver2 = userSwitchObserver;
        if (userSwitchObserver2 != null && (iActivityManager2 = iActivityManager) != null) {
            try {
                iActivityManager2.unregisterUserSwitchObserver(userSwitchObserver2);
            } catch (RemoteException e) {
                LogUtils.logE$default(LogUtils.INSTANCE, "UserSwitchManager", String.valueOf(e.getMessage()), null, 4, null);
            }
        }
        iActivityManager = null;
        userSwitchObserver = null;
        context = null;
    }

    public final void registerUserSwitchObserver() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityManager").getDeclaredMethod("getService", new Class[0]);
            declaredMethod.setAccessible(true);
            userSwitchObserver = new UserSwitchObserver() { // from class: com.miui.keyguard.shortcuts.manager.UserSwitchManager$registerUserSwitchObserver$1
                public void onUserSwitchComplete(int i) {
                    Context context2;
                    MiuiShortcutManager miuiShortcutManager = MiuiShortcutManager.INSTANCE;
                    miuiShortcutManager.release();
                    UserHandleUtils.refresh();
                    LogUtils.logD$default(LogUtils.INSTANCE, "UserSwitchManager", "onUserSwitchComplete, currentUserId = " + UserHandleUtils.USER_CURRENT, null, 4, null);
                    context2 = UserSwitchManager.context;
                    if (context2 != null) {
                        miuiShortcutManager.init(context2, true);
                    }
                }
            };
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type android.app.IActivityManager");
            IActivityManager iActivityManager2 = (IActivityManager) invoke;
            iActivityManager = iActivityManager2;
            if (iActivityManager2 != null) {
                iActivityManager2.registerUserSwitchObserver(userSwitchObserver, "UserSwitchManager");
            }
        } catch (Throwable th) {
            LogUtils.logE$default(LogUtils.INSTANCE, "UserSwitchManager", String.valueOf(th.getMessage()), null, 4, null);
        }
    }
}
