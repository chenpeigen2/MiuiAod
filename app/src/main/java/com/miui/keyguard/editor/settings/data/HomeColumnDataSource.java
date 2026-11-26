package com.miui.keyguard.editor.settings.data;

import android.content.Context;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* compiled from: HomeColumnDataSource.kt */
@Metadata
/* loaded from: classes2.dex */
public final class HomeColumnDataSource {
    public static final HomeColumnDataSource INSTANCE = new HomeColumnDataSource();
    public static int homeColumns;

    public final int getHomeColumns(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = homeColumns;
        if (i != 0) {
            return i;
        }
        BuildersKt.launch(EditorActivityViewModel.Companion.getCoroutineScope(context), null, null, new HomeColumnDataSource$getHomeColumns$1(context, null));
        int i2 = homeColumns;
        if (i2 == 0) {
            return 4;
        }
        return i2;
    }

    public final void clearHomeColumns() {
        homeColumns = 0;
    }
}
