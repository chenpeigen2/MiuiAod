package com.miui.aod.template.data.template.classicclock;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import android.widget.FrameLayout;
import com.miui.aod.R;
import com.miui.aod.template.FullAodTemplateView;
import com.miui.aod.template.data.template.base.ColorPickerCache;
import com.miui.clock.MiuiClockView;
import com.miui.clock.allInOne.AllInOneClockStyle;
import com.miui.clock.module.ClockBean;
import com.miui.keyguard.editor.data.bean.ClockInfo;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.edit.color.ColorData;
import com.miui.keyguard.editor.edit.color.picker.AllInOneAutoColorPicker;
import com.miui.keyguard.editor.edit.color.picker.AutoColorPicker;
import com.miui.keyguard.editor.utils.task.Task;
import java.util.function.Consumer;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AllInOneTemplateConfig.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class AllInOneTemplateConfig extends AbstractClassicTemplateConfig {
    public static final Companion Companion = new Companion(null);
    public AllInOneAutoColorPicker allInOneColorPicker;
    public Rect colorPickupRect;
    public final ClockBean foreClockBean;
    public MiuiClockView foreMiuiClockView;

    @Override // com.miui.aod.template.data.template.base.BaseTemplateConfig
    public int backContentLayerId() {
        return R.layout.full_aod_pre_template_view;
    }

    @Override // com.miui.aod.template.data.template.base.BaseTemplateConfig
    public int foreContentLayerId() {
        return R.layout.full_aod_pre_force_clock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllInOneTemplateConfig(TemplateConfig config, Context context, FullAodTemplateView templateView) {
        super(config, context, templateView);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        this.foreClockBean = new ClockBean("all_in_one_minute");
    }

    @Override // com.miui.aod.template.data.template.base.BaseTemplateConfig
    public String getClockStyleType() {
        return "all_in_one";
    }

    @Override // com.miui.aod.template.data.template.classicclock.AbstractClassicTemplateConfig, com.miui.aod.template.data.template.base.EffectsTemplateConfig, com.miui.aod.template.data.template.base.BaseTemplateConfig
    public void initTemplateBean(TemplateConfig templateConfig) {
        Intrinsics.checkNotNullParameter(templateConfig, "templateConfig");
        super.initTemplateBean(templateConfig);
        ClockInfo clockInfo = templateConfig.getClockInfo();
        copyExtendedInfoToClockBean(getCurrentClockBean(), clockInfo);
        this.foreClockBean.setClockWeight(clockInfo.getClockWeight());
        this.foreClockBean.setStyle(clockInfo.getStyle());
        this.foreClockBean.setClassicLine1(clockInfo.getClassicLine1());
        this.foreClockBean.setClassicLine5(clockInfo.getClassicLine5());
        this.foreClockBean.setClassicSignature(clockInfo.getClassicSignature());
        this.foreClockBean.setPrimaryColor(clockInfo.getPrimaryColor());
        this.foreClockBean.setAutoPrimaryColor(clockInfo.isAutoPrimaryColor());
        this.foreClockBean.setSecondaryColor(clockInfo.getSecondaryColor());
        this.foreClockBean.setAutoSecondaryColor(clockInfo.isAutoSecondaryColor());
        this.foreClockBean.setBlendColor(clockInfo.getBlendColor());
        this.foreClockBean.setSecondaryBlendColor(clockInfo.getSecondaryBlendColor());
        this.foreClockBean.setClockEffect(clockInfo.getClockEffect());
        copyExtendedInfoToClockBean(this.foreClockBean, clockInfo);
    }

    @Override // com.miui.aod.template.data.template.base.BaseTemplateConfig
    public AutoColorPicker createAutoColorPicker() {
        AllInOneAutoColorPicker allInOneAutoColorPicker = new AllInOneAutoColorPicker(getContext(), getClockStyleType(), getCurrentClockBean());
        this.allInOneColorPicker = allInOneAutoColorPicker;
        return allInOneAutoColorPicker;
    }

    @Override // com.miui.aod.template.data.template.base.BaseTemplateConfig, com.miui.keyguard.editor.edit.wallpaper.WallpaperCallback
    public void onFirstBindWallpaper(Bitmap bitmap) {
        Bitmap currentWallpaper;
        if (isDualClock()) {
            super.onFirstBindWallpaper(bitmap);
            return;
        }
        Bitmap targetBitmap = bitmap;
        WallpaperInfo wallpaperInfo = getTemplateConfig().getWallpaperInfo();
        if (wallpaperInfo != null && (currentWallpaper = wallpaperInfo.getCurrentWallpaper()) != null) {
            targetBitmap = currentWallpaper;
        }
        final Rect rect = this.colorPickupRect;
        if (targetBitmap == null || rect == null || completeWithCacheColor(true)) {
            return;
        }
        final Bitmap finalTargetBitmap = targetBitmap;
        Task.create(new Supplier() { // from class: com.miui.aod.template.data.template.classicclock.AllInOneTemplateConfig$$ExternalSyntheticLambda0
            @Override // java.util.function.Supplier
            public final Object get() {
                ColorData onFirstBindWallpaper$lambda$2;
                onFirstBindWallpaper$lambda$2 = AllInOneTemplateConfig.onFirstBindWallpaper$lambda$2(AllInOneTemplateConfig.this, finalTargetBitmap, rect);
                return onFirstBindWallpaper$lambda$2;
            }
        }).post(new Consumer() { // from class: com.miui.aod.template.data.template.classicclock.AllInOneTemplateConfig$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                AllInOneTemplateConfig.onFirstBindWallpaper$lambda$3(AllInOneTemplateConfig.this, (ColorData) obj);
            }
        });
    }

    public static final ColorData onFirstBindWallpaper$lambda$2(AllInOneTemplateConfig allInOneTemplateConfig, Bitmap bitmap, Rect rect) {
        AllInOneAutoColorPicker allInOneAutoColorPicker = allInOneTemplateConfig.allInOneColorPicker;
        if (allInOneAutoColorPicker != null) {
            return allInOneAutoColorPicker.pickColor(bitmap, rect);
        }
        return null;
    }

    public static final void onFirstBindWallpaper$lambda$3(AllInOneTemplateConfig allInOneTemplateConfig, ColorData colorData) {
        if (colorData != null) {
            ColorPickerCache.INSTANCE.cacheMyColorData(colorData);
            allInOneTemplateConfig.onColorPickComplete(colorData, true);
        }
    }

    @Override // com.miui.aod.template.data.template.classicclock.AbstractClassicTemplateConfig, com.miui.aod.template.data.template.base.BaseTemplateConfig
    public void updateClockColor(ColorData colorData) {
        Intrinsics.checkNotNullParameter(colorData, "colorData");
        MiuiClockView miuiClockView = getMiuiClockView();
        boolean z = false;
        if (miuiClockView != null) {
            miuiClockView.setClockPalette(0, colorData.getDarkClockArea(), colorData.getClockPalette());
        }
        MiuiClockView miuiClockView2 = this.foreMiuiClockView;
        if (miuiClockView2 != null) {
            miuiClockView2.setClockPalette(0, colorData.getDarkClockArea(), colorData.getClockPalette());
        }
        if (getMiuiClockView() != null && this.foreMiuiClockView != null) {
            z = true;
        }
        setSuccessUpdateClockView(z);
    }

    @Override // com.miui.aod.template.data.template.base.BaseTemplateConfig
    public void initForeClock(FrameLayout templateView) {
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        this.foreMiuiClockView = (MiuiClockView) templateView.findViewById(R.id.fore_clock);
    }

    @Override // com.miui.aod.template.data.template.classicclock.AbstractClassicTemplateConfig, com.miui.aod.template.data.template.base.BaseTemplateConfig
    public void onMiuiClockViewCreated() {
        super.onMiuiClockViewCreated();
        MiuiClockView miuiClockView = this.foreMiuiClockView;
        if (miuiClockView != null) {
            miuiClockView.setVisibility(!miuiClockView.isDualClock() ? 0 : 8);
        }
        if (!isDualClock()) {
            getTemplateConfig();
            MiuiClockView miuiClockView2 = this.foreMiuiClockView;
            if (miuiClockView2 != null) {
                miuiClockView2.init(this.foreClockBean, 32, false);
            }
            MiuiClockView miuiClockView3 = this.foreMiuiClockView;
            if (miuiClockView3 != null) {
                miuiClockView3.setBackgroundBlurContainer(getBackGroundView());
            }
            MiuiClockView miuiClockView4 = getMiuiClockView();
            final Rect calculateColorPickupRect = miuiClockView4 != null ? miuiClockView4.calculateColorPickupRect(Boolean.TRUE) : null;
            this.colorPickupRect = calculateColorPickupRect;
            WallpaperInfo wallpaperInfo = getTemplateConfig().getWallpaperInfo();
            final Bitmap currentWallpaper = wallpaperInfo != null ? wallpaperInfo.getCurrentWallpaper() : null;
            if (calculateColorPickupRect != null && currentWallpaper != null && this.allInOneColorPicker != null) {
                Task.create(new Supplier() { // from class: com.miui.aod.template.data.template.classicclock.AllInOneTemplateConfig$$ExternalSyntheticLambda2
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        ColorData onMiuiClockViewCreated$lambda$6;
                        onMiuiClockViewCreated$lambda$6 = AllInOneTemplateConfig.onMiuiClockViewCreated$lambda$6(AllInOneTemplateConfig.this, currentWallpaper, calculateColorPickupRect);
                        return onMiuiClockViewCreated$lambda$6;
                    }
                }).post(new Consumer() { // from class: com.miui.aod.template.data.template.classicclock.AllInOneTemplateConfig$$ExternalSyntheticLambda3
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        AllInOneTemplateConfig.onMiuiClockViewCreated$lambda$7(AllInOneTemplateConfig.this, (ColorData) obj);
                    }
                });
            } else if (calculateColorPickupRect == null && currentWallpaper != null) {
                super.onFirstBindWallpaper(currentWallpaper);
            }
        }
        if (getSuccessUpdateClockView()) {
            return;
        }
        completeWithCacheColor(false);
    }

    public static final ColorData onMiuiClockViewCreated$lambda$6(AllInOneTemplateConfig allInOneTemplateConfig, Bitmap bitmap, Rect rect) {
        AllInOneAutoColorPicker allInOneAutoColorPicker = allInOneTemplateConfig.allInOneColorPicker;
        if (allInOneAutoColorPicker != null) {
            return allInOneAutoColorPicker.pickColor(bitmap, rect);
        }
        return null;
    }

    public static final void onMiuiClockViewCreated$lambda$7(AllInOneTemplateConfig allInOneTemplateConfig, ColorData colorData) {
        if (colorData != null) {
            ColorPickerCache.INSTANCE.cacheMyColorData(colorData);
            allInOneTemplateConfig.onColorPickComplete(colorData, false);
        }
    }

    public final void copyExtendedInfoToClockBean(ClockBean clockBean, ClockInfo clockInfo) {
        clockBean.setClockTopRatio(clockInfo.getClockTopRatio());
        clockBean.setClockBottomRatio(clockInfo.getClockBottomRatio());
        clockBean.setTimeWidth(clockInfo.getTimeWidth());
        clockBean.setTimeHeight(clockInfo.getTimeHeight());
        clockBean.setClockDepthType(AllInOneClockStyle.toRegion(clockInfo.getClockDepthType()));
        clockBean.setGlassTransparency(Float.valueOf(clockInfo.getGlassTransparency()));
        clockBean.setFontStyle(clockInfo.getFontStyle());
        clockBean.setHollowStyle(clockInfo.getHollowStyle());
        clockBean.setDoubleRow(clockInfo.isDoubleRow());
        clockBean.setColonShow(clockInfo.isColonShow());
        clockBean.setSkipScreenTransform(clockInfo.isSkipScreenTransform());
        Log.d("AllInOneTemplateConfig", "[CopyExtInfo] target=" + clockBean.getTemplateId() + ": topRatio=" + clockInfo.getClockTopRatio() + ", bottomRatio=" + clockInfo.getClockBottomRatio() + ", timeW=" + clockInfo.getTimeWidth() + ", timeH=" + clockInfo.getTimeHeight() + ", depthType=" + clockInfo.getClockDepthType() + ", glassTrans=" + clockInfo.getGlassTransparency() + ", font=" + clockInfo.getFontStyle() + ", hollow=" + clockInfo.getHollowStyle() + ", doubleRow=" + clockInfo.isDoubleRow() + ", colonShow=" + clockInfo.isColonShow());
    }

    /* compiled from: AllInOneTemplateConfig.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
