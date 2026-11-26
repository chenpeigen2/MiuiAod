package com.miui.keyguard.editor.utils;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: DeviceScreenshotHelper.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DeviceScreenshotHelperKt {
    public static final Lazy screenHierarchyEnableForShader$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.utils.DeviceScreenshotHelperKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Map screenHierarchyEnableForShader_delegate$lambda$0;
            screenHierarchyEnableForShader_delegate$lambda$0 = DeviceScreenshotHelperKt.screenHierarchyEnableForShader_delegate$lambda$0();
            return screenHierarchyEnableForShader_delegate$lambda$0;
        }
    });

    public static final Map getScreenHierarchyEnableForShader() {
        return (Map) screenHierarchyEnableForShader$delegate.getValue();
    }

    public static final Map screenHierarchyEnableForShader_delegate$lambda$0() {
        Boolean bool = Boolean.FALSE;
        return MapsKt.mapOf(TuplesKt.to("hierarchy_check_large_screen_land", bool), TuplesKt.to("hierarchy_check_large_screen_land_dual_clock", bool), TuplesKt.to("hierarchy_check_large_screen_land_with_notification", bool), TuplesKt.to("hierarchy_check_large_screen_port", bool), TuplesKt.to("hierarchy_check_large_screen_port_dual_clock", bool), TuplesKt.to("hierarchy_check_large_screen_port_with_notification", bool), TuplesKt.to("hierarchy_check_small_screen", bool), TuplesKt.to("hierarchy_check_small_screen_dual_clock", bool), TuplesKt.to("hierarchy_check_small_screen_with_notification", Boolean.TRUE));
    }
}
