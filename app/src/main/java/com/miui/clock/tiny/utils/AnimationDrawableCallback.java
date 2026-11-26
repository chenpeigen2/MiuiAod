package com.miui.clock.tiny.utils;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimationDrawableCallback.kt */
@Metadata
/* loaded from: classes.dex */
public abstract class AnimationDrawableCallback implements Drawable.Callback {
    public int mCurrentFrame;
    public boolean mIsCallbackTriggered;
    public final Drawable mLastFrame = null;
    public final int mTotalFrames = 0;
    public final Drawable.Callback mWrappedCallback = null;

    public abstract void onAnimationAdvanced(int i, int i2);

    public abstract void onAnimationCompleted();

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable who) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(who, "who");
        Drawable.Callback callback = this.mWrappedCallback;
        if (callback != null) {
            callback.invalidateDrawable(who);
        }
        if (this.mIsCallbackTriggered || (drawable = this.mLastFrame) == null || !Intrinsics.areEqual(drawable, who.getCurrent())) {
            return;
        }
        this.mIsCallbackTriggered = true;
        onAnimationCompleted();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable who, Runnable what, long j) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(what, "what");
        Drawable.Callback callback = this.mWrappedCallback;
        if (callback != null) {
            callback.scheduleDrawable(who, what, j);
        }
        onAnimationAdvanced(this.mCurrentFrame, this.mTotalFrames);
        this.mCurrentFrame++;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable who, Runnable what) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(what, "what");
        Drawable.Callback callback = this.mWrappedCallback;
        if (callback != null) {
            callback.unscheduleDrawable(who, what);
        }
    }
}
