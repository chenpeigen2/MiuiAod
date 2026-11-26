package com.miui.keyguard.editor.utils;

import android.os.SystemClock;
import com.scenariorecognition.ScenarioRecognition;
import kotlin.Metadata;

/* compiled from: ScenarioRecognitionUtils.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ScenarioRecognitionUtils {
    public static final ScenarioRecognitionUtils INSTANCE = new ScenarioRecognitionUtils();

    public final long getCurrentTime() {
        return SystemClock.elapsedRealtime();
    }

    public final void notifyScenarioChanged(long j, long j2) {
        ScenarioRecognition.getInstance().notifyScenarioChanged(j, j2, false, null);
    }

    public final void setScenarioStateStart(long j) {
        ScenarioRecognition.getInstance().setScenarioState(j, getCurrentTime(), true);
    }

    public final void setScenarioStateEnd(long j) {
        ScenarioRecognition.getInstance().setScenarioState(j, getCurrentTime(), false);
    }
}
