package com.miui.keyguard.editor.homepage.util;

import android.view.View;
import com.miui.aod.category.TextStyleCategoryInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import miuix.animation.Folme;
import miuix.animation.FolmeEase;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.ViewProperty;
import miuix.animation.utils.EaseManager;

/* compiled from: CrossListFolmeUtil.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CrossListFolmeUtil {
    public static final CrossListFolmeUtil INSTANCE = new CrossListFolmeUtil();

    public static /* synthetic */ void startHierarchyAlphaAnimation$default(CrossListFolmeUtil crossListFolmeUtil, View view, boolean z, TransitionListener transitionListener, int i, Object obj) {
        if ((i & 4) != 0) {
            transitionListener = null;
        }
        crossListFolmeUtil.startHierarchyAlphaAnimation(view, z, transitionListener);
    }

    public final void startHierarchyAlphaAnimation(View target, boolean z, TransitionListener transitionListener) {
        EaseManager.EaseStyle spring;
        Intrinsics.checkNotNullParameter(target, "target");
        Folme.use(target).cancel();
        float f = z ? 1.0f : TextStyleCategoryInfo.MAX_TEXTSIZE;
        if (z) {
            spring = FolmeEase.spring(1.0f, 0.38f);
        } else {
            spring = FolmeEase.spring(1.0f, 0.2f);
        }
        AnimState animState = new AnimState("hierarchy_alpha");
        ViewProperty viewProperty = ViewProperty.ALPHA;
        AnimState add = animState.add(viewProperty, f, new long[0]);
        AnimConfig special = new AnimConfig().setSpecial(viewProperty, spring, new float[0]);
        if (transitionListener != null) {
            special.addListeners(transitionListener);
        }
        Folme.useAt(target).state().to(add, special);
    }

    public final void resetViewAlpha(View view) {
        if (view == null) {
            return;
        }
        Folme.useAt(view).state().setTo(ViewProperty.ALPHA, Float.valueOf(TextStyleCategoryInfo.MAX_TEXTSIZE));
    }

    public static /* synthetic */ void startFadeOutAlphaAnimation$default(CrossListFolmeUtil crossListFolmeUtil, View view, TransitionListener transitionListener, int i, Object obj) {
        if ((i & 2) != 0) {
            transitionListener = null;
        }
        crossListFolmeUtil.startFadeOutAlphaAnimation(view, transitionListener);
    }

    public final void startFadeOutAlphaAnimation(View view, TransitionListener transitionListener) {
        if (view == null) {
            return;
        }
        Folme.use(view).cancel();
        AnimState add = new AnimState("fade_out_alpha").add(ViewProperty.ALPHA, TextStyleCategoryInfo.MAX_TEXTSIZE, new long[0]);
        AnimConfig ease = new AnimConfig().setEase(FolmeEase.spring(1.0f, 0.15f));
        if (transitionListener != null) {
            ease.addListeners(transitionListener);
        }
        Folme.useAt(view).state().to(add, ease);
    }

    public final void startFadeInAlphaAnimation(View view) {
        if (view == null) {
            return;
        }
        Folme.use(view).cancel();
        Folme.useAt(view).state().to(new AnimState("fade_in_alpha").add(ViewProperty.ALPHA, 1.0f, new long[0]), new AnimConfig().setEase(FolmeEase.cubicOut(350L)).setDelay(120L));
    }
}
