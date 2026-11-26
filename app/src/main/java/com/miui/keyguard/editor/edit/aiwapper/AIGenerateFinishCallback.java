package com.miui.keyguard.editor.edit.aiwapper;

import android.util.Log;
import com.miui.keyguard.editor.edit.base.EffectsTemplateView;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIWallPaperManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AIGenerateFinishCallback {
    public final WeakReference templateWeak;

    public AIGenerateFinishCallback(WeakReference templateWeak) {
        Intrinsics.checkNotNullParameter(templateWeak, "templateWeak");
        this.templateWeak = templateWeak;
    }

    public final void generateFinish(boolean z) {
        Log.d("AIWallPaperManager", "AI生成任务完成 - success:" + z + ":");
        EffectsTemplateView effectsTemplateView = (EffectsTemplateView) this.templateWeak.get();
        if (effectsTemplateView != null) {
            effectsTemplateView.updateAiGenerateBtnStatus(false);
        }
    }
}
