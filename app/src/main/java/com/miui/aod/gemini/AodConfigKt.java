package com.miui.aod.gemini;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AodConfig.kt */
@Metadata
/* loaded from: classes.dex */
public final class AodConfigKt {
    public static final boolean isSupportAppfunction() {
        return true;
    }

    @Nullable
    public static final String makeUpIntentUri(@Nullable Intent intent) {
        if (intent != null) {
            return intent.toUri(1);
        }
        return null;
    }

    @NotNull
    public static final Context createEnglishContext(@NotNull Context baseContext) {
        Intrinsics.checkNotNullParameter(baseContext, "baseContext");
        Configuration configuration = new Configuration(baseContext.getResources().getConfiguration());
        configuration.setLocale(Locale.US);
        Context createConfigurationContext = baseContext.createConfigurationContext(configuration);
        Intrinsics.checkNotNullExpressionValue(createConfigurationContext, "createConfigurationContext(...)");
        return createConfigurationContext;
    }

    @NotNull
    public static final List<GeminiScreenConfig> createScreens(@NotNull Context context, @NotNull Context englishContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(englishContext, "englishContext");
        return CollectionsKt.listOf((Object[]) new GeminiScreenConfig[]{new AodNotificationAnimationScreen(context, englishContext), new AodStateScreen(context, englishContext), new AodDisplayModeScreen(context, englishContext)});
    }
}
