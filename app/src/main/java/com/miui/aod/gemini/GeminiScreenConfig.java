package com.miui.aod.gemini;

import android.content.Context;
import android.content.Intent;
import com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItem;
import com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItemMetadata;
import com.google.android.appfunctions.schema.devicestate.v1.LocalizedString;
import com.google.android.appfunctions.schema.devicestate.v1.PerScreenDeviceStates;
import com.google.android.appfunctions.schema.devicestate.v1.PerScreenMetadata;
import com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemParams;
import com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: GeminiScreenConfig.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public abstract class GeminiScreenConfig {

    @NotNull
    private final Context context;

    @NotNull
    private final Context englishContext;

    @NotNull
    public abstract List<AodStateItemConfig> getAodItemsConfig();

    @NotNull
    public abstract PerAodScreenConfig getAodScreenConfig();

    @NotNull
    public abstract String getConfigValue(@NotNull String str, @NotNull Context context);

    @NotNull
    public abstract String getScreenDescription();

    @Nullable
    public abstract Intent getScreenIntent();

    @Nullable
    public abstract LocalizedString makeUpName(@NotNull String str);

    @Nullable
    public abstract String makeUpPossibleValue(@NotNull Context context, @NotNull String str);

    @NotNull
    public abstract String makeUpPurpose(@NotNull String str);

    @NotNull
    public abstract Pair<Boolean, SetDeviceStateItemResponse> set(@NotNull SetDeviceStateItemParams setDeviceStateItemParams);

    public GeminiScreenConfig(@NotNull Context context, @NotNull Context englishContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(englishContext, "englishContext");
        this.context = context;
        this.englishContext = englishContext;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final Context getEnglishContext() {
        return this.englishContext;
    }

    public final boolean isScreenEnabled() {
        return getAodScreenConfig().getEnabled();
    }

    @Nullable
    public final PerScreenMetadata makeUpMetaData(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!getAodScreenConfig().getEnabled()) {
            return null;
        }
        List<AodStateItemConfig> aodItemsConfig = getAodItemsConfig();
        ArrayList<AodStateItemConfig> arrayList = new ArrayList();
        for (AodStateItemConfig obj : aodItemsConfig) {
            if (obj.getEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (AodStateItemConfig aodStateItemConfig : arrayList) {
            arrayList2.add(new DeviceStateItemMetadata(aodStateItemConfig.getSettingKey(), makeUpPurpose(aodStateItemConfig.getSettingKey()), makeUpName(aodStateItemConfig.getSettingKey()), null, Boolean.TRUE, makeUpPossibleValue(context, aodStateItemConfig.getSettingKey()), aodStateItemConfig.getHintText()));
        }
        return new PerScreenMetadata(getScreenDescription(), AodConfigKt.makeUpIntentUri(getScreenIntent()), java.util.Collections.emptyList(), arrayList2);
    }

    @Nullable
    public final PerScreenDeviceStates makeUpDeviceStates(@NotNull Context context, @NotNull AodStateCategory aodStateCategory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aodStateCategory, "aodStateCategory");
        if (!getAodScreenConfig().getEnabled()) {
            return null;
        }
        List<AodStateItemConfig> aodItemsConfig = getAodItemsConfig();
        ArrayList<AodStateItemConfig> arrayList = new ArrayList();
        for (AodStateItemConfig obj : aodItemsConfig) {
            if (obj.getEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (AodStateItemConfig aodStateItemConfig : arrayList) {
            arrayList2.add(new DeviceStateItem(aodStateItemConfig.getSettingKey(), makeUpPurpose(aodStateItemConfig.getSettingKey()), makeUpName(aodStateItemConfig.getSettingKey()), getConfigValue(aodStateItemConfig.getSettingKey(), context), null, aodStateItemConfig.getHintText()));
        }
        return new PerScreenDeviceStates(getScreenDescription(), AodConfigKt.makeUpIntentUri(getScreenIntent()), arrayList2);
    }
}
