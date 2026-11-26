package com.miui.keyguard.editor.utils;

import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewStyler.kt */
@Metadata
/* loaded from: classes2.dex */
public final class InvokeCache {
    public static final InvokeCache INSTANCE = new InvokeCache();
    public static final Lazy cache$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.utils.InvokeCache$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Map cache_delegate$lambda$0;
            cache_delegate$lambda$0 = InvokeCache.cache_delegate$lambda$0();
            return cache_delegate$lambda$0;
        }
    });

    public final Map getCache() {
        return (Map) cache$delegate.getValue();
    }

    public static final Map cache_delegate$lambda$0() {
        return new LinkedHashMap();
    }

    public static /* synthetic */ Method getOrCacheMethod$default(InvokeCache invokeCache, String str, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return invokeCache.getOrCacheMethod(str, i, function1);
    }

    public final Method getOrCacheMethod(String methodKey, int i, Function1 block) {
        Intrinsics.checkNotNullParameter(methodKey, "methodKey");
        Intrinsics.checkNotNullParameter(block, "block");
        String str = methodKey + "_" + i;
        Method method = (Method) getCache().get(str);
        if (method != null) {
            return method;
        }
        Method method2 = (Method) block.invoke(methodKey);
        getCache().put(str, method2);
        return method2;
    }
}
