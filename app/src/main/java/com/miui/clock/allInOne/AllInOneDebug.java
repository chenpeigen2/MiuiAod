package com.miui.clock.allInOne;

import kotlin.Metadata;
import miuix.core.util.SystemProperties;

/* compiled from: AllInOneDebug.kt */
@Metadata
/* loaded from: classes.dex */
public final class AllInOneDebug {
    public static final AllInOneDebug INSTANCE = new AllInOneDebug();
    public static final boolean DEBUG_LOG = SystemProperties.getBoolean("persist.sysui.allinone_debug", false);
}
