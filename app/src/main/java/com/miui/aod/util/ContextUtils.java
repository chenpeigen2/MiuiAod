package com.miui.aod.util;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ContextUtils.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class ContextUtils {
    public static final ContextUtils INSTANCE = new ContextUtils();

    public final Object fixClassLoader(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            ContextUtils contextUtils = INSTANCE;
            Resources resources = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            ClassLoader classLoader = context.getClassLoader();
            Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
            contextUtils.fixClassLoader(resources, classLoader);
            return Unit.INSTANCE;
        } catch (Exception e) {
            return Integer.valueOf(Log.e("ContextUtils", "fix classloader for resources & drawable inflater of plugin context failed: " + e));
        }
    }

    @lombok.SneakyThrows
    public final void fixClassLoader(Resources resources, ClassLoader classLoader) {
        Field declaredField = Resources.class.getDeclaredField("mClassLoader");
        declaredField.setAccessible(true);
        declaredField.set(resources, classLoader);
        Constructor<?> constructor = Class.forName("android.graphics.drawable.DrawableInflater").getConstructor(Resources.class, ClassLoader.class);
        constructor.setAccessible(true);
        Object newInstance = constructor.newInstance(resources, classLoader);
        Field declaredField2 = Resources.class.getDeclaredField("mDrawableInflater");
        declaredField2.setAccessible(true);
        declaredField2.set(resources, newInstance);
    }
}
