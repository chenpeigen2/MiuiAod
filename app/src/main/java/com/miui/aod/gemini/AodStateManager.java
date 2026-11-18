package com.miui.aod.gemini;

import android.app.KeyguardManager;
import android.content.Context;
import androidx.appfunctions.AppFunctionContext;
import androidx.appfunctions.service.AppFunction;
import com.google.android.appfunctions.schema.devicestate.v1.DeviceStateResponse;
import com.google.android.appfunctions.schema.devicestate.v1.GetUncategorizedDeviceState;
import com.google.android.appfunctions.schema.devicestate.v1.GetUncategorizedDeviceStateParams;
import com.google.android.appfunctions.schema.devicestate.v1.PerScreenDeviceStates;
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

/* compiled from: AodStateManager.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class AodStateManager implements GetUncategorizedDeviceState {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String TAG = "GetAodState";

    /* compiled from: AodStateManager.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @AppFunction
    @Nullable
    @lombok.SneakyThrows
    public Object getUncategorizedDeviceState(@NotNull AppFunctionContext appFunctionContext, @NotNull GetUncategorizedDeviceStateParams getUncategorizedDeviceStateParams, @NotNull Continuation<? super DeviceStateResponse> continuation) {
        Context context = appFunctionContext.getContext();
        if (!AodConfigKt.isSupportAppfunction()) {
            return new DeviceStateResponse(CollectionsKt.emptyList(), "", null);
        }
        if (((KeyguardManager) context.getSystemService(KeyguardManager.class)).isDeviceLocked()) {
                        throw new android.app.appfunctions.AppFunctionException(1000, "Attempting to execute a device state app function while the device is locked");
        }
        return buildResponse(context, AodConfigKt.createEnglishContext(context));
    }

    private final DeviceStateResponse buildResponse(Context context, Context context2) {
        List<GeminiScreenConfig> createScreens = AodConfigKt.createScreens(context, context2);
        List buildEditorScreens = new GetEditorState().buildEditorScreens(context2);
        ArrayList arrayList = new ArrayList();
        Iterator<GeminiScreenConfig> it = createScreens.iterator();
        while (it.hasNext()) {
            PerScreenDeviceStates makeUpDeviceStates = ((GeminiScreenConfig) it.next()).makeUpDeviceStates(context, AodStateCategory.UNCATEGORIZED);
            if (makeUpDeviceStates != null) {
                arrayList.add(makeUpDeviceStates);
            }
        }
        List plus = CollectionsKt.plus((Collection) arrayList, (Iterable) buildEditorScreens);
        String locale = context.getResources().getConfiguration().getLocales().get(0).toString();
        Intrinsics.checkNotNullExpressionValue(locale, "toString(...)");
        return new DeviceStateResponse(plus, locale, null);
    }
}
