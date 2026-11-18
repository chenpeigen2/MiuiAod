package com.miui.aod.gemini;

import android.app.KeyguardManager;
import android.content.Context;
import androidx.appfunctions.AppFunctionContext;
import androidx.appfunctions.service.AppFunction;
import com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItem;
import com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItemMetadata;
import com.google.android.appfunctions.schema.devicestate.v1.DeviceStateMetadataResponse;
import com.google.android.appfunctions.schema.devicestate.v1.GetDeviceStateMetadata;
import com.google.android.appfunctions.schema.devicestate.v1.GetDeviceStateMetadataParams;
import com.google.android.appfunctions.schema.devicestate.v1.LocalizedString;
import com.google.android.appfunctions.schema.devicestate.v1.PerScreenDeviceStates;
import com.google.android.appfunctions.schema.devicestate.v1.PerScreenMetadata;
import com.google.gson.Gson;
import com.miui.aod.gemini.PredeterminedFinitePossibleValue;
import com.miui.keyguard.editor.gemini.GetEditorState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AodMetadataManager.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class AodMetadataManager implements GetDeviceStateMetadata {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String EDITOR_SCREEN_AVAILABLE_VALUE = "available";

    @NotNull
    private static final String TAG = "GetAodStateMetadata";

    @AppFunction
    @Nullable
    @lombok.SneakyThrows
    public Object getDeviceStateMetadata(@NotNull AppFunctionContext appFunctionContext, @NotNull GetDeviceStateMetadataParams getDeviceStateMetadataParams, @NotNull Continuation<? super DeviceStateMetadataResponse> continuation) {
        Context context = appFunctionContext.getContext();
        if (!AodConfigKt.isSupportAppfunction()) {
            return new DeviceStateMetadataResponse(CollectionsKt.emptyList(), "", null, java.util.Collections.emptyList(), null);
        }
        if (((KeyguardManager) context.getSystemService(KeyguardManager.class)).isDeviceLocked()) {
                        throw new android.app.appfunctions.AppFunctionException(1000, "Attempting to execute a device state app function while the device is locked");
        }
        return buildResponse(context, AodConfigKt.createEnglishContext(context));
    }

    private final DeviceStateMetadataResponse buildResponse(Context context, Context context2) {
        List<GeminiScreenConfig> createScreens = AodConfigKt.createScreens(context, context2);
        List<PerScreenDeviceStates> buildEditorScreens = new GetEditorState().buildEditorScreens(context2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(buildEditorScreens, 10));
        for (PerScreenDeviceStates perScreenDeviceStates : buildEditorScreens) {
            String description = perScreenDeviceStates.getDescription();
            List<DeviceStateItem> deviceStateItems = perScreenDeviceStates.getDeviceStateItems();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(deviceStateItems, 10));
            for (DeviceStateItem deviceStateItem : deviceStateItems) {
                String key = deviceStateItem.getKey();
                if (key == null) {
                    key = "";
                }
                String str = key;
                String purpose = deviceStateItem.getPurpose();
                if (purpose == null) {
                    purpose = perScreenDeviceStates.getDescription();
                }
                String str2 = purpose;
                LocalizedString name = deviceStateItem.getName();
                Boolean bool = Boolean.TRUE;
                String editorScreenPossibleValue = editorScreenPossibleValue();
                String hintText = deviceStateItem.getHintText();
                if (hintText == null) {
                    hintText = perScreenDeviceStates.getDescription();
                }
                arrayList2.add(new DeviceStateItemMetadata(str, str2, name, null, bool, editorScreenPossibleValue, hintText));
            }
            arrayList.add(new PerScreenMetadata(description, perScreenDeviceStates.getIntentUri(), java.util.Collections.emptyList(), arrayList2));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<GeminiScreenConfig> it = createScreens.iterator();
        while (it.hasNext()) {
            PerScreenMetadata makeUpMetaData = ((GeminiScreenConfig) it.next()).makeUpMetaData(context);
            if (makeUpMetaData != null) {
                arrayList3.add(makeUpMetaData);
            }
        }
        List plus = CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList);
        String locale = context.getResources().getConfiguration().getLocales().get(0).toString();
        Intrinsics.checkNotNullExpressionValue(locale, "toString(...)");
        return new DeviceStateMetadataResponse(plus, locale, null, java.util.Collections.emptyList(), null);
    }

    private final String editorScreenPossibleValue() {
        String json = new Gson().toJson(new PredeterminedFinitePossibleValue(new PredeterminedFinitePossibleValue.PredeterminedFiniteDetail(null, CollectionsKt.listOf(EDITOR_SCREEN_AVAILABLE_VALUE), 1, null)));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    /* compiled from: AodMetadataManager.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
