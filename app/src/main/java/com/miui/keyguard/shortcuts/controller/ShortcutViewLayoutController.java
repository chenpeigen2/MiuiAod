package com.miui.keyguard.shortcuts.controller;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.shortcuts.R;
import com.miui.keyguard.shortcuts.analy.ShortcutAnalyticManager;
import com.miui.keyguard.shortcuts.controller.ShortcutViewLayoutController;
import com.miui.keyguard.shortcuts.data.ShortcutEntity;
import com.miui.keyguard.shortcuts.manager.MiuiShortcutManager;
import com.miui.keyguard.shortcuts.utils.DeviceHelper;
import com.miui.keyguard.shortcuts.utils.LogUtils;
import com.miui.keyguard.shortcuts.utils.ViewUtils;
import com.miui.keyguard.shortcuts.view.SineEaseInOutInterpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import miuix.animation.Folme;
import miuix.animation.ITouchStyle;
import miuix.animation.base.AnimConfig;

/* compiled from: ShortcutViewLayoutController.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class ShortcutViewLayoutController implements MiuiShortcutManager.ShortcutDataCallback {
    public static final Companion Companion = new Companion(null);
    public ShortcutTipsAnimCallback animCallback;
    public final Context context;
    public boolean isBottomIconRectIsDeep;
    public boolean isGxzwLowPosAndFingerApplyForKeyguard;
    public final boolean isGxzwLowPosition;
    public AnimatorSet shortViewLayoutAnimatorSet;
    public int shortcutFixedHeight;
    public final ViewGroup shortcutViewLayout;
    public final ImageView shortcutViewLeft;
    public final FrameLayout shortcutViewLeftLayout;
    public final ImageView shortcutViewRight;
    public final FrameLayout shortcutViewRightLayout;
    public final Context sysuiContext;

    /* compiled from: ShortcutViewLayoutController.kt */
    @Metadata
    public interface ShortcutTipsAnimCallback {
        void onAnimationEnd();

        void onAnimationStart();
    }

    public ShortcutViewLayoutController(Context context, Context sysuiContext, ViewGroup shortcutViewLayout, boolean z, boolean z2, ShortcutTipsAnimCallback shortcutTipsAnimCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sysuiContext, "sysuiContext");
        Intrinsics.checkNotNullParameter(shortcutViewLayout, "shortcutViewLayout");
        this.context = context;
        this.sysuiContext = sysuiContext;
        this.shortcutViewLayout = shortcutViewLayout;
        this.isBottomIconRectIsDeep = z;
        this.isGxzwLowPosition = z2;
        this.animCallback = shortcutTipsAnimCallback;
        this.shortcutViewLeftLayout = (FrameLayout) shortcutViewLayout.findViewById(R.id.shortcut_view_left_layout);
        View findViewById = shortcutViewLayout.findViewById(R.id.shortcut_view_left);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) findViewById;
        this.shortcutViewLeft = imageView;
        this.shortcutViewRightLayout = (FrameLayout) shortcutViewLayout.findViewById(R.id.shortcut_view_right_layout);
        View findViewById2 = shortcutViewLayout.findViewById(R.id.shortcut_view_right);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        ImageView imageView2 = (ImageView) findViewById2;
        this.shortcutViewRight = imageView2;
        MiuiShortcutManager.INSTANCE.addShortDataCallback(this);
        ITouchStyle iTouchStyle = Folme.useAt(imageView).touch();
        iTouchStyle.clean();
        iTouchStyle.setScale(1.0f, new ITouchStyle.TouchType[0]);
        iTouchStyle.handleTouchOf(imageView, new AnimConfig[0]);
        ITouchStyle iTouchStyle2 = Folme.useAt(imageView2).touch();
        iTouchStyle2.clean();
        iTouchStyle2.setScale(1.0f, new ITouchStyle.TouchType[0]);
        iTouchStyle2.handleTouchOf(imageView2, new AnimConfig[0]);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.miui.keyguard.shortcuts.controller.ShortcutViewLayoutController$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortcutViewLayoutController.this.handleOnIconClick(true);
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.miui.keyguard.shortcuts.controller.ShortcutViewLayoutController$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortcutViewLayoutController.this.handleOnIconClick(false);
            }
        });
        updateShortcutViewImageTintList();
        updateShortcutFixedSize();
    }

    public final ViewGroup getShortcutViewLayout() {
        return this.shortcutViewLayout;
    }

    public final ShortcutTipsAnimCallback getAnimCallback() {
        return this.animCallback;
    }

    /* compiled from: ShortcutViewLayoutController.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public final ImageView getShortcutViewLeft() {
        return this.shortcutViewLeft;
    }

    public final ImageView getShortcutViewRight() {
        return this.shortcutViewRight;
    }

    public final void updateShortcutFixedSize() {
        int dimension;
        int i;
        try {
            int identifier = this.sysuiContext.getResources().getIdentifier("keyguard_affordance_fixed_height", "dimen", "com.android.systemui");
            int identifier2 = this.sysuiContext.getResources().getIdentifier("keyguard_affordance_fixed_width", "dimen", "com.android.systemui");
            if (identifier != 0 && identifier2 != 0) {
                dimension = this.sysuiContext.getResources().getDimensionPixelSize(identifier);
                i = this.sysuiContext.getResources().getDimensionPixelSize(identifier2);
                LogUtils.logD$default(LogUtils.INSTANCE, "ShortcutViewLayoutController", "updateShortcutFixedSize: fixedWidth=" + i + ", fixedHeight=" + dimension, null, 4, null);
                this.shortcutFixedHeight = dimension;
                ImageView imageView = this.shortcutViewLeft;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = i;
                layoutParams.height = dimension;
                imageView.setLayoutParams(layoutParams);
                ImageView imageView2 = this.shortcutViewRight;
                ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
                layoutParams2.width = i;
                layoutParams2.height = dimension;
                imageView2.setLayoutParams(layoutParams2);
            }
            dimension = (int) this.context.getResources().getDimension(R.dimen.keyguard_shortcut_fixed_size);
            LogUtils.logD$default(LogUtils.INSTANCE, "ShortcutViewLayoutController", "updateShortcutFixedSize: fallback size=" + dimension, null, 4, null);
            i = dimension;
            this.shortcutFixedHeight = dimension;
            ImageView imageView3 = this.shortcutViewLeft;
            ViewGroup.LayoutParams layoutParams3 = imageView3.getLayoutParams();
            layoutParams3.width = i;
            layoutParams3.height = dimension;
            imageView3.setLayoutParams(layoutParams3);
            ImageView imageView22 = this.shortcutViewRight;
            ViewGroup.LayoutParams layoutParams22 = imageView22.getLayoutParams();
            layoutParams22.width = i;
            layoutParams22.height = dimension;
            imageView22.setLayoutParams(layoutParams22);
        } catch (Exception e) {
            LogUtils.logE$default(LogUtils.INSTANCE, "ShortcutViewLayoutController", "updateShortcutFixedSize failed: " + e, null, 4, null);
        }
    }

    public final void release() {
        MiuiShortcutManager.INSTANCE.removeShortDataCallback(this);
        this.animCallback = null;
    }

    @Override // com.miui.keyguard.shortcuts.manager.MiuiShortcutManager.ShortcutDataCallback
    public void onShortcutDataChanged(ShortcutEntity shortcutData, boolean z) {
        Intrinsics.checkNotNullParameter(shortcutData, "shortcutData");
        ImageView imageView = z ? this.shortcutViewLeft : this.shortcutViewRight;
        FrameLayout frameLayout = z ? this.shortcutViewLeftLayout : this.shortcutViewRightLayout;
        Intrinsics.checkNotNull(frameLayout);
        updateShortcutView(shortcutData, imageView, frameLayout);
    }

    public final void onBottomIconDarkModeChanged(boolean z) {
        this.isBottomIconRectIsDeep = z;
        updateShortcutViewImageTintList();
    }

    public final void updateShortcutViewImageTintList() {
        ColorStateList iconTintList = ViewUtils.INSTANCE.getIconTintList(this.context, this.isBottomIconRectIsDeep);
        if (iconTintList != null) {
            this.shortcutViewLeft.setImageTintList(iconTintList);
            this.shortcutViewRight.setImageTintList(iconTintList);
        }
        this.shortcutViewLeft.postInvalidate();
        this.shortcutViewRight.postInvalidate();
        this.shortcutViewLayout.postInvalidate();
    }

    public final void updateMiuiShortcutTipsForGxzwLowPosition(boolean z) {
        this.isGxzwLowPosAndFingerApplyForKeyguard = z;
    }

    public final void cancelTipsAnimation() {
        AnimatorSet animatorSet = this.shortViewLayoutAnimatorSet;
        if (animatorSet != null) {
            if (animatorSet.isRunning()) {
                animatorSet.cancel();
            }
            this.shortViewLayoutAnimatorSet = null;
        }
    }

    public final void handleOnIconClick(boolean z) {
        MiuiShortcutManager miuiShortcutManager = MiuiShortcutManager.INSTANCE;
        if (miuiShortcutManager.getTalkbackEnabled()) {
            miuiShortcutManager.setOccludedMovedShortcut(z);
            miuiShortcutManager.startShortcutActivity();
            miuiShortcutManager.resetOccludedMovedShortcut();
            return;
        }
        showShortcutTipsAnim(z);
    }

    public final void showShortcutTipsAnim(boolean z) {
        AnimatorSet animatorSet = this.shortViewLayoutAnimatorSet;
        if (animatorSet == null || !animatorSet.isRunning()) {
            if (this.shortViewLayoutAnimatorSet == null) {
                FrameLayout frameLayout = z ? this.shortcutViewLeftLayout : this.shortcutViewRightLayout;
                Intrinsics.checkNotNull(frameLayout);
                this.shortViewLayoutAnimatorSet = getButtonLayoutAnimate(frameLayout, z);
            }
            AnimatorSet animatorSet2 = this.shortViewLayoutAnimatorSet;
            if (animatorSet2 != null) {
                if (z) {
                    if (this.shortcutViewLeft.isShown()) {
                        animatorSet2.start();
                        ShortcutAnalyticManager shortcutAnalyticManager = ShortcutAnalyticManager.INSTANCE;
                        MiuiShortcutManager miuiShortcutManager = MiuiShortcutManager.INSTANCE;
                        shortcutAnalyticManager.handleKeyguardShortcutExposeEvent(miuiShortcutManager.getSysuiContext(), "点击icon", miuiShortcutManager.getShortcutDataLeft().getShortcutTrackName());
                        return;
                    }
                    return;
                }
                if (this.shortcutViewRight.isShown()) {
                    animatorSet2.start();
                    ShortcutAnalyticManager shortcutAnalyticManager2 = ShortcutAnalyticManager.INSTANCE;
                    MiuiShortcutManager miuiShortcutManager2 = MiuiShortcutManager.INSTANCE;
                    shortcutAnalyticManager2.handleKeyguardShortcutExposeEvent(miuiShortcutManager2.getSysuiContext(), "点击icon", miuiShortcutManager2.getShortcutDataRight().getShortcutTrackName());
                }
            }
        }
    }

    public final AnimatorSet getButtonLayoutAnimate(final View view, boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        float f = z ? -1.0f : 1.0f;
        Property property = View.TRANSLATION_X;
        float f2 = (-50) * f;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, TextStyleCategoryInfo.MAX_TEXTSIZE, f2);
        ofFloat.setDuration(150L);
        float f3 = 10 * f;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, f2, f3);
        ofFloat2.setDuration(150L);
        float f4 = (-8) * f;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, f3, f4);
        ofFloat3.setDuration(100L);
        float f5 = 5 * f;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, f4, f5);
        ofFloat4.setDuration(100L);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, f5, TextStyleCategoryInfo.MAX_TEXTSIZE);
        ofFloat5.setDuration(100L);
        animatorSet.play(ofFloat).before(ofFloat2);
        animatorSet.play(ofFloat2).before(ofFloat3);
        animatorSet.play(ofFloat3).before(ofFloat4);
        animatorSet.play(ofFloat4).before(ofFloat5);
        animatorSet.setInterpolator(new SineEaseInOutInterpolator());
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.miui.keyguard.shortcuts.controller.ShortcutViewLayoutController$getButtonLayoutAnimate$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ShortcutViewLayoutController.ShortcutTipsAnimCallback animCallback = ShortcutViewLayoutController.this.getAnimCallback();
                if (animCallback != null) {
                    animCallback.onAnimationStart();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ShortcutViewLayoutController.this.onTipsAnimationEnd(view);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ShortcutViewLayoutController.this.onTipsAnimationEnd(view);
            }
        });
        return animatorSet;
    }

    public final void onTipsAnimationEnd(View view) {
        view.setTranslationX(TextStyleCategoryInfo.MAX_TEXTSIZE);
        this.shortViewLayoutAnimatorSet = null;
        ShortcutTipsAnimCallback shortcutTipsAnimCallback = this.animCallback;
        if (shortcutTipsAnimCallback != null) {
            shortcutTipsAnimCallback.onAnimationEnd();
        }
    }

    public final void updateShortcutView(ShortcutEntity shortcutEntity, ImageView imageView, View view) {
        imageView.setImageDrawable(shortcutEntity.getDrawableWithAvailable());
        imageView.setVisibility(shortcutEntity.getDrawableWithAvailable() != null ? 0 : 8);
        view.setContentDescription(shortcutEntity.getShortcutName());
        view.setVisibility(shortcutEntity.getDrawableWithAvailable() != null ? 0 : 8);
    }

    public final void updateHorizontalMargin() {
        int shortcutHorizontalMargin = DeviceHelper.INSTANCE.getShortcutHorizontalMargin(this.context);
        ViewGroup.LayoutParams layoutParams = this.shortcutViewLeftLayout.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMarginStart(shortcutHorizontalMargin);
            this.shortcutViewLeftLayout.setLayoutParams(layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = this.shortcutViewRightLayout.getLayoutParams();
        FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.setMarginEnd(shortcutHorizontalMargin);
            this.shortcutViewRightLayout.setLayoutParams(layoutParams4);
        }
    }
}
