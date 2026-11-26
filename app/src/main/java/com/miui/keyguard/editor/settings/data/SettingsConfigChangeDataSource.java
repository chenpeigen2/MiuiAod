package com.miui.keyguard.editor.settings.data;

import android.content.Context;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: SettingsConfigChangeDataSource.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SettingsConfigChangeDataSource {
    public static final Companion Companion = new Companion(null);
    public final Context context;
    public CommonConfig lastTemplateConfig;

    public SettingsConfigChangeDataSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    /* FlowKt.catch is a Kotlin keyword-named method, not callable from Java. */
    private static Flow catchFlow(Flow flow, kotlin.jvm.functions.Function3 action) {
        try {
            java.lang.reflect.Method m = FlowKt.class.getMethod("catch", Flow.class, kotlin.jvm.functions.Function3.class);
            return (Flow) m.invoke(null, flow, action);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public final Flow getSettingsConfigChangedEventFlow() {
        return FlowKt.flowOn(catchFlow(FlowKt.callbackFlow(new SettingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1(this, null)), new SettingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$2(null)), Dispatchers.getIO());
    }

    /* compiled from: SettingsConfigChangeDataSource.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
