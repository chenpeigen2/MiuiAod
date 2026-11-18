package com.miui.aod.doze;

import android.app.Application;
import android.content.Context;

/* loaded from: classes.dex */
public class PluginApplication extends Application {
    public static volatile PluginApplication sInstance;

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return this;
    }

    public PluginApplication(Context context) {
        attachBaseContext(context);
    }

    public static synchronized PluginApplication getInstance(Context context) {
        PluginApplication pluginApplication;
        synchronized (PluginApplication.class) {
            try {
                if (sInstance == null) {
                    sInstance = new PluginApplication(context);
                }
                pluginApplication = sInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pluginApplication;
    }
}
