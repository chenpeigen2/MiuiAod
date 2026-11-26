package com.miui.keyguard.editor.settings;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.BaseTemplateView;
import com.miui.keyguard.editor.homepage.view.CustomButtonView;
import com.miui.keyguard.editor.settings.data.HomeColumnDataSource;
import com.miui.keyguard.editor.utils.CommonUtils;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.ViewUtil;
import com.miui.keyguard.editor.view.RoundOutlineProvider;
import com.miui.keyguard.editor.view.viewpager2.ViewPager2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AbstractSettingsFakeTemplateLayer.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class AbstractSettingsFakeTemplateLayer extends FrameLayout {
    public final int containerHeight;
    public final int containerWidth;
    public boolean isUseBlur;
    public RecyclerView recyclerView;
    public final int templateHeight;
    public final int templateWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public AbstractSettingsFakeTemplateLayer(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AbstractSettingsFakeTemplateLayer(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbstractSettingsFakeTemplateLayer(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        SettingsResourceProvider settingsResourceProvider = SettingsResourceProvider.INSTANCE;
        this.templateWidth = settingsResourceProvider.provideTemplateContainerWidth(context);
        this.templateHeight = settingsResourceProvider.provideTemplateContainerHeight(context);
        this.containerWidth = settingsResourceProvider.provideSettingsViewWidth(context);
        this.containerHeight = (int) settingsResourceProvider.provideSettingsViewWithRedDotHeight(context);
    }

    public final int getContainerWidth() {
        return this.containerWidth;
    }

    public final int getContainerHeight() {
        return this.containerHeight;
    }

    @Nullable
    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final void setRecyclerView(@Nullable RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
    }

    public void initLayout(int i, ViewPager2 viewPager2, boolean z) {
        Intrinsics.checkNotNullParameter(viewPager2, "viewPager2");
        this.isUseBlur = z;
        this.recyclerView = findRecyclerViewInViewPager(viewPager2);
    }

    public final RecyclerView findRecyclerViewInViewPager(ViewPager2 viewPager2) {
        View childAt = viewPager2.getChildAt(0);
        if (childAt instanceof RecyclerView) {
            return (RecyclerView) childAt;
        }
        return null;
    }

    public final ISettingsViewHolder findViewHolder(RecyclerView recyclerView, int i) {
        Object findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i) : null;
        if (findViewHolderForAdapterPosition instanceof ISettingsViewHolder) {
            return (ISettingsViewHolder) findViewHolderForAdapterPosition;
        }
        return null;
    }

    public final void setTargetContainerLayout(@NotNull ViewGroup container, @Nullable View view) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (view == null) {
            return;
        }
        ViewUtil viewUtil = ViewUtil.INSTANCE;
        viewUtil.setWidth(container, this.containerWidth);
        viewUtil.setHeight(container, this.containerHeight);
        container.setTranslationX(view.getTranslationX());
        container.setTranslationY(view.getTranslationY());
        container.setX(view.getX());
        container.setY(view.getY());
    }

    public final void setNeighboringContainerLayout(@NotNull ViewGroup container, @Nullable View view) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (view == null) {
            return;
        }
        ViewUtil viewUtil = ViewUtil.INSTANCE;
        viewUtil.setWidth(container, this.containerWidth);
        viewUtil.setHeight(container, this.containerHeight);
        SettingsResourceProvider settingsResourceProvider = SettingsResourceProvider.INSTANCE;
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        container.setScaleX(settingsResourceProvider.provideTemplateScale(context));
        Context context2 = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        container.setScaleY(settingsResourceProvider.provideTemplateScale(context2));
        container.setTranslationX(view.getTranslationX());
        container.setTranslationY(view.getTranslationY());
        container.setX(view.getX());
        container.setY(view.getY());
    }

    public final void fillContent(ViewGroup container, final ISettingsViewHolder iSettingsViewHolder) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (iSettingsViewHolder == null || iSettingsViewHolder.getLockTemplateView() == null || iSettingsViewHolder.getHomeTemplateView() == null || (iSettingsViewHolder instanceof SettingsNegativeViewHolder)) {
            return;
        }
        ImageView imageView = (ImageView) container.findViewById(R.id.lock_content);
        ImageView imageView2 = (ImageView) container.findViewById(R.id.home_content);
        final ImageView imageView3 = (ImageView) container.findViewById(R.id.home_preview);
        final CustomButtonView customButtonView = (CustomButtonView) container.findViewById(R.id.customize_keyguard_btn);
        customButtonView.setVisibility(0);
        final CustomButtonView customButtonView2 = (CustomButtonView) container.findViewById(R.id.customize_desktop_btn);
        customButtonView2.setVisibility(0);
        SettingsResourceProvider settingsResourceProvider = SettingsResourceProvider.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int provideCustomMarginButtonBottom = settingsResourceProvider.provideCustomMarginButtonBottom(context);
        Intrinsics.checkNotNull(customButtonView);
        ViewUtil.setMarginBottom(customButtonView, provideCustomMarginButtonBottom);
        Intrinsics.checkNotNull(customButtonView2);
        ViewUtil.setMarginBottom(customButtonView2, provideCustomMarginButtonBottom);
        Intrinsics.checkNotNull(imageView);
        setContent(imageView, iSettingsViewHolder.getLockTemplateView(), new Function0() { // from class: com.miui.keyguard.editor.settings.AbstractSettingsFakeTemplateLayer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit fillContent$lambda$6$lambda$4;
                fillContent$lambda$6$lambda$4 = AbstractSettingsFakeTemplateLayer.fillContent$lambda$6$lambda$4(customButtonView, AbstractSettingsFakeTemplateLayer.this, iSettingsViewHolder);
                return fillContent$lambda$6$lambda$4;
            }
        });
        Intrinsics.checkNotNull(imageView2);
        setContent(imageView2, iSettingsViewHolder.getHomeTemplateView(), new Function0() { // from class: com.miui.keyguard.editor.settings.AbstractSettingsFakeTemplateLayer$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit fillContent$lambda$6$lambda$5;
                fillContent$lambda$6$lambda$5 = AbstractSettingsFakeTemplateLayer.fillContent$lambda$6$lambda$5(AbstractSettingsFakeTemplateLayer.this, imageView3, iSettingsViewHolder, customButtonView2);
                return fillContent$lambda$6$lambda$5;
            }
        });
    }

    public static final Unit fillContent$lambda$6$lambda$4(CustomButtonView customButtonView, AbstractSettingsFakeTemplateLayer abstractSettingsFakeTemplateLayer, ISettingsViewHolder iSettingsViewHolder) {
        ViewUtil viewUtil = ViewUtil.INSTANCE;
        Intrinsics.checkNotNull(customButtonView);
        viewUtil.decorateCustomButton(customButtonView, abstractSettingsFakeTemplateLayer.isUseBlur, iSettingsViewHolder.isLockDarkColor());
        return Unit.INSTANCE;
    }

    public static final Unit fillContent$lambda$6$lambda$5(AbstractSettingsFakeTemplateLayer abstractSettingsFakeTemplateLayer, ImageView imageView, ISettingsViewHolder iSettingsViewHolder, CustomButtonView customButtonView) {
        Intrinsics.checkNotNull(imageView);
        abstractSettingsFakeTemplateLayer.bindDesktopIconPreview(imageView, iSettingsViewHolder.isHomeDarkColor());
        ViewUtil viewUtil = ViewUtil.INSTANCE;
        Intrinsics.checkNotNull(customButtonView);
        viewUtil.decorateCustomButton(customButtonView, abstractSettingsFakeTemplateLayer.isUseBlur, iSettingsViewHolder.isHomeDarkColor());
        return Unit.INSTANCE;
    }

    public final void setContent(ImageView imageView, View view, Function0 function0) {
        ViewUtil viewUtil = ViewUtil.INSTANCE;
        viewUtil.setWidth(imageView, this.templateWidth);
        viewUtil.setHeight(imageView, this.templateHeight);
        imageView.setClipToOutline(true);
        SettingsResourceProvider settingsResourceProvider = SettingsResourceProvider.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(imageView.getContext(), "getContext(...)");
        RoundOutlineProvider roundOutlineProvider = new RoundOutlineProvider(settingsResourceProvider.provideTemplateRadius(imageView.getContext()));
        float f = 1;
        roundOutlineProvider.setRadius(roundOutlineProvider.getRadius() * RangesKt.coerceAtLeast(f / imageView.getScaleX(), f / imageView.getScaleY()));
        imageView.setOutlineProvider(roundOutlineProvider);
        if (view instanceof BaseTemplateView) {
            viewUtil.takeScreenshot((BaseTemplateView) view, new AbstractSettingsFakeTemplateLayer$setContent$2$2(imageView, function0, null));
        } else {
            imageView.setImageBitmap(view != null ? viewUtil.drawToBitmap(view) : null);
            function0.invoke();
        }
    }

    public final void bindDesktopIconPreview(ImageView imageView, boolean z) {
        if (DeviceUtil.INSTANCE.isPhone()) {
            HomeColumnDataSource homeColumnDataSource = HomeColumnDataSource.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (homeColumnDataSource.getHomeColumns(context) == 5) {
                imageView.setImageResource(!z ? R.drawable.kg_miui_home_desktop_five_black : R.drawable.kg_miui_home_desktop_five_white);
                return;
            } else {
                imageView.setImageResource(!z ? R.drawable.kg_miui_home_desktop_black : R.drawable.kg_miui_home_desktop_white);
                return;
            }
        }
        CommonUtils commonUtils = CommonUtils.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageView.setImageResource(commonUtils.getDeskColorBlockForColumn(context2, z));
    }
}
