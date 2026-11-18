package com.miui.aod.util;

import android.os.Build;
import android.os.SystemProperties;
import android.text.TextUtils;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: BuildTypeUtil.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class BuildTypeUtil {
    public static final BuildTypeUtil INSTANCE = new BuildTypeUtil();
    public static final Regex DIGIT_PATTERN = new Regex("^\\d+$");
    public static final Lazy OS_VERSION$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.aod.util.BuildTypeUtil$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String OS_VERSION_delegate$lambda$0;
            OS_VERSION_delegate$lambda$0 = BuildTypeUtil.OS_VERSION_delegate$lambda$0();
            return OS_VERSION_delegate$lambda$0;
        }
    });

    public final String getOS_VERSION() {
        Object value = OS_VERSION$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public static final String OS_VERSION_delegate$lambda$0() {
        return SystemProperties.get("rro.build.version.incremental", "");
    }

    public static final boolean isDebugOrBeta() {
        Object obj;
        if (Intrinsics.areEqual("userdebug", Build.TYPE)) {
            return true;
        }
        BuildTypeUtil buildTypeUtil = INSTANCE;
        if (TextUtils.isEmpty(buildTypeUtil.getOS_VERSION()) || Intrinsics.areEqual("0.0.0", buildTypeUtil.getOS_VERSION())) {
            return true;
        }
        List split$default = StringsKt.split(buildTypeUtil.getOS_VERSION(), new String[]{"."}, false, 0);
        ListIterator listIterator = split$default.listIterator(split$default.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (DIGIT_PATTERN.matches((String) obj)) {
                break;
            }
        }
        if (((String) obj) != null) {
            return !Intrinsics.areEqual(obj, "0");
        }
        return false;
    }
}
