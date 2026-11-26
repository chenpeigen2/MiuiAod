package com.miui.keyguard.editor.base;

import com.miui.keyguard.editor.edit.base.TemplateApplier;
import kotlin.Metadata;

/* compiled from: ExitAnimationPerformer.kt */
@Metadata
/* loaded from: classes2.dex */
public interface ExitAnimationPerformer {
    void startExitTransformerAnimation(boolean z, TemplateApplier.ApplyCallback applyCallback, ExitAnimationPerformer exitAnimationPerformer);

    /* compiled from: ExitAnimationPerformer.kt */
    @Metadata
    public static final class DefaultImpls {
        public static /* synthetic */ void startExitTransformerAnimation$default(ExitAnimationPerformer exitAnimationPerformer, boolean z, TemplateApplier.ApplyCallback applyCallback, ExitAnimationPerformer exitAnimationPerformer2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startExitTransformerAnimation");
            }
            if ((i & 2) != 0) {
                applyCallback = null;
            }
            if ((i & 4) != 0) {
                exitAnimationPerformer2 = null;
            }
            exitAnimationPerformer.startExitTransformerAnimation(z, applyCallback, exitAnimationPerformer2);
        }
    }
}
