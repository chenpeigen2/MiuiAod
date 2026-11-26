package com.miui.keyguard.editor.history.common;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewExt.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ViewExtKt {
    public static long lastTime;

    public static /* synthetic */ void clickNoRepeat$default(View view, long j, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 500;
        }
        clickNoRepeat(view, j, function1);
    }

    public static final void clickNoRepeat(View view, final long j, final Function1 onClick) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        view.setOnClickListener(new View.OnClickListener() { // from class: com.miui.keyguard.editor.history.common.ViewExtKt$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewExtKt.clickNoRepeat$lambda$0(j, onClick, view2);
            }
        });
    }

    public static final void clickNoRepeat$lambda$0(long j, Function1 function1, View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis < lastTime) {
            lastTime = 0L;
        }
        long j2 = lastTime;
        if (j2 != 0 && currentTimeMillis - j2 < j) {
            lastTime = currentTimeMillis;
            return;
        }
        lastTime = currentTimeMillis;
        Intrinsics.checkNotNull(view);
        function1.invoke(view);
    }
}
