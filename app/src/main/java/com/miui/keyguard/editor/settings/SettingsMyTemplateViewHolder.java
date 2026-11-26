package com.miui.keyguard.editor.settings;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.base.TemplateViewFactory;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.data.bean.HomeConfig;
import com.miui.keyguard.editor.data.bean.MagicType;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.data.util.DataUtil;
import com.miui.keyguard.editor.edit.base.BaseTemplateView;
import com.miui.keyguard.editor.homepage.bean.TemplateItemBean;
import com.miui.keyguard.editor.homepage.view.CrossViewPagerCallback;
import com.miui.keyguard.editor.settings.util.DrawableUtilsKt;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.ViewUtil;
import com.miui.keyguard.editor.utils.Wallpaper;
import com.miui.keyguard.editor.view.RoundOutlineProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: SettingsTemplateAdapterAndHoldImpl.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class SettingsMyTemplateViewHolder extends BaseSettingsTemplateViewHolder implements DefaultLifecycleObserver {
    public static final Companion Companion = new Companion(null);
    public BaseTemplateView desktopTemplateView;
    public BaseTemplateView keyguardTemplateView;
    public String lastTemplateId;
    public FrameLayout.LayoutParams layoutPramsForTemplate;
    public float templateScaleX;
    public float templateScaleY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsMyTemplateViewHolder(SettingsTemplateDataModelProvider settingsTemplateDataModelProvider, View itemView) {
        super(settingsTemplateDataModelProvider, itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.templateScaleX = 1.0f;
        this.templateScaleY = 1.0f;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        BaseTemplateView baseTemplateView = this.keyguardTemplateView;
        if (baseTemplateView != null) {
            baseTemplateView.removeClockLoadListener();
        }
    }

    @Override // com.miui.keyguard.editor.homepage.view.adapter.BaseViewHolder
    public View getTargetContentView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // com.miui.keyguard.editor.settings.BaseSettingsTemplateViewHolder, com.miui.keyguard.editor.homepage.view.adapter.BaseViewHolder
    public void onViewHolderCreated(View itemView) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onViewHolderCreated(itemView);
        Log.w("SettingsMyTemplateViewHolder", "onViewHolderCreated");
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "<get-context>(...)");
        boolean isDisplayLandScape = deviceUtil.isDisplayLandScape(context);
        int i = getRealSizeOutValue().x;
        int i2 = getRealSizeOutValue().y;
        int max = isDisplayLandScape ? Math.max(i, i2) : Math.min(i, i2);
        int min = isDisplayLandScape ? Math.min(getRealSizeOutValue().x, getRealSizeOutValue().y) : Math.max(getRealSizeOutValue().x, getRealSizeOutValue().y);
        this.templateScaleX = (getTemplateContainerWidth() * 1.0f) / max;
        float templateContainerHeight = (getTemplateContainerHeight() * 1.0f) / min;
        this.templateScaleY = templateContainerHeight;
        Log.i("SettingsMyTemplateViewHolder", "templateScaleX=" + this.templateScaleX + ", templateScaleY=" + templateContainerHeight + ",realSizeOutValue.x=" + getRealSizeOutValue().x + ",realSizeOutValue.y=" + getRealSizeOutValue().y + ",realWidth=" + max + ",realHeight=" + min);
        this.layoutPramsForTemplate = new FrameLayout.LayoutParams(max, min);
        Context context2 = itemView.getContext();
        FragmentActivity fragmentActivity = context2 instanceof FragmentActivity ? (FragmentActivity) context2 : null;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        setupTemplateStroke(getKeyguardContainerStroke());
        setupTemplateStroke(getDesktopContainerStroke());
    }

    public final void setupTemplateStroke(View view) {
        SettingsResourceProvider settingsResourceProvider = SettingsResourceProvider.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "<get-context>(...)");
        float provideTemplateRadius = settingsResourceProvider.provideTemplateRadius(context);
        float f = 1;
        view.setForeground(DrawableUtilsKt.createDrawableWithStroke(RangesKt.coerceAtLeast(f / view.getScaleX(), f / view.getScaleY()) * provideTemplateRadius, view.getResources().getDimensionPixelSize(R.dimen.kg_settings_template_stroke_width), ResourcesCompat.getColor(view.getResources(), R.color.kg_settings_stroke_color, view.getContext().getTheme())));
        view.setClipToOutline(true);
        RoundOutlineProvider roundOutlineProvider = new RoundOutlineProvider(provideTemplateRadius);
        roundOutlineProvider.setRadius(roundOutlineProvider.getRadius() * RangesKt.coerceAtLeast(f / view.getScaleX(), f / view.getScaleY()));
        view.setOutlineProvider(roundOutlineProvider);
        ViewUtil.INSTANCE.setSmoothCornerEnabled(view, true);
    }

    @Override // com.miui.keyguard.editor.settings.BaseSettingsTemplateViewHolder, com.miui.keyguard.editor.homepage.view.adapter.BaseViewHolder
    public void onViewHolderBound(TemplateItemBean templateItemBean, int i) {
        CommonConfig current;
        super.onViewHolderBound(templateItemBean, i);
        Log.w("SettingsMyTemplateViewHolder", "onViewHolderBound: data == " + templateItemBean + ", position = " + i);
        CommonConfig deepCopy = (templateItemBean == null || (current = templateItemBean.getCurrent()) == null) ? null : current.deepCopy();
        if (deepCopy == null) {
            Log.w("SettingsMyTemplateViewHolder", "onViewHolderBound failed: current == null, position = " + i);
            return;
        }
        String templateId = deepCopy.getLockscreenInfo().getClockInfo().getTemplateId();
        DataUtil dataUtil = DataUtil.INSTANCE;
        WallpaperInfo wallpaperInfo = deepCopy.getLockscreenInfo().getWallpaperInfo();
        WallpaperInfo wallpaperInfo2 = deepCopy.getLockscreenInfo().getWallpaperInfo();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        dataUtil.resetWallpaperInfoMagicType(wallpaperInfo, wallpaperInfo2, context);
        createOrLoadTemplateView(templateId, deepCopy);
        BaseTemplateView baseTemplateView = this.keyguardTemplateView;
        if (baseTemplateView != null) {
            baseTemplateView.setOnWallpaperDarkResultReadyListener(new Function1() { // from class: com.miui.keyguard.editor.settings.SettingsMyTemplateViewHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewHolderBound$lambda$2;
                    onViewHolderBound$lambda$2 = SettingsMyTemplateViewHolder.onViewHolderBound$lambda$2(SettingsMyTemplateViewHolder.this, ((Boolean) obj).booleanValue());
                    return onViewHolderBound$lambda$2;
                }
            });
        }
        BaseTemplateView baseTemplateView2 = this.desktopTemplateView;
        if (baseTemplateView2 != null) {
            baseTemplateView2.setOnWallpaperDarkResultReadyListener(new Function1() { // from class: com.miui.keyguard.editor.settings.SettingsMyTemplateViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewHolderBound$lambda$3;
                    onViewHolderBound$lambda$3 = SettingsMyTemplateViewHolder.onViewHolderBound$lambda$3(SettingsMyTemplateViewHolder.this, ((Boolean) obj).booleanValue());
                    return onViewHolderBound$lambda$3;
                }
            });
        }
    }

    public static final Unit onViewHolderBound$lambda$2(SettingsMyTemplateViewHolder settingsMyTemplateViewHolder, boolean z) {
        settingsMyTemplateViewHolder.setLockIsDarkColor(z);
        settingsMyTemplateViewHolder.decorateCustomizeBackground(settingsMyTemplateViewHolder.getCustomizeKeyguardBtn(), settingsMyTemplateViewHolder.getLockIsDarkColor());
        return Unit.INSTANCE;
    }

    public static final Unit onViewHolderBound$lambda$3(SettingsMyTemplateViewHolder settingsMyTemplateViewHolder, boolean z) {
        settingsMyTemplateViewHolder.setHomeIsDarkColor(z);
        settingsMyTemplateViewHolder.decorateCustomizeBackground(settingsMyTemplateViewHolder.getCustomizeDesktopBtn(), settingsMyTemplateViewHolder.getHomeIsDarkColor());
        CrossViewPagerCallback crossViewPagerCallback = (CrossViewPagerCallback) settingsMyTemplateViewHolder.getCallback();
        if (crossViewPagerCallback != null) {
            crossViewPagerCallback.onHomeWallpaperDarkResultReady();
        }
        return Unit.INSTANCE;
    }

    public boolean shouldShowCustomButton() {
        CommonConfig current;
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        String resourceType;
        TemplateItemBean templateItemBean;
        CommonConfig current2;
        HomeConfig homeInfo;
        WallpaperInfo wallpaperInfo2;
        String resourceType2;
        TemplateItemBean templateItemBean2 = (TemplateItemBean) getItemData();
        if (templateItemBean2 == null || (current = templateItemBean2.getCurrent()) == null || (lockscreenInfo = current.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null || (resourceType = wallpaperInfo.getResourceType()) == null || (templateItemBean = (TemplateItemBean) getItemData()) == null || (current2 = templateItemBean.getCurrent()) == null || (homeInfo = current2.getHomeInfo()) == null || (wallpaperInfo2 = homeInfo.getWallpaperInfo()) == null || (resourceType2 = wallpaperInfo2.getResourceType()) == null) {
            return true;
        }
        return !Wallpaper.Companion.unSupportToEdit(resourceType, resourceType2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0167 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void createOrLoadTemplateView(String str, CommonConfig commonConfig) {
        CommonConfig deepCopy;
        WallpaperInfo wallpaperInfo;
        WallpaperInfo wallpaperInfo2;
        CrossViewPagerCallback crossViewPagerCallback;
        CrossViewPagerCallback crossViewPagerCallback2;
        BaseTemplateView baseTemplateView;
        BaseTemplateView baseTemplateView2;
        WallpaperInfo wallpaperInfo3 = commonConfig.getLockscreenInfo().getWallpaperInfo();
        Log.i("SettingsMyTemplateViewHolder", "createOrLoadTemplateView templateId = " + str + ", wallpaper type = " + (wallpaperInfo3 != null ? wallpaperInfo3.getResourceType() : null) + ", config = " + commonConfig);
        setCustomButtonVisible(shouldShowCustomButton());
        if (!Intrinsics.areEqual(str, this.lastTemplateId)) {
            TemplateViewFactory templateViewFactory = TemplateViewFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FrameLayout.LayoutParams layoutParams = this.layoutPramsForTemplate;
            if (layoutParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutPramsForTemplate");
                layoutParams = null;
            }
            BaseTemplateView createScaledPreviewTemplateView$default = templateViewFactory.createScaledPreviewTemplateView(context, str, layoutParams, this.templateScaleX, this.templateScaleY, false);
            if (createScaledPreviewTemplateView$default != null) {
                createScaledPreviewTemplateView$default.setTemplateSource(-1L);
                createScaledPreviewTemplateView$default.setEnableOriginWallpaperPlaceholder(false);
                getKeyguardContainer().removeAllViews();
                addTemplateView(getKeyguardContainer(), createScaledPreviewTemplateView$default);
            } else {
                createScaledPreviewTemplateView$default = null;
            }
            this.keyguardTemplateView = createScaledPreviewTemplateView$default;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            FrameLayout.LayoutParams layoutParams2 = this.layoutPramsForTemplate;
            if (layoutParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutPramsForTemplate");
                layoutParams2 = null;
            }
            BaseTemplateView createScaledPreviewHomeTemplateView$default = templateViewFactory.createScaledPreviewHomeTemplateView(context2, layoutParams2, this.templateScaleX, this.templateScaleY, false);
            createScaledPreviewHomeTemplateView$default.setTemplateSource(-1L);
            createScaledPreviewHomeTemplateView$default.setEnableOriginWallpaperPlaceholder(false);
            createScaledPreviewHomeTemplateView$default.disableTouch();
            getDesktopContainer().removeAllViews();
            addTemplateView(getDesktopContainer(), createScaledPreviewHomeTemplateView$default);
            this.desktopTemplateView = createScaledPreviewHomeTemplateView$default;
            this.lastTemplateId = str;
        }
        if (commonConfig.getLockscreenInfo().isThirdPartyTheme()) {
            MagicType magicType = MagicType.INSTANCE;
            WallpaperInfo wallpaperInfo4 = commonConfig.getLockscreenInfo().getWallpaperInfo();
            if (!magicType.isDepthVideo(wallpaperInfo4 != null ? Integer.valueOf(wallpaperInfo4.getMagicType()) : null)) {
                deepCopy = null;
                wallpaperInfo = commonConfig.getLockscreenInfo().getWallpaperInfo();
                if (wallpaperInfo != null) {
                    wallpaperInfo.setPositionInfo(null);
                }
                wallpaperInfo2 = commonConfig.getHomeInfo().getWallpaperInfo();
                if (wallpaperInfo2 != null) {
                    wallpaperInfo2.setPositionInfo(null);
                }
                crossViewPagerCallback = (CrossViewPagerCallback) getCallback();
                if (crossViewPagerCallback != null) {
                    BaseTemplateView baseTemplateView3 = this.keyguardTemplateView;
                    if (deepCopy == null) {
                        deepCopy = commonConfig;
                    }
                    crossViewPagerCallback.onMyLockTemplateCreated(baseTemplateView3, deepCopy);
                }
                crossViewPagerCallback2 = (CrossViewPagerCallback) getCallback();
                if (crossViewPagerCallback2 != null) {
                    crossViewPagerCallback2.onMyHomeTemplateCreated(this.desktopTemplateView);
                }
                baseTemplateView = this.desktopTemplateView;
                if (baseTemplateView != null) {
                    baseTemplateView.loadTemplate(commonConfig);
                }
                baseTemplateView2 = this.keyguardTemplateView;
                if (baseTemplateView2 == null) {
                    baseTemplateView2.setExtraParameters(commonConfig.getLockscreenInfo().getClockExtras());
                    baseTemplateView2.loadTemplate(commonConfig);
                    for (View view : baseTemplateView2.aboveWallpaperLayers()) {
                        view.setVisibility(0);
                        view.setAlpha(1.0f);
                    }
                    return;
                }
                return;
            }
        }
        deepCopy = commonConfig.deepCopy();
        wallpaperInfo = commonConfig.getLockscreenInfo().getWallpaperInfo();
        if (wallpaperInfo != null) {
        }
        wallpaperInfo2 = commonConfig.getHomeInfo().getWallpaperInfo();
        if (wallpaperInfo2 != null) {
        }
        crossViewPagerCallback = (CrossViewPagerCallback) getCallback();
        if (crossViewPagerCallback != null) {
        }
        crossViewPagerCallback2 = (CrossViewPagerCallback) getCallback();
        if (crossViewPagerCallback2 != null) {
        }
        baseTemplateView = this.desktopTemplateView;
        if (baseTemplateView != null) {
        }
        baseTemplateView2 = this.keyguardTemplateView;
        if (baseTemplateView2 == null) {
        }
    }

    @Override // com.miui.keyguard.editor.settings.ISettingsViewHolder
    public BaseTemplateView getLockTemplateView() {
        return this.keyguardTemplateView;
    }

    @Override // com.miui.keyguard.editor.settings.ISettingsViewHolder
    public BaseTemplateView getHomeTemplateView() {
        return this.desktopTemplateView;
    }

    @Override // com.miui.keyguard.editor.settings.ISettingsViewHolder
    public View getSelfItemView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // com.miui.keyguard.editor.settings.BaseSettingsTemplateViewHolder, com.miui.keyguard.editor.settings.ISettingsViewHolder
    public boolean isLockDarkColor() {
        return getLockIsDarkColor();
    }

    @Override // com.miui.keyguard.editor.settings.BaseSettingsTemplateViewHolder, com.miui.keyguard.editor.settings.ISettingsViewHolder
    public boolean isHomeDarkColor() {
        return getHomeIsDarkColor();
    }

    /* compiled from: SettingsTemplateAdapterAndHoldImpl.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
