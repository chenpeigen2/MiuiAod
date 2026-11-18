package com.miui.aod.util;

import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class ReflectUtil {
    @lombok.SneakyThrows
    public static Object callObjectMethod2(Object obj, Class cls, String str, Class[] clsArr, Object... objArr) {
        Method method = obj.getClass().getMethod(str, clsArr);
        method.setAccessible(true);
        return method.invoke(obj, objArr);
    }

    @lombok.SneakyThrows
    public static Object callObjectMethod(Object obj, String str, Class[] clsArr, Object... objArr) {
        return obj.getClass().getDeclaredMethod(str, clsArr).invoke(obj, objArr);
    }

    @lombok.SneakyThrows
    public static Object callObjectMethod2(Object obj, String str, Class[] clsArr, Object... objArr) {
        return obj.getClass().getMethod(str, clsArr).invoke(obj, objArr);
    }

    @lombok.SneakyThrows
    public static Object callStaticObjectMethod(Class cls, Class cls2, String str, Class[] clsArr, Object... objArr) {
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(null, objArr);
    }

    @lombok.SneakyThrows
    public static void setObjectField(Object obj, String str, Object obj2) {
        Field declaredField = obj.getClass().getDeclaredField(str);
        declaredField.setAccessible(true);
        declaredField.set(obj, obj2);
    }

    @lombok.SneakyThrows
    public static Object getObjectField(Object obj, String str) {
        Field declaredField = obj.getClass().getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    @lombok.SneakyThrows
    public static Object getObjectField(Object obj, String str, Class cls) {
        Field declaredField = obj.getClass().getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    @lombok.SneakyThrows
    public static Object getFieldFromSuperClass(Object obj, String str) {
        if (obj != null && !TextUtils.isEmpty(str)) {
        Class<?> cls = obj.getClass();
        do {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField.get(obj);
            } catch (IllegalAccessException | NoSuchFieldException e) {
                Log.e("ReflectUtil", "error...", e);
                cls = cls.getSuperclass();
            }
        } while (cls != obj.getClass());
        }
        return null;
    }
}
