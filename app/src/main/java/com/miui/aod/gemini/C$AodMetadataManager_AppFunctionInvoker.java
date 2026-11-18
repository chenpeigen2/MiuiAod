package com.miui.aod.gemini;

import androidx.appfunctions.AppFunctionContext;
import androidx.appfunctions.AppFunctionFunctionNotFoundException;
import androidx.appfunctions.service.internal.AppFunctionInvoker;
import androidx.appfunctions.service.internal.ConfigurableAppFunctionFactory;
import com.google.android.appfunctions.schema.devicestate.v1.DeviceStateMetadataResponse;
import com.google.android.appfunctions.schema.devicestate.v1.GetDeviceStateMetadataParams;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: $AodMetadataManager_AppFunctionInvoker.kt */
@Metadata
/* renamed from: com.miui.aod.gemini.$AodMetadataManager_AppFunctionInvoker, reason: invalid class name */
/* loaded from: classes.dex */
public final class C$AodMetadataManager_AppFunctionInvoker implements AppFunctionInvoker {

    @NotNull
    private final Set<String> supportedFunctionIds = SetsKt.setOf(AodMetadataManagerIds.GET_DEVICE_STATE_METADATA_ID);

    @Override // androidx.appfunctions.service.internal.AppFunctionInvoker
    @NotNull
    public Set<String> getSupportedFunctionIds() {
        return this.supportedFunctionIds;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // androidx.appfunctions.service.internal.AppFunctionInvoker
    @Nullable
    @lombok.SneakyThrows
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object unsafeInvoke(@NotNull AppFunctionContext appFunctionContext, @NotNull String str, @NotNull Map map, @NotNull Continuation continuation) {
        C$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1 c$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1;
        int i;
        if (continuation instanceof C$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1) {
            c$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1 = (C$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1) continuation;
            int i2 = c$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1.label = i2 - Integer.MIN_VALUE;
                Object obj = c$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = c$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (Intrinsics.areEqual(str, AodMetadataManagerIds.GET_DEVICE_STATE_METADATA_ID)) {
                        AodMetadataManager aodMetadataManager = (AodMetadataManager) new ConfigurableAppFunctionFactory(appFunctionContext.getContext(), new Function0() { // from class: com.miui.aod.gemini.$AodMetadataManager_AppFunctionInvoker$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            @lombok.SneakyThrows
                            public final Object invoke() {
                                AodMetadataManager unsafeInvoke$lambda$0;
                                unsafeInvoke$lambda$0 = C$AodMetadataManager_AppFunctionInvoker.unsafeInvoke$lambda$0();
                                return unsafeInvoke$lambda$0;
                            }
                        }).createEnclosingClass(AodMetadataManager.class);
                        Object obj2 = map.get("getDeviceStateMetadataParams");
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.google.android.appfunctions.schema.devicestate.v1.GetDeviceStateMetadataParams");
                        c$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1.label = 1;
                        obj = aodMetadataManager.getDeviceStateMetadata(appFunctionContext, (GetDeviceStateMetadataParams) obj2, c$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new AppFunctionFunctionNotFoundException("Unable to find " + str);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (DeviceStateMetadataResponse) obj;
            }
        }
        c$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1 = new C$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1(this, continuation);
        Object obj3 = c$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = c$AodMetadataManager_AppFunctionInvoker$unsafeInvoke$1.label;
        if (i != 0) {
        }
        return (DeviceStateMetadataResponse) obj3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AodMetadataManager unsafeInvoke$lambda$0() {
        return new AodMetadataManager();
    }
}
