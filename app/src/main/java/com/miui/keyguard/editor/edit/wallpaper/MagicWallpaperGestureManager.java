package com.miui.keyguard.editor.edit.wallpaper;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.data.bean.WallpaperPositionInfo;
import com.miui.keyguard.editor.edit.wallpaper.GestureListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MagicWallpaperGestureManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MagicWallpaperGestureManager extends GestureManager {
    public final GestureDetector gestureDetector;
    public final RectF mDisplayBounds;
    public ValueAnimator mImageAnimator;
    public final Matrix mMaxMatrix;
    public final RectF mOriginBitmapBounds;
    public PropertyValuesHolder mTransValues;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagicWallpaperGestureManager(Context context, View targetView, GestureListener gestureListener, Drawable srcDrawAble, WallpaperPositionInfo wallpaperPositionInfo) {
        super(context, targetView, gestureListener, srcDrawAble, wallpaperPositionInfo);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(gestureListener, "gestureListener");
        Intrinsics.checkNotNullParameter(srcDrawAble, "srcDrawAble");
        this.mOriginBitmapBounds = new RectF();
        this.mDisplayBounds = new RectF();
        this.gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.miui.keyguard.editor.edit.wallpaper.MagicWallpaperGestureManager$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent e1, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (!MagicWallpaperGestureManager.this.canScale()) {
                    return false;
                }
                MagicWallpaperGestureManager.this.onTranslationImage(-f, -f2);
                return true;
            }
        });
        this.mMaxMatrix = new Matrix();
    }

    @Override // com.miui.keyguard.editor.edit.wallpaper.GestureManager
    public void targetViewFitSrcDrawable(String str) {
        if (getFirstLoad()) {
            this.mOriginBitmapBounds.set(TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, getSrcDrawAble().getIntrinsicWidth(), getSrcDrawAble().getIntrinsicHeight());
        }
        super.targetViewFitSrcDrawable(str);
    }

    @Override // com.miui.keyguard.editor.edit.wallpaper.GestureManager
    public GestureDetector getGestureDetector() {
        return this.gestureDetector;
    }

    @Override // com.miui.keyguard.editor.edit.wallpaper.GestureManager
    public void removeBorderAndTranslationCenter(Matrix matrix) {
        getMScaleMatrix().mapRect(this.mDisplayBounds, this.mOriginBitmapBounds);
        GestureListener.DefaultImpls.onApply$default(getGestureListener(), getMScaleMatrix(), null, null, 6, null);
    }

    @Override // com.miui.keyguard.editor.edit.wallpaper.GestureManager
    public void scaleEnd(ScaleGestureDetector detector) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(detector, "detector");
        super.removeBorderAndTranslationCenter(null);
        float scale = getScale() * detector.getScaleFactor();
        float mMaxScale = getMMaxScale();
        if (getTargetView() instanceof GLTextureView) {
            f2 = getMInitScale() * getScaleXYRatio();
            f = getMAXSCALE() * f2;
        } else {
            f = mMaxScale;
            f2 = scale;
        }
        if (scale >= f2) {
            if (scale > f) {
                float f3 = f / scale;
                this.mMaxMatrix.set(getMScaleMatrix());
                this.mMaxMatrix.postScale(f3, f3, getScaleFocusX(), getScaleFocusY());
                super.removeBorderAndTranslationCenter(this.mMaxMatrix);
                setupImageAnimator(getMScaleMatrix(), this.mMaxMatrix).start();
                return;
            }
            return;
        }
        if (getTargetView() instanceof GLTextureView) {
            Matrix matrix = new Matrix();
            matrix.set(getMInitMatrix());
            float f4 = 2;
            matrix.postScale(getScaleXYRatio(), 1.0f, (getScreenWidth() * 1.0f) / f4, (getScreenHeight() * 1.0f) / f4);
            setupImageAnimator(getMScaleMatrix(), matrix).start();
            return;
        }
        setupImageAnimator(getMScaleMatrix(), getMInitMatrix()).start();
    }

    public final ValueAnimator setupImageAnimator(Matrix matrix, Matrix matrix2) {
        if (this.mImageAnimator == null) {
            this.mTransValues = PropertyValuesHolder.ofObject("matrix", new TranslateEvaluator(), matrix, matrix2);
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setObjectValues(this.mTransValues);
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.miui.keyguard.editor.edit.wallpaper.MagicWallpaperGestureManager$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    MagicWallpaperGestureManager.setupImageAnimator$lambda$1$lambda$0(MagicWallpaperGestureManager.this, valueAnimator2);
                }
            });
            valueAnimator.addListener(getAnimEndListener());
            valueAnimator.setDuration(300L);
            valueAnimator.setValues(this.mTransValues);
            this.mImageAnimator = valueAnimator;
        }
        PropertyValuesHolder propertyValuesHolder = this.mTransValues;
        Intrinsics.checkNotNull(propertyValuesHolder);
        propertyValuesHolder.setObjectValues(matrix, matrix2);
        ValueAnimator valueAnimator2 = this.mImageAnimator;
        Intrinsics.checkNotNull(valueAnimator2);
        return valueAnimator2;
    }

    public static final void setupImageAnimator$lambda$1$lambda$0(MagicWallpaperGestureManager magicWallpaperGestureManager, ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = magicWallpaperGestureManager.mImageAnimator;
        Intrinsics.checkNotNull(valueAnimator2);
        Object animatedValue = valueAnimator2.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Matrix");
        magicWallpaperGestureManager.getMScaleMatrix().set((Matrix) animatedValue);
        magicWallpaperGestureManager.removeBorderAndTranslationCenter(null);
        GestureListener.DefaultImpls.onApply$default(magicWallpaperGestureManager.getGestureListener(), magicWallpaperGestureManager.getMScaleMatrix(), null, null, 6, null);
    }

    @Override // com.miui.keyguard.editor.edit.wallpaper.GestureManager
    public void onTranslationImage(float f, float f2) {
        Matrix matrix = new Matrix();
        matrix.set(getMScaleMatrix());
        if (getTargetView() instanceof GLTextureView) {
            float f3 = 2;
            matrix.postScale(1 / (getScale() / getScaleY()), 1.0f, (getScreenWidth() * 1.0f) / f3, (getScreenHeight() * 1.0f) / f3);
        }
        matrix.mapRect(this.mDisplayBounds, this.mOriginBitmapBounds);
        if ((this.mDisplayBounds.right + f <= getTargetView().getWidth() && f < TextStyleCategoryInfo.MAX_TEXTSIZE) || (this.mDisplayBounds.left + f > TextStyleCategoryInfo.MAX_TEXTSIZE && f > TextStyleCategoryInfo.MAX_TEXTSIZE)) {
            f = 0.0f;
        }
        RectF rectF = this.mDisplayBounds;
        if ((rectF.top + f2 > TextStyleCategoryInfo.MAX_TEXTSIZE && f2 > TextStyleCategoryInfo.MAX_TEXTSIZE) || (rectF.bottom + f2 <= getTargetView().getBottom() && f2 < TextStyleCategoryInfo.MAX_TEXTSIZE)) {
            f2 = 0.0f;
        }
        getMScaleMatrix().postTranslate(f, f2);
        this.removeBorderAndTranslationCenter(null);
    }
}
