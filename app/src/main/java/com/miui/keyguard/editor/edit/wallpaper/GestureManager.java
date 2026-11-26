package com.miui.keyguard.editor.edit.wallpaper;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.widget.OverScroller;
import androidx.core.graphics.drawable.DrawableKt;
import com.miui.aod.category.CategoryConstants;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.data.bean.WallpaperPositionInfo;
import com.miui.keyguard.editor.edit.wallpaper.GestureListener;
import com.miui.keyguard.editor.utils.BitmapUtil;
import com.miui.keyguard.editor.utils.DeviceScreenshotHelper;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.segment.UtilsKt;
import com.miui.keyguard.editor.utils.task.Task;
import com.miui.miwallpaper.opengl.GlassRenderer;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;

/* compiled from: GestureManager.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public class GestureManager {
    public final int MAXSCALE;
    public final AnimatorListenerAdapter animEndListener;
    public final Context context;
    public boolean firstLoad;
    public String fromWhere;
    public final GestureDetector gestureDetector;
    public final GestureListener gestureListener;
    public boolean isAnimating;
    public boolean isCut;
    public boolean isScaling;
    public final WallpaperPositionInfo lastPositionInfo;
    public WallpaperPositionInfo lastUsePositionInfo;
    public ValueAnimator mAnimator;
    public int mCurrentX;
    public int mCurrentY;
    public final Matrix mInitMatrix;
    public float mInitScale;
    public float mMaxScale;
    public final ScaleGestureDetector mScaleGestureDetector;
    public final Matrix mScaleMatrix;
    public volatile boolean positionInfoChanged;
    public Float renderScaleWhenZoom;
    public float scaleFocusX;
    public float scaleFocusY;
    public float scaleXYRatio;
    public Boolean scaleable;
    public int screenEdgeDiffLen;
    public int screenHeight;
    public int screenOrientation;
    public int screenWidth;
    public OverScroller scroller;
    public final Drawable srcDrawAble;
    public final View targetView;
    public final int touchSlop;
    public final ValueAnimator translationAnimation;

    public GestureManager(Context context, View targetView, GestureListener gestureListener, Drawable srcDrawAble, WallpaperPositionInfo wallpaperPositionInfo) {
        float f;
        int height;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(gestureListener, "gestureListener");
        Intrinsics.checkNotNullParameter(srcDrawAble, "srcDrawAble");
        this.context = context;
        this.targetView = targetView;
        this.gestureListener = gestureListener;
        this.srcDrawAble = srcDrawAble;
        this.lastPositionInfo = wallpaperPositionInfo;
        this.scroller = new OverScroller(context);
        this.firstLoad = true;
        this.mScaleMatrix = new Matrix();
        this.scaleXYRatio = 1.0f;
        this.MAXSCALE = 8;
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.screenOrientation = context.getResources().getConfiguration().orientation;
        this.fromWhere = "Unknown";
        boolean z = context instanceof DeviceScreenshotHelper.ScreenshotContext;
        float f2 = TextStyleCategoryInfo.MAX_TEXTSIZE;
        if (z) {
            DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
            if (deviceUtil.isFold() && deviceUtil.isLargeDisplay(context)) {
                DeviceUtil.DisplayInfo screenSizeFromDisplays = deviceUtil.getScreenSizeFromDisplays(context, DeviceUtil.ScreenType.LARGE);
                f2 = screenSizeFromDisplays.getWidth();
                height = screenSizeFromDisplays.getHeight();
            } else {
                DeviceUtil.DisplayInfo screenSizeFromDisplays2 = deviceUtil.getScreenSizeFromDisplays(context, DeviceUtil.ScreenType.SMALL);
                f2 = screenSizeFromDisplays2.getWidth();
                height = screenSizeFromDisplays2.getHeight();
            }
            f = height;
        } else {
            f = 0.0f;
        }
        if (context.getResources().getConfiguration().orientation == 2) {
            float f3 = f2;
            f2 = f;
            f = f3;
        }
        setCalculatePositionPrams(context, (int) f2, (int) f);
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.miui.keyguard.editor.edit.wallpaper.GestureManager$animEndListener$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z2) {
                super.onAnimationEnd(animator, z2);
                GestureManager.this.notifyGestureEnd();
                GestureManager.this.setAnimating(false);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z2) {
                Intrinsics.checkNotNull(animator);
                super.onAnimationStart(animator, z2);
                GestureManager.this.setAnimating(true);
            }
        };
        this.animEndListener = animatorListenerAdapter;
        ValueAnimator ofFloat = ObjectAnimator.ofFloat(TextStyleCategoryInfo.MAX_TEXTSIZE, 1.0f);
        ofFloat.setDuration(500L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.miui.keyguard.editor.edit.wallpaper.GestureManager$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                GestureManager.translationAnimation$lambda$1$lambda$0(GestureManager.this, valueAnimator);
            }
        });
        ofFloat.addListener(animatorListenerAdapter);
        this.translationAnimation = ofFloat;
        this.mScaleGestureDetector = new ScaleGestureDetector(context, new ScaleGestureDetector.SimpleOnScaleGestureListener() { // from class: com.miui.keyguard.editor.edit.wallpaper.GestureManager$mScaleGestureDetector$1
            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                return super.onScaleBegin(detector);
            }

            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                if (!GestureManager.this.canScale()) {
                    return false;
                }
                if (!GestureManager.this.isScaling()) {
                    GestureManager.this.setScaling(true);
                    GestureManager.this.setScaleFocusX(detector.getFocusX());
                    GestureManager.this.setScaleFocusY(detector.getFocusY());
                }
                float scaleFactor = detector.getScaleFactor();
                GestureManager.this.getMScaleMatrix().postScale(scaleFactor, scaleFactor, GestureManager.this.getScaleFocusX(), GestureManager.this.getScaleFocusY());
                GestureManager.this.removeBorderAndTranslationCenter(null);
                return true;
            }

            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                GestureManager.this.scaleEnd(detector);
                GestureManager.this.setScaling(false);
            }
        });
        this.gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.miui.keyguard.editor.edit.wallpaper.GestureManager$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent e1, MotionEvent e2, float f4, float f5) {
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (!GestureManager.this.canScale()) {
                    return false;
                }
                GestureManager.this.onTranslationImage(-f4, -f5);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent e1, MotionEvent e2, float f4, float f5) {
                int i;
                int i2;
                OverScroller overScroller;
                ValueAnimator valueAnimator;
                ValueAnimator valueAnimator2;
                ValueAnimator valueAnimator3;
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (GestureManager.this.canScale() && !GestureManager.this.isScaling()) {
                    GestureManager.this.mCurrentX = (int) e2.getX();
                    GestureManager.this.mCurrentY = (int) e2.getY();
                    RectF matrixRectF$default = GestureManager.this.getMatrixRectF(null);
                    i = GestureManager.this.mCurrentX;
                    i2 = GestureManager.this.mCurrentY;
                    int i3 = (int) f4;
                    int i4 = (int) f5;
                    int width = (int) matrixRectF$default.width();
                    int height2 = (int) matrixRectF$default.height();
                    if (i != width || i2 != height2) {
                        overScroller = GestureManager.this.scroller;
                        overScroller.fling(i, i2, i3, i4, 0, width, 0, height2, width, height2);
                    }
                    valueAnimator = GestureManager.this.translationAnimation;
                    if (valueAnimator.isStarted()) {
                        valueAnimator3 = GestureManager.this.translationAnimation;
                        valueAnimator3.end();
                    }
                    valueAnimator2 = GestureManager.this.translationAnimation;
                    valueAnimator2.start();
                }
                return false;
            }
        });
        this.scaleable = Boolean.TRUE;
        this.mInitMatrix = new Matrix();
    }

    public final View getTargetView() {
        return this.targetView;
    }

    public final GestureListener getGestureListener() {
        return this.gestureListener;
    }

    public final Drawable getSrcDrawAble() {
        return this.srcDrawAble;
    }

    public final boolean getFirstLoad() {
        return this.firstLoad;
    }

    public final float getMInitScale() {
        return this.mInitScale;
    }

    public final float getMMaxScale() {
        return this.mMaxScale;
    }

    public final Matrix getMScaleMatrix() {
        return this.mScaleMatrix;
    }

    public final boolean isAnimating() {
        return this.isAnimating;
    }

    public final void setAnimating(boolean z) {
        this.isAnimating = z;
    }

    public final Float getRenderScaleWhenZoom() {
        return this.renderScaleWhenZoom;
    }

    public final int getScreenWidth() {
        return this.screenWidth;
    }

    public final int getScreenHeight() {
        return this.screenHeight;
    }

    public final float getScaleXYRatio() {
        return this.scaleXYRatio;
    }

    public final int getMAXSCALE() {
        return this.MAXSCALE;
    }

    public final int getScreenOrientation() {
        return this.context.getResources().getConfiguration().orientation;
    }

    public final void setFromWhere(String str) {
        if (str == null) {
            str = this.fromWhere;
        }
        this.fromWhere = str;
    }

    public final Point getScreenSize() {
        return new Point(this.screenWidth, this.screenHeight);
    }

    public static /* synthetic */ void setCalculatePositionPrams$default(GestureManager gestureManager, Context context, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCalculatePositionPrams");
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        gestureManager.setCalculatePositionPrams(context, i, i2);
    }

    public final void setCalculatePositionPrams(Context context, int i, int i2) {
        this.screenWidth = i > 0 ? i : DeviceUtil.INSTANCE.currentDisplaySize(context).width();
        int height = i2 > 0 ? i2 : DeviceUtil.INSTANCE.currentDisplaySize(context).height();
        this.screenHeight = height;
        int abs = Math.abs(this.screenWidth - height);
        this.screenEdgeDiffLen = abs;
        Log.d("GestureManager", "setCalculatePositionPrams: sw=" + i + ", sh=" + i2 + ", screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + ", screenEdgeDiffLen=" + abs);
    }

    public final AnimatorListenerAdapter getAnimEndListener() {
        return this.animEndListener;
    }

    public static final void translationAnimation$lambda$1$lambda$0(GestureManager gestureManager, ValueAnimator valueAnimator) {
        if (gestureManager.scroller.computeScrollOffset()) {
            int currX = gestureManager.scroller.getCurrX();
            int i = currX - gestureManager.mCurrentX;
            gestureManager.mCurrentX = currX;
            int currY = gestureManager.scroller.getCurrY();
            int i2 = currY - gestureManager.mCurrentY;
            gestureManager.mCurrentY = currY;
            if (i == 0 || i2 == 0) {
                return;
            }
            gestureManager.onTranslationImage(i, i2);
        }
    }

    public final void notifyGestureEnd() {
        BuildersKt.launch(UtilsKt.getDefaultCoroutineScope(), null, null, new GestureManager$notifyGestureEnd$1(this, null));
        this.isCut = true;
        recordRenderScaleWhenZoom(null);
    }

    public final void notifyCheckNeedRemoveBackground() {
        KeyEvent.Callback callback = this.targetView;
        Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type com.miui.keyguard.editor.edit.wallpaper.IWallpaperLayer");
        WallpaperCallback wallpaperCallback = ((IWallpaperLayer) callback).getWallpaperCallback();
        if (wallpaperCallback != null) {
            wallpaperCallback.checkNeedRemoveBackground();
        }
    }

    public final void recordRenderScaleWhenZoom(Float f) {
        Log.d("GestureManager", "recordRenderScaleWhenZoom: scale=" + f);
        this.renderScaleWhenZoom = f;
    }

    public final boolean positionInfoHasChanged() {
        return this.positionInfoChanged;
    }

    public final void resetPositionInfoChanged() {
        this.positionInfoChanged = false;
    }

    public final void trackPositionInfoChanged(WallpaperPositionInfo wallpaperPositionInfo) {
        if (wallpaperPositionInfo == null) {
            return;
        }
        WallpaperPositionInfo wallpaperPositionInfo2 = this.lastUsePositionInfo;
        if (wallpaperPositionInfo2 != null && !Intrinsics.areEqual(wallpaperPositionInfo, wallpaperPositionInfo2)) {
            this.positionInfoChanged = true;
        }
        this.lastUsePositionInfo = wallpaperPositionInfo;
    }

    public static /* synthetic */ Bitmap getCurCropWallpaper$default(GestureManager gestureManager, WallpaperPositionInfo wallpaperPositionInfo, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCurCropWallpaper");
        }
        if ((i & 1) != 0) {
            wallpaperPositionInfo = null;
        }
        return gestureManager.getCurCropWallpaper(wallpaperPositionInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap getCurCropWallpaper(WallpaperPositionInfo wallpaperPositionInfo) {
        Bitmap bitmap;
        WallpaperPositionInfo wallpaperPositionInfo2 = wallpaperPositionInfo;
        Drawable drawable = this.srcDrawAble;
        if ((drawable instanceof BitmapDrawable) && ((BitmapDrawable) drawable).getBitmap() == null) {
            return null;
        }
        Bitmap bitmap$default = DrawableKt.toBitmap(this.srcDrawAble, 0, 0, null);
        if (wallpaperPositionInfo2 != null) {
            DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
            if ((deviceUtil.isFold() || deviceUtil.isPad()) && wallpaperPositionInfo2.getOrientation() != null) {
                int screenOrientation = getScreenOrientation();
                Integer orientation = wallpaperPositionInfo2.getOrientation();
                if (orientation == null || screenOrientation != orientation.intValue()) {
                    Log.d("GestureManager", this.fromWhere + " getCurCropWallpaper: use lastPositionInfo = " + wallpaperPositionInfo2);
                    if (wallpaperPositionInfo2 != null) {
                        return null;
                    }
                    trackPositionInfoChanged(wallpaperPositionInfo2);
                    try {
                        bitmap = BitmapUtil.INSTANCE.cropBitmap(bitmap$default, (int) wallpaperPositionInfo2.getLeft(), (int) wallpaperPositionInfo2.getRight(), (int) wallpaperPositionInfo2.getTop(), (int) wallpaperPositionInfo2.getBottom());
                    } catch (Exception unused) {
                        bitmap = null;
                    }
                    String str = this.fromWhere;
                    Integer valueOf = bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null;
                    Integer valueOf2 = bitmap != null ? Integer.valueOf(bitmap.getHeight()) : null;
                    Log.d("GestureManager", str + " getCurCropWallpaper: cropped bitmap = " + valueOf + ", " + valueOf2 + ", originBitmap = " + bitmap$default.getWidth() + ", " + bitmap$default.getHeight());
                    return bitmap;
                }
            }
        }
        wallpaperPositionInfo2 = getPosition(bitmap$default);
        if (wallpaperPositionInfo2 != null) {
        }
        return null;
    }

    public final Pair getCurCropWallpaperAndRecycle() {
        Bitmap curCrop = getCurCropWallpaper(null);
        return new Pair(curCrop, Boolean.valueOf(!Intrinsics.areEqual(curCrop, DrawableKt.toBitmap(this.srcDrawAble, 0, 0, null))));
    }

    public final void resetLastUsePositionInfo() {
        Bitmap bitmap$default;
        WallpaperPositionInfo wallpaperPositionInfo = null;
        try {
            Drawable drawable = this.srcDrawAble;
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            if (bitmapDrawable == null || (bitmap$default = bitmapDrawable.getBitmap()) == null) {
                bitmap$default = DrawableKt.toBitmap(this.srcDrawAble, 0, 0, null);
            }
            wallpaperPositionInfo = getPosition(bitmap$default);
        } catch (Throwable unused) {
        }
        if (wallpaperPositionInfo == null) {
            wallpaperPositionInfo = this.lastPositionInfo;
        }
        this.lastUsePositionInfo = wallpaperPositionInfo;
    }

    public final boolean isScaling() {
        return this.isScaling;
    }

    public final void setScaling(boolean z) {
        this.isScaling = z;
    }

    public final float getScaleFocusX() {
        return this.scaleFocusX;
    }

    public final void setScaleFocusX(float f) {
        this.scaleFocusX = f;
    }

    public final float getScaleFocusY() {
        return this.scaleFocusY;
    }

    public final void setScaleFocusY(float f) {
        this.scaleFocusY = f;
    }

    public final ScaleGestureDetector getMScaleGestureDetector() {
        return this.mScaleGestureDetector;
    }

    public void scaleEnd(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        float scale = getScale() * detector.getScaleFactor();
        float f = this.mInitScale;
        if (scale < f) {
            scaleAnimation(f, this.screenWidth / 2.0f, this.screenHeight / 2.0f);
            return;
        }
        float f2 = this.mMaxScale;
        if (scale > f2) {
            scaleAnimation(f2, this.screenWidth / 2.0f, this.screenHeight / 2.0f);
        }
    }

    public final boolean isCut() {
        return this.isCut;
    }

    public GestureDetector getGestureDetector() {
        return this.gestureDetector;
    }

    public final float getCenterScaleRatio(int i, int i2) {
        int i3 = this.screenWidth;
        int i4 = this.screenHeight;
        if (i >= i3 || i2 >= i4) {
            return (i >= i3 || i2 < i4) ? (i < i3 || i2 >= i4) ? Math.max((i3 * 1.0f) / i, (i4 * 1.0f) / i2) : (i4 * 1.0f) / i2 : (i3 * 1.0f) / i;
        }
        return Math.max((i3 * 1.0f) / i, (i4 * 1.0f) / i2);
    }

    public final void setScaleable(Boolean bool) {
        this.scaleable = bool;
    }

    public final boolean canScale() {
        Boolean bool = this.scaleable;
        if (bool == null) {
            return false;
        }
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    public final Matrix getMInitMatrix() {
        return this.mInitMatrix;
    }

    public void targetViewFitSrcDrawable(String str) {
        Float f;
        Float f2;
        GlassRenderer glassRenderer;
        if (this.firstLoad) {
            this.firstLoad = false;
            int i = this.screenWidth;
            int i2 = this.screenHeight;
            int intrinsicWidth = this.srcDrawAble.getIntrinsicWidth();
            int intrinsicHeight = this.srcDrawAble.getIntrinsicHeight();
            float centerScaleRatio = getCenterScaleRatio(intrinsicWidth, intrinsicHeight);
            this.mInitScale = centerScaleRatio;
            this.mMaxScale = centerScaleRatio * this.MAXSCALE;
            Matrix centerCropMatrix = getCenterCropMatrix();
            Log.d("GestureManager", this.fromWhere + " centerCropMatrix=" + centerCropMatrix + " width=" + i + " height=" + i2 + " dw=" + intrinsicWidth + " dh=" + intrinsicHeight + ", lastPositionInfo=" + this.lastPositionInfo);
            WallpaperPositionInfo wallpaperPositionInfo = this.lastPositionInfo;
            this.lastUsePositionInfo = wallpaperPositionInfo;
            float[] matrixArr = wallpaperPositionInfo != null ? wallpaperPositionInfo.getMatrixArr() : null;
            if (matrixArr != null && !StringsKt.equals(str, CategoryConstants.CATEGORY_SUPER_WALLPAPER, false)) {
                Matrix matrix = new Matrix();
                float f3 = matrixArr[0];
                View view = this.targetView;
                float nowInitScaleX = (!(view instanceof GLTextureView) || (glassRenderer = ((GLTextureView) view).glassRender) == null) ? 1.0f : glassRenderer.getNowInitScaleX();
                matrix.postScale(f3, f3);
                WallpaperPositionInfo wallpaperPositionInfo2 = this.lastPositionInfo;
                Intrinsics.checkNotNull(wallpaperPositionInfo2);
                float right = (wallpaperPositionInfo2.getRight() - this.lastPositionInfo.getLeft()) * f3;
                Float[] offset = this.lastPositionInfo.getOffset();
                float f4 = TextStyleCategoryInfo.MAX_TEXTSIZE;
                float floatValue = right + ((offset == null || (f2 = (Float) ArraysKt.getOrNull(offset, 2)) == null) ? 0.0f : f2.floatValue());
                float bottom = (this.lastPositionInfo.getBottom() - this.lastPositionInfo.getTop()) * f3;
                Float[] offset2 = this.lastPositionInfo.getOffset();
                if (offset2 != null && (f = (Float) ArraysKt.getOrNull(offset2, 3)) != null) {
                    f4 = f.floatValue();
                }
                float f5 = bottom + f4;
                float centerScaleRatio2 = getCenterScaleRatio((int) Math.rint(floatValue), (int) Math.rint(f5));
                matrix.postScale(centerScaleRatio2, centerScaleRatio2);
                WallpaperPositionInfo wallpaperPositionInfo3 = this.lastPositionInfo;
                Intrinsics.checkNotNull(wallpaperPositionInfo3);
                matrix.postTranslate(-(wallpaperPositionInfo3.getLeft() * f3 * centerScaleRatio2), -(this.lastPositionInfo.getTop() * f3 * centerScaleRatio2));
                float f6 = 2;
                matrix.postTranslate(((i * 1.0f) / f6) - ((floatValue * centerScaleRatio2) / 2.0f), ((i2 * 1.0f) / f6) - ((centerScaleRatio2 * f5) / 2.0f));
                matrix.postScale(nowInitScaleX, 1.0f, this.screenWidth / 2.0f, this.screenHeight / 2.0f);
                this.mScaleMatrix.set(matrix);
                Log.d("GestureManager", this.fromWhere + " reset mScaleMatrix=" + this.mScaleMatrix + " lastViewWidth=" + floatValue + ", lastViewHeight=" + f5);
            } else {
                Matrix matrix2 = new Matrix();
                matrix2.set(centerCropMatrix);
                View view2 = this.targetView;
                if (view2 instanceof GLTextureView) {
                    GlassRenderer glassRenderer2 = ((GLTextureView) view2).glassRender;
                    float f7 = 2;
                    matrix2.postScale(glassRenderer2 != null ? glassRenderer2.getNowInitScaleX() : 1.0f, 1.0f, (this.screenWidth * 1.0f) / f7, (this.screenHeight * 1.0f) / f7);
                    String str2 = this.fromWhere;
                    GlassRenderer glassRenderer3 = ((GLTextureView) this.targetView).glassRender;
                    Log.d("GestureManager", str2 + " GLTextureView init scaleX=" + (glassRenderer3 != null ? Float.valueOf(glassRenderer3.getNowInitScaleX()) : null));
                }
                this.mScaleMatrix.set(matrix2);
                Log.d("GestureManager", this.fromWhere + " new mScaleMatrix=" + this.mScaleMatrix + " ");
            }
            this.mInitMatrix.set(centerCropMatrix);
            this.gestureListener.onApply(this.mScaleMatrix, Boolean.TRUE, centerCropMatrix);
            Task.create(new Supplier() { // from class: com.miui.keyguard.editor.edit.wallpaper.GestureManager$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    Bitmap targetViewFitSrcDrawable$lambda$2;
                    targetViewFitSrcDrawable$lambda$2 = GestureManager.targetViewFitSrcDrawable$lambda$2(GestureManager.this);
                    return targetViewFitSrcDrawable$lambda$2;
                }
            }).post(new Consumer() { // from class: com.miui.keyguard.editor.edit.wallpaper.GestureManager$$ExternalSyntheticLambda2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    GestureManager.targetViewFitSrcDrawable$lambda$3(GestureManager.this, (Bitmap) obj);
                }
            });
            this.firstLoad = false;
        }
    }

    public static final Bitmap targetViewFitSrcDrawable$lambda$2(GestureManager gestureManager) {
        KeyEvent.Callback callback = gestureManager.targetView;
        IWallpaperLayer iWallpaperLayer = callback instanceof IWallpaperLayer ? (IWallpaperLayer) callback : null;
        if (iWallpaperLayer == null || !iWallpaperLayer.getInTemplate()) {
            return null;
        }
        if (gestureManager.targetView instanceof VideoTextureView) {
            return DrawableKt.toBitmap(gestureManager.srcDrawAble, 0, 0, null);
        }
        return gestureManager.getCurCropWallpaper(gestureManager.lastPositionInfo);
    }

    public static final void targetViewFitSrcDrawable$lambda$3(GestureManager gestureManager, Bitmap bitmap) {
        KeyEvent.Callback callback = gestureManager.targetView;
        Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type com.miui.keyguard.editor.edit.wallpaper.IWallpaperLayer");
        WallpaperCallback wallpaperCallback = ((IWallpaperLayer) callback).getWallpaperCallback();
        if (wallpaperCallback != null) {
            wallpaperCallback.onFirstBindWallpaper(bitmap);
        }
    }

    public final Matrix getCenterCropMatrix() {
        int i = this.screenWidth;
        int i2 = this.screenHeight;
        int intrinsicWidth = this.srcDrawAble.getIntrinsicWidth();
        float f = 2;
        float f2 = (i * 1.0f) / f;
        float f3 = (i2 * 1.0f) / f;
        Matrix matrix = new Matrix();
        matrix.postTranslate(f2 - (intrinsicWidth / 2.0f), f3 - (this.srcDrawAble.getIntrinsicHeight() / 2.0f));
        float f4 = this.mInitScale;
        matrix.postScale(f4, f4, f2, f3);
        return matrix;
    }

    public final void scaleAnimation(float f, final float f2, final float f3) {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            Intrinsics.checkNotNull(valueAnimator);
            if (valueAnimator.isRunning()) {
                return;
            }
        }
        ValueAnimator ofFloat = ObjectAnimator.ofFloat(getScale(), f);
        this.mAnimator = ofFloat;
        Intrinsics.checkNotNull(ofFloat);
        ofFloat.setDuration(300L);
        ValueAnimator valueAnimator2 = this.mAnimator;
        Intrinsics.checkNotNull(valueAnimator2);
        valueAnimator2.setInterpolator(new AccelerateInterpolator());
        ValueAnimator valueAnimator3 = this.mAnimator;
        Intrinsics.checkNotNull(valueAnimator3);
        valueAnimator3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.miui.keyguard.editor.edit.wallpaper.GestureManager$$ExternalSyntheticLambda3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                GestureManager.scaleAnimation$lambda$5(GestureManager.this, f2, f3, valueAnimator4);
            }
        });
        ValueAnimator valueAnimator4 = this.mAnimator;
        Intrinsics.checkNotNull(valueAnimator4);
        valueAnimator4.addListener(this.animEndListener);
        ValueAnimator valueAnimator5 = this.mAnimator;
        Intrinsics.checkNotNull(valueAnimator5);
        valueAnimator5.start();
    }

    public static final void scaleAnimation$lambda$5(GestureManager gestureManager, float f, float f2, ValueAnimator valueAnimator) {
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue() / gestureManager.getScale();
        gestureManager.mScaleMatrix.postScale(floatValue, floatValue, f, f2);
        removeBorderAndTranslationCenter$default(gestureManager, null, 1, null);
    }

    public final float getScale() {
        float[] fArr = new float[9];
        this.mScaleMatrix.getValues(fArr);
        return fArr[0];
    }

    public final float getScaleY() {
        float[] fArr = new float[9];
        this.mScaleMatrix.getValues(fArr);
        return fArr[4];
    }

    public static /* synthetic */ RectF getMatrixRectF$default(GestureManager gestureManager, Matrix matrix, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMatrixRectF");
        }
        if ((i & 1) != 0) {
            matrix = null;
        }
        return gestureManager.getMatrixRectF(matrix);
    }

    public final RectF getMatrixRectF(Matrix matrix) {
        Drawable drawable = this.srcDrawAble;
        RectF rectF = new RectF(TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        if (matrix == null) {
            matrix = this.mScaleMatrix;
        }
        matrix.mapRect(rectF);
        return rectF;
    }

    public final void onConfigurationChanged() {
        this.mScaleMatrix.reset();
        Context context = this.targetView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setCalculatePositionPrams$default(this, context, 0, 0, 6, null);
        this.firstLoad = true;
    }

    public static /* synthetic */ void removeBorderAndTranslationCenter$default(GestureManager gestureManager, Matrix matrix, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeBorderAndTranslationCenter");
        }
        if ((i & 1) != 0) {
            matrix = null;
        }
        gestureManager.removeBorderAndTranslationCenter(matrix);
    }

    public void removeBorderAndTranslationCenter(Matrix matrix) {
        float f;
        float f2;
        RectF matrixRectF = getMatrixRectF(matrix);
        int i = this.screenWidth;
        int i2 = this.screenHeight;
        float width = matrixRectF.width();
        float height = matrixRectF.height();
        float f3 = matrixRectF.left;
        float f4 = matrixRectF.right;
        float f5 = matrixRectF.top;
        float f6 = matrixRectF.bottom;
        float f7 = TextStyleCategoryInfo.MAX_TEXTSIZE;
        if (f3 > TextStyleCategoryInfo.MAX_TEXTSIZE) {
            f = i;
            if (width > f) {
                f2 = -f3;
            }
            f2 = ((f * 1.0f) / 2.0f) - ((width / 2.0f) + f3);
        } else {
            f = i;
            if (f4 < f) {
                if (width > f) {
                    f2 = f - f4;
                }
                f2 = ((f * 1.0f) / 2.0f) - ((width / 2.0f) + f3);
            } else {
                f2 = 0.0f;
            }
        }
        if (f5 > TextStyleCategoryInfo.MAX_TEXTSIZE) {
            float f8 = i2;
            f7 = height > f8 ? -f5 : ((f8 * 1.0f) / 2.0f) - (f5 + (height / 2.0f));
        } else {
            float f9 = i2;
            if (f6 < f9) {
                f7 = height > f9 ? f9 - f6 : ((f9 * 1.0f) / 2.0f) - (f5 + (height / 2.0f));
            }
        }
        if (matrix == null) {
            this.mScaleMatrix.postTranslate(f2, f7);
            ((GestureListener) this.gestureListener).onApply(this.mScaleMatrix, null, null);
        } else {
            matrix.postTranslate(f2, f7);
        }
    }

    public void onTranslationImage(float f, float f2) {
        RectF matrixRectF$default = getMatrixRectF$default(this, null, 1, null);
        if (matrixRectF$default.width() <= this.screenWidth) {
            f = 0.0f;
        }
        if (matrixRectF$default.height() <= this.screenHeight) {
            f2 = 0.0f;
        }
        if (f == TextStyleCategoryInfo.MAX_TEXTSIZE && f2 == TextStyleCategoryInfo.MAX_TEXTSIZE) {
            return;
        }
        this.mScaleMatrix.postTranslate(f, f2);
        removeBorderAndTranslationCenter$default(this, null, 1, null);
    }

    public final WallpaperPositionInfo getPosition(Bitmap bitmap) {
        float f;
        float f2;
        boolean z;
        RectF rectF;
        GlassRenderer glassRenderer;
        GestureManager gestureManager = this;
        if (bitmap == null || bitmap.getWidth() != gestureManager.srcDrawAble.getIntrinsicWidth() || bitmap.getHeight() != gestureManager.srcDrawAble.getIntrinsicHeight()) {
            boolean z2 = bitmap == null;
            Integer valueOf = bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null;
            Integer valueOf2 = bitmap != null ? Integer.valueOf(bitmap.getHeight()) : null;
            Log.e("GestureManager", "getPosition error originBitmap=" + z2 + " w=" + valueOf + " h=" + valueOf2 + " sdw=" + gestureManager.srcDrawAble.getIntrinsicWidth() + " sdh=" + gestureManager.srcDrawAble.getIntrinsicHeight());
            return null;
        }
        if (gestureManager.targetView.getWidth() == 0 || gestureManager.targetView.getHeight() == 0) {
            Log.e("GestureManager", "getPosition error w=" + gestureManager.targetView.getWidth() + " h=" + gestureManager.targetView.getHeight());
            return null;
        }
        RectF rectF2 = new RectF(TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, bitmap.getWidth(), bitmap.getHeight());
        Matrix matrix = new Matrix();
        matrix.set(gestureManager.getCropMatrix());
        matrix.mapRect(rectF2);
        float scaleY = gestureManager.getScaleY();
        float f3 = (-rectF2.left) / scaleY;
        float f4 = (-rectF2.top) / scaleY;
        float f5 = gestureManager.screenWidth / scaleY;
        float f6 = gestureManager.screenHeight / scaleY;
        float f7 = f3 + f5;
        float f8 = f4 + f6;
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPhone() && !deviceUtil.isFold()) {
            rectF = new RectF(f3, f4, f7, f8);
            f2 = f5;
            z = false;
            f = f4;
        } else {
            RectF expandedPositionRect = gestureManager.getExpandedPositionRect(bitmap, scaleY, scaleY, f3, f4);
            scaleY = scaleY;
            f = f4;
            gestureManager = this;
            f2 = f5;
            z = true;
            rectF = expandedPositionRect;
        }
        Float[] calculateOffset = gestureManager.calculateOffset(f3, f, f2, f6, scaleY);
        float f9 = scaleY;
        float f10 = f;
        float[] fArr = new float[9];
        gestureManager.mScaleMatrix.getValues(fArr);
        if (MathKt.roundToInt(f3) < 0 || MathKt.roundToInt(f10) < 0) {
            String str = gestureManager.fromWhere;
            View view = gestureManager.targetView;
            GLTextureView gLTextureView = view instanceof GLTextureView ? (GLTextureView) view : null;
            Log.d("GestureManager", str + " getPosition: left or top is negative, retRect=" + rectF + ", cropMatrix=" + matrix + " scaleY=" + f9 + ", targetView.glassRender.nowInitScaleX=" + ((gLTextureView == null || (glassRenderer = gLTextureView.glassRender) == null) ? null : Float.valueOf(glassRenderer.getNowInitScaleX())));
            return null;
        }
        return new WallpaperPositionInfo(MathKt.roundToInt(rectF.left), MathKt.roundToInt(rectF.top), MathKt.roundToInt(rectF.right), MathKt.roundToInt(rectF.bottom), fArr, Boolean.valueOf(z), calculateOffset, Integer.valueOf(gestureManager.getScreenOrientation()));
    }

    public final Float[] calculateOffset(float f, float f2, float f3, float f4, float f5) {
        Float[] fArr = {Float.valueOf((f - MathKt.roundToInt(f)) * f5), Float.valueOf((f2 - MathKt.roundToInt(f2)) * f5), Float.valueOf((f3 - MathKt.roundToInt(f3)) * f5), Float.valueOf((f4 - MathKt.roundToInt(f4)) * f5)};
        String str = this.fromWhere;
        String arrays = Arrays.toString(fArr);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        Log.w("GestureManager", str + " calculateOffset: rectangle(" + f + ", " + f2 + ", " + f3 + ", " + f4 + "), offsetArrays=" + arrays);
        return fArr;
    }

    public final RectF getExpandedPositionRect(Bitmap bitmap, float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f7 = this.screenWidth / f;
        float f8 = this.screenHeight / f2;
        RectF rectF = new RectF(f3, f4, ((int) f3) + f7, ((int) f4) + f8);
        float f9 = ((this.screenEdgeDiffLen * 1.0f) / f) / 2.0f;
        RectF rectF2 = new RectF();
        float f10 = -1.0f;
        if (this.screenWidth <= this.screenHeight) {
            f5 = rectF.left;
            float f11 = (width - f5) - f7;
            if (f9 <= f5 && f9 <= f11) {
                f5 = f9;
            } else if (f9 <= f5 && f9 > f11) {
                f5 = f11;
            } else if (f9 <= f5 || f9 > f11) {
                f5 = Math.min(f5, f11);
            }
            float f12 = (int) f5;
            rectF2.set((int) (rectF.left - f12), (int) rectF.top, (int) (rectF.right + f12), (int) rectF.bottom);
            f10 = f11;
            f6 = -1.0f;
        } else {
            f5 = rectF.top;
            f6 = (height - f5) - f8;
            if (f9 <= f5 && f9 <= f6) {
                f5 = f9;
            } else if (f9 <= f5 && f9 > f6) {
                f5 = f6;
            } else if (f9 <= f5 || f9 > f6) {
                f5 = Math.min(f6, f5);
            }
            float f13 = (int) f5;
            rectF2.set((int) rectF.left, (int) (rectF.top - f13), (int) rectF.right, (int) (rectF.bottom + f13));
        }
        Log.d("GestureManager", this.fromWhere + ", getExpandedPositionRect: diff=" + f5 + ", halfWidthHeightDiff=" + f9 + ", rightPadding=" + f10 + ", bottomPadding=" + f6 + ", retRect=" + rectF2);
        return rectF2;
    }

    public final Matrix getMatrix() {
        Matrix matrix = new Matrix();
        matrix.set(this.mScaleMatrix);
        return matrix;
    }

    public final void setMatrix(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        this.mScaleMatrix.set(matrix);
    }

    public final void switchGlassFitMatrix(float f, float f2) {
        int i = this.screenWidth;
        float f3 = 2;
        this.mScaleMatrix.postScale(f / f2, 1.0f, (i * 1.0f) / f3, (i * 1.0f) / f3);
    }

    public final RectF getPositionRect(Bitmap bitmap) {
        if (bitmap == null) {
            Log.e("GestureManager", "getPosition error bitmap=true");
            return null;
        }
        if (this.targetView.getWidth() == 0 || this.targetView.getHeight() == 0) {
            Log.e("GestureManager", "getPosition error w=" + this.targetView.getWidth() + " h=" + this.targetView.getHeight());
            return null;
        }
        RectF rectF = new RectF(TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, bitmap.getWidth(), bitmap.getHeight());
        Matrix matrix = new Matrix();
        matrix.set(getCropMatrix());
        matrix.mapRect(rectF);
        float scale = getScale();
        float scaleY = getScaleY();
        float f = (-rectF.left) / scale;
        float f2 = (-rectF.top) / scaleY;
        return new RectF(f, f2, (this.screenWidth / scale) + f, (this.screenHeight / scaleY) + f2);
    }

    public final Matrix getCropMatrix() {
        Matrix matrix = new Matrix();
        matrix.set(this.mScaleMatrix);
        try {
            View view = this.targetView;
            if ((view instanceof GLTextureView) && ((GLTextureView) view).glassRender != null) {
                float f = 1;
                Float f2 = this.renderScaleWhenZoom;
                float f3 = 2;
                matrix.postScale(f / (f2 != null ? f2.floatValue() : ((GLTextureView) view).glassRender.getNowInitScaleX()), 1.0f, (this.screenWidth * 1.0f) / f3, (this.screenHeight * 1.0f) / f3);
                return matrix;
            }
        } catch (Exception e) {
            Log.e("GestureManager", "getCropMatrix error: " + e);
        }
        return matrix;
    }

    public final void setScaleXYRatio(int i) {
        View view = this.targetView;
        if (!(view instanceof GLTextureView) || ((GLTextureView) view).glassRender == null) {
            return;
        }
        this.scaleXYRatio = ((GLTextureView) view).glassRender.getCurrentInitScaleX(i);
    }
}
