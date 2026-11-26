package com.miui.maml.util;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public class SharedPreferenceHelper {
    private static final int MODE = 0;
    private static final String TAG = "SharedPreferenceHelper";
    private static HashMap<String, SharedPreferenceHelper> sInstanceMap;
    private final SharedPreferences mSharedPreferences;

    public static synchronized SharedPreferenceHelper getInstance(Context context, String str) {
        SharedPreferenceHelper sharedPreferenceHelper;
        synchronized (SharedPreferenceHelper.class) {
            try {
                if (sInstanceMap == null) {
                    sInstanceMap = new HashMap<>();
                }
                sharedPreferenceHelper = sInstanceMap.get(str);
                if (sharedPreferenceHelper == null) {
                    sharedPreferenceHelper = new SharedPreferenceHelper(context, str);
                    sInstanceMap.put(str, sharedPreferenceHelper);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sharedPreferenceHelper;
    }

    private SharedPreferenceHelper(Context context, String str) {
        this.mSharedPreferences = context.getSharedPreferences(str, 0);
    }

    public boolean save(String str, String str2) {
        SharedPreferences.Editor edit = this.mSharedPreferences.edit();
        try {
            edit.putString(str, str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return edit.commit();
    }

    public boolean save(String str, int i) {
        SharedPreferences.Editor edit = this.mSharedPreferences.edit();
        try {
            edit.putInt(str, i);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return edit.commit();
    }

    public boolean save(String str, long j) {
        SharedPreferences.Editor edit = this.mSharedPreferences.edit();
        try {
            edit.putLong(str, j);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return edit.commit();
    }

    public boolean save(String str, boolean z) {
        SharedPreferences.Editor edit = this.mSharedPreferences.edit();
        edit.putBoolean(str, z);
        return edit.commit();
    }

    public boolean save(String str, float f) {
        SharedPreferences.Editor edit = this.mSharedPreferences.edit();
        try {
            edit.putFloat(str, f);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return edit.commit();
    }

    public long load(String str, long j) {
        try {
            return this.mSharedPreferences.getLong(str, j);
        } catch (Exception e) {
            MamlLog.e(TAG, "SharedPreferences load failed " + e.getMessage());
            return j;
        }
    }

    public boolean load(String str, boolean z) {
        try {
            return this.mSharedPreferences.getBoolean(str, z);
        } catch (Exception e) {
            MamlLog.e(TAG, "SharedPreferences load failed " + e.getMessage());
            return z;
        }
    }

    public float load(String str, float f) {
        try {
            return this.mSharedPreferences.getFloat(str, f);
        } catch (Exception e) {
            MamlLog.e(TAG, "SharedPreferences load failed " + e.getMessage());
            return f;
        }
    }

    public int load(String str, int i) {
        try {
            return this.mSharedPreferences.getInt(str, i);
        } catch (Exception e) {
            MamlLog.e(TAG, "SharedPreferences load failed " + e.getMessage());
            return i;
        }
    }

    public Set<String> loadStringSet(String str) {
        return this.mSharedPreferences.getStringSet(str, new HashSet());
    }

    public String load(String str, String str2) {
        try {
            return this.mSharedPreferences.getString(str, str2);
        } catch (Exception e) {
            MamlLog.e(TAG, "SharedPreferences load failed " + e.getMessage());
            return str2;
        }
    }

    public boolean containsKey(String str) {
        return this.mSharedPreferences.contains(str);
    }

    public void deleteKey(String str) {
        SharedPreferences.Editor edit = this.mSharedPreferences.edit();
        edit.remove(str);
        edit.commit();
    }

    public void clearSharePreference() {
        SharedPreferences.Editor edit = this.mSharedPreferences.edit();
        edit.clear();
        edit.commit();
    }
}
