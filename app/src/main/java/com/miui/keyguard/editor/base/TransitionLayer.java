package com.miui.keyguard.editor.base;

import com.miui.keyguard.editor.homepage.view.PageTransitionLayer;
import kotlin.Metadata;

/* compiled from: Transition.kt */
@Metadata
/* loaded from: classes2.dex */
public interface TransitionLayer {
    PageTransitionLayer getTransitionContainer();

    TransitionPerformer getTransitionPerformer();

    void onBeforeTransitionGone(boolean z);

    void onTransitionComplete(boolean z);
}
