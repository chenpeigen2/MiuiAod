package com.miui.aod.util;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewUtils.kt */
@Metadata
/* loaded from: classes.dex */
public final class ViewUtilsKt {
    public static final MiuiPreDrawListener doOnMiuiPreDraw(View view, final Function1 onPreDraw) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onPreDraw, "onPreDraw");
        return MiuiPreDrawListener.Companion.add(view, new Function1<MiuiPreDrawListener, Boolean>() { // from class: com.miui.aod.util.ViewUtilsKt$doOnMiuiPreDraw$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Object obj) {
                MiuiPreDrawListener it = (MiuiPreDrawListener) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return (Boolean) onPreDraw.invoke(it);
            }
        });
    }
}
