package com.miui.keyguard.editor.settings;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.data.bean.TemplateHistoryConfig;
import com.miui.keyguard.editor.history.common.ViewExtKt;
import com.miui.keyguard.editor.homepage.bean.TemplateItemBean;
import com.miui.keyguard.editor.homepage.view.CrossViewPagerCallback;
import com.miui.keyguard.editor.settings.data.HomeColumnDataSource;
import com.miui.keyguard.editor.settings.util.ViewUtilKt;
import com.miui.keyguard.editor.utils.CommonUtils;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* compiled from: SettingsTemplateAdapterAndHoldImpl.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TemplateHistoryViewHolder extends BaseSettingsTemplateViewHolder {
    public static final Companion Companion = new Companion(null);
    public final ImageView deleteTemplateButton;
    public ImageView desktopIconPreview;
    public ImageView desktopPreviewView;
    public ImageView keyguardPreviewView;
    public int previewHeight;
    public int previewWidth;
    public final int version;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateHistoryViewHolder(SettingsTemplateDataModelProvider settingsTemplateDataModelProvider, View itemView) {
        super(settingsTemplateDataModelProvider, itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.template_delete_button);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.deleteTemplateButton = (ImageView) findViewById;
        SettingsResourceProvider settingsResourceProvider = SettingsResourceProvider.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(getContext(), "<get-context>(...)");
        this.previewWidth = (int) (settingsResourceProvider.provideTemplateContainerWidth(getContext()) * 0.8d);
        Intrinsics.checkNotNullExpressionValue(getContext(), "<get-context>(...)");
        this.previewHeight = (int) (settingsResourceProvider.provideTemplateContainerHeight(getContext()) * 0.8d);
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "<get-context>(...)");
        this.version = deviceUtil.getEditorVersion(context);
    }

    public final ImageView getDeleteTemplateButton() {
        return this.deleteTemplateButton;
    }

    @Override // com.miui.keyguard.editor.settings.BaseSettingsTemplateViewHolder, com.miui.keyguard.editor.homepage.view.adapter.BaseViewHolder
    public void onViewHolderCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onViewHolderCreated(itemView);
        Log.d("TemplateHistoryViewHolder", "onViewHolderCreated");
        this.previewWidth = (int) (getTemplateContainerWidth() * 0.8d);
        this.previewHeight = (int) (getTemplateContainerHeight() * 0.8d);
        ImageView createImageView = createImageView();
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        createImageView.setScaleType(scaleType);
        this.keyguardPreviewView = createImageView;
        FrameLayout keyguardContainer = getKeyguardContainer();
        ImageView imageView = this.keyguardPreviewView;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyguardPreviewView");
            imageView = null;
        }
        addTemplateView(keyguardContainer, imageView);
        ImageView createImageView2 = createImageView();
        createImageView2.setScaleType(scaleType);
        this.desktopPreviewView = createImageView2;
        FrameLayout desktopContainer = getDesktopContainer();
        ImageView imageView3 = this.desktopPreviewView;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("desktopPreviewView");
            imageView3 = null;
        }
        addTemplateView(desktopContainer, imageView3);
        ImageView createImageView3 = createImageView();
        createImageView3.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.desktopIconPreview = createImageView3;
        FrameLayout desktopContainer2 = getDesktopContainer();
        ImageView imageView4 = this.desktopIconPreview;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("desktopIconPreview");
        } else {
            imageView2 = imageView4;
        }
        addTemplateView(desktopContainer2, imageView2);
        ViewExtKt.clickNoRepeat(this.deleteTemplateButton, 0L, new Function1() { // from class: com.miui.keyguard.editor.settings.TemplateHistoryViewHolder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewHolderCreated$lambda$3;
                onViewHolderCreated$lambda$3 = TemplateHistoryViewHolder.onViewHolderCreated$lambda$3(TemplateHistoryViewHolder.this, (View) obj);
                return onViewHolderCreated$lambda$3;
            }
        });
    }

    public static final Unit onViewHolderCreated$lambda$3(TemplateHistoryViewHolder templateHistoryViewHolder, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (ViewUtilKt.isNoTransparent(templateHistoryViewHolder.deleteTemplateButton)) {
            templateHistoryViewHolder.deletePage();
        }
        return Unit.INSTANCE;
    }

    public final ImageView createImageView() {
        ImageView imageView = new ImageView(this.itemView.getContext());
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return imageView;
    }

    public boolean shouldShowCustomButton() {
        TemplateItemBean templateItemBean = (TemplateItemBean) getItemData();
        boolean z = false;
        if (templateItemBean != null && templateItemBean.getItemType() == 4) {
            z = true;
        }
        return !z;
    }

    @Override // com.miui.keyguard.editor.settings.BaseSettingsTemplateViewHolder, com.miui.keyguard.editor.homepage.view.adapter.BaseViewHolder
    public void onViewHolderBound(TemplateItemBean templateItemBean, int i) {
        super.onViewHolderBound(templateItemBean, i);
        Log.d("TemplateHistoryViewHolder", "onViewHolderBound: data == " + templateItemBean + ", position = " + i);
        Integer valueOf = templateItemBean != null ? Integer.valueOf(templateItemBean.getItemType()) : null;
        if (valueOf != null && valueOf.intValue() == 2) {
            onBindHistoryTemplate(templateItemBean, i);
        } else if (valueOf != null && valueOf.intValue() == 4) {
            onBindThirdPartyTheme(templateItemBean);
        } else {
            Log.w("TemplateHistoryViewHolder", "onViewHolderBound skipped: Unknown itemType: " + valueOf);
        }
        setCustomButtonVisible(shouldShowCustomButton());
    }

    private final void onBindHistoryTemplate(TemplateItemBean templateItemBean, int i) {
        TemplateHistoryConfig history = templateItemBean.getHistory();
        if (history == null) {
            Log.w("TemplateHistoryViewHolder", "onViewHolderBound failed: history == null, position = " + i);
            return;
        }
        if (this.version >= 49) {
            this.deleteTemplateButton.setVisibility(0);
            this.deleteTemplateButton.setAlpha(TextStyleCategoryInfo.MAX_TEXTSIZE);
        } else {
            this.deleteTemplateButton.setVisibility(8);
        }
        loadLockAndHomeBitmap(templateItemBean);
        setLockIsDarkColor(history.isDarkWallpaper() == 1);
        setHomeIsDarkColor(history.isDarkWallpaper() == 1);
        bindDesktopIconPreview(getHomeIsDarkColor());
        decorateCustomizeBackground(getCustomizeKeyguardBtn(), getLockIsDarkColor());
        decorateCustomizeBackground(getCustomizeDesktopBtn(), getHomeIsDarkColor());
    }

    public final void loadLockAndHomeBitmap(TemplateItemBean templateItemBean) {
        TemplateHistoryConfig history = templateItemBean.getHistory();
        if (history == null) {
            return;
        }
        ImageView imageView = null;
        if (history.isLoadCompleted()) {
            Log.d("TemplateHistoryViewHolder", "has loaded,keyguardBitmap=" + history.getScreenshotImage() + ", homeBitmap=" + history.getHomeScreenshot());
            ImageView imageView2 = this.keyguardPreviewView;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyguardPreviewView");
                imageView2 = null;
            }
            imageView2.setImageBitmap(history.getScreenshotImage());
            ImageView imageView3 = this.desktopPreviewView;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("desktopPreviewView");
            } else {
                imageView = imageView3;
            }
            Bitmap homeScreenshot = history.getHomeScreenshot();
            if (homeScreenshot == null) {
                homeScreenshot = history.getScreenshotImage();
            }
            imageView.setImageBitmap(homeScreenshot);
            CrossViewPagerCallback crossViewPagerCallback = (CrossViewPagerCallback) getCallback();
            if (crossViewPagerCallback != null) {
                crossViewPagerCallback.onHistoryTemplateReady();
                return;
            }
            return;
        }
        EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "<get-context>(...)");
        BuildersKt.launch(companion.getCoroutineScope(context), null, null, new TemplateHistoryViewHolder$loadLockAndHomeBitmap$1(this, templateItemBean, history, null));
    }

    public final void onBindThirdPartyTheme(TemplateItemBean templateItemBean) {
        this.deleteTemplateButton.setVisibility(8);
        Bitmap thirdPartyThemePreview = templateItemBean.getThirdPartyThemePreview();
        ImageView imageView = null;
        if (thirdPartyThemePreview != null) {
            ImageView imageView2 = this.keyguardPreviewView;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyguardPreviewView");
                imageView2 = null;
            }
            imageView2.setImageBitmap(thirdPartyThemePreview);
        }
        Bitmap thirdPartyThemeHomePreview = templateItemBean.getThirdPartyThemeHomePreview();
        if (thirdPartyThemeHomePreview != null) {
            ImageView imageView3 = this.desktopPreviewView;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("desktopPreviewView");
            } else {
                imageView = imageView3;
            }
            imageView.setImageBitmap(thirdPartyThemeHomePreview);
        }
        bindDesktopIconPreview(templateItemBean.isThirdPartyDarkMode());
    }

    public final void bindDesktopIconPreview(boolean z) {
        ImageView imageView = null;
        if (DeviceUtil.INSTANCE.isPhone()) {
            HomeColumnDataSource homeColumnDataSource = HomeColumnDataSource.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (homeColumnDataSource.getHomeColumns(context) == 5) {
                ImageView imageView2 = this.desktopIconPreview;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("desktopIconPreview");
                } else {
                    imageView = imageView2;
                }
                imageView.setImageResource(!z ? R.drawable.kg_miui_home_desktop_five_black : R.drawable.kg_miui_home_desktop_five_white);
                return;
            }
            ImageView imageView3 = this.desktopIconPreview;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("desktopIconPreview");
            } else {
                imageView = imageView3;
            }
            imageView.setImageResource(!z ? R.drawable.kg_miui_home_desktop_black : R.drawable.kg_miui_home_desktop_white);
            return;
        }
        ImageView imageView4 = this.desktopIconPreview;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("desktopIconPreview");
        } else {
            imageView = imageView4;
        }
        CommonUtils commonUtils = CommonUtils.INSTANCE;
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageView.setImageResource(commonUtils.getDeskColorBlockForColumn(context2, z));
    }

    @Override // com.miui.keyguard.editor.homepage.view.adapter.BaseViewHolder
    public View getTargetContentView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // com.miui.keyguard.editor.settings.ISettingsViewHolder
    public View getLockTemplateView() {
        ImageView imageView = this.keyguardPreviewView;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("keyguardPreviewView");
        return null;
    }

    @Override // com.miui.keyguard.editor.settings.ISettingsViewHolder
    public View getHomeTemplateView() {
        ImageView imageView = this.desktopPreviewView;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("desktopPreviewView");
        return null;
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

    private final void deletePage() {
        CrossViewPagerCallback crossViewPagerCallback;
        TemplateItemBean templateItemBean = (TemplateItemBean) getItemData();
        if (templateItemBean == null || templateItemBean.getItemType() != 2 || (crossViewPagerCallback = (CrossViewPagerCallback) getCallback()) == null) {
            return;
        }
        crossViewPagerCallback.onPageDeleted(getX(), getY(), templateItemBean);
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
