package com.miui.aod.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Choreographer;
import android.view.TextureView;
import com.miui.aod.widget.AnimationView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

/* loaded from: classes.dex */
public class AnimationView extends TextureView implements TextureView.SurfaceTextureListener {
    public final Choreographer.FrameCallback frameCallback;
    public volatile boolean mAnimationRunning;
    public final List mDrawerList;
    public boolean mPendingStartAnimation;
    public boolean mSurfaceAvailable;

    public interface AnimationDrawer {

        public interface AnimationStateListener {
            default void onAnimationEnd() {
            }

            default void onAnimationStart() {
            }
        }

        boolean onAnimationDraw(Canvas canvas, long j);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public AnimationView(Context context) {
        this(context, null);
    }

    public AnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDrawerList = Collections.synchronizedList(new ArrayList());
        this.frameCallback = new Choreographer.FrameCallback() { // from class: com.miui.aod.widget.AnimationView.1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                AnimationView.this.dispatchDraw(j);
                if (AnimationView.this.mAnimationRunning) {
                    Choreographer.getInstance().postFrameCallback(this);
                }
            }
        };
        init();
    }

    public final void init() {
        setOpaque(false);
        this.mSurfaceAvailable = false;
        this.mAnimationRunning = false;
        setSurfaceTextureListener(this);
    }

    public final void startAnimation() {
        if (this.mAnimationRunning) {
            return;
        }
        if (this.mSurfaceAvailable) {
            this.mAnimationRunning = true;
            Choreographer.getInstance().postFrameCallback(this.frameCallback);
        } else {
            this.mPendingStartAnimation = true;
        }
    }

    public final void stopAnimation() {
        this.mAnimationRunning = false;
        this.mPendingStartAnimation = false;
        Choreographer.getInstance().postFrameCallback(this.frameCallback);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.mSurfaceAvailable = true;
        if (this.mPendingStartAnimation) {
            startAnimation();
            this.mPendingStartAnimation = false;
        }
    }

    public final void dispatchDraw(final long j) {
        final Canvas lockCanvas;
        if (!this.mSurfaceAvailable || this.mDrawerList.isEmpty() || (lockCanvas = lockCanvas()) == null) {
            return;
        }
        try {
            lockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            synchronized (this.mDrawerList) {
                try {
                    this.mDrawerList.removeIf(new Predicate() { // from class: com.miui.aod.widget.AnimationView$$ExternalSyntheticLambda0
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return AnimationView.m555$r8$lambda$fvTr0zU9a2fWgtHtlL9ny62pT8(lockCanvas, j, (AnimationView.AnimationDrawer) obj);
                        }
                    });
                    if (this.mDrawerList.isEmpty()) {
                        stopAnimation();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            unlockCanvasAndPostSafely(lockCanvas);
        }
    }

    /* renamed from: $r8$lambda$fvTr0zU-9a2fWgtHtlL9ny62pT8, reason: not valid java name */
    public static /* synthetic */ boolean m555$r8$lambda$fvTr0zU9a2fWgtHtlL9ny62pT8(Canvas canvas, long j, AnimationDrawer animationDrawer) {
        return !animationDrawer.onAnimationDraw(canvas, j);
    }

    public final void unlockCanvasAndPostSafely(Canvas canvas) {
        if (this.mSurfaceAvailable) {
            unlockCanvasAndPost(canvas);
        }
    }

    public void addAnimationDrawer(AnimationDrawer animationDrawer) {
        if (animationDrawer != null) {
            synchronized (this.mDrawerList) {
                try {
                    Iterator it = this.mDrawerList.iterator();
                    while (it.hasNext()) {
                        if (animationDrawer.equals((AnimationDrawer) it.next())) {
                            Log.e("AnimationView", "addAnimationDrawer: duplicate");
                            return;
                        }
                    }
                    this.mDrawerList.add(animationDrawer);
                    if (!this.mAnimationRunning) {
                        startAnimation();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mDrawerList.isEmpty()) {
            return;
        }
        startAnimation();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mDrawerList.clear();
        stopAnimation();
    }
}
