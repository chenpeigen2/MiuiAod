/*
 * Decompiled with CFR 0.152.
 */
package com.miui.aod.gemini;

import androidx.appfunctions.internal.AppFunctionInventory;
import androidx.appfunctions.metadata.AppFunctionArrayTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionBooleanTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionComponentsMetadata;
import androidx.appfunctions.metadata.AppFunctionDataTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionLongTypeMetadata;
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
public final class $AodStateManager_AppFunctionInventory
implements AppFunctionInventory {
    @NotNull
    private final AppFunctionObjectTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE;
    @NotNull
    private final Map<String, AppFunctionDataTypeMetadata> COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_PROPERTIES_MAP;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_PROPERTIES_MAP_HINTTEXT;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_PROPERTIES_MAP_JSONVALUE;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_PROPERTIES_MAP_KEY;
    @NotNull
    private final AppFunctionLongTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_PROPERTIES_MAP_LASTUPDATEDEPOCHMILLIS;
    @NotNull
    private final AppFunctionReferenceTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_PROPERTIES_MAP_NAME;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_PROPERTIES_MAP_PURPOSE;
    @NotNull
    private final List<String> COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
    @NotNull
    private final AppFunctionObjectTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATERESPONSE_OBJECT_DATA_TYPE;
    @NotNull
    private final Map<String, AppFunctionDataTypeMetadata> COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATERESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATERESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_DEVICELOCALE;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATERESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_GLOBALHINTTEXT;
    @NotNull
    private final AppFunctionArrayTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATERESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_PERSCREENDEVICESTATES;
    @NotNull
    private final AppFunctionReferenceTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATERESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_PERSCREENDEVICESTATES_REFERENCE_ITEM_TYPE;
    @NotNull
    private final List<String> COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATERESPONSE_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
    @NotNull
    private final AppFunctionObjectTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_GETUNCATEGORIZEDDEVICESTATEPARAMS_OBJECT_DATA_TYPE;
    @NotNull
    private final Map<String, AppFunctionDataTypeMetadata> COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_GETUNCATEGORIZEDDEVICESTATEPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP;
    @NotNull
    private final AppFunctionBooleanTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_GETUNCATEGORIZEDDEVICESTATEPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP_REQUESTINITIATEDWHILEUNLOCKED;
    @NotNull
    private final List<String> COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_GETUNCATEGORIZEDDEVICESTATEPARAMS_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
    @NotNull
    private final AppFunctionObjectTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_LOCALIZEDSTRING_OBJECT_DATA_TYPE;
    @NotNull
    private final Map<String, AppFunctionDataTypeMetadata> COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_LOCALIZEDSTRING_OBJECT_DATA_TYPE_PROPERTIES_MAP;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_LOCALIZEDSTRING_OBJECT_DATA_TYPE_PROPERTIES_MAP_ENGLISH;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_LOCALIZEDSTRING_OBJECT_DATA_TYPE_PROPERTIES_MAP_LOCALIZED;
    @NotNull
    private final List<String> COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_LOCALIZEDSTRING_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
    @NotNull
    private final AppFunctionObjectTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_PERSCREENDEVICESTATES_OBJECT_DATA_TYPE;
    @NotNull
    private final Map<String, AppFunctionDataTypeMetadata> COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_PERSCREENDEVICESTATES_OBJECT_DATA_TYPE_PROPERTIES_MAP;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_PERSCREENDEVICESTATES_OBJECT_DATA_TYPE_PROPERTIES_MAP_DESCRIPTION;
    @NotNull
    private final AppFunctionArrayTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_PERSCREENDEVICESTATES_OBJECT_DATA_TYPE_PROPERTIES_MAP_DEVICESTATEITEMS;
    @NotNull
    private final AppFunctionReferenceTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_PERSCREENDEVICESTATES_OBJECT_DATA_TYPE_PROPERTIES_MAP_DEVICESTATEITEMS_REFERENCE_ITEM_TYPE;
    @NotNull
    private final AppFunctionStringTypeMetadata COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_PERSCREENDEVICESTATES_OBJECT_DATA_TYPE_PROPERTIES_MAP_INTENTURI;
    @NotNull
    private final List<String> COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_PERSCREENDEVICESTATES_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
    @NotNull
    private final AppFunctionComponentsMetadata componentsMetadata;
    @NotNull
    private final Map<String, AppFunctionDataTypeMetadata> componentsMetadataDataTypesMap;
    @NotNull
    private final Map<String, CompileTimeAppFunctionMetadata> functionIdToMetadataMap = MapsKt.mapOf((Pair)TuplesKt.to((Object)"com.miui.aod.gemini.AodStateManager#getUncategorizedDeviceState", (Object)ComMiuiAodGeminiAodStateManagerGetUncategorizedDeviceStateMetadataObject.INSTANCE.getAPP_FUNCTION_METADATA()));

    public $AodStateManager_AppFunctionInventory() {
        var object5_1 = new AppFunctionBooleanTypeMetadata(true, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_GETUNCATEGORIZEDDEVICESTATEPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP_REQUESTINITIATEDWHILEUNLOCKED = (AppFunctionBooleanTypeMetadata)object5_1;
        var object5_2 = MapsKt.mapOf((Pair)TuplesKt.to((Object)"requestInitiatedWhileUnlocked", (Object)object5_1));
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_GETUNCATEGORIZEDDEVICESTATEPARAMS_OBJECT_DATA_TYPE_PROPERTIES_MAP = (Map<String, AppFunctionDataTypeMetadata>)object5_2;
        var list_3 = CollectionsKt.emptyList();
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_GETUNCATEGORIZEDDEVICESTATEPARAMS_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = (List<String>)list_3;
        var object5_4 = new AppFunctionObjectTypeMetadata((Map)object5_2, list_3, "com.google.android.appfunctions.schema.devicestate.v1.GetUncategorizedDeviceStateParams", true, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_GETUNCATEGORIZEDDEVICESTATEPARAMS_OBJECT_DATA_TYPE = (AppFunctionObjectTypeMetadata)object5_4;
        var list_5 = new AppFunctionStringTypeMetadata(false, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_LOCALIZEDSTRING_OBJECT_DATA_TYPE_PROPERTIES_MAP_ENGLISH = (AppFunctionStringTypeMetadata)list_5;
        var object4_6 = new AppFunctionStringTypeMetadata(true, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_LOCALIZEDSTRING_OBJECT_DATA_TYPE_PROPERTIES_MAP_LOCALIZED = (AppFunctionStringTypeMetadata)object4_6;
        var object4_7 = MapsKt.mapOf((Pair[])new Pair[]{TuplesKt.to((Object)"english", (Object)list_5), TuplesKt.to((Object)"localized", (Object)object4_6)});
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_LOCALIZEDSTRING_OBJECT_DATA_TYPE_PROPERTIES_MAP = (Map<String, AppFunctionDataTypeMetadata>)object4_7;
        var list_8 = CollectionsKt.listOf((Object)"english");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_LOCALIZEDSTRING_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = (List<String>)list_8;
        var list_9 = new AppFunctionObjectTypeMetadata((Map)object4_7, list_8, "com.google.android.appfunctions.schema.devicestate.v1.LocalizedString", true, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_LOCALIZEDSTRING_OBJECT_DATA_TYPE = (AppFunctionObjectTypeMetadata)list_9;
        var object4_10 = new AppFunctionStringTypeMetadata(true, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_PROPERTIES_MAP_KEY = (AppFunctionStringTypeMetadata)object4_10;
        var appFunctionStringTypeMetadata2_11 = new AppFunctionStringTypeMetadata(false, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_PROPERTIES_MAP_PURPOSE = (AppFunctionStringTypeMetadata)appFunctionStringTypeMetadata2_11;
        var object3_12 = new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.LocalizedString", true, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_PROPERTIES_MAP_NAME = (AppFunctionReferenceTypeMetadata)object3_12;
        var appFunctionStringTypeMetadata_13 = new AppFunctionStringTypeMetadata(true, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_PROPERTIES_MAP_JSONVALUE = (AppFunctionStringTypeMetadata)appFunctionStringTypeMetadata_13;
        var object2_14 = new AppFunctionLongTypeMetadata(true, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_PROPERTIES_MAP_LASTUPDATEDEPOCHMILLIS = (AppFunctionLongTypeMetadata)object2_14;
        var object_15 = new AppFunctionStringTypeMetadata(true, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_PROPERTIES_MAP_HINTTEXT = (AppFunctionStringTypeMetadata)object_15;
        var object3_16 = MapsKt.mapOf((Pair[])new Pair[]{TuplesKt.to((Object)"key", (Object)object4_10), TuplesKt.to((Object)"purpose", (Object)appFunctionStringTypeMetadata2_11), TuplesKt.to((Object)"name", (Object)object3_12), TuplesKt.to((Object)"jsonValue", (Object)appFunctionStringTypeMetadata_13), TuplesKt.to((Object)"lastUpdatedEpochMillis", (Object)object2_14), TuplesKt.to((Object)"hintText", (Object)object_15)});
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_PROPERTIES_MAP = (Map<String, AppFunctionDataTypeMetadata>)object3_16;
        var object4_17 = CollectionsKt.listOf((Object)"purpose");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = (List<String>)object4_17;
        var object4_18 = new AppFunctionObjectTypeMetadata((Map)object3_16, (List)object4_17, "com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItem", true, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATEITEM_OBJECT_DATA_TYPE = (AppFunctionObjectTypeMetadata)object4_18;
        var object3_19 = new AppFunctionStringTypeMetadata(false, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_PERSCREENDEVICESTATES_OBJECT_DATA_TYPE_PROPERTIES_MAP_DESCRIPTION = (AppFunctionStringTypeMetadata)object3_19;
        var object_20 = new AppFunctionStringTypeMetadata(true, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_PERSCREENDEVICESTATES_OBJECT_DATA_TYPE_PROPERTIES_MAP_INTENTURI = (AppFunctionStringTypeMetadata)object_20;
        var object2_21 = new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItem", false, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_PERSCREENDEVICESTATES_OBJECT_DATA_TYPE_PROPERTIES_MAP_DEVICESTATEITEMS_REFERENCE_ITEM_TYPE = (AppFunctionReferenceTypeMetadata)object2_21;
        var object2_22 = new AppFunctionArrayTypeMetadata((AppFunctionDataTypeMetadata)object2_21, false, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_PERSCREENDEVICESTATES_OBJECT_DATA_TYPE_PROPERTIES_MAP_DEVICESTATEITEMS = (AppFunctionArrayTypeMetadata)object2_22;
        var object_23 = MapsKt.mapOf((Pair[])new Pair[]{TuplesKt.to((Object)"description", (Object)object3_19), TuplesKt.to((Object)"intentUri", (Object)object_20), TuplesKt.to((Object)"deviceStateItems", (Object)object2_22)});
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_PERSCREENDEVICESTATES_OBJECT_DATA_TYPE_PROPERTIES_MAP = (Map<String, AppFunctionDataTypeMetadata>)object_23;
        var object3_24 = CollectionsKt.listOf((Object)"description");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_PERSCREENDEVICESTATES_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = (List<String>)object3_24;
        var object3_25 = new AppFunctionObjectTypeMetadata((Map)object_23, (List)object3_24, "com.google.android.appfunctions.schema.devicestate.v1.PerScreenDeviceStates", true, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_PERSCREENDEVICESTATES_OBJECT_DATA_TYPE = (AppFunctionObjectTypeMetadata)object3_25;
        var object_26 = new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.PerScreenDeviceStates", false, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATERESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_PERSCREENDEVICESTATES_REFERENCE_ITEM_TYPE = (AppFunctionReferenceTypeMetadata)object_26;
        var object_27 = new AppFunctionArrayTypeMetadata((AppFunctionDataTypeMetadata)object_26, false, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATERESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_PERSCREENDEVICESTATES = (AppFunctionArrayTypeMetadata)object_27;
        var appFunctionStringTypeMetadata2_28 = new AppFunctionStringTypeMetadata(false, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATERESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_DEVICELOCALE = (AppFunctionStringTypeMetadata)appFunctionStringTypeMetadata2_28;
        var object2_29 = new AppFunctionStringTypeMetadata(true, "", null);
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATERESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_GLOBALHINTTEXT = (AppFunctionStringTypeMetadata)object2_29;
        var object2_30 = MapsKt.mapOf((Pair[])new Pair[]{TuplesKt.to((Object)"perScreenDeviceStates", (Object)object_27), TuplesKt.to((Object)"deviceLocale", (Object)appFunctionStringTypeMetadata2_28), TuplesKt.to((Object)"globalHintText", (Object)object2_29)});
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATERESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP = (Map<String, AppFunctionDataTypeMetadata>)object2_30;
        var object_31 = CollectionsKt.listOf((Object)"deviceLocale");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATERESPONSE_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = (List<String>)object_31;
        var object_32 = new AppFunctionObjectTypeMetadata((Map)object2_30, (List)object_31, "com.google.android.appfunctions.schema.devicestate.v1.DeviceStateResponse", true, "");
        this.COM_GOOGLE_ANDROID_APPFUNCTIONS_SCHEMA_DEVICESTATE_V1_DEVICESTATERESPONSE_OBJECT_DATA_TYPE = (AppFunctionObjectTypeMetadata)object_32;
        var object5_33 = MapsKt.mapOf((Pair[])new Pair[]{TuplesKt.to((Object)"com.google.android.appfunctions.schema.devicestate.v1.GetUncategorizedDeviceStateParams", (Object)object5_4), TuplesKt.to((Object)"com.google.android.appfunctions.schema.devicestate.v1.LocalizedString", (Object)list_9), TuplesKt.to((Object)"com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItem", (Object)object4_18), TuplesKt.to((Object)"com.google.android.appfunctions.schema.devicestate.v1.PerScreenDeviceStates", (Object)object3_25), TuplesKt.to((Object)"com.google.android.appfunctions.schema.devicestate.v1.DeviceStateResponse", (Object)object_32)});
        this.componentsMetadataDataTypesMap = (Map<String, AppFunctionDataTypeMetadata>)object5_33;
        this.componentsMetadata = (AppFunctionComponentsMetadata)new AppFunctionComponentsMetadata((Map)object5_33);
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
    public static final class ComMiuiAodGeminiAodStateManagerGetUncategorizedDeviceStateMetadataObject {
        @NotNull
        private static final CompileTimeAppFunctionMetadata APP_FUNCTION_METADATA;
        @NotNull
        private static final AppFunctionParameterMetadata GETUNCATEGORIZEDDEVICESTATEPARAMS_PARAMETER_METADATA;
        @NotNull
        public static final ComMiuiAodGeminiAodStateManagerGetUncategorizedDeviceStateMetadataObject INSTANCE;
        @NotNull
        private static final AppFunctionReferenceTypeMetadata PARAMETER_METADATA_GETUNCATEGORIZEDDEVICESTATEPARAMS_REFERENCE_DATA_TYPE;
        @NotNull
        private static final List<AppFunctionParameterMetadata> PARAMETER_METADATA_LIST;
        @NotNull
        private static final AppFunctionReferenceTypeMetadata REFERENCE_RESPONSE_VALUE_TYPE;
        @NotNull
        private static final AppFunctionResponseMetadata RESPONSE_METADATA;
        @Nullable
        private static final AppFunctionSchemaMetadata SCHEMA_METADATA;

        static {
            INSTANCE = new ComMiuiAodGeminiAodStateManagerGetUncategorizedDeviceStateMetadataObject();
            var appFunctionSchemaMetadata_34 = new AppFunctionSchemaMetadata("device_state", "getUncategorizedDeviceState", 1L);
            SCHEMA_METADATA = appFunctionSchemaMetadata_34;
            var object_35 = new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.GetUncategorizedDeviceStateParams", false, "");
            PARAMETER_METADATA_GETUNCATEGORIZEDDEVICESTATEPARAMS_REFERENCE_DATA_TYPE = object_35;
            var object_36 = new AppFunctionParameterMetadata("getUncategorizedDeviceStateParams", true, (AppFunctionDataTypeMetadata)object_35, "");
            GETUNCATEGORIZEDDEVICESTATEPARAMS_PARAMETER_METADATA = object_36;
            var object_37 = CollectionsKt.listOf((Object)object_36);
            PARAMETER_METADATA_LIST = object_37;
            var appFunctionReferenceTypeMetadata_38 = new AppFunctionReferenceTypeMetadata("com.google.android.appfunctions.schema.devicestate.v1.DeviceStateResponse", false, "");
            REFERENCE_RESPONSE_VALUE_TYPE = appFunctionReferenceTypeMetadata_38;
            var appFunctionReferenceTypeMetadata_39 = new AppFunctionResponseMetadata((AppFunctionDataTypeMetadata)appFunctionReferenceTypeMetadata_38, "");
            RESPONSE_METADATA = appFunctionReferenceTypeMetadata_39;
            APP_FUNCTION_METADATA = new CompileTimeAppFunctionMetadata("com.miui.aod.gemini.AodStateManager#getUncategorizedDeviceState", true, appFunctionSchemaMetadata_34, (List)object_37, (AppFunctionResponseMetadata)appFunctionReferenceTypeMetadata_39, new AppFunctionComponentsMetadata(MapsKt.emptyMap()), "");
        }

        private ComMiuiAodGeminiAodStateManagerGetUncategorizedDeviceStateMetadataObject() {
        }

        @NotNull
        public final CompileTimeAppFunctionMetadata getAPP_FUNCTION_METADATA() {
            return APP_FUNCTION_METADATA;
        }
    }
}

