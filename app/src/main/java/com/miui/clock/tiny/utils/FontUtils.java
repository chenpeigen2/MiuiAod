package com.miui.clock.tiny.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@SuppressLint({"NewApi"})
/* loaded from: classes.dex */
public class FontUtils {
    public static Map miSansFontsPathByLocaleCache = new HashMap();
    public static SparseArray miSansTypefaceCacheByFontsPath = new SparseArray();
    public static final Map sMiProTypefaceCache = new ConcurrentHashMap();
    public static final Map sMiSansLangTagCache = new ConcurrentHashMap();
    public static final String[] FALLBACK_FONT = {"fallback-font"};

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface getMiSans(int i) {
        Map map;
        String locale = Locale.getDefault().toString();
        String str = (String) miSansFontsPathByLocaleCache.get(locale);
        if (TextUtils.isEmpty(str)) {
            str = getMiSansGlobalPath();
            if (TextUtils.isEmpty(str)) {
                Log.w("FontUtils", "failed to getMiuiFontPathByLocale, defaultFontPath is null");
                return null;
            }
            miSansFontsPathByLocaleCache.put(locale, str);
            if (!miSansTypefaceCacheByFontsPath.contains(str.hashCode())) {
                map = new HashMap();
                miSansTypefaceCacheByFontsPath.put(str.hashCode(), map);
                if (map == null) {
                    map = (Map) miSansTypefaceCacheByFontsPath.get(str.hashCode());
                }
                if (map != null) {
                    Log.w("FontUtils", "failed to load misans, miSansTypefaceMap is null");
                    return null;
                }
                Typeface typeface = (Typeface) map.get(String.valueOf(i));
                if (typeface == null && (typeface = createMiproTypeface(i)) != null) {
                    map.put(String.valueOf(i), typeface);
                }
                return typeface;
            }
        }
        return null;
    }

    public static String getMiSansGlobalPath() {
        try {
            return (String) Class.forName("miui.util.font.MultiLangHelper").getMethod("getMiuiFontPathByLocale", Locale.class).invoke(null, Locale.getDefault());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Typeface createMiproTypeface(int i) {
        List allMisansFilePath;
        String valueOf = String.valueOf(Locale.getDefault());
        String str = valueOf + "|" + i;
        Map map = sMiProTypefaceCache;
        Typeface typeface = (Typeface) map.get(str);
        if (typeface != null) {
            return typeface;
        }
        try {
            Map map2 = sMiSansLangTagCache;
            String str2 = (String) map2.get(valueOf);
            if (TextUtils.isEmpty(str2) && (allMisansFilePath = getAllMisansFilePath()) != null && !allMisansFilePath.isEmpty()) {
                str2 = getLangByMiuiFontPathReflect((String) allMisansFilePath.get(0));
                if (!TextUtils.isEmpty(str2)) {
                    map2.put(valueOf, str2);
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                Typeface create = Typeface.create("misans-global-" + str2, 0);
                Typeface create2 = create != null ? Typeface.create(create, i, false) : null;
                if (create2 != null) {
                    map.put(str, create2);
                    return create2;
                }
            }
        } catch (Throwable th) {
            Log.w("FontUtils", "createMiproTypeface(global) failed, fallback to file builder. weight=" + i, th);
        }
        Typeface createMiProTypefaceByFilesFallback = createMiProTypefaceByFilesFallback(i);
        if (createMiProTypefaceByFilesFallback != null) {
            sMiProTypefaceCache.put(str, createMiProTypefaceByFilesFallback);
        }
        return createMiProTypefaceByFilesFallback;
    }

    public static String getLangByMiuiFontPathReflect(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (String) Class.forName("miui.util.font.MultiLangHelper").getMethod("getLangByMiuiFontPath", String.class).invoke(null, str);
        } catch (Throwable th) {
            Log.w("FontUtils", "getLangByMiuiFontPathReflect failed. path=" + str, th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface createMiProTypefaceByFilesFallback(int i) {
        Typeface.CustomFallbackBuilder customFallbackBuilder;
        Typeface.CustomFallbackBuilder customFallbackBuilder2;
        Typeface typeface;
        List<String> allMisansFilePath = getAllMisansFilePath();
        if (allMisansFilePath == null || allMisansFilePath.isEmpty()) {
            Log.w("FontUtils", "createMiProTypefaceByFilesFallback: miproFiles is empty");
            return null;
        }
        try {
            customFallbackBuilder = null;
            for (String str : allMisansFilePath) {
                try {
                    if (!TextUtils.isEmpty(str) && new File(str).exists()) {
                        Font.Builder builder = new Font.Builder(new File(str));
                        builder.setFontVariationSettings("'wght' " + i);
                        FontFamily build = new FontFamily.Builder(builder.build()).build();
                        if (customFallbackBuilder == null) {
                            customFallbackBuilder = new Typeface.CustomFallbackBuilder(build);
                        } else {
                            customFallbackBuilder.addCustomFallback(build);
                        }
                    }
                } catch (Throwable th) {
                    Log.w("FontUtils", "createMiProTypefaceByFilesFallback build families failed", th);
                    customFallbackBuilder2 = customFallbackBuilder;
                    if (customFallbackBuilder2 != null) {
                    }
                }
            }
        } catch (Throwable th2) {
            customFallbackBuilder = null;
        }
        customFallbackBuilder2 = customFallbackBuilder;
        if (customFallbackBuilder2 != null) {
            return null;
        }
        try {
            typeface = (Typeface) ReflectUtils.invokeObject(customFallbackBuilder2.getClass(), customFallbackBuilder2, "originBuild", Typeface.class, new Class[0], new Object[0]);
        } catch (Throwable th3) {
            Log.w("FontUtils", "originBuild reflect failed, fallback to builder.build()", th3);
            typeface = null;
        }
        if (typeface == null) {
            try {
                typeface = customFallbackBuilder2.build();
            } catch (Throwable th4) {
                Log.w("FontUtils", "builder.build failed", th4);
                return null;
            }
        } else {
            try {
                ReflectUtils.setValue(typeface, "familyName", String[].class, FALLBACK_FONT);
            } catch (Throwable th5) {
                Log.w("FontUtils", "set familyName failed", th5);
            }
        }
        return Typeface.create(typeface, i, false);
    }

    public static List getAllMisansFilePath() {
        try {
            return (List) Class.forName("miui.util.font.MultiLangHelper").getMethod("getMiproFileList", Locale.class).invoke(null, Locale.getDefault());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean isTibetan(Context context) {
        return context != null && "bo".equals(context.getResources().getConfiguration().locale.getLanguage());
    }

    public static boolean isLongDateLanguage(Context context) {
        if (context == null) {
            return false;
        }
        String language = context.getResources().getConfiguration().locale.getLanguage();
        return "bo".equals(language) || "ug".equals(language);
    }
}
