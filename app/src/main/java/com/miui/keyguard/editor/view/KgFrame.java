package com.miui.keyguard.editor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.utils.AnimatorKt;
import com.miui.keyguard.editor.utils.ViewUtil;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KgFrame.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class KgFrame extends View {
    public static final Companion Companion = new Companion(null);
    public final Path borderPath;
    public int borderRadius;
    public int borderWidth;
    public int currentColor;
    public int darkColor;
    public final Paint framePaint;
    public boolean fullyRounded;
    public final RectF innerRect;
    public int lightColor;
    public KgFrameParam mParam;
    public final RectF outerRect;
    public OnSelectListener selectListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public KgFrame(@NotNull Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public /* synthetic */ KgFrame(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public KgFrame(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.framePaint = paint;
        this.outerRect = new RectF();
        this.innerRect = new RectF();
        this.borderPath = new Path();
        setWillNotDraw(false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.KgFrame);
        this.borderWidth = obtainStyledAttributes.getDimensionPixelSize(R.styleable.KgFrame_kg_border_width, getResources().getDimensionPixelSize(R.dimen.kg_area_frame_border_width));
        this.borderRadius = obtainStyledAttributes.getDimensionPixelSize(R.styleable.KgFrame_kg_border_radius, getResources().getDimensionPixelSize(R.dimen.kg_area_frame_border_radius));
        int i = R.styleable.KgFrame_kg_dark_color;
        ViewUtil viewUtil = ViewUtil.INSTANCE;
        this.darkColor = obtainStyledAttributes.getColor(i, viewUtil.getColor(this, R.color.kg_dark_wallpaper_edit_frame_color));
        this.lightColor = obtainStyledAttributes.getColor(R.styleable.KgFrame_kg_light_color, viewUtil.getColor(this, R.color.kg_light_wallpaper_edit_frame_color));
        obtainStyledAttributes.recycle();
    }

    public final boolean getFullyRounded() {
        return this.fullyRounded;
    }

    public final void setFullyRounded(boolean z) {
        this.fullyRounded = z;
    }

    public final void setFrameParam(@Nullable KgFrameParam kgFrameParam) {
        this.mParam = kgFrameParam;
    }

    @Nullable
    public final KgFrameParam getFrameParam() {
        return this.mParam;
    }

    public final void setBorderWidth(int i) {
        this.borderWidth = i;
    }

    public final void setBorderRadius(int i) {
        this.borderRadius = i;
    }

    public final void setLightColor(int i) {
        this.lightColor = i;
    }

    public final void setDarkColor(int i) {
        this.darkColor = i;
    }

    public final void setOnSelectListener(@NotNull OnSelectListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.selectListener = listener;
    }

    @Override // android.view.View
    public void dispatchSetSelected(boolean z) {
        OnSelectListener onSelectListener = this.selectListener;
        if (onSelectListener != null) {
            onSelectListener.onSelectChanged(this);
        }
    }

    public final void updateIfNeeded(KgFrameParam kgFrameParam) {
        KgFrameParam kgFrameParam2;
        if (Objects.equals(this.mParam, kgFrameParam)) {
            return;
        }
        this.mParam = kgFrameParam;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        KgFrameParam kgFrameParam3 = this.mParam;
        if ((kgFrameParam3 != null ? kgFrameParam3.getRect() : null) != null) {
            KgFrameParam kgFrameParam4 = this.mParam;
            Rect rect = kgFrameParam4 != null ? kgFrameParam4.getRect() : null;
            Intrinsics.checkNotNull(rect);
            marginLayoutParams.width = rect.width();
            marginLayoutParams.height = rect.height();
            marginLayoutParams.topMargin = rect.top;
            marginLayoutParams.setMarginStart(rect.left);
        }
        KgFrameParam kgFrameParam5 = this.mParam;
        if ((kgFrameParam5 != null ? Integer.valueOf(kgFrameParam5.getGravity()) : null) != null && ((kgFrameParam2 = this.mParam) == null || kgFrameParam2.getGravity() != 0)) {
            ViewUtil viewUtil = ViewUtil.INSTANCE;
            KgFrameParam kgFrameParam6 = this.mParam;
            Integer valueOf = kgFrameParam6 != null ? Integer.valueOf(kgFrameParam6.getGravity()) : null;
            Intrinsics.checkNotNull(valueOf);
            viewUtil.setGravity(this, valueOf.intValue());
        }
        KgFrameParam kgFrameParam7 = this.mParam;
        if (kgFrameParam7 == null || getLayoutDirection() != kgFrameParam7.getLayoutDirection()) {
            KgFrameParam kgFrameParam8 = this.mParam;
            if ((kgFrameParam8 != null ? Integer.valueOf(kgFrameParam8.getLayoutDirection()) : null) != null) {
                KgFrameParam kgFrameParam9 = this.mParam;
                Integer valueOf2 = kgFrameParam9 != null ? Integer.valueOf(kgFrameParam9.getLayoutDirection()) : null;
                Intrinsics.checkNotNull(valueOf2);
                setLayoutDirection(valueOf2.intValue());
            }
        }
        setLayoutParams(marginLayoutParams);
    }

    public final boolean inRect(int i, int i2, int i3, boolean z, int i4) {
        Rect rect;
        KgFrameParam kgFrameParam = this.mParam;
        if (kgFrameParam != null && (rect = kgFrameParam.getRect()) != null) {
            if (z && i4 == 1) {
                i = i3 - i;
            }
            int i5 = rect.left;
            if (i <= rect.right && i5 <= i && i2 >= rect.top && i2 <= rect.bottom) {
                return true;
            }
        }
        return false;
    }

    public final void setColorMode(int i) {
        int i2;
        if (i == 0) {
            i2 = this.darkColor;
        } else {
            i2 = this.lightColor;
        }
        setAlpha(isSelected() ? 0.8f : 0.3f);
        this.currentColor = i2;
        setBackground(null);
        invalidate();
    }

    public final int effectiveBorderRadius() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            Integer valueOf = Integer.valueOf(layoutParams.height);
            if (valueOf.intValue() <= 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                int intValue = valueOf.intValue();
                if (this.fullyRounded) {
                    return intValue / 2;
                }
                return Math.min(this.borderRadius, intValue / 2);
            }
        }
        return this.borderRadius;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float f = this.borderWidth;
        float f2 = i;
        float f3 = i2;
        this.outerRect.set(TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, f2, f3);
        this.innerRect.set(f, f, f2 - f, f3 - f);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float effectiveBorderRadius;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int i = this.currentColor;
        if (i == 0 || this.borderWidth == 0) {
            return;
        }
        this.framePaint.setColor(i);
        float f = this.borderWidth;
        if (this.fullyRounded) {
            effectiveBorderRadius = this.outerRect.height() / 2.0f;
        } else {
            effectiveBorderRadius = effectiveBorderRadius();
        }
        float max = Math.max(TextStyleCategoryInfo.MAX_TEXTSIZE, effectiveBorderRadius - f);
        this.borderPath.reset();
        this.borderPath.addRoundRect(this.outerRect, effectiveBorderRadius, effectiveBorderRadius, Path.Direction.CW);
        this.borderPath.addRoundRect(this.innerRect, max, max, Path.Direction.CCW);
        canvas.drawPath(this.borderPath, this.framePaint);
    }

    /* compiled from: KgFrame.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    /* compiled from: KgFrame.kt */
    @Metadata
    public static final class DefaultSelectListener implements OnSelectListener {
        @Override // com.miui.keyguard.editor.view.OnSelectListener
        public void onSelectChanged(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (view.isSelected()) {
                AnimatorKt.alphaTo(view, 0.8f, 0.95f, 0.35f, null);
            } else {
                AnimatorKt.alphaTo(view, 0.3f, 0.95f, 0.35f, null);
            }
        }
    }
}
