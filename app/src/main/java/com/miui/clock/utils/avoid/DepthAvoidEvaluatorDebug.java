package com.miui.clock.utils.avoid;

import kotlin.Metadata;
import miuix.core.util.SystemProperties;

/* compiled from: DepthAvoidEvaluatorDebug.kt */
@Metadata
/* loaded from: classes.dex */
public final class DepthAvoidEvaluatorDebug {
    public static final DepthAvoidEvaluatorDebug INSTANCE = new DepthAvoidEvaluatorDebug();
    public static final boolean DEBUG_LOG = SystemProperties.getBoolean("persist.sysui.depth_avoid_debug", false);
}
