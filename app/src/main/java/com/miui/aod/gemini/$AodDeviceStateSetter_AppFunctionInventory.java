/*
 * Decompiled with CFR 0.152.
 */
package com.miui.aod.gemini;

import androidx.appfunctions.internal.AppFunctionInventory;
import androidx.appfunctions.metadata.AppFunctionArrayTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionBooleanTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionComponentsMetadata;
import androidx.appfunctions.metadata.AppFunctionDataTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionObjectTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionParameterMetadata;
import androidx.appfunctions.metadata.AppFunctionReferenceTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionResponseMetadata;
import androidx.appfunctions.metadata.AppFunctionSchemaMetadata;
import androidx.appfunctions.metadata.AppFunctionStringTypeMetadata;
import androidx.appfunctions.metadata.CompileTimeAppFunctionMetadata;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata
public final class $AodDeviceStateSetter_AppFunctionInventory
implements AppFunctionInventory {
    @NotNull
    private final AppFunctionObjectTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE;
    @NotNull
    private final Map<String, AppFunctionDataTypeMetadata> COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP;
    @NotNull
    private final AppFunctionArrayTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP_ITEMIZATIONKEYS;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP_ITEMIZATIONKEYS_PRIMITIVE_ITEM_TYPE;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP_KEY;
    @NotNull
    private final AppFunctionBooleanTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP_REQUESTINITIATEDWHILEUNLOCKED;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP_VALUE;
    @NotNull
    private final List<String> COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
    @NotNull
    private final AppFunctionObjectTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMRESPONSE_OBJECT_DATA_TYPE;
    @NotNull
    private final Map<String, AppFunctionDataTypeMetadata> COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_CURRENTVALUE;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_FAILUREREASON;
    @NotNull
    private final AppFunctionBooleanTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_ISSUCCESSFUL;
    @NotNull
    private final List<String> COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMRESPONSE_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
    @NotNull
    private final AppFunctionComponentsMetadata componentsMetadata;
    @NotNull
    private final Map<String, AppFunctionDataTypeMetadata> componentsMetadataDataTypesMap;
    @NotNull
    private final Map<String, CompileTimeAppFunctionMetadata> functionIdToMetadataMap = MapsKt.mapOf((Pair)TuplesKt.to((Object)"com.miui.aod.gemini.AodDeviceStateSetter#setDeviceStateItem", (Object)ComMiuiAodGeminiAodDeviceStateSetterSetDeviceStateItemMetadataObject.INSTANCE.getAPP_FUNCTION_METADATA()));

    public $AodDeviceStateSetter_AppFunctionInventory() {
        var object3_1 = new AppFunctionStringTypeMetadata(false, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP_KEY = (AppFunctionStringTypeMetadata)object3_1;
        var object2_2 = new AppFunctionStringTypeMetadata(false, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP_ITEMIZATIONKEYS_PRIMITIVE_ITEM_TYPE = (AppFunctionStringTypeMetadata)object2_2;
        var object_3 = new AppFunctionArrayTypeMetadata((AppFunctionDataTypeMetadata)object2_2, false, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP_ITEMIZATIONKEYS = (AppFunctionArrayTypeMetadata)object_3;
        var appFunctionStringTypeMetadata_4 = new AppFunctionStringTypeMetadata(false, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP_VALUE = (AppFunctionStringTypeMetadata)appFunctionStringTypeMetadata_4;
        var object2_5 = new AppFunctionBooleanTypeMetadata(true, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP_REQUESTINITIATEDWHILEUNLOCKED = (AppFunctionBooleanTypeMetadata)object2_5;
        var object2_6 = MapsKt.mapOf((Pair[])new Pair[]{TuplesKt.to((Object)"key", (Object)object3_1), TuplesKt.to((Object)"itemizationKeys", (Object)object_3), TuplesKt.to((Object)"value", (Object)appFunctionStringTypeMetadata_4), TuplesKt.to((Object)"requestInitiatedWhileUnlocked", (Object)object2_5)});
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP = (Map<String, AppFunctionDataTypeMetadata>)object2_6;
        var object3_7 = CollectionsKt.listOf((Object[])new String[]{"key", "value"});
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = (List<String>)object3_7;
        var object3_8 = new AppFunctionObjectTypeMetadata((Map)object2_6, (List)object3_7, "com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemParams", true, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMPARAMS_OBJECT_DATA_TYPE = (AppFunctionObjectTypeMetadata)object3_8;
        var object_9 = new AppFunctionBooleanTypeMetadata(false, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_ISSUCCESSFUL = (AppFunctionBooleanTypeMetadata)object_9;
        var object2_10 = new AppFunctionStringTypeMetadata(false, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_CURRENTVALUE = (AppFunctionStringTypeMetadata)object2_10;
        var appFunctionStringTypeMetadata_11 = new AppFunctionStringTypeMetadata(true, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_FAILUREREASON = (AppFunctionStringTypeMetadata)appFunctionStringTypeMetadata_11;
        var object2_12 = MapsKt.mapOf((Pair[])new Pair[]{TuplesKt.to((Object)"isSuccessful", (Object)object_9), TuplesKt.to((Object)"currentValue", (Object)object2_10), TuplesKt.to((Object)"failureReason", (Object)appFunctionStringTypeMetadata_11)});
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP = (Map<String, AppFunctionDataTypeMetadata>)object2_12;
        var object_13 = CollectionsKt.listOf((Object[])new String[]{"isSuccessful", "currentValue"});
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMRESPONSE_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = (List<String>)object_13;
        var object2_14 = new AppFunctionObjectTypeMetadata((Map)object2_12, (List)object_13, "com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemResponse", true, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_SETDEVICESTATEITEMRESPONSE_OBJECT_DATA_TYPE = (AppFunctionObjectTypeMetadata)object2_14;
        var object3_15 = MapsKt.mapOf((Pair[])new Pair[]{TuplesKt.to((Object)"com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemParams", (Object)object3_8), TuplesKt.to((Object)"com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemResponse", (Object)object2_14)});
        this.componentsMetadataDataTypesMap = (Map<String, AppFunctionDataTypeMetadata>)object3_15;
        this.componentsMetadata = (AppFunctionComponentsMetadata)new AppFunctionComponentsMetadata((Map)object3_15);
    }

    @NotNull
    public AppFunctionComponentsMetadata getComponentsMetadata() {
        return this.componentsMetadata;
    }

    @NotNull
    public Map<String, CompileTimeAppFunctionMetadata> getFunctionIdToMetadataMap() {
        return this.functionIdToMetadataMap;
    }

    @Metadata
    public static final class ComMiuiAodGeminiAodDeviceStateSetterSetDeviceStateItemMetadataObject {
        @NotNull
        private static final CompileTimeAppFunctionMetadata APP_FUNCTION_METADATA;
        @NotNull
        public static final ComMiuiAodGeminiAodDeviceStateSetterSetDeviceStateItemMetadataObject INSTANCE;
        @NotNull
        private static final List<AppFunctionParameterMetadata> PARAMETER_METADATA_LIST;
        @NotNull
        private static final AppFunctionReferenceTypeMetadata PARAMETER_METADATA_SETDEVICESTATEITEMPARAMS_REFERENCE_DATA_TYPE;
        @NotNull
        private static final AppFunctionReferenceTypeMetadata REFERENCE_RESPONSE_VALUE_TYPE;
        @NotNull
        private static final AppFunctionResponseMetadata RESPONSE_METADATA;
        @Nullable
        private static final AppFunctionSchemaMetadata SCHEMA_METADATA;
        @NotNull
        private static final AppFunctionParameterMetadata SETDEVICESTATEITEMPARAMS_PARAMETER_METADATA;

        static {
            INSTANCE = new ComMiuiAodGeminiAodDeviceStateSetterSetDeviceStateItemMetadataObject();
            var appFunctionSchemaMetadata_16 = new AppFunctionSchemaMetadata("device_state", "setDeviceStateItem", 1L);
            SCHEMA_METADATA = appFunctionSchemaMetadata_16;
            var object_17 = new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemParams", false, "");
            PARAMETER_METADATA_SETDEVICESTATEITEMPARAMS_REFERENCE_DATA_TYPE = object_17;
            var object_18 = new AppFunctionParameterMetadata("setDeviceStateItemParams", true, (AppFunctionDataTypeMetadata)object_17, "");
            SETDEVICESTATEITEMPARAMS_PARAMETER_METADATA = object_18;
            var object_19 = CollectionsKt.listOf((Object)object_18);
            PARAMETER_METADATA_LIST = object_19;
            var appFunctionReferenceTypeMetadata_20 = new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItemResponse", false, "");
            REFERENCE_RESPONSE_VALUE_TYPE = appFunctionReferenceTypeMetadata_20;
            var appFunctionReferenceTypeMetadata_21 = new AppFunctionResponseMetadata((AppFunctionDataTypeMetadata)appFunctionReferenceTypeMetadata_20, "");
            RESPONSE_METADATA = appFunctionReferenceTypeMetadata_21;
            APP_FUNCTION_METADATA = new CompileTimeAppFunctionMetadata("com.miui.aod.gemini.AodDeviceStateSetter#setDeviceStateItem", true, appFunctionSchemaMetadata_16, (List)object_19, (AppFunctionResponseMetadata)appFunctionReferenceTypeMetadata_21, new AppFunctionComponentsMetadata(MapsKt.emptyMap()), "");
        }

        private ComMiuiAodGeminiAodDeviceStateSetterSetDeviceStateItemMetadataObject() {
        }

        @NotNull
        public final CompileTimeAppFunctionMetadata getAPP_FUNCTION_METADATA() {
            return APP_FUNCTION_METADATA;
        }
    }
}

