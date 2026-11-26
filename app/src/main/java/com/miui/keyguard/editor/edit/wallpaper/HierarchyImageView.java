package com.miui.keyguard.editor.edit.wallpaper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.edit.wallpaper.GLTextureView;
import com.miui.keyguard.editor.utils.DeviceScreenshotHelper;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.DualClockManager;
import com.miui.keyguard.editor.utils.HierarchyImageAvoidController;
import com.miui.keyguard.editor.utils.HierarchyImageBrightAnimController;
import com.miui.keyguard.editor.utils.KeyguardEditorMiSightUtil;
import com.miui.keyguard.editor.utils.OnHierarchyEnableChangeListener;
import com.miui.maml.folme.AnimatedProperty;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HierarchyImageView.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class HierarchyImageView extends AppCompatImageView implements WallpaperChangedListener, GLTextureView.TextureUpdatedListener {
    public static final Companion Companion = new Companion(null);
    public static final Lazy MAX_BITMAP_BYTE_COUNT$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.edit.wallpaper.HierarchyImageView$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int MAX_BITMAP_BYTE_COUNT_delegate$lambda$3;
            MAX_BITMAP_BYTE_COUNT_delegate$lambda$3 = HierarchyImageView.MAX_BITMAP_BYTE_COUNT_delegate$lambda$3();
            return Integer.valueOf(MAX_BITMAP_BYTE_COUNT_delegate$lambda$3);
        }
    });
    public final Runnable applyPendingRunnable;
    public volatile HierarchyImageAvoidController avoidController;
    public float bitmapScaleFactor;
    public HierarchyImageBrightAnimController brightAnimController;
    public volatile boolean hasPendingMatrix;
    public boolean isEdited;
    public long onChangedTs;
    public final Matrix pendingMatrix;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HierarchyImageView(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HierarchyImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ HierarchyImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HierarchyImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.bitmapScaleFactor = 1.0f;
        this.pendingMatrix = new Matrix();
        this.applyPendingRunnable = new Runnable() { // from class: com.miui.keyguard.editor.edit.wallpaper.HierarchyImageView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                HierarchyImageView.this.applyPendingMatrix("post");
            }
        };
    }

    @Nullable
    public final HierarchyImageAvoidController getAvoidController() {
        return this.avoidController;
    }

    @Nullable
    public final HierarchyImageBrightAnimController getBrightAnimController() {
        return this.brightAnimController;
    }

    public final void setBrightAnimController(@Nullable HierarchyImageBrightAnimController hierarchyImageBrightAnimController) {
        this.brightAnimController = hierarchyImageBrightAnimController;
    }

    /* compiled from: HierarchyImageView.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final int getMAX_BITMAP_BYTE_COUNT() {
            return ((Number) HierarchyImageView.MAX_BITMAP_BYTE_COUNT$delegate.getValue()).intValue();
        }

        public final boolean isSupportHierarchy(CommonConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            return DeviceUtil.INSTANCE.isSupportHierarchyDevices() && isSupportHierarchyConfig(config);
        }

        public final boolean isSupportHierarchyConfig(CommonConfig commonConfig) {
            return (Intrinsics.areEqual(commonConfig.getLockscreenInfo().getClockInfo().getTemplateId(), "rhombus") || Intrinsics.areEqual(commonConfig.getLockscreenInfo().getClockInfo().getTemplateId(), "smart_frame")) ? false : true;
        }
    }

    public static final int MAX_BITMAP_BYTE_COUNT_delegate$lambda$3() {
        try {
            Field declaredField = Class.forName("android.graphics.RecordingCanvas").getDeclaredField("MAX_BITMAP_SIZE");
            declaredField.setAccessible(true);
            return declaredField.getInt(null);
        } catch (Exception unused) {
            return 157286400;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(@Nullable Bitmap bitmap) {
        Bitmap downsampleIfExceedsCanvasLimit;
        if (bitmap != null && (downsampleIfExceedsCanvasLimit = downsampleIfExceedsCanvasLimit(bitmap)) != null) {
            bitmap = downsampleIfExceedsCanvasLimit;
        }
        super.setImageBitmap(bitmap);
        HierarchyImageAvoidController hierarchyImageAvoidController = this.avoidController;
        if (hierarchyImageAvoidController != null) {
            hierarchyImageAvoidController.onImageBitmapChange(bitmap);
        }
    }

    public final Bitmap downsampleIfExceedsCanvasLimit(Bitmap bitmap) {
        if (bitmap.getByteCount() > Companion.getMAX_BITMAP_BYTE_COUNT()) {
            float sqrt = (float) Math.sqrt(Companion.getMAX_BITMAP_BYTE_COUNT() / bitmap.getByteCount());
            int width = (int) (bitmap.getWidth() * sqrt);
            int height = (int) (bitmap.getHeight() * sqrt);
            this.bitmapScaleFactor = sqrt;
            Log.w("Keyguard-Editor-HierarchyImageView", "downsampleIfExceedsCanvasLimit: " + bitmap.getWidth() + AnimatedProperty.PROPERTY_NAME_X + bitmap.getHeight() + "(" + bitmap.getByteCount() + ") -> " + width + AnimatedProperty.PROPERTY_NAME_X + height + ", scale=" + sqrt);
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
            Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
            return createScaledBitmap;
        }
        this.bitmapScaleFactor = 1.0f;
        return bitmap;
    }

    @Override // com.miui.keyguard.editor.edit.wallpaper.WallpaperChangedListener
    public void onChanged(Matrix matrix) {
        if (matrix == null) {
            Log.w("Keyguard-Editor-HierarchyImageView", "onChanged: matrix is null");
            return;
        }
        if (getVisibility() == 0) {
            if (this.isEdited || (getContext() instanceof DeviceScreenshotHelper.ScreenshotContext)) {
                if (getContext() instanceof DeviceScreenshotHelper.ScreenshotContext) {
                    setScaleType(ImageView.ScaleType.MATRIX);
                    if (this.bitmapScaleFactor != 1.0f) {
                        Matrix matrix2 = new Matrix(matrix);
                        float f = this.bitmapScaleFactor;
                        matrix2.preScale(1.0f / f, 1.0f / f);
                        setImageMatrix(matrix2);
                        return;
                    }
                    setImageMatrix(matrix);
                    return;
                }
                this.onChangedTs = System.nanoTime();
                this.pendingMatrix.set(matrix);
                this.hasPendingMatrix = true;
                removeCallbacks(this.applyPendingRunnable);
                post(this.applyPendingRunnable);
            }
        }
    }

    @Override // com.miui.keyguard.editor.edit.wallpaper.GLTextureView.TextureUpdatedListener
    public void onTextureUpdated() {
        applyPendingMatrix("onTextureUpdated");
    }

    public final void applyPendingMatrix(String str) {
        if (this.hasPendingMatrix) {
            Log.d("Keyguard-Editor-HierarchyImageView", "applyMatrix(" + str + "): delay=" + ((System.nanoTime() - this.onChangedTs) / 1000000.0f) + "ms since onChanged");
            setScaleType(ImageView.ScaleType.MATRIX);
            if (this.bitmapScaleFactor != 1.0f) {
                Matrix matrix = new Matrix(this.pendingMatrix);
                float f = this.bitmapScaleFactor;
                matrix.preScale(1.0f / f, 1.0f / f);
                setImageMatrix(matrix);
            } else {
                setImageMatrix(this.pendingMatrix);
            }
            this.hasPendingMatrix = false;
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        HierarchyImageAvoidController hierarchyImageAvoidController;
        super.onLayout(z, i, i2, i3, i4);
        if (!z || (hierarchyImageAvoidController = this.avoidController) == null) {
            return;
        }
        hierarchyImageAvoidController.onImageViewLayout(i, i2, i3, i4, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r0.isHierarchyEnable() != false) goto L6;
     */
    @Override // android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.avoidController != null) {
            HierarchyImageAvoidController hierarchyImageAvoidController = this.avoidController;
            Intrinsics.checkNotNull(hierarchyImageAvoidController);
        }
        super.onDraw(canvas);
        HierarchyImageAvoidController hierarchyImageAvoidController2 = this.avoidController;
        if (hierarchyImageAvoidController2 != null) {
            hierarchyImageAvoidController2.onImageViewDraw();
        }
    }

    public final void initComponentWhenTemplateViewEditable(boolean z) {
        KeyguardEditorMiSightUtil keyguardEditorMiSightUtil = KeyguardEditorMiSightUtil.INSTANCE;
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean isLargeDisplay = deviceUtil.isLargeDisplay(context);
        int i = getResources().getConfiguration().orientation;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        keyguardEditorMiSightUtil.hierarchySessionStart("HierarchyImageView.init", null, true, z, isLargeDisplay, i, DualClockManager.isDualClockEnable(context2));
        HierarchyImageAvoidController hierarchyImageAvoidController = new HierarchyImageAvoidController(this, z);
        hierarchyImageAvoidController.addHierarchyEnableChangeListener(new OnHierarchyEnableChangeListener() { // from class: com.miui.keyguard.editor.edit.wallpaper.HierarchyImageView$initComponentWhenTemplateViewEditable$1$1
            @Override // com.miui.keyguard.editor.utils.OnHierarchyEnableChangeListener
            public void onHierarchyEnableChange(boolean z2) {
                HierarchyImageView.this.invalidate();
            }
        });
        this.avoidController = hierarchyImageAvoidController;
        this.brightAnimController = new HierarchyImageBrightAnimController(this);
    }

    public final void setEditMode(boolean z) {
        this.isEdited = z;
    }
}
