package com.miui.aod.widget;

import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public interface IAnimatable {
    void clearAnimationView();

    void startAnimation(AnimatorListenerAdapter animatorListenerAdapter);

    default void startAnimation() {
        startAnimation(null);
    }
}
