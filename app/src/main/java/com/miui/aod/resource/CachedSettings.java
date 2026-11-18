package com.miui.aod.resource;

import android.content.Context;
import android.os.Looper;
import androidx.collection.ArrayMap;
import com.miui.aod.Utils;
import com.miui.aod.utils.MiuiSettingsUtils;
import java.util.Map;

/* loaded from: classes.dex */
public interface CachedSettings {
    public static final Map cacheBoolean = new ArrayMap();

    public interface Callable<V> extends java.util.concurrent.Callable<V> {
        @Override // java.util.concurrent.Callable
        V call();
    }

    public interface Secure {
        public static final Map cache = new ArrayMap();

        static int getInt(Context context, String str, int i) {
            synchronized (CachedSettings.class) {
                try {
                    if (Looper.myLooper() == Looper.getMainLooper() && !Utils.isAodProcess()) {
                        Map map = cache;
                        Integer num = (Integer) map.get(str);
                        if (num == null) {
                            num = Integer.valueOf(MiuiSettingsUtils.Secure.getInt(context.getContentResolver(), str, i));
                            map.put(str, num);
                        }
                        return num.intValue();
                    }
                    return MiuiSettingsUtils.Secure.getInt(context.getContentResolver(), str, i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static boolean getBoolean(String str, Callable callable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Map map = cacheBoolean;
            Boolean bool = (Boolean) map.get(str);
            if (bool == null) {
                bool = (Boolean) callable.call();
                map.put(str, bool);
            }
            return bool.booleanValue();
        }
        return ((Boolean) callable.call()).booleanValue();
    }

    static void cleanCache() {
        Secure.cache.clear();
    }
}
