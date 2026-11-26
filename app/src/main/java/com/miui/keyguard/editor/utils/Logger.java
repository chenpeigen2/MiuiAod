package com.miui.keyguard.editor.utils;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import miuix.util.Log;
import org.jetbrains.annotations.NotNull;

/* compiled from: Logger.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Logger {

    @NotNull
    public static final Logger INSTANCE = new Logger();

    private Logger() {
    }

    public static /* synthetic */ void v$default(Logger logger, Context context, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        logger.v(context, str, str2, z);
    }

    public final void v(@NotNull Context context, @NotNull String tag, @NotNull String msg, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            Log.getLogcatLogger().verbose(tag, msg);
        }
        Log.getAsyncFileLogger(context).verbose(tag, msg);
    }

    public static /* synthetic */ void d$default(Logger logger, Context context, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        logger.d(context, str, str2, z);
    }

    public final void d(@NotNull Context context, @NotNull String tag, @NotNull String msg, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            Log.getLogcatLogger().debug(tag, msg);
        }
        Log.getAsyncFileLogger(context).debug(tag, msg);
    }

    public static /* synthetic */ void i$default(Logger logger, Context context, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        logger.i(context, str, str2, z);
    }

    public final void i(@NotNull Context context, @NotNull String tag, @NotNull String msg, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            Log.getLogcatLogger().info(tag, msg);
        }
        Log.getAsyncFileLogger(context).info(tag, msg);
    }

    public static /* synthetic */ void w$default(Logger logger, Context context, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        logger.w(context, str, str2, z);
    }

    public final void w(@NotNull Context context, @NotNull String tag, @NotNull String msg, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            Log.getLogcatLogger().warn(tag, msg);
        }
        Log.getAsyncFileLogger(context).warn(tag, msg);
    }

    public static /* synthetic */ void e$default(Logger logger, Context context, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        logger.e(context, str, str2, z);
    }

    public final void e(@NotNull Context context, @NotNull String tag, @NotNull String msg, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            Log.getLogcatLogger().error(tag, msg);
        }
        Log.getAsyncFileLogger(context).error(tag, msg);
    }
}
