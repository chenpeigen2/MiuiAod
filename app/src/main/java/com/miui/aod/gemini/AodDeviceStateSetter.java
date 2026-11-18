package com.miui.aod.gemini;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import androidx.appfunctions.AppFunctionContext;
import androidx.appfunctions.service.AppFunction;
import com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItem;
import com.google.android.appfunctions.schema.devicestate.v1.PerScreenDeviceStates;
import com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItem;
import com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemParams;
import com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemResponse;
import com.miui.aod.R;
import com.miui.keyguard.editor.gemini.GetEditorState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AodDeviceStateSetter.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class AodDeviceStateSetter implements SetDeviceStateItem {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String EDITOR_SCREEN_AVAILABLE_VALUE = "available";

    @AppFunction
    @Nullable
    @lombok.SneakyThrows
    public Object setDeviceStateItem(@NotNull AppFunctionContext appFunctionContext, @NotNull SetDeviceStateItemParams setDeviceStateItemParams, @NotNull Continuation<? super SetDeviceStateItemResponse> continuation) {
        Context context = appFunctionContext.getContext();
        if (!AodConfigKt.isSupportAppfunction()) {
            return new SetDeviceStateItemResponse(false, "", "Not supported");
        }
        if (shouldCheckForDeviceLock(setDeviceStateItemParams) && ((KeyguardManager) context.getSystemService(KeyguardManager.class)).isDeviceLocked()) {
            throw new android.app.appfunctions.AppFunctionException(1000, "Attempting to execute a device state app function while the device is locked");
        }
        Context createEnglishContext = AodConfigKt.createEnglishContext(context);
        List<GeminiScreenConfig> createScreens = AodConfigKt.createScreens(context, createEnglishContext);
        ArrayList arrayList = new ArrayList();
        for (Object obj : createScreens) {
            if (((GeminiScreenConfig) obj).isScreenEnabled()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair<Boolean, SetDeviceStateItemResponse> pair = ((GeminiScreenConfig) it.next()).set(setDeviceStateItemParams);
            if (((Boolean) pair.getFirst()).booleanValue() && pair.getSecond() != null) {
                Object second = pair.getSecond();
                Intrinsics.checkNotNull(second);
                return second;
            }
        }
        SetDeviceStateItemResponse handleEditorScreenState = handleEditorScreenState(context, createEnglishContext, setDeviceStateItemParams);
        return handleEditorScreenState != null ? handleEditorScreenState : new SetDeviceStateItemResponse(false, "false", context.getString(R.string.aod_failure_reason_invalid_value));
    }

    private final SetDeviceStateItemResponse handleEditorScreenState(Context context, Context context2, SetDeviceStateItemParams setDeviceStateItemParams) {
        Object obj;
        GetEditorState getEditorState = new GetEditorState();
        if (!CollectionsKt.toSet(getEditorState.getEditorScreenKey()).contains(setDeviceStateItemParams.getKey())) {
            return null;
        }
        if (!Intrinsics.areEqual(setDeviceStateItemParams.getValue(), EDITOR_SCREEN_AVAILABLE_VALUE)) {
            return new SetDeviceStateItemResponse(false, EDITOR_SCREEN_AVAILABLE_VALUE, context2.getString(R.string.aod_failure_reason_invalid_value));
        }
        Iterator it = getEditorState.buildEditorScreens(context2).iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            List deviceStateItems = ((PerScreenDeviceStates) obj).getDeviceStateItems();
            if (deviceStateItems == null || !deviceStateItems.isEmpty()) {
                Iterator it2 = deviceStateItems.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(((DeviceStateItem) it2.next()).getKey(), setDeviceStateItemParams.getKey())) {
                        break loop0;
                    }
                }
            }
        }
        PerScreenDeviceStates perScreenDeviceStates = (PerScreenDeviceStates) obj;
        boolean launchEditorScreen = launchEditorScreen(context, perScreenDeviceStates != null ? perScreenDeviceStates.getIntentUri() : null);
        return new SetDeviceStateItemResponse(launchEditorScreen, EDITOR_SCREEN_AVAILABLE_VALUE, launchEditorScreen ? null : context2.getString(R.string.aod_failure_reason_invalid_value));
    }

    private final boolean launchEditorScreen(Context context, String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        try {
            Intent parseUri = Intent.parseUri(str, 1);
            parseUri.addFlags(268435456);
            parseUri.setPackage(context.getPackageName());
            context.startActivity(parseUri);
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    private final boolean shouldCheckForDeviceLock(SetDeviceStateItemParams setDeviceStateItemParams) {
        return !Intrinsics.areEqual(setDeviceStateItemParams.getRequestInitiatedWhileUnlocked(), Boolean.TRUE);
    }

    /* compiled from: AodDeviceStateSetter.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
