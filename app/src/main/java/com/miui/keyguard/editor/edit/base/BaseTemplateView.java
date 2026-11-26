package com.miui.keyguard.editor.edit.base;

import android.app.Activity;
import android.app.WallpaperManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.ParcelFileDescriptor;
import android.os.Trace;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.lifecycle.LifecycleOwner;
import com.miui.aod.category.CategoryConstants;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.clock.MiuiClockController;
import com.miui.clock.MiuiClockView;
import com.miui.clock.allInOne.AllInOneClockStyle;
import com.miui.clock.module.ClockBean;
import com.miui.fastplayer.FastPlayer;
import com.miui.keyguard.editor.CommonEditorActivity;
import com.miui.keyguard.editor.EditorActivity;
import com.miui.keyguard.editor.EditorApplicationProxy;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.base.ActivityUIAdapter;
import com.miui.keyguard.editor.base.ExitAnimationPerformer;
import com.miui.keyguard.editor.base.TemplateViewFactory;
import com.miui.keyguard.editor.data.bean.ClockInfo;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.data.bean.DoodleInfo;
import com.miui.keyguard.editor.data.bean.ExtraInfo;
import com.miui.keyguard.editor.data.bean.HomeConfig;
import com.miui.keyguard.editor.data.bean.MagicType;
import com.miui.keyguard.editor.data.bean.SensorWallpaperPrams;
import com.miui.keyguard.editor.data.bean.SignatureInfo;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.data.bean.WallpaperPositionInfo;
import com.miui.keyguard.editor.data.bean.WallpaperTypeInfo;
import com.miui.keyguard.editor.data.migration.AllInOneClockMigration;
import com.miui.keyguard.editor.data.preset.FilterGroup;
import com.miui.keyguard.editor.data.preset.FontFilter;
import com.miui.keyguard.editor.data.preset.FontFilterData;
import com.miui.keyguard.editor.data.preset.FontFilterKt;
import com.miui.keyguard.editor.data.preset.WallpaperFilter;
import com.miui.keyguard.editor.data.preset.WallpaperFilterKt;
import com.miui.keyguard.editor.data.template.BitmapTempStore;
import com.miui.keyguard.editor.data.template.TemplateApi;
import com.miui.keyguard.editor.data.template.TemplateChangeRecorder;
import com.miui.keyguard.editor.data.template.TemplateFilePathGenerator;
import com.miui.keyguard.editor.data.template.WallpaperInfoType;
import com.miui.keyguard.editor.data.util.DataUtil;
import com.miui.keyguard.editor.edit.EditFragment;
import com.miui.keyguard.editor.edit.aiwapper.IAIWallPaperChangeListener;
import com.miui.keyguard.editor.edit.allinone.AllInOneTemplateView;
import com.miui.keyguard.editor.edit.base.CombineEditListener;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.base.FastPlayerManager;
import com.miui.keyguard.editor.edit.base.TemplateApplier;
import com.miui.keyguard.editor.edit.base.WallpaperEditor;
import com.miui.keyguard.editor.edit.color.ColorData;
import com.miui.keyguard.editor.edit.color.ColorSelectBean;
import com.miui.keyguard.editor.edit.color.handler.ColorPickHandler;
import com.miui.keyguard.editor.edit.color.picker.AutoColorPicker;
import com.miui.keyguard.editor.edit.color.picker.ColorPickerCache;
import com.miui.keyguard.editor.edit.style.FontStyleEditCallback;
import com.miui.keyguard.editor.edit.style.RealtimeStyleEditor;
import com.miui.keyguard.editor.edit.wallpaper.CombinedWallpaperView;
import com.miui.keyguard.editor.edit.wallpaper.FashionGalleryHelper;
import com.miui.keyguard.editor.edit.wallpaper.GestureManager;
import com.miui.keyguard.editor.edit.wallpaper.HierarchyImageView;
import com.miui.keyguard.editor.edit.wallpaper.IWallpaperLayer;
import com.miui.keyguard.editor.edit.wallpaper.VideoTextureView;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperCallback;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperChangedListener;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.keyguard.editor.homepage.view.EditorLoadingView;
import com.miui.keyguard.editor.track.TrackHelper;
import com.miui.keyguard.editor.utils.AnimatorKt;
import com.miui.keyguard.editor.utils.BitmapCreator;
import com.miui.keyguard.editor.utils.BitmapUtil;
import com.miui.keyguard.editor.utils.CommonUtils;
import com.miui.keyguard.editor.utils.DeviceScreenshotHelper;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.DualClockManager;
import com.miui.keyguard.editor.utils.FileUtil;
import com.miui.keyguard.editor.utils.GsonSingletonKt;
import com.miui.keyguard.editor.utils.HierarchyImageAvoidController;
import com.miui.keyguard.editor.utils.KeyguardEditorMiSightUtil;
import com.miui.keyguard.editor.utils.MiuiSettingsUtils;
import com.miui.keyguard.editor.utils.TalkBackUtil;
import com.miui.keyguard.editor.utils.ToastUtil;
import com.miui.keyguard.editor.utils.ViewUtil;
import com.miui.keyguard.editor.utils.Wallpaper;
import com.miui.keyguard.editor.utils.segment.ImageSegmentHandler;
import com.miui.keyguard.editor.utils.segment.SegmentInfo;
import com.miui.keyguard.editor.utils.segment.VideoSegmentServiceListener;
import com.miui.keyguard.editor.utils.task.Task;
import com.miui.keyguard.editor.view.AlertDialogBuilder;
import com.miui.keyguard.editor.view.AlertDialogsKtKt;
import com.miui.keyguard.editor.view.AutoBottomSheet;
import com.miui.keyguard.editor.view.CenterCropDrawable;
import com.miui.keyguard.editor.view.FontFilterView;
import com.miui.keyguard.editor.view.KgVisualCheckBox;
import com.miui.keyguard.editor.view.RoundOutlineProvider;
import com.miui.keyguard.editor.view.WallpaperFilterView;
import com.miui.keyguard.editor.viewmodel.EditFragmentViewModel;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import com.miui.keyguard.editor.viewmodel.IntWrapper;
import com.miui.maml.folme.AnimatedProperty;
import com.miui.maml.folme.AnimatedTarget;
import com.xiaomi.onetrack.util.ac;
import com.xiaomi.taiyi.api.videosegment.FastPlayerListener;
import com.xiaomi.taiyi.api.videosegment.VideoSegmentAbility;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import miuix.androidbasewidget.widget.ProgressBar;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import miuix.animation.utils.EaseManager;
import miuix.appcompat.app.AlertDialog;
import miuix.bottomsheet.BottomSheetModal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseTemplateView.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public abstract class BaseTemplateView extends FrameLayout implements EditorActivity.NavigationActionListener, EditCallback, WallpaperCallback, TemplateApplier.ApplyCallback, ExitAnimationPerformer, MiuiClockController.MiuiClockInfoListener, CombineEditListener, IAIWallPaperChangeListener {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static boolean edited;
    public KgVisualCheckBox aiGenerateBtn;
    public AlertDialog alertDialog;
    public boolean allowToClickDynamicSwitchBtn;
    public ExitAnimationPerformer applyAnimationPerformer;
    public TemplateApplier.ApplyCallback applyTransition;
    public boolean applying;
    public AutoColorPicker autoColorPicker;
    public boolean cancelDialogShow;
    public final Function0 checkRunnable;
    public ColorModes colorModes;
    public ColorPickHandler colorPickHandler;
    public CombineEditListener combineEditListener;
    public AutoBottomSheet customFontColorBottomSheet;
    public DepthPresetDownloadButton depthPresetDownloadBtn;
    public final VideoSegmentServiceListener depthVideoAiServiceListener;
    public final DepthFirstFrameCallBack depthVideoFirstFrameCallBack;
    public boolean depthVideoFirstFrameReady;
    public View depthVideoForegroundLayer;
    public AlertDialog depthVideoProgressDialog;
    public TextView depthVideoProgressDialogPercent;
    public ProgressBar depthVideoProgressDialogProgress;
    public int displayClockEffect;
    public DynamicSwitchButton dynamicSwitchBtn;
    public final DynamicSwitchCallback dynamicSwitchCallback;
    public EditFragment editFragment;
    public EditModeChangedListener editModeChangedListener;
    public boolean editable;
    public boolean enableOriginWallpaperPlaceholder;
    public FastPlayerManager fastPlayerManager;
    public KgVisualCheckBox filterBtn;
    public FollowSystemListener followSystemListener;
    public final FontStyleEditCallback fontStyleEditCallback;
    public int from;
    public KgVisualCheckBox hierarchyBtn;
    public boolean hierarchyEnable;
    public View hierarchyLayer;
    public View homeWallpaperLayer;
    public boolean initFinish;
    public boolean isAnimLayer;
    public boolean isAodDialogTemplate;
    public Boolean isAutoDownload;
    public boolean isCallingFromKeyguard;
    public boolean isChangedTimeMagic;
    public boolean isCheckBtn;
    public boolean isClockTemplateChanged;
    public boolean isDarkWallpaper;
    public boolean isDepthProgressInterrupted;
    public boolean isDismissTemplateTitle;
    public boolean isDualClock;
    public boolean isEditHierarchy;
    public boolean isEditTransition;
    public boolean isEnterSecond;
    public boolean isExit;
    public boolean isGalleryOpened;
    public boolean isHistoryTemplate;
    public boolean isPositionInfoChanged;
    public Boolean isPreset;
    public boolean isStopped;
    public boolean isTemplateSwitching;
    public boolean isWallpaperChanged;
    public volatile EditorLoadingView loadingView;
    public View maskView;
    public BaseClockView miuiClockView;
    public Consumer navigationCallback;
    public boolean needRemoveBackground;
    public boolean needResetBackground;
    public final FirstFrameCallBack normalVideoFirstFrame;
    public Function0 onCancelDialogNegativeClick;
    public Function1 onWallpaperDarkResultReadyListener;
    public Function0 onceWallpaperReadyListener;
    public CommonConfig originConfig;
    public int originVideoStatus;
    public boolean pendingDismissAfterSwitch;
    public AtomicBoolean pickColorFirst;
    public View presetButtonGroup;
    public int previousMagicType;
    public String previousTemplateId;
    public TemplateButtonBar primaryButtonBar;
    public long produceDepthVideoTime;
    public FastPlayer produceVideoFastPlayer;
    public final Runnable removeBackgroundRunnable;
    public boolean shouldSetColorSelectionToAuto;
    public int state;
    public boolean successUpdateClockView;
    public final TemplateApi templateApi;
    public CommonConfig templateConfig;
    public final Set templateReadyIds;
    public long templateSource;
    public TextView templateTitle;
    public final TimeUpdateReceiver timeUpdateReceiver;
    public FrameLayout topButtonBar;
    public String trackId;
    public volatile Bitmap transitionBackground;
    public boolean videoProcessedByAI;
    public VideoSegmentAbility videoSegmentAbility;
    public final WallpaperChangedListener wallpaperChangedListener;
    public Job wallpaperDarkResultJob;
    public WallpaperEditor wallpaperEditor;
    public AutoBottomSheet wallpaperFilterAutoBottomSheet;
    public int wallpaperFilterBottomSheetHeight;
    public WallpaperFilterView wallpaperFilterView;
    public boolean wallpaperHasChanged;
    public View wallpaperLayer;
    public WallpaperEditor.WallpaperPickerLauncher wallpaperPickerLauncher;
    public HandlerThread worker;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public BaseTemplateView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void addAIGenerateButton() {
    }

    public int backContentLayerId() {
        return 0;
    }

    @Override // com.miui.keyguard.editor.EditorActivity.NavigationActionListener
    public void beforeApply() {
    }

    public void clearEditeFocus() {
    }

    @Nullable
    public View createDepthVideoForegroundLayer(@NotNull Context context, @Nullable TemplateConfig templateConfig, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Nullable
    public View createHierarchyLayer(@NotNull Context context, @Nullable TemplateConfig templateConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public void editingTemplateActionBeforeTakeScreenshot() {
    }

    public int foreContentLayerId() {
        return 0;
    }

    public int getFilterBottomSheetAlignModel() {
        return 1280;
    }

    @Nullable
    public MiuiClockView getForeClock() {
        return null;
    }

    @Nullable
    public SegmentInfo getSubjectInfo() {
        return null;
    }

    @Nullable
    public Bitmap getWallpaperBitmapForDarkResult(@Nullable Bitmap bitmap, @Nullable Bitmap bitmap2) {
        return bitmap2;
    }

    public void initAIWallPaperManager() {
    }

    public void initForeClock(@NotNull FrameLayout templateView) {
        Intrinsics.checkNotNullParameter(templateView, "templateView");
    }

    public void initHierarchyButton(@NotNull TemplateButtonBar primaryButtonBar) {
        Intrinsics.checkNotNullParameter(primaryButtonBar, "primaryButtonBar");
    }

    @Override // com.miui.clock.MiuiClockController.MiuiClockInfoListener
    public /* bridge */ /* synthetic */ void onAccessibilityHighTextEnableChange(boolean z) {
    }

    @Override // com.miui.clock.MiuiClockController.MiuiClockInfoListener
    public /* bridge */ /* synthetic */ void onBackgroundBlurEnableChange(boolean z) {
    }

    @Override // com.miui.clock.MiuiClockController.MiuiClockInfoListener
    public void onClockBeanChange(@Nullable ClockBean clockBean, boolean z) {
    }

    @Override // com.miui.clock.MiuiClockController.MiuiClockInfoListener
    public void onDualClockChange(boolean z) {
    }

    @CallSuper
    public void onEditModeChanged(int i, int i2) {
    }

    @Override // com.miui.clock.MiuiClockController.MiuiClockInfoListener
    public void onMiuiClockInfoChange(@Nullable ClockBean clockBean, boolean z) {
    }

    public void onPositionInfoChanged() {
    }

    public void onStop() {
    }

    @Override // com.miui.clock.MiuiClockController.MiuiClockInfoListener
    public /* bridge */ /* synthetic */ void onSuperSaveChange(boolean z) {
    }

    public void onWallpaperDarkResultReady() {
    }

    public void startCheckDepthVideoAvoid() {
    }

    public void updateHierarchyButton(int i) {
    }

    public /* synthetic */ BaseTemplateView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
    public int getCurrentSelect() {
        return CombineEditListener.DefaultImpls.getCurrentSelect(this);
    }

    @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
    public int getDialogOffset() {
        return CombineEditListener.DefaultImpls.getDialogOffset(this);
    }

    @Override // com.miui.keyguard.editor.edit.aiwapper.IAIWallPaperChangeListener
    public void handleGenerateFailed(@Nullable Triple triple, int i) {
        IAIWallPaperChangeListener.DefaultImpls.handleGenerateFailed(this, triple, i);
    }

    @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
    public void onDismissKeyboard() {
        CombineEditListener.DefaultImpls.onDismissKeyboard(this);
    }

    @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
    public void onScrolledChanged(boolean z, boolean z2) {
        CombineEditListener.DefaultImpls.onScrolledChanged(this, z, z2);
    }

    @Override // com.miui.keyguard.editor.edit.aiwapper.IAIWallPaperChangeListener
    public void onWallPaperChange(@Nullable Bundle bundle) {
        IAIWallPaperChangeListener.DefaultImpls.onWallPaperChange(this, bundle);
    }

    @Override // com.miui.keyguard.editor.edit.aiwapper.IAIWallPaperChangeListener
    public void onWallPaperReset(@Nullable WallpaperTypeInfo wallpaperTypeInfo) {
        IAIWallPaperChangeListener.DefaultImpls.onWallPaperReset(this, wallpaperTypeInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r10v8, types: [com.miui.keyguard.editor.edit.base.BaseTemplateView$depthVideoAiServiceListener$1] */
    @JvmOverloads
    public BaseTemplateView(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.displayClockEffect = -1;
        this.templateReadyIds = new LinkedHashSet();
        this.isDismissTemplateTitle = true;
        this.allowToClickDynamicSwitchBtn = true;
        this.wallpaperEditor = new WallpaperEditor(this);
        this.editable = true;
        this.templateSource = -2L;
        this.isDualClock = DualClockManager.isDualClockAvailable(context);
        this.timeUpdateReceiver = new TimeUpdateReceiver();
        this.wallpaperFilterBottomSheetHeight = context.getResources().getDimensionPixelOffset(R.dimen.kg_wallpaper_filter_bottom_sheet_height);
        this.enableOriginWallpaperPlaceholder = true;
        this.state = 3;
        this.checkRunnable = new Function0() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit checkRunnable$lambda$0;
                checkRunnable$lambda$0 = BaseTemplateView.checkRunnable$lambda$0(BaseTemplateView.this);
                return checkRunnable$lambda$0;
            }
        };
        this.fastPlayerManager = new FastPlayerManager(true, 2000l);
        this.trackId = EditorActivity.Companion.getTackId();
        this.previousTemplateId = "";
        this.templateApi = TemplateApi.Companion.getInstance(context);
        this.pickColorFirst = new AtomicBoolean(false);
        this.removeBackgroundRunnable = new Runnable() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                BaseTemplateView.removeBackgroundRunnable$lambda$2(BaseTemplateView.this);
            }
        };
        this.wallpaperChangedListener = new BaseTemplateView$wallpaperChangedListener$1(this);
        this.fontStyleEditCallback = new FontStyleEditCallback() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$fontStyleEditCallback$1
            @Override // com.miui.keyguard.editor.edit.style.FontStyleEditCallback
            public View getFontStyleView() {
                View fontStyleContentView;
                BaseClockView baseClockView = (BaseClockView) BaseTemplateView.this.getClockLayer();
                return (baseClockView == null || (fontStyleContentView = baseClockView.getFontStyleContentView()) == null) ? new View(context) : fontStyleContentView;
            }
        };
        setPivotY(DeviceUtil.INSTANCE.currentDisplaySize(context).height() / 2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 49;
        setLayoutParams(layoutParams);
        ViewUtil.INSTANCE.setSmoothCornerEnabled(this, true);
        setOutlineProvider(new RoundOutlineProvider(getResources().getDimension(R.dimen.kg_template_view_radius)));
        setClipToOutline(true);
        loadGalleryOpenedIfNeed();
        this.normalVideoFirstFrame = new FirstFrameCallBack(new WeakReference(context), new WeakReference(this.depthVideoForegroundLayer), new WeakReference(this));
        this.depthVideoFirstFrameCallBack = new DepthFirstFrameCallBack(new WeakReference(this));
        this.dynamicSwitchCallback = new DynamicSwitchCallback() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$dynamicSwitchCallback$1
            @Override // com.miui.keyguard.editor.edit.base.DynamicSwitchCallback
            public void removeDownloadButton() {
                DepthPresetDownloadButton depthPresetDownloadBtn;
                DepthPresetDownloadManager downloadManager;
                DepthPresetDownloadButton depthPresetDownloadBtn2 = BaseTemplateView.this.getDepthPresetDownloadBtn();
                if (depthPresetDownloadBtn2 != null && (downloadManager = depthPresetDownloadBtn2.getDownloadManager()) != null) {
                    downloadManager.setDownloadSuccessCallbackSuppressed(true);
                }
                DepthPresetDownloadButton depthPresetDownloadBtn3 = BaseTemplateView.this.getDepthPresetDownloadBtn();
                if (depthPresetDownloadBtn3 != null) {
                    depthPresetDownloadBtn3.setVisibility(8);
                }
                DepthPresetDownloadButton depthPresetDownloadBtn4 = BaseTemplateView.this.getDepthPresetDownloadBtn();
                if (depthPresetDownloadBtn4 == null || depthPresetDownloadBtn4.getStatus() != 1 || (depthPresetDownloadBtn = BaseTemplateView.this.getDepthPresetDownloadBtn()) == null) {
                    return;
                }
                depthPresetDownloadBtn.updateDownloadStatus(1);
            }

            @Override // com.miui.keyguard.editor.edit.base.DynamicSwitchCallback
            public void showDynamicSwitchButton() {
                DynamicSwitchButton dynamicSwitchBtn = BaseTemplateView.this.getDynamicSwitchBtn();
                if (dynamicSwitchBtn != null) {
                    dynamicSwitchBtn.setVisibility(0);
                }
            }

            @Override // com.miui.keyguard.editor.edit.base.DynamicSwitchCallback
            public void removeDynamicSwitchButton() {
                DynamicSwitchButton dynamicSwitchBtn = BaseTemplateView.this.getDynamicSwitchBtn();
                if (dynamicSwitchBtn != null) {
                    dynamicSwitchBtn.setVisibility(8);
                }
            }
        };
        this.depthVideoAiServiceListener = new VideoSegmentServiceListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$depthVideoAiServiceListener$1
            @Override // com.miui.keyguard.editor.utils.segment.VideoSegmentServiceListener
            public void onAiServiceDisconnected() {
                AlertDialog alertDialog;
                Context context2 = context;
                Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
                if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                alertDialog = BaseTemplateView.this.depthVideoProgressDialog;
                if (alertDialog == null || !alertDialog.isShowing()) {
                    BaseTemplateView.this.isDepthProgressInterrupted = true;
                } else {
                    BaseTemplateView.this.dismissDepthVideoProgressDialogOnInterrupt();
                }
            }
        };
    }

    /* compiled from: BaseTemplateView.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public final boolean getApplying() {
        return this.applying;
    }

    public final void setApplying(boolean z) {
        this.applying = z;
    }

    @Nullable
    public final CommonConfig getTemplateConfig() {
        return this.templateConfig;
    }

    public final void setTemplateConfig(@Nullable CommonConfig commonConfig) {
        this.templateConfig = commonConfig;
    }

    @Nullable
    public final CommonConfig getOriginConfig() {
        return this.originConfig;
    }

    public final void setOriginConfig(@Nullable CommonConfig commonConfig) {
        this.originConfig = commonConfig;
    }

    @Nullable
    public final EditFragment getEditFragment() {
        return this.editFragment;
    }

    public final void setEditFragment(@Nullable EditFragment editFragment) {
        this.editFragment = editFragment;
    }

    public final int getDisplayClockEffect() {
        return this.displayClockEffect;
    }

    public final void setDisplayClockEffect(int i) {
        this.displayClockEffect = i;
    }

    @Nullable
    public final EditorLoadingView getLoadingView() {
        return this.loadingView;
    }

    public final void setLoadingView(@Nullable EditorLoadingView editorLoadingView) {
        this.loadingView = editorLoadingView;
    }

    @Nullable
    public final CombineEditListener getCombineEditListener() {
        return this.combineEditListener;
    }

    public final void setCombineEditListener(@Nullable CombineEditListener combineEditListener) {
        this.combineEditListener = combineEditListener;
    }

    @Nullable
    public final View getDepthVideoForegroundLayer() {
        return this.depthVideoForegroundLayer;
    }

    public final void setDepthVideoForegroundLayer(@Nullable View view) {
        this.depthVideoForegroundLayer = view;
    }

    @Nullable
    public final KgVisualCheckBox getFilterBtn() {
        return this.filterBtn;
    }

    public final void setFilterBtn(@Nullable KgVisualCheckBox kgVisualCheckBox) {
        this.filterBtn = kgVisualCheckBox;
    }

    @Nullable
    public final KgVisualCheckBox getHierarchyBtn() {
        return this.hierarchyBtn;
    }

    public final void setHierarchyBtn(@Nullable KgVisualCheckBox kgVisualCheckBox) {
        this.hierarchyBtn = kgVisualCheckBox;
    }

    @Nullable
    public final KgVisualCheckBox getAiGenerateBtn() {
        return this.aiGenerateBtn;
    }

    public final void setAiGenerateBtn(@Nullable KgVisualCheckBox kgVisualCheckBox) {
        this.aiGenerateBtn = kgVisualCheckBox;
    }

    @Nullable
    public final TextView getTemplateTitle() {
        return this.templateTitle;
    }

    public final void setTemplateTitle(@Nullable TextView textView) {
        this.templateTitle = textView;
    }

    public final boolean isDismissTemplateTitle() {
        return this.isDismissTemplateTitle;
    }

    public final void setDismissTemplateTitle(boolean z) {
        this.isDismissTemplateTitle = z;
    }

    @Nullable
    public final View getPresetButtonGroup() {
        return this.presetButtonGroup;
    }

    public final void setPresetButtonGroup(@Nullable View view) {
        this.presetButtonGroup = view;
    }

    @Nullable
    public final DynamicSwitchButton getDynamicSwitchBtn() {
        return this.dynamicSwitchBtn;
    }

    public final void setDynamicSwitchBtn(@Nullable DynamicSwitchButton dynamicSwitchButton) {
        this.dynamicSwitchBtn = dynamicSwitchButton;
    }

    @Nullable
    public final DepthPresetDownloadButton getDepthPresetDownloadBtn() {
        return this.depthPresetDownloadBtn;
    }

    public final void setDepthPresetDownloadBtn(@Nullable DepthPresetDownloadButton depthPresetDownloadButton) {
        this.depthPresetDownloadBtn = depthPresetDownloadButton;
    }

    public final boolean getAllowToClickDynamicSwitchBtn() {
        return this.allowToClickDynamicSwitchBtn;
    }

    public final void setAllowToClickDynamicSwitchBtn(boolean z) {
        this.allowToClickDynamicSwitchBtn = z;
    }

    @NotNull
    public final WallpaperEditor getWallpaperEditor() {
        return this.wallpaperEditor;
    }

    public final void setWallpaperEditor(@NotNull WallpaperEditor wallpaperEditor) {
        Intrinsics.checkNotNullParameter(wallpaperEditor, "<set-?>");
        this.wallpaperEditor = wallpaperEditor;
    }

    public boolean getWallpaperHasChanged() {
        return this.wallpaperHasChanged;
    }

    public void setWallpaperHasChanged(boolean z) {
        this.wallpaperHasChanged = z;
    }

    public final boolean isDualClock() {
        return this.isDualClock;
    }

    public final void setDualClock(boolean z) {
        this.isDualClock = z;
    }

    public final boolean getInitFinish() {
        return this.initFinish;
    }

    public final void setInitFinish(boolean z) {
        this.initFinish = z;
    }

    @Nullable
    public final ColorModes getColorModes() {
        return this.colorModes;
    }

    public final void setColorModes(@Nullable ColorModes colorModes) {
        this.colorModes = colorModes;
    }

    public final boolean isStopped() {
        return this.isStopped;
    }

    public final void setStopped(boolean z) {
        this.isStopped = z;
    }

    @Nullable
    public final ColorPickHandler getColorPickHandler() {
        return this.colorPickHandler;
    }

    public final void setColorPickHandler(@Nullable ColorPickHandler colorPickHandler) {
        this.colorPickHandler = colorPickHandler;
    }

    @Nullable
    public final AutoColorPicker getAutoColorPicker() {
        return this.autoColorPicker;
    }

    public final void setAutoColorPicker(@Nullable AutoColorPicker autoColorPicker) {
        this.autoColorPicker = autoColorPicker;
    }

    @Nullable
    public final Consumer<Object> getNavigationCallback() {
        return this.navigationCallback;
    }

    public final void setNavigationCallback(@Nullable Consumer<Object> consumer) {
        this.navigationCallback = consumer;
    }

    @Nullable
    public final TemplateApplier.ApplyCallback getApplyTransition() {
        return this.applyTransition;
    }

    public final void setApplyTransition(@Nullable TemplateApplier.ApplyCallback applyCallback) {
        this.applyTransition = applyCallback;
    }

    @Nullable
    public final WallpaperFilterView getWallpaperFilterView() {
        return this.wallpaperFilterView;
    }

    public final void setWallpaperFilterView(@Nullable WallpaperFilterView wallpaperFilterView) {
        this.wallpaperFilterView = wallpaperFilterView;
    }

    @Nullable
    public final AutoBottomSheet getWallpaperFilterAutoBottomSheet() {
        return this.wallpaperFilterAutoBottomSheet;
    }

    public final void setWallpaperFilterAutoBottomSheet(@Nullable AutoBottomSheet autoBottomSheet) {
        this.wallpaperFilterAutoBottomSheet = autoBottomSheet;
    }

    public final int getWallpaperFilterBottomSheetHeight() {
        return this.wallpaperFilterBottomSheetHeight;
    }

    public final void setWallpaperFilterBottomSheetHeight(int i) {
        this.wallpaperFilterBottomSheetHeight = i;
    }

    public final boolean isAnimLayer() {
        return this.isAnimLayer;
    }

    public final void setAnimLayer(boolean z) {
        this.isAnimLayer = z;
    }

    public final boolean isCheckBtn() {
        return this.isCheckBtn;
    }

    public final void setCheckBtn(boolean z) {
        this.isCheckBtn = z;
    }

    public final boolean getHierarchyEnable() {
        return this.hierarchyEnable;
    }

    public final void setHierarchyEnable(boolean z) {
        this.hierarchyEnable = z;
    }

    public final boolean isDarkWallpaper() {
        return this.isDarkWallpaper;
    }

    public final void setDarkWallpaper(boolean z) {
        this.isDarkWallpaper = z;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnWallpaperDarkResultReadyListener() {
        return this.onWallpaperDarkResultReadyListener;
    }

    public final void setOnWallpaperDarkResultReadyListener(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onWallpaperDarkResultReadyListener = function1;
    }

    public final boolean getEnableOriginWallpaperPlaceholder() {
        return this.enableOriginWallpaperPlaceholder;
    }

    public final void setEnableOriginWallpaperPlaceholder(boolean z) {
        this.enableOriginWallpaperPlaceholder = z;
    }

    public final boolean isEditTransition() {
        return this.isEditTransition;
    }

    public final void setEditTransition(boolean z) {
        this.isEditTransition = z;
    }

    public final int getState() {
        return this.state;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public static final Unit checkRunnable$lambda$0(BaseTemplateView baseTemplateView) {
        IWallpaperLayer wallpaperLayer = baseTemplateView.getWallpaperLayer();
        if ((wallpaperLayer != null ? Intrinsics.areEqual(wallpaperLayer.getScaleable(), Boolean.FALSE) : false) || baseTemplateView.isGlassClockEffect()) {
            KgVisualCheckBox kgVisualCheckBox = baseTemplateView.filterBtn;
            if (kgVisualCheckBox == null) {
                return null;
            }
            kgVisualCheckBox.disable();
            return Unit.INSTANCE;
        }
        baseTemplateView.isCheckBtn = false;
        KgVisualCheckBox kgVisualCheckBox2 = baseTemplateView.filterBtn;
        if (kgVisualCheckBox2 == null) {
            return null;
        }
        kgVisualCheckBox2.setClickable(!baseTemplateView.isGalleryOpened);
        return Unit.INSTANCE;
    }

    public final boolean isGalleryOpened() {
        return this.isGalleryOpened;
    }

    public final boolean isTemplateSwitching$keyguardeditor_release() {
        return this.isTemplateSwitching;
    }

    public final boolean getPendingDismissAfterSwitch$keyguardeditor_release() {
        return this.pendingDismissAfterSwitch;
    }

    public final void setPendingDismissAfterSwitch$keyguardeditor_release(boolean z) {
        this.pendingDismissAfterSwitch = z;
    }

    public final boolean isWallpaperChanged() {
        return this.isWallpaperChanged;
    }

    public final void setWallpaperChanged(boolean z) {
        this.isWallpaperChanged = z;
    }

    public final boolean isPositionInfoChanged() {
        return this.isPositionInfoChanged;
    }

    public final boolean editable() {
        return this.editable;
    }

    public final void setEditable(boolean z) {
        this.editable = z;
    }

    public final boolean isEdited() {
        return edited;
    }

    public final boolean isWallpaperHasChanged() {
        return getWallpaperHasChanged();
    }

    public final boolean isEnterSecond() {
        return this.isEnterSecond;
    }

    public final void setEnterSecond(boolean z) {
        this.isEnterSecond = z;
    }

    public final boolean isChangedTimeMagic() {
        return this.isChangedTimeMagic;
    }

    public final void setChangedTimeMagic(boolean z) {
        this.isChangedTimeMagic = z;
    }

    public final boolean isEditHierarchy() {
        return this.isEditHierarchy;
    }

    public final void setEditHierarchy(boolean z) {
        this.isEditHierarchy = z;
    }

    public final boolean isCut() {
        IWallpaperLayer wallpaperLayer = getWallpaperLayer();
        if (wallpaperLayer != null) {
            return wallpaperLayer.isCut();
        }
        return false;
    }

    @Nullable
    public final Function0<Unit> getOnCancelDialogNegativeClick() {
        return this.onCancelDialogNegativeClick;
    }

    public final void setOnCancelDialogNegativeClick(@Nullable Function0<Unit> function0) {
        this.onCancelDialogNegativeClick = function0;
    }

    public final boolean getSuccessUpdateClockView() {
        return this.successUpdateClockView;
    }

    public final void setSuccessUpdateClockView(boolean z) {
        this.successUpdateClockView = z;
    }

    @Nullable
    public final View getMaskView() {
        return this.maskView;
    }

    public final void setMaskView(@Nullable View view) {
        this.maskView = view;
    }

    @NotNull
    public final FastPlayerManager getFastPlayerManager() {
        return this.fastPlayerManager;
    }

    public final void setFastPlayerManager(@NotNull FastPlayerManager fastPlayerManager) {
        Intrinsics.checkNotNullParameter(fastPlayerManager, "<set-?>");
        this.fastPlayerManager = fastPlayerManager;
    }

    public final int getFrom() {
        return this.from;
    }

    public final void setFrom(int i) {
        this.from = i;
    }

    @Nullable
    public final Boolean isPreset() {
        return this.isPreset;
    }

    public final void setPreset(@Nullable Boolean bool) {
        this.isPreset = bool;
    }

    @Nullable
    public final String getTrackId() {
        return this.trackId;
    }

    public final void setTrackId(@Nullable String str) {
        this.trackId = str;
    }

    @NotNull
    public final TemplateApi getTemplateApi() {
        return this.templateApi;
    }

    public final boolean isClockTemplateChanged() {
        return this.isClockTemplateChanged;
    }

    public final boolean getNeedResetBackground() {
        return this.needResetBackground;
    }

    public final void setNeedResetBackground(boolean z) {
        this.needResetBackground = z;
    }

    public final boolean getNeedRemoveBackground() {
        return this.needRemoveBackground;
    }

    public final void setNeedRemoveBackground(boolean z) {
        this.needRemoveBackground = z;
    }

    public final boolean getDepthVideoFirstFrameReady$keyguardeditor_release() {
        return this.depthVideoFirstFrameReady;
    }

    public final void setDepthVideoFirstFrameReady$keyguardeditor_release(boolean z) {
        this.depthVideoFirstFrameReady = z;
    }

    public final boolean getShouldSetColorSelectionToAuto() {
        return this.shouldSetColorSelectionToAuto;
    }

    public final void setShouldSetColorSelectionToAuto(boolean z) {
        this.shouldSetColorSelectionToAuto = z;
    }

    public static final void removeBackgroundRunnable$lambda$2(BaseTemplateView baseTemplateView) {
        IWallpaperLayer wallpaperLayer = baseTemplateView.getWallpaperLayer();
        Intrinsics.checkNotNull(wallpaperLayer, "null cannot be cast to non-null type com.miui.keyguard.editor.edit.wallpaper.CombinedWallpaperView");
        ((CombinedWallpaperView) wallpaperLayer).setBackgroundDrawable(null);
    }

    public final void setHistoryTemplate(boolean z) {
        this.isHistoryTemplate = z;
    }

    public final boolean isHistoryTemplate() {
        return this.isHistoryTemplate && !this.isWallpaperChanged;
    }

    public final void removeBackground(@Nullable Long l) {
        IWallpaperLayer wallpaperLayer = getWallpaperLayer();
        Intrinsics.checkNotNull(wallpaperLayer, "null cannot be cast to non-null type com.miui.keyguard.editor.edit.wallpaper.CombinedWallpaperView");
        CombinedWallpaperView combinedWallpaperView = (CombinedWallpaperView) wallpaperLayer;
        combinedWallpaperView.removeCallbacks(this.removeBackgroundRunnable);
        if (l == null) {
            combinedWallpaperView.post(this.removeBackgroundRunnable);
        } else {
            combinedWallpaperView.postDelayed(this.removeBackgroundRunnable, l.longValue());
        }
    }

    public final void loadGalleryOpenedIfNeed() {
        if (DeviceUtil.INSTANCE.isInternationalBuild()) {
            EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BuildersKt.launch(companion.getCoroutineScope(context), null, null, new BaseTemplateView$loadGalleryOpenedIfNeed$1(this, null));
        }
    }

    public final void initLoading() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        EditorLoadingView editorLoadingView = new EditorLoadingView(context, R.color.kg_black_100);
        editorLoadingView.setPivotY(getPivotY());
        editorLoadingView.setPivotX(getPivotX());
        float f = 1;
        editorLoadingView.setScaleX(f / getScaleX());
        editorLoadingView.setScaleY(f / getScaleY());
        ((ProgressBar) editorLoadingView.findViewById(R.id.kg_hierarchy_loading)).setIndeterminateTintList(ColorStateList.valueOf(-1));
        ((TextView) editorLoadingView.findViewById(R.id.kg_hierarchy_loading_text)).setText(editorLoadingView.getContext().getResources().getString(R.string.kg_settings_template_loading));
        addViewToTemplate$default(this, editorLoadingView, 0, 2, null);
        this.loadingView = editorLoadingView;
        this.fastPlayerManager.isFirstFrameReady(new Function0() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit initLoading$lambda$6;
                initLoading$lambda$6 = BaseTemplateView.initLoading$lambda$6(BaseTemplateView.this);
                return initLoading$lambda$6;
            }
        });
    }

    public static final Unit initLoading$lambda$6(BaseTemplateView baseTemplateView) {
        baseTemplateView.onTemplateReady(2);
        return Unit.INSTANCE;
    }

    public final void updateLoadingView() {
        EditorLoadingView editorLoadingView = this.loadingView;
        if (editorLoadingView != null) {
            editorLoadingView.setPivotY(getPivotY());
            editorLoadingView.setPivotX(getPivotX());
            float f = 1;
            editorLoadingView.setScaleX(f / getScaleX());
            editorLoadingView.setScaleY(f / getScaleY());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void allReady$default(BaseTemplateView baseTemplateView, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: allReady");
        }
        if ((i & 1) != 0) {
            function0 = null;
        }
        baseTemplateView.allReady(function0);
    }

    public final void allReady(@Nullable final Function0<Unit> function0) {
        EditorLoadingView editorLoadingView = this.loadingView;
        if (editorLoadingView != null) {
            editorLoadingView.hideLoading(new Function0() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit allReady$lambda$8;
                    allReady$lambda$8 = BaseTemplateView.allReady$lambda$8(BaseTemplateView.this, function0);
                    return allReady$lambda$8;
                }
            });
        }
    }

    public static final Unit allReady$lambda$8(BaseTemplateView baseTemplateView, Function0 function0) {
        baseTemplateView.removeView(baseTemplateView.loadingView);
        baseTemplateView.loadingView = null;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public final void showLoading() {
        EditorLoadingView editorLoadingView = this.loadingView;
        if (editorLoadingView != null) {
            editorLoadingView.showLoading();
        }
    }

    @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
    public void onTemplateReady(int i) {
        this.templateReadyIds.add(Integer.valueOf(i));
        CombineEditListener combineEditListener = this.combineEditListener;
        if (combineEditListener != null) {
            combineEditListener.onTemplateReady(i);
        }
        if (i == 1 || i == 2) {
            Function0 function0 = this.onceWallpaperReadyListener;
            if (function0 != null) {
                function0.invoke();
            }
            this.onceWallpaperReadyListener = null;
        }
    }

    public final void setSourceType(int i) {
        this.from = i;
    }

    public final void setPresetData(@Nullable Boolean bool) {
        this.isPreset = bool;
    }

    public final void setTemplateSource(long j) {
        Log.i("Keyguard-Editor-BaseTemplateView", "setTemplateSource: " + j);
        this.templateSource = j;
    }

    public final long getTemplateSource() {
        return this.templateSource;
    }

    @Nullable
    public final String getTemplateId() {
        TemplateConfig lockscreenInfo;
        ClockInfo clockInfo;
        CommonConfig commonConfig = this.templateConfig;
        if (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (clockInfo = lockscreenInfo.getClockInfo()) == null) {
            return null;
        }
        return clockInfo.getTemplateId();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.editable) {
            setPivotX((i * 1.0f) / 2.0f);
            setPivotY((i2 * 1.0f) / 2.0f);
        }
    }

    @Nullable
    public final CommonConfig templateConfig() {
        return this.templateConfig;
    }

    public final CommonConfig originTempConfig() {
        return this.originConfig;
    }

    public final void disableTouch() {
        this.editable = false;
    }

    public final void isCallingFromKeyguard(boolean z) {
        this.isCallingFromKeyguard = z;
    }

    public boolean isInThirdPartyWallpaperService() {
        TemplateConfig lockscreenInfo;
        CommonConfig commonConfig = this.templateConfig;
        return (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || !lockscreenInfo.isThirdPartyWallpaper() || getWallpaperHasChanged()) ? false : true;
    }

    @Nullable
    public WallpaperInfo getWallpaperInfo() {
        TemplateConfig lockscreenInfo;
        CommonConfig commonConfig = this.templateConfig;
        if (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null) {
            return null;
        }
        return lockscreenInfo.getWallpaperInfo();
    }

    public final boolean isCallingFromKeyguard() {
        return this.isCallingFromKeyguard;
    }

    public final void setEditModeChangedListener(@Nullable EditModeChangedListener editModeChangedListener) {
        this.editModeChangedListener = editModeChangedListener;
    }

    public final void setFollowSystemListener(@Nullable FollowSystemListener followSystemListener) {
        this.followSystemListener = followSystemListener;
    }

    public final void markIsAodDialogTemplate() {
        this.isAodDialogTemplate = true;
    }

    public final boolean lockPageFocus() {
        EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.editFragment);
        Intrinsics.checkNotNull(viewModel);
        return viewModel.getSelectTemplate() == 0;
    }

    @Nullable
    public final Matrix obtainGlassMatrix(@Nullable Matrix matrix, int i) {
        IWallpaperLayer wallpaperLayer;
        View wallpaperLayerView;
        if (matrix == null || !MagicType.INSTANCE.isGlassVertical(i) || (wallpaperLayer = getWallpaperLayer()) == null || (wallpaperLayerView = wallpaperLayer.wallpaperLayerView()) == null) {
            return matrix;
        }
        IWallpaperLayer wallpaperLayer2 = getWallpaperLayer();
        float glassInitScaleX = wallpaperLayer2 != null ? wallpaperLayer2.getGlassInitScaleX() : 1.0f;
        Log.d("Keyguard-Editor-BaseTemplateView", "obtainMatrix:current glass init scale x is " + glassInitScaleX);
        if (glassInitScaleX == TextStyleCategoryInfo.MAX_TEXTSIZE || glassInitScaleX == 1.0f) {
            return matrix;
        }
        Matrix matrix2 = new Matrix();
        matrix2.set(matrix);
        float f = 2;
        matrix2.postScale(1.0f / glassInitScaleX, 1.0f, (wallpaperLayerView.getWidth() * 1.0f) / f, (wallpaperLayerView.getHeight() * 1.0f) / f);
        return matrix2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.topButtonBar = (FrameLayout) getRootView().findViewById(R.id.kg_editor_button_bar);
        registerTimeUpdateBroadcast();
    }

    public final void waitTemplateInit() {
        CoroutineScope coroutineScope = EditFragmentViewModel.Companion.getCoroutineScope(this.editFragment);
        if (coroutineScope != null) {
            BuildersKt.launch(coroutineScope, Dispatchers.getDefault(), null, new BaseTemplateView$waitTemplateInit$1(this, null));
        }
    }

    @Override // com.miui.keyguard.editor.edit.wallpaper.WallpaperCallback
    public void checkNeedRemoveBackground() {
        IntWrapper followStatus;
        FollowSystemListener followSystemListener;
        if (this.needRemoveBackground) {
            this.needRemoveBackground = false;
            IWallpaperLayer wallpaperLayer = getWallpaperLayer();
            if (wallpaperLayer != null) {
                ((CombinedWallpaperView) wallpaperLayer).setBackgroundDrawable(null);
            }
            EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.editFragment);
            if (viewModel == null || (followStatus = viewModel.getFollowStatus()) == null || followStatus.getIntValue() != 2 || (followSystemListener = this.followSystemListener) == null) {
                return;
            }
            followSystemListener.trigger(4, null);
        }
    }

    public final void onWallpaperScaleChanged(boolean z) {
        if (DeviceUtil.INSTANCE.isLiteDevice()) {
            if (this instanceof HomeTemplateView) {
                ((HomeTemplateView) this).setBlurBtnOnScanle(z);
                return;
            }
            KgVisualCheckBox kgVisualCheckBox = this.filterBtn;
            if (kgVisualCheckBox != null) {
                kgVisualCheckBox.setScale(z);
            }
        }
    }

    @Override // com.miui.keyguard.editor.edit.wallpaper.WallpaperCallback
    public void onGestureWallpaperEnd(@Nullable Bitmap bitmap) {
        IWallpaperLayer wallpaperLayer = getWallpaperLayer();
        CombinedWallpaperView combinedWallpaperView = wallpaperLayer instanceof CombinedWallpaperView ? (CombinedWallpaperView) wallpaperLayer : null;
        GestureManager gestureManager = combinedWallpaperView != null ? combinedWallpaperView.getGestureManager() : null;
        boolean positionInfoHasChanged = gestureManager != null ? gestureManager.positionInfoHasChanged() : false;
        Log.i("Keyguard-Editor-BaseTemplateView", "onGestureWallpaperEnd: usePositionInfoChanged=" + positionInfoHasChanged);
        this.isPositionInfoChanged = true;
        if (positionInfoHasChanged) {
            if (gestureManager != null) {
                gestureManager.resetPositionInfoChanged();
            }
            markEdited();
            onPositionInfoChanged();
            refreshTransitionBackground(bitmap);
        }
        onWallpaperReady$default(this, bitmap, true, null, 4, null);
    }

    @Nullable
    public final Bitmap getTransitionBackground() {
        return this.transitionBackground;
    }

    public final void setTransitionBackground(@Nullable Bitmap bitmap) {
        this.transitionBackground = bitmap;
    }

    public final void refreshTransitionBackground(Bitmap bitmap) {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        this.transitionBackground = bitmap;
        Wallpaper.Companion companion = Wallpaper.Companion;
        CommonConfig commonConfig = this.templateConfig;
        if (companion.isLivePhotoResource((commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) ? null : Integer.valueOf(wallpaperInfo.getVideoType())) && this.editable && this.from == 1) {
            EditorActivityViewModel.Companion companion2 = EditorActivityViewModel.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CoroutineScope coroutineScope = companion2.getCoroutineScope(context);
            if (coroutineScope != null) {
                BuildersKt.launch(coroutineScope, null, null, new BaseTemplateView$refreshTransitionBackground$1(this, null));
            }
        }
    }

    @Override // com.miui.keyguard.editor.edit.wallpaper.WallpaperCallback
    public void onFirstBindWallpaper(@Nullable Bitmap bitmap) {
        Bitmap bitmap2 = BitmapTempStore.Companion.getInstance().getBitmap("wallpaper_for_pick_color");
        Log.i("Keyguard-Editor-BaseTemplateView", getFromWhereTag() + ": onFirstBindWallpaper: editable=" + this.editable + ", bitmap=" + (bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null) + " * " + (bitmap != null ? Integer.valueOf(bitmap.getHeight()) : null) + ", wallpaperForPickColor=" + (bitmap2 != null ? Integer.valueOf(bitmap2.getWidth()) : null) + " * " + (bitmap2 != null ? Integer.valueOf(bitmap2.getHeight()) : null));
        if (this.editable || this.isAodDialogTemplate || bitmap2 == null) {
            bitmap2 = bitmap;
        }
        refreshTransitionBackground(bitmap2);
        IWallpaperLayer wallpaperLayer = getWallpaperLayer();
        Intrinsics.checkNotNull(wallpaperLayer, "null cannot be cast to non-null type com.miui.keyguard.editor.edit.wallpaper.CombinedWallpaperView");
        CombinedWallpaperView combinedWallpaperView = (CombinedWallpaperView) wallpaperLayer;
        if (this.needResetBackground) {
            if (bitmap2 != null) {
                combinedWallpaperView.setBackgroundDrawable(new BitmapDrawable(getResources(), bitmap2));
            }
            this.needRemoveBackground = true;
            this.needResetBackground = false;
        }
        combinedWallpaperView.onFirstBindWallpaper();
        this.pickColorFirst.set(true);
        if (bitmap == null) {
            bitmap = bitmap2;
        }
        final Bitmap bitmapFinal = bitmap;
        final Bitmap bitmap2Final = bitmap2;
        Task.create(new Supplier() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda0
            @Override // java.util.function.Supplier
            public final Object get() {
                Bitmap onFirstBindWallpaper$lambda$13;
                onFirstBindWallpaper$lambda$13 = BaseTemplateView.onFirstBindWallpaper$lambda$13(BaseTemplateView.this, bitmap2Final);
                return onFirstBindWallpaper$lambda$13;
            }
        }).post(new Consumer() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                BaseTemplateView.onFirstBindWallpaper$lambda$14(BaseTemplateView.this, bitmapFinal, (Bitmap) obj);
            }
        });
    }

    public static final Bitmap onFirstBindWallpaper$lambda$13(BaseTemplateView baseTemplateView, Bitmap bitmap) {
        Object m1054constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            m1054constructorimpl = (baseTemplateView.getPickColorBitmap());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m1054constructorimpl = (ResultKt.createFailure(th));
        }
        Throwable m1056exceptionOrNullimpl = ((m1054constructorimpl) instanceof kotlin.Result.Failure ? ((kotlin.Result.Failure) (m1054constructorimpl)).exception : null);
        if (m1056exceptionOrNullimpl != null) {
            Log.w("Keyguard-Editor-BaseTemplateView", "onFirstBindWallpaper: getPickColorBitmap failed", m1056exceptionOrNullimpl);
        }
        if (((m1054constructorimpl) instanceof kotlin.Result.Failure)) {
            m1054constructorimpl = null;
        }
        Bitmap bitmap2 = (Bitmap) m1054constructorimpl;
        return bitmap2 == null ? bitmap : bitmap2;
    }

    public static final void onFirstBindWallpaper$lambda$14(BaseTemplateView baseTemplateView, Bitmap bitmap, Bitmap bitmap2) {
        try {
            baseTemplateView.onWallpaperReady(bitmap2, true, baseTemplateView.getWallpaperBitmapForDarkResult(bitmap, bitmap2));
        } finally {
            if (baseTemplateView.editable) {
                BitmapTempStore.Companion.getInstance().removeBitmap("wallpaper_for_pick_color");
            }
        }
    }

    public static /* synthetic */ void onWallpaperReady$default(BaseTemplateView baseTemplateView, Bitmap bitmap, boolean z, Bitmap bitmap2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onWallpaperReady");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            bitmap2 = bitmap;
        }
        baseTemplateView.onWallpaperReady(bitmap, z, bitmap2);
    }

    public final void onWallpaperReady(Bitmap bitmap, boolean z, Bitmap bitmap2) {
        Job launch$default;
        startPickColorFromWallpaper(bitmap, z, false, currentColorPickupRect());
        Job job = this.wallpaperDarkResultJob;
        if (job != null) {
            job.cancel(null);
        }
        EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        launch$default = BuildersKt.launch(companion.getCoroutineScope(context), null, null, new BaseTemplateView$onWallpaperReady$1(this, bitmap2, null));
        this.wallpaperDarkResultJob = launch$default;
        if (this.editable) {
            checkColorModesChanged(bitmap, true);
        }
    }

    @Nullable
    public Rect currentColorPickupRect() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            return baseClockView.currentColorPickupRect();
        }
        return null;
    }

    @Nullable
    public Bitmap getPickColorBitmap() {
        String r3 = null;
        Bitmap currentWallpaper;
        GestureManager gestureManager;
        TemplateConfig lockscreenInfo;
        ColorSpace colorSpace;
        if (!this.editable && !this.isAodDialogTemplate) {
            Bitmap bitmap = BitmapTempStore.Companion.getInstance().getBitmap("wallpaper_for_pick_color");
            Bitmap.Config config = bitmap != null ? bitmap.getConfig() : null;
            if (bitmap != null && (colorSpace = bitmap.getColorSpace()) != null) {
                r3 = colorSpace.getName();
            }
            Log.d("Keyguard-Editor-BaseTemplateView", "getPickColorBitmap: config=" + config + ", colorSpace=" + r3);
            return bitmap;
        }
        CommonConfig commonConfig = this.templateConfig;
        WallpaperInfo wallpaperInfo = (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null) ? null : lockscreenInfo.getWallpaperInfo();
        if (wallpaperInfo == null || (currentWallpaper = wallpaperInfo.getCurrentWallpaper()) == null) {
            Log.d("Keyguard-Editor-BaseTemplateView", "getPickColorBitmap: currentWallpaper is null");
            return null;
        }
        String resourceType = wallpaperInfo.getResourceType();
        if (Intrinsics.areEqual(resourceType, "image") || Intrinsics.areEqual(resourceType, "gallery")) {
            IWallpaperLayer wallpaperLayer = getWallpaperLayer();
            WallpaperPositionInfo position = wallpaperLayer != null ? wallpaperLayer.getPosition(currentWallpaper) : null;
            if (position == null) {
                int width = currentWallpaper.getWidth();
                int height = currentWallpaper.getHeight();
                ColorSpace colorSpace2 = currentWallpaper.getColorSpace();
                Log.d("Keyguard-Editor-BaseTemplateView", "getPickColorBitmap: positionInfo is null, wallpaper=" + width + AnimatedProperty.PROPERTY_NAME_X + height + ", colorSpace=" + (colorSpace2 != null ? colorSpace2.getName() : null));
                return null;
            }
            IWallpaperLayer wallpaperLayer2 = getWallpaperLayer();
            CombinedWallpaperView combinedWallpaperView = wallpaperLayer2 instanceof CombinedWallpaperView ? (CombinedWallpaperView) wallpaperLayer2 : null;
            if (combinedWallpaperView != null && (gestureManager = combinedWallpaperView.getGestureManager()) != null) {
                gestureManager.trackPositionInfoChanged(position);
            }
            Bitmap cropBitmap = BitmapUtil.INSTANCE.cropBitmap(currentWallpaper, (int) position.getLeft(), (int) position.getRight(), (int) position.getTop(), (int) position.getBottom());
            if (cropBitmap == null) {
                cropBitmap = currentWallpaper;
            }
            int width2 = currentWallpaper.getWidth();
            int height2 = currentWallpaper.getHeight();
            ColorSpace colorSpace3 = currentWallpaper.getColorSpace();
            r3 = colorSpace3 != null ? colorSpace3.getName() : null;
            Log.d("Keyguard-Editor-BaseTemplateView", "getPickColorBitmap: wallpaper=" + width2 + AnimatedProperty.PROPERTY_NAME_X + height2 + ", colorSpace=" + r3 + ", cropped=" + cropBitmap.getWidth() + AnimatedProperty.PROPERTY_NAME_X + cropBitmap.getHeight() + ", positionInfo=(" + position.getLeft() + ac.b + position.getTop() + ac.b + position.getRight() + ac.b + position.getBottom() + ")");
            return cropBitmap;
        }
        int width3 = currentWallpaper.getWidth();
        int height3 = currentWallpaper.getHeight();
        ColorSpace colorSpace4 = currentWallpaper.getColorSpace();
        Log.d("Keyguard-Editor-BaseTemplateView", "getPickColorBitmap: wallpaper=" + width3 + AnimatedProperty.PROPERTY_NAME_X + height3 + ", colorSpace=" + (colorSpace4 != null ? colorSpace4.getName() : null));
        return currentWallpaper;
    }

    @NotNull
    public Pair<Bitmap, Boolean> preProcessBitmapForPickColor(@NotNull Bitmap bitmap, boolean z) {
        Pair<Bitmap, Boolean> preProcessBitmapForPickColor;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        return (baseClockView == null || (preProcessBitmapForPickColor = baseClockView.preProcessBitmapForPickColor(bitmap, z)) == null) ? new Pair<>(null, Boolean.FALSE) : preProcessBitmapForPickColor;
    }

    public final void loadTemplate(CommonConfig commonConfig, boolean z) {
        WallpaperController companion;
        CommonConfig commonConfig2;
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        TemplateConfig lockscreenInfo2;
        WallpaperInfo wallpaperInfo2;
        TemplateConfig lockscreenInfo3;
        WallpaperInfo wallpaperInfo3;
        ExtraInfo extraInfo;
        TemplateConfig lockscreenInfo4;
        SignatureInfo signatureInfo;
        TemplateConfig lockscreenInfo5;
        WallpaperInfo wallpaperInfo4;
        TemplateConfig lockscreenInfo6;
        WallpaperInfo wallpaperInfo5;
        EditorApplicationProxy.Companion companion2 = EditorApplicationProxy.Companion;
        if (companion2.getEDITOR_DEBUG()) {
            Trace.beginSection("BaseTemplateView:loadTemplate");
        }
        Integer num = null;
        if (Intrinsics.areEqual(commonConfig, this.templateConfig)) {
            Bitmap currentWallpaper = (commonConfig == null || (lockscreenInfo6 = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo5 = lockscreenInfo6.getWallpaperInfo()) == null) ? null : wallpaperInfo5.getCurrentWallpaper();
            CommonConfig commonConfig3 = this.templateConfig;
            if (Intrinsics.areEqual(currentWallpaper, (commonConfig3 == null || (lockscreenInfo5 = commonConfig3.getLockscreenInfo()) == null || (wallpaperInfo4 = lockscreenInfo5.getWallpaperInfo()) == null) ? null : wallpaperInfo4.getCurrentWallpaper()) && !z) {
                Log.i("Keyguard-Editor-BaseTemplateView", "loadTemplate: templateConfig is same, return");
                return;
            }
        }
        if (this.loadingView == null) {
            removeAllViews();
        }
        this.templateConfig = commonConfig;
        EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.editFragment);
        if (viewModel != null) {
            viewModel.setTemplateConfig(commonConfig != null ? commonConfig.getLockscreenInfo() : null);
        }
        Log.i("Keyguard-Editor-BaseTemplateView", "loadTemplate: " + commonConfig);
        CommonConfig commonConfig4 = this.templateConfig;
        int i = 0;
        if (commonConfig4 != null && (lockscreenInfo4 = commonConfig4.getLockscreenInfo()) != null) {
            updateDisplayClockEffect();
            ClockInfo clockInfo = lockscreenInfo4.getClockInfo();
            if (clockInfo != null && Intrinsics.areEqual(FontFilterKt.getFILTER_SUPPORT_INFO().get(Integer.valueOf(clockInfo.getClockEffect())), Boolean.FALSE)) {
                if (clockInfo.getClockEffect() == 5) {
                    clockInfo.setClockEffect(1);
                } else {
                    clockInfo.setClockEffect(0);
                }
            }
            Map filter_support_info = FontFilterKt.getFILTER_SUPPORT_INFO();
            SignatureInfo signatureInfo2 = lockscreenInfo4.getSignatureInfo();
            if (Intrinsics.areEqual(filter_support_info.get(signatureInfo2 != null ? Integer.valueOf(signatureInfo2.getClockEffect()) : null), Boolean.FALSE) && (signatureInfo = lockscreenInfo4.getSignatureInfo()) != null) {
                signatureInfo.setClockEffect(0);
            }
        }
        if (!DeviceUtil.INSTANCE.isInternationalBuild()) {
            FashionGalleryHelper fashionGalleryHelper = FashionGalleryHelper.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CommonConfig commonConfig5 = this.templateConfig;
            if (commonConfig5 != null && (lockscreenInfo3 = commonConfig5.getLockscreenInfo()) != null && (wallpaperInfo3 = lockscreenInfo3.getWallpaperInfo()) != null && (extraInfo = wallpaperInfo3.getExtraInfo()) != null) {
                num = extraInfo.getLoopType();
            }
            setGalleryOpened(fashionGalleryHelper.isLoop(context, true, num));
        }
        WallpaperController.Companion companion3 = WallpaperController.Companion;
        WallpaperController companion4 = companion3.getInstance();
        if (this.isGalleryOpened || (getTemplateSource() == -1 && companion4 != null && companion4.needResetMagicType())) {
            CommonConfig commonConfig6 = this.templateConfig;
            if (commonConfig6 != null && (lockscreenInfo2 = commonConfig6.getLockscreenInfo()) != null && (wallpaperInfo2 = lockscreenInfo2.getWallpaperInfo()) != null) {
                i = wallpaperInfo2.getMagicType();
            }
            if (MagicType.INSTANCE.isShader(i) && (companion = companion3.getInstance()) != null && companion.isWallpaperSupportWaitImage() && (commonConfig2 = this.templateConfig) != null && (lockscreenInfo = commonConfig2.getLockscreenInfo()) != null && (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) != null) {
                wallpaperInfo.resetMagicType("gallery open when loadTemplate");
            }
        }
        if (companion2.getEDITOR_DEBUG()) {
            Trace.beginSection("BaseTemplateView:addLayers");
        }
        addLayers(commonConfig);
        CommonConfig commonConfig7 = this.templateConfig;
        if (commonConfig7 != null) {
            initTemplateBean(this.miuiClockView, commonConfig7.getLockscreenInfo());
        }
        if (companion2.getEDITOR_DEBUG()) {
            Trace.endSection();
        }
        if (this.editable) {
            this.colorPickHandler = createColorPickHandler();
            exitFullScreen(true);
        }
    }

    public void loadTemplate(@Nullable CommonConfig commonConfig) {
        loadTemplate(commonConfig, false);
    }

    public void loadOriginTempConfig(@Nullable CommonConfig commonConfig) {
        this.originConfig = commonConfig;
    }

    public static /* synthetic */ void addViewToTemplate$default(BaseTemplateView baseTemplateView, View view, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addViewToTemplate");
        }
        if ((i2 & 2) != 0) {
            i = -1;
        }
        baseTemplateView.addViewToTemplate(view, i);
    }

    public final void addViewToTemplate(@NotNull View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (i == -1 && this.loadingView != null) {
            i = RangesKt.coerceAtLeast(getChildCount() - 1, -1);
        }
        addView(view, i);
    }

    public void addLayers(@Nullable CommonConfig commonConfig) {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        HomeConfig homeInfo;
        HomeConfig homeInfo2;
        MultiTouchFrameLayout multiTouchFrameLayout;
        TemplateConfig lockscreenInfo2;
        TemplateConfig lockscreenInfo3;
        ClockInfo clockInfo;
        EditorApplicationProxy.Companion companion = EditorApplicationProxy.Companion;
        if (companion.getEDITOR_DEBUG()) {
            Trace.beginSection("BaseTemplateView:addLayers:createClockLayer");
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str = null;
        this.miuiClockView = createClockLayer(context, (commonConfig == null || (lockscreenInfo3 = commonConfig.getLockscreenInfo()) == null || (clockInfo = lockscreenInfo3.getClockInfo()) == null) ? null : clockInfo.getTemplateId(), this.editFragment);
        if (companion.getEDITOR_DEBUG()) {
            Trace.endSection();
            Trace.beginSection("BaseTemplateView:addLayers:createWallpaperLayer");
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        View createWallpaperLayer$default = createWallpaperLayer$default(this, context2, (commonConfig == null || (lockscreenInfo2 = commonConfig.getLockscreenInfo()) == null) ? null : lockscreenInfo2.getWallpaperInfo(), this.isAnimLayer, this.editFragment, null, 16, null);
        if (createWallpaperLayer$default != null) {
            addViewToTemplate$default(this, createWallpaperLayer$default, 0, 2, null);
        } else {
            createWallpaperLayer$default = null;
        }
        this.wallpaperLayer = createWallpaperLayer$default;
        IWallpaperLayer wallpaperLayer = getWallpaperLayer();
        if (wallpaperLayer != null) {
            wallpaperLayer.addGestureListener(this.wallpaperChangedListener);
        }
        CombinedWallpaperView combinedWallpaperView = (CombinedWallpaperView) getWallpaperLayer();
        if (combinedWallpaperView != null) {
            combinedWallpaperView.setOnceCombineEditListener(this);
        }
        if (companion.getEDITOR_DEBUG()) {
            Trace.endSection();
            Trace.beginSection("BaseTemplateView:addLayers:addClockLayer");
        }
        BaseClockView baseClockView = this.miuiClockView;
        if (baseClockView != null) {
            addViewToTemplate$default(this, baseClockView, 0, 2, null);
            if (this.editable && (multiTouchFrameLayout = (MultiTouchFrameLayout) baseClockView.getForeContentLayer()) != null) {
                View view = this.wallpaperLayer;
                CombinedWallpaperView combinedWallpaperView2 = view instanceof CombinedWallpaperView ? (CombinedWallpaperView) view : null;
                if (combinedWallpaperView2 != null) {
                    combinedWallpaperView2.setObserveTouchClickListener(multiTouchFrameLayout);
                }
            }
        }
        if (companion.getEDITOR_DEBUG()) {
            Trace.endSection();
            Trace.beginSection("BaseTemplateView:addLayers:createHierarchyLayer");
        }
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        View createHierarchyLayer = createHierarchyLayer(context3, commonConfig != null ? commonConfig.getLockscreenInfo() : null);
        if (createHierarchyLayer != null) {
            BaseClockView baseClockView2 = this.miuiClockView;
            if (baseClockView2 != null) {
                baseClockView2.addHierarchyLayer(createHierarchyLayer);
            }
        } else {
            createHierarchyLayer = null;
        }
        this.hierarchyLayer = createHierarchyLayer;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        View createDepthVideoForegroundLayer = createDepthVideoForegroundLayer(context4, commonConfig != null ? commonConfig.getLockscreenInfo() : null, this.isAnimLayer);
        if (createDepthVideoForegroundLayer != null) {
            BaseClockView baseClockView3 = this.miuiClockView;
            if (baseClockView3 != null) {
                baseClockView3.addDepthVideoForegroundLayer(createDepthVideoForegroundLayer);
            }
            VideoTextureView videoTextureView = createDepthVideoForegroundLayer instanceof VideoTextureView ? (VideoTextureView) createDepthVideoForegroundLayer : null;
            if (videoTextureView != null) {
                HierarchyImageView hierarchyImageView = (HierarchyImageView) getHierarchyLayer();
                videoTextureView.setAvoidController(hierarchyImageView != null ? hierarchyImageView.getAvoidController() : null);
            }
        } else {
            createDepthVideoForegroundLayer = null;
        }
        this.depthVideoForegroundLayer = createDepthVideoForegroundLayer;
        adapterWallpaperLayerSizeForFullAod();
        if (companion.getEDITOR_DEBUG()) {
            Trace.endSection();
            Trace.beginSection("BaseTemplateView:addLayers:createHomeWallpaperLayer");
        }
        if (getContext() instanceof DeviceScreenshotHelper.ScreenshotContext) {
            if (commonConfig != null && (homeInfo2 = commonConfig.getHomeInfo()) != null && homeInfo2.getFollowStatus() == 2) {
                WallpaperInfo wallpaperInfo2 = commonConfig.getLockscreenInfo().getWallpaperInfo();
                Integer valueOf = wallpaperInfo2 != null ? Integer.valueOf(wallpaperInfo2.getMagicType()) : null;
                WallpaperInfo wallpaperInfo3 = commonConfig.getHomeInfo().getWallpaperInfo();
                if (Intrinsics.areEqual(valueOf, wallpaperInfo3 != null ? Integer.valueOf(wallpaperInfo3.getMagicType()) : null)) {
                    CombineEditListener combineEditListener = this.combineEditListener;
                    if (combineEditListener != null) {
                        combineEditListener.onTemplateReady(1);
                    }
                }
            }
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            View createWallpaperLayer$default2 = createWallpaperLayer$default(this, context5, (commonConfig == null || (homeInfo = commonConfig.getHomeInfo()) == null) ? null : homeInfo.getWallpaperInfo(), this.isAnimLayer, this.editFragment, null, 16, null);
            if (createWallpaperLayer$default2 != null) {
                CombinedWallpaperView combinedWallpaperView3 = createWallpaperLayer$default2 instanceof CombinedWallpaperView ? (CombinedWallpaperView) createWallpaperLayer$default2 : null;
                if (combinedWallpaperView3 != null) {
                    combinedWallpaperView3.setOnceCombineEditListener(this);
                }
                addViewToTemplate$default(this, createWallpaperLayer$default2, 0, 2, null);
            } else {
                createWallpaperLayer$default2 = null;
            }
            this.homeWallpaperLayer = createWallpaperLayer$default2;
        }
        if (this.editable && this.from == 1) {
            CommonConfig commonConfig2 = this.templateConfig;
            if (commonConfig2 != null && (lockscreenInfo = commonConfig2.getLockscreenInfo()) != null && (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) != null) {
                str = wallpaperInfo.getResourceType();
            }
            if (TextUtils.equals(str, "video")) {
                this.needResetBackground = true;
            }
            this.state = 2;
            startForcePlayerWithDepthVideo("add layers");
        }
        if (companion.getEDITOR_DEBUG()) {
            Trace.endSection();
        }
    }

    public final void cacheBottomSheet(@NotNull AutoBottomSheet bottomSheet) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        this.customFontColorBottomSheet = bottomSheet;
    }

    public final void dismissAutoBottomSheetIfNeed() {
        AutoBottomSheet autoBottomSheet = this.wallpaperFilterAutoBottomSheet;
        if (autoBottomSheet == null || !autoBottomSheet.isShowing()) {
            return;
        }
        autoBottomSheet.dismiss();
    }

    public final void switchClockTemplate(@NotNull TemplateConfig desTemplateConfig) {
        CommonConfig commonConfig;
        TemplateConfig lockscreenInfo;
        ClockInfo clockInfo;
        CommonConfig commonConfig2;
        TemplateConfig lockscreenInfo2;
        ClockInfo clockInfo2;
        TemplateConfig lockscreenInfo3;
        ClockInfo clockInfo3;
        TemplateConfig lockscreenInfo4;
        ClockInfo clockInfo4;
        TemplateConfig lockscreenInfo5;
        ClockInfo clockInfo5;
        TemplateConfig lockscreenInfo6;
        ClockInfo clockInfo6;
        Intrinsics.checkNotNullParameter(desTemplateConfig, "desTemplateConfig");
        CommonConfig commonConfig3 = this.templateConfig;
        String templateId = (commonConfig3 == null || (lockscreenInfo6 = commonConfig3.getLockscreenInfo()) == null || (clockInfo6 = lockscreenInfo6.getClockInfo()) == null) ? null : clockInfo6.getTemplateId();
        final String templateId2 = desTemplateConfig.getClockInfo().getTemplateId();
        CommonConfig commonConfig4 = this.templateConfig;
        Integer valueOf = (commonConfig4 == null || (lockscreenInfo5 = commonConfig4.getLockscreenInfo()) == null || (clockInfo5 = lockscreenInfo5.getClockInfo()) == null) ? null : Integer.valueOf(clockInfo5.getStyle());
        int style = desTemplateConfig.getClockInfo().getStyle();
        CommonConfig commonConfig5 = this.templateConfig;
        Integer valueOf2 = (commonConfig5 == null || (lockscreenInfo4 = commonConfig5.getLockscreenInfo()) == null || (clockInfo4 = lockscreenInfo4.getClockInfo()) == null) ? null : Integer.valueOf(clockInfo4.getClassicLine1());
        Log.d("Keyguard-Editor-BaseTemplateView", "switchClockTemplate: " + templateId + "(style=" + valueOf + ") → " + templateId2 + "(style=" + style + "), cur.classicLine1=" + valueOf2 + ", des.classicLine1=" + desTemplateConfig.getClockInfo().getClassicLine1());
        CommonConfig commonConfig6 = this.templateConfig;
        boolean equals = TextUtils.equals(templateId2, (commonConfig6 == null || (lockscreenInfo3 = commonConfig6.getLockscreenInfo()) == null || (clockInfo3 = lockscreenInfo3.getClockInfo()) == null) ? null : clockInfo3.getTemplateId());
        boolean z = !TextUtils.equals(templateId, "classic_plus") ? (commonConfig = this.templateConfig) == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (clockInfo = lockscreenInfo.getClockInfo()) == null || desTemplateConfig.getClockInfo().getStyle() != clockInfo.getStyle() : (commonConfig2 = this.templateConfig) == null || (lockscreenInfo2 = commonConfig2.getLockscreenInfo()) == null || (clockInfo2 = lockscreenInfo2.getClockInfo()) == null || desTemplateConfig.getClockInfo().getClassicLine2() != clockInfo2.getClassicLine2();
        if (equals && z) {
            return;
        }
        this.isTemplateSwitching = true;
        this.pendingDismissAfterSwitch = false;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final BaseClockView createClockLayer = createClockLayer(context, templateId2, this.editFragment);
        if (createClockLayer != null) {
            createClockLayer.setVisibility(4);
            addViewToTemplate$default(this, createClockLayer, 0, 2, null);
            createClockLayer.addMiuiClockViewInitListener(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda28
                @Override // java.lang.Runnable
                public final void run() {
                    BaseTemplateView.switchClockTemplate$lambda$38$lambda$36(miuiClockView, BaseTemplateView.this, templateId2, createClockLayer);
                }
            });
            CommonConfig commonConfig7 = this.templateConfig;
            updateCurrentTemplateConfig(commonConfig7 != null ? commonConfig7.getLockscreenInfo() : null, desTemplateConfig, createClockLayer);
            CommonConfig commonConfig8 = this.templateConfig;
            if (commonConfig8 != null) {
                initTemplateBean(createClockLayer, commonConfig8.getLockscreenInfo());
            }
            startCheckDepthVideoAvoid();
            markClockTemplateChanged(true);
            return;
        }
        this.isTemplateSwitching = false;
        this.pendingDismissAfterSwitch = false;
    }

    public static final void switchClockTemplate$lambda$38$lambda$36(final BaseClockView baseClockView, final BaseTemplateView baseTemplateView, String str, BaseClockView baseClockView2) {
        IntWrapper hierarchyStatus;
        IntWrapper hierarchyStatus2;
        CommonConfig commonConfig;
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        IntWrapper hierarchyStatus3;
        IntWrapper hierarchyStatus4;
        IntWrapper hierarchyStatus5;
        FontFilterView clockFontFilterView;
        AutoBottomSheet autoBottomSheet;
        TemplateConfig lockscreenInfo2;
        WallpaperInfo wallpaperInfo2;
        TemplateConfig lockscreenInfo3;
        WallpaperInfo wallpaperInfo3;
        TemplateConfig lockscreenInfo4;
        WallpaperInfo wallpaperInfo4;
        IntWrapper wallpaperFilterId;
        TemplateChangeRecorder templateChangeRecorder;
        EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(baseClockView.getEditFragment());
        HierarchyImageView hierarchyImageView = (HierarchyImageView) baseTemplateView.getHierarchyLayer();
        if (hierarchyImageView != null) {
            HierarchyImageAvoidController avoidController = hierarchyImageView.getAvoidController();
            if (avoidController != null) {
                avoidController.resetAvoidRect(baseClockView.hierarchyAvoidRect());
            }
            BaseClockView baseClockView3 = baseTemplateView.miuiClockView;
            if (baseClockView3 != null) {
                baseClockView3.removeView(hierarchyImageView);
            }
            baseClockView2.addHierarchyLayer(hierarchyImageView);
        }
        Object m729getDepthVideoForegroundLayer = baseTemplateView.m729getDepthVideoForegroundLayer();
        if (m729getDepthVideoForegroundLayer != null) {
            View view = (View) m729getDepthVideoForegroundLayer;
            view.setVisibility(0);
            BaseClockView baseClockView4 = baseTemplateView.miuiClockView;
            if (baseClockView4 != null) {
                baseClockView4.removeView(view);
            }
            baseClockView2.addDepthVideoForegroundLayer(view);
        }
        if (Intrinsics.areEqual(str, "doodle")) {
            if (viewModel != null && (templateChangeRecorder = viewModel.getTemplateChangeRecorder()) != null) {
                templateChangeRecorder.clearAllRecord();
            }
            if (MagicType.INSTANCE.isShader((viewModel == null || (wallpaperFilterId = viewModel.getWallpaperFilterId()) == null) ? 0 : wallpaperFilterId.getIntValue()) && viewModel != null) {
                viewModel.updateWallpaperFilterIdSync(0, false);
            }
        }
        BaseClockView baseClockView5 = baseTemplateView.miuiClockView;
        boolean isPickPanelLifted = baseClockView5 != null ? baseClockView5.isPickPanelLifted() : false;
        BaseClockView baseClockView6 = baseTemplateView.miuiClockView;
        int pickLiftClickedViewId = baseClockView6 != null ? baseClockView6.getPickLiftClickedViewId() : 0;
        BaseClockView baseClockView7 = baseTemplateView.miuiClockView;
        if (baseClockView7 != null) {
            baseClockView7.setVisibility(8);
        }
        BaseClockView baseClockView8 = baseTemplateView.miuiClockView;
        if (baseClockView8 != null) {
            baseClockView8.resetSpecialBottomSheet(false);
        }
        BaseClockView baseClockView9 = baseTemplateView.miuiClockView;
        AutoBottomSheet[] autoBottomSheetList = baseClockView9 != null ? baseClockView9.getAutoBottomSheetList() : null;
        baseTemplateView.removeView(baseTemplateView.miuiClockView);
        BaseClockView baseClockView10 = baseTemplateView.miuiClockView;
        if (baseClockView10 != null) {
            baseClockView10.destroy();
        }
        baseTemplateView.miuiClockView = baseClockView2;
        baseTemplateView.autoColorPicker = baseClockView.createAutoColorPicker();
        MultiTouchFrameLayout multiTouchFrameLayout = (MultiTouchFrameLayout) baseClockView.getForeContentLayer();
        if (multiTouchFrameLayout != null) {
            View view2 = baseTemplateView.wallpaperLayer;
            CombinedWallpaperView combinedWallpaperView = view2 instanceof CombinedWallpaperView ? (CombinedWallpaperView) view2 : null;
            if (combinedWallpaperView != null) {
                combinedWallpaperView.setObserveTouchClickListener(multiTouchFrameLayout);
            }
        }
        baseTemplateView.colorPickHandler = baseClockView.createColorPickHandler();
        CommonConfig commonConfig2 = baseTemplateView.templateConfig;
        if (commonConfig2 != null && viewModel != null) {
            viewModel.reloadTemplateConfigForFontFilter(commonConfig2, false, false);
        }
        baseTemplateView.updateFilterButtonVisible();
        BaseClockView baseClockView11 = (BaseClockView) baseTemplateView.getClockLayer();
        if (baseClockView11 != null) {
            baseClockView11.refreshColorPickupRect();
        }
        Rect currentColorPickupRect = baseClockView.currentColorPickupRect();
        final Rect rect = currentColorPickupRect != null ? new Rect(currentColorPickupRect) : null;
        Task.create(new Supplier() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda33
            @Override // java.util.function.Supplier
            public final Object get() {
                Bitmap switchClockTemplate$lambda$38$lambda$36$lambda$34;
                switchClockTemplate$lambda$38$lambda$36$lambda$34 = BaseTemplateView.switchClockTemplate$lambda$38$lambda$36$lambda$34(baseClockView11, baseTemplateView);
                return switchClockTemplate$lambda$38$lambda$36$lambda$34;
            }
        }).post(new Consumer() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda34
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                baseTemplateView.startPickColorFromWallpaper((Bitmap) obj, true, false, rect);
            }
        });
        CommonConfig commonConfig3 = baseTemplateView.templateConfig;
        if (Intrinsics.areEqual((commonConfig3 == null || (lockscreenInfo4 = commonConfig3.getLockscreenInfo()) == null || (wallpaperInfo4 = lockscreenInfo4.getWallpaperInfo()) == null) ? null : wallpaperInfo4.getResourceType(), "video")) {
            if (!DeviceUtil.INSTANCE.isSupportHierarchyDevices() || !baseClockView2.supportHierarchy()) {
                KgVisualCheckBox kgVisualCheckBox = baseTemplateView.hierarchyBtn;
                if (kgVisualCheckBox != null) {
                    kgVisualCheckBox.setVisibility(8);
                }
                MagicType magicType = MagicType.INSTANCE;
                CommonConfig commonConfig4 = baseTemplateView.templateConfig;
                if (magicType.isDepthVideo((commonConfig4 == null || (lockscreenInfo2 = commonConfig4.getLockscreenInfo()) == null || (wallpaperInfo2 = lockscreenInfo2.getWallpaperInfo()) == null) ? null : Integer.valueOf(wallpaperInfo2.getMagicType()))) {
                    baseTemplateView.onEdited(35, null);
                    baseTemplateView.updateHierarchyButton(6);
                }
            } else {
                KgVisualCheckBox kgVisualCheckBox2 = baseTemplateView.hierarchyBtn;
                if (kgVisualCheckBox2 != null) {
                    kgVisualCheckBox2.setVisibility(0);
                }
                CommonConfig commonConfig5 = baseTemplateView.templateConfig;
                if (commonConfig5 != null && (lockscreenInfo3 = commonConfig5.getLockscreenInfo()) != null && (wallpaperInfo3 = lockscreenInfo3.getWallpaperInfo()) != null && wallpaperInfo3.isDepthVideo()) {
                    baseTemplateView.onEdited(36, null);
                    baseTemplateView.updateHierarchyButton(5);
                }
            }
        } else if (!DeviceUtil.INSTANCE.isSupportHierarchyDevices() || !baseClockView2.supportHierarchy()) {
            KgVisualCheckBox kgVisualCheckBox3 = baseTemplateView.hierarchyBtn;
            if (kgVisualCheckBox3 != null) {
                kgVisualCheckBox3.setVisibility(8);
            }
            if ((viewModel != null && (hierarchyStatus2 = viewModel.getHierarchyStatus()) != null && hierarchyStatus2.getIntValue() == 1) || (viewModel != null && (hierarchyStatus = viewModel.getHierarchyStatus()) != null && hierarchyStatus.getIntValue() == 3)) {
                viewModel.updateHierarchyStatus(2, false, true, false);
            }
        } else {
            KgVisualCheckBox kgVisualCheckBox4 = baseTemplateView.hierarchyBtn;
            if (kgVisualCheckBox4 != null) {
                kgVisualCheckBox4.setVisibility(0);
            }
            if ((viewModel == null || (hierarchyStatus5 = viewModel.getHierarchyStatus()) == null || hierarchyStatus5.getIntValue() != 0) && (commonConfig = baseTemplateView.templateConfig) != null && (lockscreenInfo = commonConfig.getLockscreenInfo()) != null && (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) != null && wallpaperInfo.getSupportSubject() && ((viewModel != null && (hierarchyStatus4 = viewModel.getHierarchyStatus()) != null && hierarchyStatus4.getIntValue() == 2) || (viewModel != null && (hierarchyStatus3 = viewModel.getHierarchyStatus()) != null && hierarchyStatus3.getIntValue() == 4))) {
                viewModel.updateHierarchyStatus(1, false, true, false);
            }
        }
        EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
        Context context = baseClockView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BuildersKt.launch(companion.getCoroutineScope(context), null, null, new BaseTemplateView$switchClockTemplate$1$1$7(baseClockView2, baseTemplateView, null));
        BaseClockView baseClockView12 = baseTemplateView.miuiClockView;
        if (baseClockView12 != null) {
            baseClockView12.updateBottomSheet(autoBottomSheetList);
        }
        boolean z = (autoBottomSheetList == null || (autoBottomSheet = (AutoBottomSheet) ArraysKt.firstOrNull(autoBottomSheetList)) == null || !autoBottomSheet.isShowing()) ? false : true;
        if (isPickPanelLifted || z) {
            if (pickLiftClickedViewId == 0) {
                pickLiftClickedViewId = R.id.kg_time_area_frame;
            }
            baseClockView2.restorePickPanelLift(pickLiftClickedViewId);
        }
        baseTemplateView.isTemplateSwitching = false;
        if (baseTemplateView.pendingDismissAfterSwitch) {
            baseTemplateView.pendingDismissAfterSwitch = false;
            Log.d("Keyguard-Editor-BaseTemplateView", "switchClockTemplate: executing deferred dismiss");
            BaseClockView baseClockView13 = (BaseClockView) baseTemplateView.getClockLayer();
            if (baseClockView13 != null && (clockFontFilterView = baseClockView13.getClockFontFilterView()) != null) {
                clockFontFilterView.reset();
            }
            baseClockView.clearSelectState();
            baseClockView.onDismissBottomSheet();
        }
    }

    public static final Bitmap switchClockTemplate$lambda$38$lambda$36$lambda$34(BaseClockView baseClockView, BaseTemplateView baseTemplateView) {
        Object m1054constructorimpl;
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        try {
            Result.Companion companion = Result.Companion;
            m1054constructorimpl = (baseTemplateView.getPickColorBitmap());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m1054constructorimpl = (ResultKt.createFailure(th));
        }
        Throwable m1056exceptionOrNullimpl = ((m1054constructorimpl) instanceof kotlin.Result.Failure ? ((kotlin.Result.Failure) (m1054constructorimpl)).exception : null);
        if (m1056exceptionOrNullimpl != null) {
            Log.w("Keyguard-Editor-BaseTemplateView", "switchClockTemplate: getPickColorBitmap failed", m1056exceptionOrNullimpl);
        }
        if (((m1054constructorimpl) instanceof kotlin.Result.Failure)) {
            m1054constructorimpl = null;
        }
        Bitmap bitmap = (Bitmap) m1054constructorimpl;
        if (bitmap != null) {
            return bitmap;
        }
        CommonConfig commonConfig = baseTemplateView.templateConfig;
        if (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) {
            return null;
        }
        return wallpaperInfo.getCurrentWallpaper();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0242, code lost:
    
        if (r1 == null) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0244, code lost:
    
        r1.setClassicLine1(r16.getClockInfo().getClassicLine1());
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x024f, code lost:
    
        if (r15 == null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0251, code lost:
    
        r1 = r15.getClockInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0255, code lost:
    
        if (r1 == null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0257, code lost:
    
        r1.setClassicLine2(r16.getClockInfo().getClassicLine2());
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0262, code lost:
    
        if (r15 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0264, code lost:
    
        r1 = r15.getClockInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0268, code lost:
    
        if (r1 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x026a, code lost:
    
        r1.setClassicLine3(r16.getClockInfo().getClassicLine3());
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0275, code lost:
    
        if (r15 == null) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0277, code lost:
    
        r1 = r15.getClockInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x027b, code lost:
    
        if (r1 == null) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x027d, code lost:
    
        r1.setClassicLine4(r16.getClockInfo().getClassicLine4());
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0288, code lost:
    
        if (r15 == null) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x028a, code lost:
    
        r1 = r15.getClockInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x028e, code lost:
    
        if (r1 == null) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0290, code lost:
    
        r1.setClassicLine5(r16.getClockInfo().getClassicLine5());
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x029b, code lost:
    
        if (r15 == null) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x029d, code lost:
    
        r1 = r15.getClockInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02a1, code lost:
    
        if (r1 == null) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02a3, code lost:
    
        r1.setClockWeight(r16.getClockInfo().getClockWeight());
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02ae, code lost:
    
        if (r15 == null) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02b0, code lost:
    
        r1 = r15.getClockInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02b4, code lost:
    
        if (r1 == null) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02b6, code lost:
    
        if (r4 != null) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02b8, code lost:
    
        r4 = r16.getClockInfo().getClassicSignature();
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02c0, code lost:
    
        if (r4 != null) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02c2, code lost:
    
        r4 = r15.getClockInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02c6, code lost:
    
        if (r4 == null) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02c8, code lost:
    
        r2 = r4.getClassicSignature();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02cc, code lost:
    
        if (r2 != null) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02ce, code lost:
    
        r4 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02d0, code lost:
    
        r4 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02d1, code lost:
    
        r1.setClassicSignature(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x022e, code lost:
    
        if (r3.equals("classic_plus") == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0238, code lost:
    
        if (r3.equals("classic_max") == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02db, code lost:
    
        if (r3.equals("magazine_b") == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02e7, code lost:
    
        r1 = r16.getSignatureInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02eb, code lost:
    
        if (r1 == null) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02ed, code lost:
    
        if (r15 == null) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02ef, code lost:
    
        r15.setSignatureInfo(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02e4, code lost:
    
        if (r3.equals("magazine_a") == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r3.equals("pad_exclusive_c") == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0064, code lost:
    
        if (r15 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0066, code lost:
    
        r1 = r15.getClockInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        if (r1 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
    
        r1.setSignatureLine1(r16.getClockInfo().getSignatureLine1());
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
    
        if (r15 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
    
        r1 = r15.getClockInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
    
        if (r1 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        r1.setSignatureLine2(r16.getClockInfo().getSignatureLine2());
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008a, code lost:
    
        if (r15 == null) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008c, code lost:
    
        r1 = r15.getClockInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0090, code lost:
    
        if (r1 == null) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0092, code lost:
    
        r1.setSignatureLine3(r16.getClockInfo().getSignatureLine3());
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
    
        if (r3.equals("pad_exclusive_b") == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0060, code lost:
    
        if (r3.equals("pad_exclusive_a") == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0224, code lost:
    
        if (r3.equals("classic") == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x023c, code lost:
    
        if (r15 == null) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x023e, code lost:
    
        r1 = r15.getClockInfo();
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateCurrentTemplateConfig(TemplateConfig templateConfig, TemplateConfig templateConfig2, BaseClockView baseClockView) {
        ClockInfo clockInfo;
        ClockInfo clockInfo2;
        DoodleInfo doodle;
        ClockInfo clockInfo3;
        float timeWidth;
        float timeHeight;
        float clockTopRatio;
        float clockBottomRatio;
        int clockDepthType;
        boolean isDoubleRow;
        boolean isColonShow;
        TemplateConfig lockscreenInfo;
        ClockInfo clockInfo4;
        CommonConfig commonConfig = this.templateConfig;
        ClockBean clockBean = null;
        String str = null;
        String templateId = (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (clockInfo4 = lockscreenInfo.getClockInfo()) == null) ? null : clockInfo4.getTemplateId();
        String templateId2 = templateConfig2.getClockInfo().getTemplateId();
        BaseClockView baseClockView2 = (BaseClockView) getClockLayer();
        Float valueOf = baseClockView2 != null ? Float.valueOf(baseClockView2.getLastStyleGlassTransparency()) : null;
        String lastStyleClassicSignature = baseClockView2 != null ? baseClockView2.getLastStyleClassicSignature() : null;
        switch (templateId2.hashCode()) {
            case -1326135015:
                if (templateId2.equals("doodle")) {
                    if ((templateConfig != null ? templateConfig.getDoodle() : null) == null && (doodle = templateConfig2.getDoodle()) != null && templateConfig != null) {
                        templateConfig.setDoodle(doodle);
                        break;
                    }
                }
                break;
            case -567074186:
                break;
            case -567074185:
                break;
            case -138709961:
                break;
            case -4941529:
                break;
            case 853620882:
                break;
            case 1250520234:
                if (templateId2.equals("all_in_one")) {
                    ClockInfo clockInfo5 = templateConfig2.getClockInfo();
                    boolean z = clockInfo5.getTimeWidth() == TextStyleCategoryInfo.MAX_TEXTSIZE && clockInfo5.getTimeHeight() == TextStyleCategoryInfo.MAX_TEXTSIZE;
                    if (z) {
                        AllInOneClockMigration allInOneClockMigration = AllInOneClockMigration.INSTANCE;
                        int style = clockInfo5.getStyle();
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        clockBean = allInOneClockMigration.getDefaultAllInOneParams(style, context);
                    }
                    if (templateConfig != null && (clockInfo3 = templateConfig.getClockInfo()) != null) {
                        if (z) {
                            Intrinsics.checkNotNull(clockBean);
                            timeWidth = clockBean.getTimeWidth();
                        } else {
                            timeWidth = clockInfo5.getTimeWidth();
                        }
                        clockInfo3.setTimeWidth(timeWidth);
                        if (z) {
                            Intrinsics.checkNotNull(clockBean);
                            timeHeight = clockBean.getTimeHeight();
                        } else {
                            timeHeight = clockInfo5.getTimeHeight();
                        }
                        clockInfo3.setTimeHeight(timeHeight);
                        if (z) {
                            Intrinsics.checkNotNull(clockBean);
                            clockTopRatio = clockBean.getClockTopRatio();
                        } else {
                            clockTopRatio = clockInfo5.getClockTopRatio();
                        }
                        clockInfo3.setClockTopRatio(clockTopRatio);
                        if (z) {
                            Intrinsics.checkNotNull(clockBean);
                            clockBottomRatio = clockBean.getClockBottomRatio();
                        } else {
                            clockBottomRatio = clockInfo5.getClockBottomRatio();
                        }
                        clockInfo3.setClockBottomRatio(clockBottomRatio);
                        if (z) {
                            Intrinsics.checkNotNull(clockBean);
                            clockDepthType = AllInOneClockStyle.toRegionInt(clockBean.getClockDepthType());
                        } else {
                            clockDepthType = clockInfo5.getClockDepthType();
                        }
                        clockInfo3.setClockDepthType(clockDepthType);
                        if (z) {
                            Intrinsics.checkNotNull(clockBean);
                            isDoubleRow = clockBean.isDoubleRow();
                        } else {
                            isDoubleRow = clockInfo5.isDoubleRow();
                        }
                        clockInfo3.setDoubleRow(isDoubleRow);
                        if (z) {
                            Intrinsics.checkNotNull(clockBean);
                            isColonShow = clockBean.isColonShow();
                        } else {
                            isColonShow = clockInfo5.isColonShow();
                        }
                        clockInfo3.setColonShow(isColonShow);
                        if (Intrinsics.areEqual(templateId, "all_in_one")) {
                            clockInfo3.setGlassTransparency(valueOf != null ? valueOf.floatValue() : clockInfo5.getGlassTransparency());
                            if (lastStyleClassicSignature == null && (lastStyleClassicSignature = clockInfo5.getClassicSignature()) == null) {
                                lastStyleClassicSignature = "";
                            }
                            clockInfo3.setClassicSignature(lastStyleClassicSignature);
                        } else {
                            clockInfo3.setGlassTransparency(clockInfo5.getGlassTransparency());
                            if (Intrinsics.areEqual(templateId, "classic")) {
                                if (lastStyleClassicSignature == null && (lastStyleClassicSignature = clockInfo5.getClassicSignature()) == null) {
                                    lastStyleClassicSignature = "";
                                }
                                clockInfo3.setClassicSignature(lastStyleClassicSignature);
                            } else {
                                String classicSignature = clockInfo5.getClassicSignature();
                                clockInfo3.setClassicSignature(classicSignature != null ? classicSignature : "");
                            }
                        }
                        clockInfo3.setFontStyle(clockInfo5.getFontStyle());
                        clockInfo3.setHollowStyle(clockInfo5.getHollowStyle());
                        clockInfo3.setClockWeight(clockInfo5.getClockWeight());
                        int classicLine1 = clockInfo3.getClassicLine1();
                        clockInfo3.setClassicLine1(clockInfo5.getClassicLine1());
                        clockInfo3.setClassicLine2(clockInfo5.getClassicLine2());
                        clockInfo3.setClassicLine3(clockInfo5.getClassicLine3());
                        clockInfo3.setClassicLine4(clockInfo5.getClassicLine4());
                        clockInfo3.setClassicLine5(clockInfo5.getClassicLine5());
                        Log.d("Keyguard-Editor-BaseTemplateView", "updateCurrentTemplateConfig: AllInOne classicLine1: " + classicLine1 + " → " + clockInfo3.getClassicLine1() + " (src=" + clockInfo5.getClassicLine1() + "), currentTemplateId=" + templateId + ", desStyle=" + clockInfo5.getStyle());
                        break;
                    }
                }
                break;
            case 1286956372:
                break;
            case 1286956373:
                break;
            case 1286956374:
                break;
        }
        syncClockEffectConfig(templateConfig, templateConfig2, baseClockView);
        if (templateConfig != null) {
            templateConfig.setTemplateName(templateConfig2.getTemplateName());
        }
        if (templateConfig != null && (clockInfo2 = templateConfig.getClockInfo()) != null) {
            clockInfo2.setTemplateId(templateId2);
        }
        if (templateConfig == null || (clockInfo = templateConfig.getClockInfo()) == null) {
            return;
        }
        clockInfo.setStyle(templateConfig2.getClockInfo().getStyle());
    }

    public final void syncClockEffectConfig(TemplateConfig templateConfig, TemplateConfig templateConfig2, BaseClockView baseClockView) {
        DoodleInfo doodle;
        SignatureInfo signatureInfo;
        ClockInfo clockInfo;
        ClockInfo clockInfo2;
        String templateId = (templateConfig == null || (clockInfo2 = templateConfig.getClockInfo()) == null) ? null : clockInfo2.getTemplateId();
        String templateId2 = templateConfig2.getClockInfo().getTemplateId();
        EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.editFragment);
        if (viewModel != null) {
            FontFilterData primaryFontFilter = viewModel.getPrimaryFontFilter();
            FontFilterData secondaryFontFilter = viewModel.getSecondaryFontFilter();
            Log.i("Keyguard-Editor-BaseTemplateView", "syncClockEffectConfig: primaryFilterData=" + primaryFontFilter + ", secondaryFilterData=" + secondaryFontFilter);
            int filterId = primaryFontFilter.getFilterId();
            int color = primaryFontFilter.getColor();
            int colorId = primaryFontFilter.getColorId();
            int color2 = secondaryFontFilter.getColor();
            int colorId2 = secondaryFontFilter.getColorId();
            ClockInfo clockInfo3 = templateConfig != null ? templateConfig.getClockInfo() : null;
            boolean z = clockInfo3 != null && clockInfo3.getUserModifiedPrimaryColor();
            boolean z2 = clockInfo3 != null && clockInfo3.getUserModifiedSecondaryColor();
            if (!z) {
                colorId = 0;
            }
            if (Intrinsics.areEqual(templateId2, "doodle")) {
                if (!z2 || colorId2 == 0) {
                    color2 = getContext().getColor(R.color.kg_editor_template_default_background_color_doodle);
                    colorId2 = 13;
                }
            } else if (!z2) {
                colorId2 = 0;
            }
            if (Intrinsics.areEqual(templateId2, "doodle")) {
                filterId = 0;
            } else if (4 == filterId && !baseClockView.supportGradientBlur()) {
                filterId = 1;
            }
            if (templateConfig != null && (clockInfo = templateConfig.getClockInfo()) != null) {
                clockInfo.setClockEffect(filterId);
                clockInfo.setPrimaryColor(color);
                clockInfo.setPrimaryFontColorPanelId(colorId);
                clockInfo.setAutoPrimaryColor(colorId == 0);
                clockInfo.setSecondaryColor(color2);
                clockInfo.setSecondaryFontColorPanelId(colorId2);
                clockInfo.setAutoSecondaryColor(colorId2 == 0);
            }
            if (templateConfig != null && (signatureInfo = templateConfig.getSignatureInfo()) != null) {
                signatureInfo.setClockEffect(filterId);
                signatureInfo.setPrimaryColor(color2);
                signatureInfo.setPrimaryFontColorPanelId(colorId2);
                signatureInfo.setAutoPrimaryColor(colorId2 == 0);
                signatureInfo.setBlendColor(color2);
            }
            if (templateConfig != null && (doodle = templateConfig.getDoodle()) != null) {
                doodle.setSolidColor(color2);
                doodle.setPrimaryFontColorPanelId(colorId2);
                doodle.setAutoSolidColor(false);
            }
        }
        Log.d("Keyguard-Editor-BaseTemplateView", "syncClockEffectConfig: lastTemplateId=" + templateId + ", desTemplateId=" + templateId2 + " curTemplateConfig=" + templateConfig);
    }

    public final void takeVideoDepthScreenshot() {
        IWallpaperLayer m729getDepthVideoForegroundLayer;
        Surface videoSurface;
        IWallpaperLayer wallpaperLayer;
        Surface videoSurface2;
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        MagicType magicType = MagicType.INSTANCE;
        CommonConfig commonConfig = this.templateConfig;
        if (!magicType.isDepthVideo((commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) ? null : Integer.valueOf(wallpaperInfo.getMagicType())) || (m729getDepthVideoForegroundLayer = m729getDepthVideoForegroundLayer()) == null || (videoSurface = m729getDepthVideoForegroundLayer.getVideoSurface()) == null || (wallpaperLayer = getWallpaperLayer()) == null || (videoSurface2 = wallpaperLayer.getVideoSurface()) == null) {
            return;
        }
        if (this.worker == null) {
            HandlerThread handlerThread = new HandlerThread("takeVideoDepthScreenshot");
            this.worker = handlerThread;
            Intrinsics.checkNotNull(handlerThread);
            handlerThread.start();
        }
        final HandlerThread handlerThread2 = this.worker;
        if (handlerThread2 != null) {
            Handler handler = new Handler(handlerThread2.getLooper());
            final CountDownLatch countDownLatch = new CountDownLatch(3);
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = System.currentTimeMillis();
            int width = this.wallpaperLayer != null ? (int) (this.wallpaperLayer.getWidth() * 1.0f) : 0;
            int height = this.wallpaperLayer != null ? (int) (this.wallpaperLayer.getHeight() * 1.0f) : 0;
            BitmapCreator bitmapCreator = BitmapCreator.INSTANCE;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            final Bitmap createBitmap$default = bitmapCreator.createBitmap(width, height, config, false, false);
            this.fastPlayerManager.isFirstFrameReady(new Function0() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit takeVideoDepthScreenshot$lambda$50$lambda$47;
                    takeVideoDepthScreenshot$lambda$50$lambda$47 = BaseTemplateView.takeVideoDepthScreenshot$lambda$50$lambda$47(countDownLatch);
                    return takeVideoDepthScreenshot$lambda$50$lambda$47;
                }
            });
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (!awaitQuietly(countDownLatch, 600L, timeUnit)) {
                Log.w("Keyguard-Editor-BaseTemplateView", "Timeout waiting for first frame");
            }
            this.fastPlayerManager.pauseFastPlayer();
            PixelCopy.request(videoSurface2, createBitmap$default, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda13
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i) {
                    BaseTemplateView.takeVideoDepthScreenshot$lambda$50$lambda$48(longRef, createBitmap$default, BaseTemplateView.this, handlerThread2, countDownLatch, i);
                }
            }, handler);
            final Bitmap createBitmap$default2 = bitmapCreator.createBitmap(width, height, config, false, false);
            PixelCopy.request(videoSurface, createBitmap$default2, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda14
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i) {
                    BaseTemplateView.takeVideoDepthScreenshot$lambda$50$lambda$49(longRef, createBitmap$default2, BaseTemplateView.this, handlerThread2, countDownLatch, i);
                }
            }, handler);
            awaitQuietly(countDownLatch, 500L, timeUnit);
            this.fastPlayerManager.startFastPlayer();
            Log.d("Keyguard-Editor-BaseTemplateView", "bitmap consume time is " + (System.currentTimeMillis() - longRef.element));
        }
    }

    public static final Unit takeVideoDepthScreenshot$lambda$50$lambda$47(CountDownLatch countDownLatch) {
        countDownLatch.countDown();
        Log.d("Keyguard-Editor-BaseTemplateView", "first frame ready");
        return Unit.INSTANCE;
    }

    public static final void takeVideoDepthScreenshot$lambda$50$lambda$48(Ref.LongRef longRef, Bitmap bitmap, BaseTemplateView baseTemplateView, HandlerThread handlerThread, CountDownLatch countDownLatch, int i) {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        if (i == 0) {
            Log.d("Keyguard-Editor-BaseTemplateView", "background bitmap consume time is " + (System.currentTimeMillis() - longRef.element) + ", bitmap is " + bitmap.getByteCount());
            CommonConfig commonConfig = baseTemplateView.templateConfig;
            if (commonConfig != null && (lockscreenInfo = commonConfig.getLockscreenInfo()) != null && (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) != null) {
                wallpaperInfo.setVideoWallpaperBitmap(bitmap);
            }
            if (handlerThread.isAlive()) {
                countDownLatch.countDown();
            }
        }
    }

    public static final void takeVideoDepthScreenshot$lambda$50$lambda$49(Ref.LongRef longRef, Bitmap bitmap, BaseTemplateView baseTemplateView, HandlerThread handlerThread, CountDownLatch countDownLatch, int i) {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        if (i == 0) {
            Log.d("Keyguard-Editor-BaseTemplateView", "foreground bitmap consume time is " + (System.currentTimeMillis() - longRef.element) + ", bitmap is " + bitmap.getByteCount());
            CommonConfig commonConfig = baseTemplateView.templateConfig;
            if (commonConfig != null && (lockscreenInfo = commonConfig.getLockscreenInfo()) != null && (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) != null) {
                wallpaperInfo.setVideoSubjectBitmap(bitmap);
            }
            if (handlerThread.isAlive()) {
                countDownLatch.countDown();
            }
        }
    }

    public final void setForegroundVisibleWithDepthVideo() {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        CommonConfig commonConfig = this.templateConfig;
        if (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null || !TextUtils.equals(wallpaperInfo.getResourceType(), "video")) {
            return;
        }
        boolean isDepthVideo = MagicType.INSTANCE.isDepthVideo(Integer.valueOf(wallpaperInfo.getMagicType()));
        if (isDepthVideo && !this.depthVideoFirstFrameReady) {
            this.fastPlayerManager.setOpenGLSurfaceVisible(true);
            return;
        }
        View view = this.depthVideoForegroundLayer;
        if (view != null) {
            view.setVisibility(isDepthVideo ? 0 : 8);
        }
        this.fastPlayerManager.setOpenGLSurfaceVisible(isDepthVideo);
    }

    public final void stopForcePlayerWithDepthVideo() {
        post(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda35
            @Override // java.lang.Runnable
            public final void run() {
                BaseTemplateView.stopForcePlayerWithDepthVideo$lambda$52(BaseTemplateView.this);
            }
        });
    }

    public static final void stopForcePlayerWithDepthVideo$lambda$52(BaseTemplateView baseTemplateView) {
        View view = baseTemplateView.depthVideoForegroundLayer;
        if (view != null) {
            view.setVisibility(8);
        }
        baseTemplateView.releaseFastPlayer();
    }

    public final void startForcePlayerWithDepthVideo(@NotNull String tag) {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        TemplateConfig lockscreenInfo2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        CommonConfig commonConfig = this.templateConfig;
        Log.d("Keyguard-Editor-BaseTemplateView", "startForcePlayerWithDepthVideo: " + ((commonConfig == null || (lockscreenInfo2 = commonConfig.getLockscreenInfo()) == null) ? null : lockscreenInfo2.getWallpaperInfo()));
        CommonConfig commonConfig2 = this.templateConfig;
        if (commonConfig2 == null || (lockscreenInfo = commonConfig2.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) {
            return;
        }
        if (!TextUtils.equals(wallpaperInfo.getResourceType(), "video")) {
            stopForcePlayerWithDepthVideo();
            return;
        }
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        boolean supportHierarchy = baseClockView != null ? baseClockView.supportHierarchy() : false;
        boolean lockPageFocus = lockPageFocus();
        if (MagicType.INSTANCE.isDepthVideo(Integer.valueOf(wallpaperInfo.getMagicType())) && supportHierarchy) {
            startForcePlayerWithDepthVideo(wallpaperInfo.getDepthVideo(), true, lockPageFocus, tag + "_show");
            return;
        }
        if (wallpaperInfo.isDepthVideo() && supportHierarchy && FileUtil.isSupportVideoDepth()) {
            startForcePlayerWithDepthVideo(wallpaperInfo.getOriginResourcePath(), false, lockPageFocus, tag + "_hide");
            return;
        }
        startForcePlayerWithNormalVideo(wallpaperInfo.getOriginResourcePath(), lockPageFocus, "lock normal");
    }

    public static /* synthetic */ void startForcePlayerWithNormalVideo$default(BaseTemplateView baseTemplateView, String str, boolean z, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startForcePlayerWithNormalVideo");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        baseTemplateView.startForcePlayerWithNormalVideo(str, z, str2);
    }

    public final void startForcePlayerWithNormalVideo(@Nullable String str, boolean z, @NotNull String tag) {
        View wallpaperLayerView;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Log.d("Keyguard-Editor-BaseTemplateView", "startForcePlayerWithNormalVideo: " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        IWallpaperLayer wallpaperLayer = getWallpaperLayer();
        if (!((wallpaperLayer != null ? wallpaperLayer.wallpaperLayerView() : null) instanceof VideoTextureView)) {
            IWallpaperLayer wallpaperLayer2 = getWallpaperLayer();
            Log.e("Keyguard-Editor-BaseTemplateView", "startForcePlayerWithNormalVideo: background view is not VideoTextureView! is " + (wallpaperLayer2 != null ? wallpaperLayer2.wallpaperLayerView() : null));
            try {
                KeyguardEditorMiSightUtil.INSTANCE.reportWallpaperNotDisplayed("BaseTemplateView.startForcePlayerWithNormalVideo_not_VideoTextureView", null);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        IWallpaperLayer wallpaperLayer3 = getWallpaperLayer();
        if (wallpaperLayer3 == null || (wallpaperLayerView = wallpaperLayer3.wallpaperLayerView()) == null) {
            return;
        }
        wallpaperLayerView.requestLayout();
        wallpaperLayerView.addOnLayoutChangeListener(new BaseTemplateView$startForcePlayerWithNormalVideo$2$1(wallpaperLayerView, this, str, z, tag));
    }

    public final void startForcePlayerWithDepthVideo(String str, boolean z, boolean z2, String str2) {
        View wallpaperLayerView;
        Log.d("Keyguard-Editor-BaseTemplateView", "startForcePlayerWithDepthVideo: " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        IWallpaperLayer wallpaperLayer = getWallpaperLayer();
        if (!((wallpaperLayer != null ? wallpaperLayer.wallpaperLayerView() : null) instanceof VideoTextureView)) {
            IWallpaperLayer wallpaperLayer2 = getWallpaperLayer();
            Log.e("Keyguard-Editor-BaseTemplateView", "startForcePlayerWithDepthVideo: background view is not VideoTextureView! is " + (wallpaperLayer2 != null ? wallpaperLayer2.wallpaperLayerView() : null));
            try {
                KeyguardEditorMiSightUtil.INSTANCE.reportWallpaperNotDisplayed("BaseTemplateView.startForcePlayerWithDepthVideo_not_VideoTextureView", null);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        IWallpaperLayer wallpaperLayer3 = getWallpaperLayer();
        if (wallpaperLayer3 == null || (wallpaperLayerView = wallpaperLayer3.wallpaperLayerView()) == null) {
            return;
        }
        wallpaperLayerView.requestLayout();
        wallpaperLayerView.addOnLayoutChangeListener(new BaseTemplateView$startForcePlayerWithDepthVideo$3$1(wallpaperLayerView, this, str, z2, str2, z));
    }

    public final void pauseFastPlayer() {
        this.fastPlayerManager.pauseFastPlayer();
    }

    public final void startFastPlayer() {
        this.fastPlayerManager.startFastPlayer();
    }

    public final void releaseFastPlayer() {
        this.fastPlayerManager.releaseFastPlayer();
    }

    public final boolean isVideoToImageTransition(@Nullable String str, @Nullable String str2) {
        return TextUtils.equals(str, "video") && !TextUtils.equals(str2, "video");
    }

    public final void cleanupVideoForCrossFade() {
        IWallpaperLayer wallpaperLayer = getWallpaperLayer();
        CombinedWallpaperView combinedWallpaperView = wallpaperLayer instanceof CombinedWallpaperView ? (CombinedWallpaperView) wallpaperLayer : null;
        if (combinedWallpaperView != null) {
            combinedWallpaperView.setBackgroundDrawable(null);
        }
        releaseFastPlayer();
    }

    public final void checkVideoValid(@Nullable Integer num, @Nullable String str) {
        FastPlayerManager.VideoMetaData videoMetaData = this.fastPlayerManager.getVideoMetaData();
        if (videoMetaData.getWidth() < 0 || videoMetaData.getHeight() < 0 || videoMetaData.getDuration() < 0 || videoMetaData.getRotation() < 0 || videoMetaData.getFrameRate() < TextStyleCategoryInfo.MAX_TEXTSIZE || MagicType.INSTANCE.isDepthVideo(num)) {
            return;
        }
        EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BuildersKt.launch(companion.getCoroutineScope(context), Dispatchers.getMain(), null, new BaseTemplateView$checkVideoValid$1(this, str, videoMetaData, null));
    }

    public final void adapterWallpaperLayerSizeForFullAod() {
        final BaseTemplateView baseTemplateView;
        MiuiSettingsUtils miuiSettingsUtils = MiuiSettingsUtils.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean fullAodEnable = miuiSettingsUtils.fullAodEnable(context);
        Context context2 = getContext();
        EditorActivity editorActivity = context2 instanceof EditorActivity ? (EditorActivity) context2 : null;
        boolean callingFromSystemUI = editorActivity != null ? editorActivity.callingFromSystemUI() : false;
        if (fullAodEnable && callingFromSystemUI) {
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type com.miui.keyguard.editor.EditorActivity");
            Bundle fullAodExtraArgs = ((EditorActivity) context3).getFullAodExtraArgs();
            float f = 1.05f;
            final float f2 = (fullAodExtraArgs == null || !fullAodExtraArgs.containsKey(AnimatedProperty.PROPERTY_NAME_SCALE_X)) ? 1.05f : fullAodExtraArgs.getFloat(AnimatedProperty.PROPERTY_NAME_SCALE_X);
            if (fullAodExtraArgs != null && fullAodExtraArgs.containsKey(AnimatedProperty.PROPERTY_NAME_SCALE_Y)) {
                f = fullAodExtraArgs.getFloat(AnimatedProperty.PROPERTY_NAME_SCALE_Y);
            }
            final float f3 = f;
            final float f4 = (fullAodExtraArgs == null || !fullAodExtraArgs.containsKey(AnimatedProperty.PROPERTY_NAME_PIVOT_X)) ? 0.5f : fullAodExtraArgs.getFloat(AnimatedProperty.PROPERTY_NAME_PIVOT_X);
            final float f5 = (fullAodExtraArgs == null || !fullAodExtraArgs.containsKey(AnimatedProperty.PROPERTY_NAME_PIVOT_Y)) ? 0.4f : fullAodExtraArgs.getFloat(AnimatedProperty.PROPERTY_NAME_PIVOT_Y);
            if (this.editable) {
                View view = this.wallpaperLayer;
                if (view != null) {
                    baseTemplateView = this;
                    view.post(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda18
                        @Override // java.lang.Runnable
                        public final void run() {
                            BaseTemplateView.adapterWallpaperLayerSizeForFullAod$lambda$57(f2, f3, baseTemplateView, f4, f5);
                        }
                    });
                } else {
                    baseTemplateView = this;
                }
                View view2 = baseTemplateView.depthVideoForegroundLayer;
                if (view2 != null) {
                    view2.post(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda19
                        @Override // java.lang.Runnable
                        public final void run() {
                            BaseTemplateView.adapterWallpaperLayerSizeForFullAod$lambda$59(f2, f3, baseTemplateView, f4, f5);
                        }
                    });
                }
            } else {
                baseTemplateView = this;
            }
            View view3 = baseTemplateView.hierarchyLayer;
            if (view3 != null) {
                final float f6 = f2;
                final BaseTemplateView baseTemplateView2 = baseTemplateView;
                view3.post(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda20
                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseTemplateView.adapterWallpaperLayerSizeForFullAod$lambda$61(BaseTemplateView.this, f4, f5, f6, f3);
                    }
                });
            }
        }
    }

    public static final void adapterWallpaperLayerSizeForFullAod$lambda$57(float f, float f2, BaseTemplateView baseTemplateView, float f3, float f4) {
        Log.d("Keyguard-Editor-BaseTemplateView", "wallpaperLayer: scaleX=" + f + " scaleY=" + f2 + " " + (baseTemplateView.getWidth() * f3) + " " + (baseTemplateView.getHeight() * f4));
        View view = baseTemplateView.wallpaperLayer;
        if (view != null) {
            view.setScaleX(f);
            view.setScaleY(f2);
            view.setPivotX(view.getWidth() * f3);
            view.setPivotY(view.getHeight() * f4);
        }
    }

    public static final void adapterWallpaperLayerSizeForFullAod$lambda$59(float f, float f2, BaseTemplateView baseTemplateView, float f3, float f4) {
        Log.d("Keyguard-Editor-BaseTemplateView", "wallpaperLayer: scaleX=" + f + " scaleY=" + f2 + " " + (baseTemplateView.getWidth() * f3) + " " + (baseTemplateView.getHeight() * f4));
        View view = baseTemplateView.depthVideoForegroundLayer;
        if (view != null) {
            view.setScaleX(f);
            view.setScaleY(f2);
            view.setPivotX(view.getWidth() * f3);
            view.setPivotY(view.getHeight() * f4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void adapterWallpaperLayerSizeForFullAod$lambda$61(BaseTemplateView baseTemplateView, float f, float f2, float f3, float f4) {
        Integer num;
        int width;
        int height = 0;
        View view = baseTemplateView.hierarchyLayer;
        if (view != null) {
            Integer num2 = null;
            if (view.getWidth() != 0) {
                width = view.getWidth();
            } else {
                View view2 = baseTemplateView.wallpaperLayer;
                if (view2 == null) {
                    num = null;
                    float f5 = TextStyleCategoryInfo.MAX_TEXTSIZE;
                    float intValue = num == null ? num.intValue() * f : 0.0f;
                    if (view.getHeight() != 0) {
                        View view3 = baseTemplateView.wallpaperLayer;
                        if (view3 != null) {
                            height = view3.getHeight();
                        }
                        if (num2 != null) {
                            f5 = num2.intValue() * f2;
                        }
                        Log.d("Keyguard-Editor-BaseTemplateView", "hierarchyLayer: scaleX=" + f3 + " scaleY=" + f4 + " " + view.getWidth() + " " + view.getHeight() + " hierarchyPivotX=" + height + " hierarchyPivotY=" + f5);
                        view.setScaleX(f3);
                        view.setScaleY(f4);
                        view.setPivotX(height);
                        view.setPivotY(f5);
                    }
                    height = view.getHeight();
                    num2 = Integer.valueOf(height);
                    if (num2 != null) {
                    }
                    Log.d("Keyguard-Editor-BaseTemplateView", "hierarchyLayer: scaleX=" + f3 + " scaleY=" + f4 + " " + view.getWidth() + " " + view.getHeight() + " hierarchyPivotX=" + intValue + " hierarchyPivotY=" + f5);
                    view.setScaleX(f3);
                    view.setScaleY(f4);
                    view.setPivotX(height);
                    view.setPivotY(f5);
                }
                width = view2.getWidth();
            }
            num = Integer.valueOf(width);
            float f52 = TextStyleCategoryInfo.MAX_TEXTSIZE;
            if (num == null) {
            }
            if (view.getHeight() != 0) {
            }
            num2 = Integer.valueOf(height);
            if (num2 != null) {
            }
            Log.d("Keyguard-Editor-BaseTemplateView", "hierarchyLayer: scaleX=" + f3 + " scaleY=" + f4 + " " + view.getWidth() + " " + view.getHeight() + " hierarchyPivotX=" + height + " hierarchyPivotY=" + f52);
            view.setScaleX(f3);
            view.setScaleY(f4);
            view.setPivotX(height);
            view.setPivotY(f52);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent motionEvent) {
        if (this.editable) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public final void setGalleryOpened(boolean z) {
        this.isGalleryOpened = z;
    }

    public final void setAutoDownload(boolean z) {
        this.isAutoDownload = Boolean.valueOf(z);
    }

    public final boolean completeWithCacheColor(boolean z) {
        ColorData myColorData;
        if (!this.editable && !this.isAodDialogTemplate && (myColorData = ColorPickerCache.INSTANCE.myColorData()) != null) {
            Log.i("Keyguard-Editor-BaseTemplateView", "startPickColorFromWallpaper: use cache");
            onColorPickComplete(myColorData, z);
            return true;
        }
        if (this.isAodDialogTemplate) {
            Log.i("Keyguard-Editor-BaseTemplateView", "current is aod dialog template");
            ColorData aodColorData = ColorPickerCache.INSTANCE.aodColorData();
            if (aodColorData != null) {
                Log.i("Keyguard-Editor-BaseTemplateView", "startPickColorFromWallpaper: use cache");
                onColorPickComplete(aodColorData, z);
                return true;
            }
        }
        if (this.editable && !z) {
            ColorData editableColorData = ColorPickerCache.INSTANCE.editableColorData();
            Log.i("Keyguard-Editor-BaseTemplateView", "editable cache " + (editableColorData != null));
            if (editableColorData != null) {
                Log.i("Keyguard-Editor-BaseTemplateView", "startPickColorFromWallpaper: use editable cache");
                onColorPickComplete(editableColorData, z);
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void startPickColorFromWallpaper$default(BaseTemplateView baseTemplateView, Bitmap bitmap, boolean z, boolean z2, Rect rect, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPickColorFromWallpaper");
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            rect = null;
        }
        baseTemplateView.startPickColorFromWallpaper(bitmap, z, z2, rect);
    }

    public void startPickColorFromWallpaper(@Nullable Bitmap bitmap, boolean z, boolean z2, @Nullable Rect rect) {
        if (this.autoColorPicker == null) {
            this.autoColorPicker = createAutoColorPicker();
        }
        if (bitmap != null) {
            if (completeWithCacheColor(z)) {
                onFirstColorPickComplete();
                return;
            }
            boolean z3 = (this.editable || this.isAodDialogTemplate) ? false : true;
            EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BuildersKt.launch(companion.getCoroutineScope(context), null, null, new BaseTemplateView$startPickColorFromWallpaper$1(z3, this, z, bitmap, rect, z2, null));
            return;
        }
        Log.w("Keyguard-Editor-BaseTemplateView", "startPickColorFromWallpaper: bitmap is null");
        onFirstColorPickComplete();
    }

    @NotNull
    public List<WallpaperFilter> getWallpaperFilter() {
        return WallpaperFilterKt.getDEFAULT_WALLPAPER_FILTER_DATA();
    }

    @NotNull
    public FontFilter getFontFilter() {
        if (getClockLayer() != null) {
            BaseClockView baseClockView = (BaseClockView) getClockLayer();
            FontFilter fontFilter = baseClockView != null ? baseClockView.getFontFilter() : null;
            Intrinsics.checkNotNull(fontFilter);
            return fontFilter;
        }
        return new FontFilter(new Integer[0], new FilterGroup[0][], false, 4, null);
    }

    @CallSuper
    @Nullable
    public TemplateButtonBar initializePrimaryButtonBar(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        EditorApplicationProxy.Companion companion = EditorApplicationProxy.Companion;
        if (companion.getEDITOR_DEBUG()) {
            Trace.beginSection("createTemplateButtonBar");
        }
        TemplateButtonBar templateButtonBar = new TemplateButtonBar(parent, this, 0, 4, null);
        if (companion.getEDITOR_DEBUG()) {
            Trace.endSection();
        }
        this.primaryButtonBar = templateButtonBar;
        templateButtonBar.attach();
        if (!(getContext() instanceof CommonEditorActivity) && !(this instanceof HomeTemplateView)) {
            templateButtonBar.hide();
        }
        return templateButtonBar;
    }

    public void resetPrimaryButtonBar() {
        KgVisualCheckBox kgVisualCheckBox = this.filterBtn;
        if (kgVisualCheckBox != null) {
            kgVisualCheckBox.setClickable(false);
        }
        EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BuildersKt.launch(companion.getCoroutineScope(context), Dispatchers.getMain(), null, new BaseTemplateView$resetPrimaryButtonBar$1(this, null));
    }

    public void refreshBar() {
        TemplateConfig lockscreenInfo;
        TemplateConfig lockscreenInfo2;
        WallpaperInfo wallpaperInfo;
        ExtraInfo extraInfo;
        Integer loopType;
        CombineEditView combineEditView;
        boolean z = false;
        edited = false;
        final TemplateButtonBar templateButtonBar = this.primaryButtonBar;
        if (templateButtonBar != null) {
            EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.editFragment);
            EditFragment editFragment = this.editFragment;
            if (editFragment != null && (combineEditView = editFragment.getCombineEditView()) != null) {
                this.templateTitle = templateButtonBar.addTemplateTitle(R.string.kg_template_title_lock_screen, combineEditView.getCombineEditorViewY());
            }
            CommonConfig commonConfig = this.templateConfig;
            int intValue = (commonConfig == null || (lockscreenInfo2 = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo2.getWallpaperInfo()) == null || (extraInfo = wallpaperInfo.getExtraInfo()) == null || (loopType = extraInfo.getLoopType()) == null) ? -1 : loopType.intValue();
            Log.d("Keyguard-Editor-BaseTemplateView", "loopType = " + intValue + "， templateSource = " + getTemplateSource());
            boolean isLoopTemplate = FashionGalleryHelper.INSTANCE.isLoopTemplate(Integer.valueOf(intValue));
            DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
            if (!deviceUtil.isInternationalBuild()) {
                isLoopTemplate = this.isGalleryOpened;
            }
            WallpaperInfo wallpaperInfo2 = null;
            if (isLoopTemplate) {
                templateButtonBar.addBottomTip(R.string.kg_editing_not_available_when_using_loop);
            } else {
                KgVisualCheckBox addWallpaperPickerButton$default = templateButtonBar.addWallpaperPickerButton(0, 0);
                addWallpaperPickerButton$default.setContentDescription(getResources().getString(R.string.kg_talkback_pick_wallpaper));
                addWallpaperPickerButton$default.setOnCheckListener(new KgVisualCheckBox.OnCheckListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda21
                    @Override // com.miui.keyguard.editor.view.KgVisualCheckBox.OnCheckListener
                    public final void onChecked(KgVisualCheckBox kgVisualCheckBox) {
                        BaseTemplateView.refreshBar$lambda$81$lambda$67$lambda$66(BaseTemplateView.this, kgVisualCheckBox);
                    }
                });
                boolean z2 = !deviceUtil.isInternationalBuild() && intValue == 1;
                if (isInternationalGalleryOpen()) {
                    addAIGenerateButton();
                } else {
                    templateButtonBar.addDivideLine(com.miui.keyguard.editor.R.color.kg_white_30, -1);
                    if (!z2) {
                        addAIGenerateButton();
                    }
                    initHierarchyButton(templateButtonBar);
                    KgVisualCheckBox addFilterButton$default = templateButtonBar.addFilterButton(0);
                    IWallpaperLayer wallpaperLayer = getWallpaperLayer();
                    if (wallpaperLayer != null ? Intrinsics.areEqual(wallpaperLayer.getScaleable(), Boolean.FALSE) : false) {
                        addFilterButton$default.disable();
                    }
                    if (this.isGalleryOpened) {
                        Log.d("Keyguard-Editor-BaseTemplateView", "disable wallpaper filter for gallery");
                        addFilterButton$default.disable();
                    }
                    if (isGlassClockEffect()) {
                        Log.d("Keyguard-Editor-BaseTemplateView", "disable wallpaper filter for glass effect");
                        addFilterButton$default.disable();
                    }
                    addFilterButton$default.setOnCheckListener(new KgVisualCheckBox.OnCheckListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda22
                        @Override // com.miui.keyguard.editor.view.KgVisualCheckBox.OnCheckListener
                        public final void onChecked(KgVisualCheckBox kgVisualCheckBox) {
                            BaseTemplateView.refreshBar$lambda$81$lambda$76$lambda$73(BaseTemplateView.this, templateButtonBar, kgVisualCheckBox);
                        }
                    });
                    addFilterButton$default.setOnUncheckListener(new KgVisualCheckBox.OnUncheckListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda23
                        @Override // com.miui.keyguard.editor.view.KgVisualCheckBox.OnUncheckListener
                        public final void onUncheck(KgVisualCheckBox kgVisualCheckBox) {
                            BaseTemplateView.refreshBar$lambda$81$lambda$76$lambda$74(BaseTemplateView.this, kgVisualCheckBox);
                        }
                    });
                    addFilterButton$default.setDisableClickListener(new View.OnClickListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda24
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            BaseTemplateView.refreshBar$lambda$81$lambda$76$lambda$75(BaseTemplateView.this, view);
                        }
                    });
                    this.filterBtn = addFilterButton$default;
                    updateFilterButtonVisible();
                }
            }
            CommonConfig commonConfig2 = this.templateConfig;
            if (commonConfig2 != null) {
                if (canDownloadButton(commonConfig2.getLockscreenInfo().getWallpaperInfo())) {
                    DepthPresetDownloadButton addDepthPresetButton = templateButtonBar.addDepthPresetButton(commonConfig2);
                    addDepthPresetButton.setClickCallback(new DownloadButtonClickCallBack(new WeakReference(this)));
                    this.depthPresetDownloadBtn = addDepthPresetButton;
                    DynamicSwitchButton addDynamicSwitchButton = templateButtonBar.addDynamicSwitchButton();
                    addDynamicSwitchButton.setVisibility(8);
                    addDynamicSwitchButton.setClickCallback(new DynamicButtonClickCallBack(new WeakReference(this)));
                    addDynamicSwitchButton.setDynamicSwitchCallback(this.dynamicSwitchCallback);
                    this.dynamicSwitchBtn = addDynamicSwitchButton;
                    View view = this.presetButtonGroup;
                    if (view == null) {
                        TemplateButtonBar primaryButtonBar = getPrimaryButtonBar();
                        view = primaryButtonBar != null ? primaryButtonBar.addDynamicButtonGroup() : null;
                    }
                    this.presetButtonGroup = view;
                    if (Intrinsics.areEqual(this.isAutoDownload, Boolean.TRUE)) {
                        DepthPresetDownloadButton depthPresetDownloadButton = this.depthPresetDownloadBtn;
                        if (depthPresetDownloadButton != null) {
                            depthPresetDownloadButton.startDownload();
                        }
                    } else {
                        DepthPresetDownloadButton depthPresetDownloadButton2 = this.depthPresetDownloadBtn;
                        updateDownloadStatus(depthPresetDownloadButton2 != null ? depthPresetDownloadButton2.getStatus() : 0);
                    }
                    DepthPresetDownloadButton depthPresetDownloadButton3 = this.depthPresetDownloadBtn;
                    this.originVideoStatus = depthPresetDownloadButton3 != null ? depthPresetDownloadButton3.getStatus() : 0;
                }
                CommonConfig commonConfig3 = this.templateConfig;
                if (commonConfig3 != null && (lockscreenInfo = commonConfig3.getLockscreenInfo()) != null) {
                    wallpaperInfo2 = lockscreenInfo.getWallpaperInfo();
                }
                setDynamicSwitchButton(wallpaperInfo2);
            }
            ColorModes colorModes = this.colorModes;
            if (colorModes != null) {
                onColorModesChanged(colorModes);
            }
            if (viewModel != null && viewModel.getSelectTemplate() == 0) {
                z = true;
            }
            templateButtonBar.show(z);
        }
    }

    public static final void refreshBar$lambda$81$lambda$67$lambda$66(BaseTemplateView baseTemplateView, KgVisualCheckBox it) {
        ClockInfo clockInfo;
        String templateId;
        KgVisualCheckBox wallpaperPickerButton;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseClockView baseClockView = (BaseClockView) baseTemplateView.getClockLayer();
        if (baseClockView != null) {
            baseClockView.onEditorSubUIShown();
        }
        TemplateButtonBar templateButtonBar = baseTemplateView.primaryButtonBar;
        if (templateButtonBar != null && (wallpaperPickerButton = templateButtonBar.getWallpaperPickerButton()) != null) {
            wallpaperPickerButton.setClickable(false);
        }
        EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
        Context context = baseTemplateView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BuildersKt.launch(companion.getCoroutineScope(context), Dispatchers.getMain(), null, new BaseTemplateView$refreshBar$1$2$1$1(baseTemplateView, null));
        WallpaperEditor.WallpaperPickerLauncher wallpaperPickerLauncher = baseTemplateView.wallpaperPickerLauncher;
        if (wallpaperPickerLauncher != null) {
            wallpaperPickerLauncher.launch();
        }
        CommonConfig commonConfig = baseTemplateView.templateConfig;
        if (commonConfig != null) {
            TrackHelper trackHelper = TrackHelper.INSTANCE;
            Context context2 = baseTemplateView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            EditFragment editFragment = baseTemplateView.editFragment;
            int defaultSelect = editFragment != null ? editFragment.getDefaultSelect() : 0;
            TextView label = it.getLabel();
            String valueOf = String.valueOf(label != null ? label.getText() : null);
            TemplateConfig lockscreenInfo = commonConfig.getLockscreenInfo();
            String str = (lockscreenInfo == null || (clockInfo = lockscreenInfo.getClockInfo()) == null || (templateId = clockInfo.getTemplateId()) == null) ? "" : templateId;
            String str2 = baseTemplateView.trackId;
            trackHelper.trackClickEditorItem(context2, defaultSelect, valueOf, "", str, str2 == null ? "" : str2);
        }
    }

    public static final void refreshBar$lambda$81$lambda$76$lambda$73(final BaseTemplateView baseTemplateView, TemplateButtonBar templateButtonBar, KgVisualCheckBox it) {
        ImageView imageView;
        ClockInfo clockInfo;
        String templateId;
        Intrinsics.checkNotNullParameter(it, "it");
        CombineEditListener combineEditListener = baseTemplateView.combineEditListener;
        if (combineEditListener == null || combineEditListener.getCurrentSelect() != 0) {
            it.setCheckedOnly(false);
            return;
        }
        CommonConfig commonConfig = baseTemplateView.templateConfig;
        if (commonConfig != null) {
            TrackHelper trackHelper = TrackHelper.INSTANCE;
            Context context = baseTemplateView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            EditFragment editFragment = baseTemplateView.editFragment;
            int defaultSelect = editFragment != null ? editFragment.getDefaultSelect() : 0;
            TextView label = it.getLabel();
            String valueOf = String.valueOf(label != null ? label.getText() : null);
            TemplateConfig lockscreenInfo = commonConfig.getLockscreenInfo();
            String str = (lockscreenInfo == null || (clockInfo = lockscreenInfo.getClockInfo()) == null || (templateId = clockInfo.getTemplateId()) == null) ? "" : templateId;
            String str2 = baseTemplateView.trackId;
            trackHelper.trackClickEditorItem(context, defaultSelect, valueOf, "", str, str2 == null ? "" : str2);
        }
        baseTemplateView.inTalkBackCloseDialogs(new AutoBottomSheet[0]);
        baseTemplateView.isCheckBtn = true;
        EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
        Context context2 = baseTemplateView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        BuildersKt.launch(companion.getCoroutineScope(context2), Dispatchers.getMain(), null, new BaseTemplateView$refreshBar$1$3$1$2(baseTemplateView, null));
        if (baseTemplateView.wallpaperFilterAutoBottomSheet == null) {
            Context context3 = baseTemplateView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            baseTemplateView.wallpaperFilterView = new WallpaperFilterView(context3);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, baseTemplateView.wallpaperFilterBottomSheetHeight);
            WallpaperFilterView wallpaperFilterView = baseTemplateView.wallpaperFilterView;
            if (wallpaperFilterView != null) {
                wallpaperFilterView.setLayoutParams(layoutParams);
            }
            WallpaperFilterView wallpaperFilterView2 = baseTemplateView.wallpaperFilterView;
            if (wallpaperFilterView2 != null) {
                wallpaperFilterView2.setWallpaperFilterData(baseTemplateView.getWallpaperFilter(), templateButtonBar.getTemplateView(), EditFragmentViewModel.Companion.getViewModel(baseTemplateView.editFragment));
            }
            WallpaperFilterView wallpaperFilterView3 = baseTemplateView.wallpaperFilterView;
            if (wallpaperFilterView3 != null && (imageView = (ImageView) wallpaperFilterView3.findViewById(R.id.head_icon)) != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda30
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BaseTemplateView.refreshBar$lambda$81$lambda$76$lambda$73$lambda$69(baseTemplateView, view);
                    }
                });
            }
            Context context4 = baseTemplateView.getContext();
            Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type com.miui.keyguard.editor.EditorActivity");
            AutoBottomSheet margin = new AutoBottomSheet((EditorActivity) context4).setContentView(baseTemplateView.wallpaperFilterView).setOnDismissListener(new BottomSheetModal.OnDismissListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda31
                @Override // miuix.bottomsheet.BottomSheetModal.OnDismissListener
                public final void onDismiss() {
                    BaseTemplateView.refreshBar$lambda$81$lambda$76$lambda$73$lambda$70(baseTemplateView);
                }
            }).setOnBeforeShowListener(new BottomSheetModal.OnShowListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda32
                @Override // miuix.bottomsheet.BottomSheetModal.OnShowListener
                public final void onShow() {
                    BaseTemplateView.refreshBar$lambda$81$lambda$76$lambda$73$lambda$71(baseTemplateView);
                }
            }).setAnchorView(baseTemplateView.filterBtn, baseTemplateView.getFilterBottomSheetAlignModel()).setMargin(0, 0, 0, baseTemplateView.sheetMarginBottom());
            margin.setSkipCollapsed(true);
            margin.setSkipHalfExpanded(true);
            baseTemplateView.wallpaperFilterAutoBottomSheet = margin;
        }
        BaseClockView baseClockView = (BaseClockView) baseTemplateView.getClockLayer();
        if (baseClockView != null && baseClockView.showBottomSheetModal()) {
            BaseClockView baseClockView2 = (BaseClockView) baseTemplateView.getColorLayer();
            if (baseClockView2 != null) {
                baseClockView2.dismissBottomSheet();
            }
            Context context5 = baseTemplateView.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            BuildersKt.launch(companion.getCoroutineScope(context5), Dispatchers.getMain(), null, new BaseTemplateView$refreshBar$1$3$1$7(baseTemplateView, null));
        }
        AutoBottomSheet autoBottomSheet = baseTemplateView.wallpaperFilterAutoBottomSheet;
        if (autoBottomSheet != null) {
            autoBottomSheet.show();
        }
        baseTemplateView.isDismissTemplateTitle = true;
    }

    public static final void refreshBar$lambda$81$lambda$76$lambda$73$lambda$69(BaseTemplateView baseTemplateView, View view) {
        AutoBottomSheet autoBottomSheet = baseTemplateView.wallpaperFilterAutoBottomSheet;
        if (autoBottomSheet != null) {
            autoBottomSheet.dismiss();
        }
    }

    public static final void refreshBar$lambda$81$lambda$76$lambda$73$lambda$70(BaseTemplateView baseTemplateView) {
        baseTemplateView.onDismissBottomSheet();
        KgVisualCheckBox kgVisualCheckBox = baseTemplateView.filterBtn;
        if (kgVisualCheckBox != null) {
            kgVisualCheckBox.setCheckedOnly(false);
        }
        baseTemplateView.checkRunnable.invoke();
        baseTemplateView.controlTopButtonState(true);
        baseTemplateView.clearEditeFocus();
        AutoBottomSheet autoBottomSheet = baseTemplateView.wallpaperFilterAutoBottomSheet;
        if (autoBottomSheet != null) {
            autoBottomSheet.setShowing(false);
        }
        BaseClockView baseClockView = (BaseClockView) baseTemplateView.getClockLayer();
        if (baseClockView != null) {
            baseClockView.onEditorSubUIDismissed();
        }
    }

    public static final void refreshBar$lambda$81$lambda$76$lambda$73$lambda$71(BaseTemplateView baseTemplateView) {
        baseTemplateView.onShowBottomSheet();
        baseTemplateView.controlTopButtonState(false);
        WallpaperFilterView wallpaperFilterView = baseTemplateView.wallpaperFilterView;
        if (wallpaperFilterView != null) {
            wallpaperFilterView.onShow();
        }
        BaseClockView baseClockView = (BaseClockView) baseTemplateView.getClockLayer();
        if (baseClockView != null) {
            baseClockView.onEditorSubUIShown();
        }
    }

    public static final void refreshBar$lambda$81$lambda$76$lambda$74(BaseTemplateView baseTemplateView, KgVisualCheckBox it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AutoBottomSheet autoBottomSheet = baseTemplateView.wallpaperFilterAutoBottomSheet;
        if (autoBottomSheet != null) {
            autoBottomSheet.dismiss();
        }
    }

    public static final void refreshBar$lambda$81$lambda$76$lambda$75(BaseTemplateView baseTemplateView, View view) {
        if (baseTemplateView.isInThirdPartyWallpaperService()) {
            ToastUtil toastUtil = ToastUtil.INSTANCE;
            Context context = baseTemplateView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            toastUtil.showText(context, R.string.kg_effects_tip_not_support_third_party_wallpaper_service);
            return;
        }
        if (baseTemplateView.isGalleryOpened) {
            ToastUtil toastUtil2 = ToastUtil.INSTANCE;
            Context context2 = baseTemplateView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            toastUtil2.showText(context2, R.string.kg_effects_not_support_gallery_tip);
            return;
        }
        if (baseTemplateView.isGlassClockEffect()) {
            ToastUtil toastUtil3 = ToastUtil.INSTANCE;
            Context context3 = baseTemplateView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            toastUtil3.showText(context3, R.string.kg_effects_tip_not_support_glass_filter);
            return;
        }
        ToastUtil toastUtil4 = ToastUtil.INSTANCE;
        Context context4 = baseTemplateView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        toastUtil4.showText(context4, R.string.kg_effects_tip_not_support);
    }

    public void refreshBarLayout() {
        int dimensionPixelSize;
        TemplateButtonBar primaryButtonBar = getPrimaryButtonBar();
        if (primaryButtonBar != null) {
            ViewGroup buttonGroup = primaryButtonBar.getButtonGroup();
            ViewGroup.LayoutParams layoutParams = primaryButtonBar.getButtonGroup().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
            if (deviceUtil.isPad()) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (deviceUtil.isDisplayLandScape(context)) {
                    Log.d("wangmin", "refreshBarLayout: isLandScape   ROTATION_90");
                    dimensionPixelSize = 0;
                } else {
                    Log.d("wangmin", "refreshBarLayout: ! isLandScape   ROTATION_0");
                    dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.kg_function_button_group_margin_bottom);
                }
                layoutParams2.bottomMargin = dimensionPixelSize;
            }
            buttonGroup.setLayoutParams(layoutParams2);
            if (primaryButtonBar.getDynamicButtonGroup().getLayoutParams() instanceof LinearLayout.LayoutParams) {
                RelativeLayout dynamicButtonGroup = primaryButtonBar.getDynamicButtonGroup();
                ViewGroup.LayoutParams layoutParams3 = primaryButtonBar.getDynamicButtonGroup().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                if (deviceUtil.isPad() || deviceUtil.isFold()) {
                    layoutParams4.bottomMargin = getResources().getDimensionPixelSize(R.dimen.kg_function_depth_preset_margin_bottom);
                }
                dynamicButtonGroup.setLayoutParams(layoutParams4);
                DynamicSwitchButton dynamicSwitchButton = primaryButtonBar.getDynamicSwitchButton();
                ViewGroup.LayoutParams layoutParams5 = primaryButtonBar.getDynamicSwitchButton().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
                if (deviceUtil.isPad() || deviceUtil.isFold()) {
                    layoutParams6.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.kg_function_depth_preset_margin_right));
                }
                dynamicSwitchButton.setLayoutParams(layoutParams6);
            }
        }
    }

    public final boolean isInternationalGalleryOpen() {
        return DeviceUtil.INSTANCE.isInternationalBuild() && this.isGalleryOpened;
    }

    public final boolean canDownloadButton(@Nullable WallpaperInfo wallpaperInfo) {
        if ((wallpaperInfo != null ? wallpaperInfo.getDownloadUrl() : null) == null || !FileUtil.isSupportVideoDepth()) {
            return false;
        }
        CommonUtils commonUtils = CommonUtils.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (commonUtils.checkThemeSupportDownload(context)) {
            return wallpaperInfo.getVideoType() == 0 || wallpaperInfo.getVideoType() == 1;
        }
        return false;
    }

    public final void setDynamicSwitchButton(@Nullable WallpaperInfo wallpaperInfo) {
        DynamicSwitchButton dynamicSwitchButton;
        View view = null;
        if (Wallpaper.Companion.isNormalLivePhotoResource(wallpaperInfo != null ? Integer.valueOf(wallpaperInfo.getVideoType()) : null)) {
            DynamicSwitchButton dynamicSwitchButton2 = this.dynamicSwitchBtn;
            if (dynamicSwitchButton2 == null) {
                TemplateButtonBar primaryButtonBar = getPrimaryButtonBar();
                dynamicSwitchButton2 = primaryButtonBar != null ? primaryButtonBar.addDynamicSwitchButton() : null;
            }
            this.dynamicSwitchBtn = dynamicSwitchButton2;
            if (dynamicSwitchButton2 != null) {
                dynamicSwitchButton2.setClickCallback(new DynamicButtonClickCallBack(new WeakReference(this)));
                dynamicSwitchButton2.setDynamicSwitchCallback(this.dynamicSwitchCallback);
                dynamicSwitchButton2.setVisibility(0);
                CommonConfig commonConfig = this.templateConfig;
                if (commonConfig != null) {
                    dynamicSwitchButton2.refreshLockConfig(commonConfig.getLockscreenInfo(), isHistoryTemplate());
                }
            }
            if (Intrinsics.areEqual(wallpaperInfo != null ? wallpaperInfo.getResourceType() : null, "video")) {
                DynamicSwitchButton dynamicSwitchButton3 = this.dynamicSwitchBtn;
                if (dynamicSwitchButton3 != null) {
                    dynamicSwitchButton3.changeStatus(2, false, false);
                }
            } else {
                if (Intrinsics.areEqual(wallpaperInfo != null ? wallpaperInfo.getResourceType() : null, "image") && (dynamicSwitchButton = this.dynamicSwitchBtn) != null) {
                    dynamicSwitchButton.changeStatus(3, false, false);
                }
            }
        }
        View view2 = this.presetButtonGroup;
        if (view2 == null) {
            TemplateButtonBar primaryButtonBar2 = getPrimaryButtonBar();
            if (primaryButtonBar2 != null) {
                view = primaryButtonBar2.addDynamicButtonGroup();
            }
        } else {
            view = view2;
        }
        this.presetButtonGroup = view;
    }

    public final void updateDownloadStatus(int i) {
        if (i != 1) {
            if (i == 2) {
                updateVideoOrImageStatus(2);
                return;
            } else {
                if (i != 3) {
                    return;
                }
                updateVideoOrImageStatus(3);
                return;
            }
        }
        CommonConfig commonConfig = this.templateConfig;
        if (commonConfig != null) {
            TrackHelper trackHelper = TrackHelper.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String str = this.trackId;
            if (str == null) {
                str = "";
            }
            trackHelper.trackDownloadDepthVideo(context, commonConfig, str);
        }
    }

    public void updateVideoOrImageStatus(int i) {
        this.state = i;
        if (i != 2) {
            if (i != 3) {
                return;
            }
            BaseClockView baseClockView = (BaseClockView) getClockLayer();
            if (baseClockView != null) {
                baseClockView.onEdited(38, null);
            }
            onEdited(38, null);
            return;
        }
        BaseClockView baseClockView2 = (BaseClockView) getClockLayer();
        if (baseClockView2 != null) {
            baseClockView2.onEdited(37, null);
        }
        onEdited(37, null);
        this.dynamicSwitchCallback.removeDownloadButton();
        this.dynamicSwitchCallback.showDynamicSwitchButton();
    }

    public static /* synthetic */ void updateVisualCheckBoxChecked$default(BaseTemplateView baseTemplateView, View view, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateVisualCheckBoxChecked");
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        baseTemplateView.updateVisualCheckBoxChecked(view, z, z2);
    }

    public final void updateVisualCheckBoxChecked(@Nullable View view, boolean z, boolean z2) {
        CoroutineScope coroutineScope = EditFragmentViewModel.Companion.getCoroutineScope(this.editFragment);
        if (coroutineScope != null) {
            BuildersKt.launch(coroutineScope, null, null, new BaseTemplateView$updateVisualCheckBoxChecked$1(z2, view, z, null));
        }
    }

    public final void checkThemeCTA() {
        DepthPresetDownloadButton depthPresetDownloadButton = this.depthPresetDownloadBtn;
        if (depthPresetDownloadButton == null || !depthPresetDownloadButton.getNeedCheck()) {
            return;
        }
        depthPresetDownloadButton.setNeedCheck(false);
        if (depthPresetDownloadButton.getDownloadManager().checkThemeCTA()) {
            Log.i("Keyguard-Editor-BaseTemplateView", "depthPresetDownloadBtn needCheck");
            depthPresetDownloadButton.bind();
        }
    }

    public void onClickDepthButtonClick() {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        HierarchyImageAvoidController avoidController;
        HierarchyImageAvoidController avoidController2;
        TemplateConfig lockscreenInfo2;
        WallpaperInfo wallpaperInfo2;
        CommonConfig commonConfig = this.templateConfig;
        if (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null || !wallpaperInfo.isDepthVideo()) {
            KgVisualCheckBox kgVisualCheckBox = this.hierarchyBtn;
            if (kgVisualCheckBox != null) {
                kgVisualCheckBox.setCheckedOnly(false);
            }
            produceDepthVideo();
        } else {
            MagicType magicType = MagicType.INSTANCE;
            CommonConfig commonConfig2 = this.templateConfig;
            if (magicType.isDepthVideo((commonConfig2 == null || (lockscreenInfo2 = commonConfig2.getLockscreenInfo()) == null || (wallpaperInfo2 = lockscreenInfo2.getWallpaperInfo()) == null) ? null : Integer.valueOf(wallpaperInfo2.getMagicType()))) {
                HierarchyImageView hierarchyImageView = (HierarchyImageView) getHierarchyLayer();
                if (hierarchyImageView != null && (avoidController2 = hierarchyImageView.getAvoidController()) != null) {
                    avoidController2.setUserOpenDepthVideo(false);
                }
                onEdited(35, null);
            } else {
                HierarchyImageView hierarchyImageView2 = (HierarchyImageView) getHierarchyLayer();
                if (hierarchyImageView2 != null && (avoidController = hierarchyImageView2.getAvoidController()) != null) {
                    avoidController.setUserOpenDepthVideo(true);
                }
                onEdited(36, null);
                startCheckDepthVideoAvoid();
            }
        }
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.resetStyleEditor();
        }
    }

    public final void cleanupTempDepthSource() {
        File[] listFiles = getContext().getCacheDir().listFiles();
        if (listFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : listFiles) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.startsWith(name, "depth_source_temp_", false)) {
                    arrayList.add(file);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
    }

    public final void produceDepthVideo() {
        String str;
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        TemplateConfig lockscreenInfo2;
        WallpaperInfo wallpaperInfo2;
        TemplateConfig lockscreenInfo3;
        WallpaperInfo wallpaperInfo3;
        CommonConfig commonConfig = this.templateConfig;
        String str2 = null;
        if (TextUtils.isEmpty((commonConfig == null || (lockscreenInfo3 = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo3 = lockscreenInfo3.getWallpaperInfo()) == null) ? null : wallpaperInfo3.getOriginResourcePath())) {
            Log.d("Keyguard-Editor-BaseTemplateView", "produceDepthVideo: source path is null");
            return;
        }
        CommonConfig commonConfig2 = this.templateConfig;
        if (commonConfig2 != null && (lockscreenInfo2 = commonConfig2.getLockscreenInfo()) != null && (wallpaperInfo2 = lockscreenInfo2.getWallpaperInfo()) != null) {
            str2 = wallpaperInfo2.getOriginResourcePath();
        }
        Intrinsics.checkNotNull(str2);
        File file = new File(str2);
        if (!file.exists()) {
            Log.d("Keyguard-Editor-BaseTemplateView", "produceDepthVideo: source file not exist");
            return;
        }
        this.produceDepthVideoTime = System.currentTimeMillis();
        BaseTemplateView.this.isDepthProgressInterrupted = false;
        ImageSegmentHandler imageSegmentHandler = ImageSegmentHandler.INSTANCE;
        imageSegmentHandler.removeVideoSegmentServiceListener(this.depthVideoAiServiceListener);
        imageSegmentHandler.addVideoSegmentServiceListener(this.depthVideoAiServiceListener);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        File file2 = new File(new TemplateFilePathGenerator(context).generateDepthVideoProduceFolder(), file.getName() + "_out.mp4");
        cleanupTempDepthSource();
        if (Intrinsics.areEqual(file.getParent(), file2.getParent())) {
            Log.d("Keyguard-Editor-BaseTemplateView", "produceDepthVideo: source file is inside output dir, copy to temp first. source=" + file.getAbsolutePath() + ", outDir=" + file2.getParent());
            File file3 = new File(getContext().getCacheDir(), "depth_source_temp_" + file.getName());
            try {
                FilesKt.copyTo(file, file3, true, 0);
                str = file3.getAbsolutePath();
            } catch (Exception e) {
                Log.e("Keyguard-Editor-BaseTemplateView", "produceDepthVideo: failed to copy source to temp", e);
                return;
            }
        } else {
            CommonConfig commonConfig3 = this.templateConfig;
            if (commonConfig3 == null || (lockscreenInfo = commonConfig3.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null || (str = wallpaperInfo.getOriginResourcePath()) == null) {
                str = "";
            }
        }
        FileUtil.deleteFolder(file2.getParent());
        if (!TextUtils.isEmpty(file2.getParent())) {
            String parent = file2.getParent();
            Intrinsics.checkNotNull(parent);
            File file4 = new File(parent);
            if (!file4.exists()) {
                file4.mkdirs();
            }
        }
        final String path = file2.getPath();
        if (this.videoSegmentAbility == null) {
            Context applicationContext = getContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.videoSegmentAbility = new VideoSegmentAbility(applicationContext);
        }
        VideoSegmentAbility videoSegmentAbility = this.videoSegmentAbility;
        if (videoSegmentAbility != null && videoSegmentAbility.isSupport()) {
            Log.d("Keyguard-Editor-BaseTemplateView", "produceDepthVideo: videoSegmentAbility support");
            try {
                final ParcelFileDescriptor open = ParcelFileDescriptor.open(file2, 939524096);
                try {
                    final ParcelFileDescriptor open2 = ParcelFileDescriptor.open(new File(str), 268435456);
                    final FastPlayerListener fastPlayerListener = new FastPlayerListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$produceDepthVideo$fastPlayerListener$1
                        @Override // com.xiaomi.taiyi.api.videosegment.FastPlayerListener
                        public int playerModeChange(int i, int i2, long j) {
                            int handleProduceVideoCallback;
                            BaseTemplateView baseTemplateView = BaseTemplateView.this;
                            String str3 = path;
                            Intrinsics.checkNotNull(str3);
                            handleProduceVideoCallback = baseTemplateView.handleProduceVideoCallback(str3, i, i2, j);
                            return handleProduceVideoCallback;
                        }
                    };
                    Task.submit(new Callable() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda16
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Integer produceDepthVideo$lambda$92;
                            produceDepthVideo$lambda$92 = BaseTemplateView.produceDepthVideo$lambda$92(BaseTemplateView.this, open2, open, fastPlayerListener);
                            return produceDepthVideo$lambda$92;
                        }
                    });
                    return;
                } catch (Exception e2) {
                    open.close();
                    throw e2;
                }
            } catch (Exception e3) {
                Log.e("Keyguard-Editor-BaseTemplateView", "produceDepthVideo: failed to open file descriptor", e3);
                return;
            }
        }
        Log.d("Keyguard-Editor-BaseTemplateView", "produceDepthVideo: videoSegmentAbility not support");
        FastPlayer fastPlayer = this.produceVideoFastPlayer;
        if (fastPlayer != null) {
            fastPlayer.release();
        }
        FastPlayer fastPlayer2 = new FastPlayer(getContext());
        this.produceVideoFastPlayer = fastPlayer2;
        fastPlayer2.initializeModel("XXX");
        FastPlayer fastPlayer3 = this.produceVideoFastPlayer;
        if (fastPlayer3 != null) {
            try {
                fastPlayer3.addDataSource(getContext(), Uri.parse(str), 0);
            } catch (java.io.IOException e) {
                Log.w("Keyguard-Editor-BaseTemplateView", "addDataSource failed", e);
            }
        }
        FastPlayer fastPlayer4 = this.produceVideoFastPlayer;
        if (fastPlayer4 != null) {
            fastPlayer4.set_callback(new FastPlayer.FastPlayerListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda17
                @Override // com.miui.fastplayer.FastPlayer.FastPlayerListener
                public final int playerModeChange(int i, int i2, long j) {
                    int produceDepthVideo$lambda$93;
                    produceDepthVideo$lambda$93 = BaseTemplateView.produceDepthVideo$lambda$93(BaseTemplateView.this, path, i, i2, j);
                    return produceDepthVideo$lambda$93;
                }
            });
        }
        FastPlayer fastPlayer5 = this.produceVideoFastPlayer;
        if (fastPlayer5 != null) {
            fastPlayer5.produceAlphaVideo(path);
        }
    }

    public static final Integer produceDepthVideo$lambda$92(BaseTemplateView baseTemplateView, ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2, FastPlayerListener fastPlayerListener) {
        VideoSegmentAbility videoSegmentAbility = baseTemplateView.videoSegmentAbility;
        if (videoSegmentAbility == null) {
            return null;
        }
        Intrinsics.checkNotNull(parcelFileDescriptor2);
        return Integer.valueOf(videoSegmentAbility.segmentByFd(parcelFileDescriptor, parcelFileDescriptor2, fastPlayerListener));
    }

    public static final int produceDepthVideo$lambda$93(BaseTemplateView baseTemplateView, String str, int i, int i2, long j) {
        Intrinsics.checkNotNull(str);
        return baseTemplateView.handleProduceVideoCallback(str, i, i2, j);
    }

    private final String getVideoStatus() {
        DynamicSwitchButton dynamicSwitchButton = this.dynamicSwitchBtn;
        return (dynamicSwitchButton != null && dynamicSwitchButton.isClicked() && dynamicSwitchButton.getStatus() == 2) ? "开" : (dynamicSwitchButton == null || !dynamicSwitchButton.isClicked()) ? "未编辑" : "关";
    }

    private final int getBlurStatus() {
        IntWrapper homeFilterId;
        EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.editFragment);
        if (viewModel == null || (homeFilterId = viewModel.getHomeFilterId()) == null) {
            return 0;
        }
        return homeFilterId.getIntValue();
    }

    public final int handleProduceVideoCallback(String str, int i, int i2, long j) {
        EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BuildersKt.launch(companion.getCoroutineScope(context), Dispatchers.getMain(), null, new BaseTemplateView$handleProduceVideoCallback$1(i, this, i2, str, j, null));
        return 0;
    }

    public final boolean isEnableAlphaTitle() {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        MagicType magicType = MagicType.INSTANCE;
        CommonConfig commonConfig = this.templateConfig;
        if (magicType.isDepthVideo((commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) ? null : Integer.valueOf(wallpaperInfo.getMagicType()))) {
            return !this.isGalleryOpened || this.isWallpaperChanged;
        }
        return false;
    }

    public final boolean isGlassDisabled() {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        CommonConfig commonConfig = this.templateConfig;
        String resourceType = (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) ? null : wallpaperInfo.getResourceType();
        return (Intrinsics.areEqual(resourceType, "image") || Intrinsics.areEqual(resourceType, "gallery")) ? false : true;
    }

    @CallSuper
    public void onColorPickComplete(@NotNull ColorData colorData, boolean z) {
        TemplateConfig lockscreenInfo;
        ClockInfo clockInfo;
        Intrinsics.checkNotNullParameter(colorData, "colorData");
        ColorPickHandler colorPickHandler = this.colorPickHandler;
        if (colorPickHandler != null) {
            colorPickHandler.onAutoPickColorComplete(colorData);
        }
        CommonConfig commonConfig = this.templateConfig;
        if (commonConfig != null && (lockscreenInfo = commonConfig.getLockscreenInfo()) != null && (clockInfo = lockscreenInfo.getClockInfo()) != null) {
            clockInfo.setDarkClockArea(colorData.getDarkClockArea());
        }
        BaseClockView baseClockView = this.miuiClockView;
        if (baseClockView != null) {
            baseClockView.updateClockColor(colorData);
        }
        if (this.shouldSetColorSelectionToAuto) {
            this.shouldSetColorSelectionToAuto = false;
            BaseClockView baseClockView2 = this.miuiClockView;
            if (baseClockView2 != null) {
                baseClockView2.resetColorSelectionToAuto();
            }
        }
    }

    @CallSuper
    public void onFirstColorPickComplete() {
        if (this.pickColorFirst.get()) {
            onTemplateReady(4);
            this.pickColorFirst.set(false);
        }
    }

    public final void setWallpaperPickerLauncher(@Nullable WallpaperEditor.WallpaperPickerLauncher wallpaperPickerLauncher) {
        this.wallpaperPickerLauncher = wallpaperPickerLauncher;
    }

    @Nullable
    public final WallpaperEditor.WallpaperPickerLauncher getWallpaperPickerLauncher() {
        return this.wallpaperPickerLauncher;
    }

    @CallSuper
    public final void changeEditMode(int i, int i2) {
        onEditModeChanged(i, i2);
        EditModeChangedListener editModeChangedListener = this.editModeChangedListener;
        if (editModeChangedListener != null) {
            editModeChangedListener.onEditModeChanged(i, i2);
        }
    }

    public static /* synthetic */ void exitFullScreen$default(BaseTemplateView baseTemplateView, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exitFullScreen");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        baseTemplateView.exitFullScreen(z);
    }

    public final void exitFullScreen(boolean z) {
        WallpaperEditor.Companion companion = WallpaperEditor.Companion;
        WallpaperInfo wallpaperInfo = getWallpaperInfo();
        boolean canScale = companion.canScale(wallpaperInfo != null ? wallpaperInfo.getResourceType() : null);
        IWallpaperLayer wallpaperLayer = getWallpaperLayer();
        if (wallpaperLayer != null) {
            wallpaperLayer.setScaleable(Boolean.valueOf(canScale));
        }
        if (!this.isDualClock) {
            hideAllFrame();
            exitEdite();
        }
        if (z) {
            setClipToOutline(true);
        } else {
            AnimatorKt.animateOutFullScreen(this, getResources().getDimension(R.dimen.kg_template_view_radius));
        }
        applyPrimaryMode();
        this.isEnterSecond = false;
    }

    public final void enterFullScreen() {
        applySecondaryMode();
        this.isEnterSecond = true;
    }

    public void exitWithAnimation() {
        TemplateButtonBar templateButtonBar = this.primaryButtonBar;
        if (templateButtonBar != null) {
            templateButtonBar.hide();
        }
        exitEditFrame();
        CombinedWallpaperView combinedWallpaperView = (CombinedWallpaperView) getWallpaperLayer();
        if (combinedWallpaperView != null) {
            WallpaperInfo wallpaperInfo = getWallpaperInfo();
            combinedWallpaperView.setBackground(new BitmapDrawable(wallpaperInfo != null ? wallpaperInfo.getCurrentWallpaper() : null));
        }
        this.isExit = true;
    }

    @Nullable
    public String getFromWhereTag() {
        return "BaseTemplateView";
    }

    public static /* synthetic */ View createWallpaperLayer$default(BaseTemplateView baseTemplateView, Context context, WallpaperInfo wallpaperInfo, boolean z, EditFragment editFragment, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createWallpaperLayer");
        }
        if ((i & 8) != 0) {
            editFragment = null;
        }
        EditFragment editFragment2 = editFragment;
        if ((i & 16) != 0) {
            str = baseTemplateView.getFromWhereTag();
        }
        return baseTemplateView.createWallpaperLayer(context, wallpaperInfo, z, editFragment2, str);
    }

    @Nullable
    public View createWallpaperLayer(@NotNull Context context, @Nullable WallpaperInfo wallpaperInfo, boolean z, @Nullable EditFragment editFragment, @Nullable final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (wallpaperInfo == null) {
            Log.w("Keyguard-Editor-BaseTemplateView", "createWallpaperLayer: wallpaperInfo is null");
            try {
                KeyguardEditorMiSightUtil.INSTANCE.reportWallpaperNotDisplayed("BaseTemplateView.createWallpaperLayer_wallpaperInfo_null", null);
            } catch (Exception unused) {
            }
            return null;
        }
        CombinedWallpaperView createWallpaperView = IWallpaperLayer.Companion.createWallpaperView(context, wallpaperInfo, this.editable, z, this.isAodDialogTemplate, editFragment, str, this.enableOriginWallpaperPlaceholder);
        createWallpaperView.setWallpaperCallback(this);
        if (this.editable) {
            createWallpaperView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$createWallpaperLayer$2$1
            });
            setAccessibilityDelegate(createWallpaperView.getAccessibilityDelegate());
            return createWallpaperView;
        }
        CombinedWallpaperView combinedWallpaperView = (CombinedWallpaperView) getWallpaperLayer();
        if (combinedWallpaperView != null) {
            combinedWallpaperView.requestRender();
        }
        postDelayed(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                BaseTemplateView.createWallpaperLayer$lambda$99$lambda$98(BaseTemplateView.this, str);
            }
        }, 500L);
        return createWallpaperView;
    }

    public static final void createWallpaperLayer$lambda$99$lambda$98(final BaseTemplateView baseTemplateView, final String str) {
        try {
            CombinedWallpaperView combinedWallpaperView = (CombinedWallpaperView) baseTemplateView.getWallpaperLayer();
            boolean z = true;
            boolean z2 = false;
            boolean z3 = baseTemplateView.getBackground() == null;
            if (combinedWallpaperView == null) {
                combinedWallpaperView = null;
            }
            if (combinedWallpaperView != null) {
                if (combinedWallpaperView.getAlpha() > TextStyleCategoryInfo.MAX_TEXTSIZE) {
                    z = false;
                }
                z2 = z;
            }
            if (z3 && z2) {
                baseTemplateView.postDelayed(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda37
                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseTemplateView.createWallpaperLayer$lambda$99$lambda$98$lambda$97(baseTemplateView, str);
                    }
                }, 1000L);
            }
        } catch (Throwable unused) {
        }
    }

    public static final void createWallpaperLayer$lambda$99$lambda$98$lambda$97(BaseTemplateView baseTemplateView, String str) {
        try {
            CombinedWallpaperView combinedWallpaperView = (CombinedWallpaperView) baseTemplateView.getWallpaperLayer();
            boolean z = true;
            boolean z2 = false;
            boolean z3 = baseTemplateView.getBackground() == null;
            if (combinedWallpaperView == null) {
                combinedWallpaperView = null;
            }
            if (combinedWallpaperView != null) {
                if (combinedWallpaperView.getAlpha() > TextStyleCategoryInfo.MAX_TEXTSIZE) {
                    z = false;
                }
                z2 = z;
            }
            if (z3 && z2) {
                KeyguardEditorMiSightUtil keyguardEditorMiSightUtil = KeyguardEditorMiSightUtil.INSTANCE;
                Bundle bundle = new Bundle();
                if (str == null) {
                    str = "";
                }
                bundle.putString(AnimatedTarget.STATE_TAG_FROM, str);
                Unit unit = Unit.INSTANCE;
                keyguardEditorMiSightUtil.reportWallpaperBlackScreen("BaseTemplateView.createWallpaperLayer_black_after_delay", bundle);
            }
        } catch (Throwable unused) {
        }
    }

    public final void setLongClickListenerForLivePhoto() {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        TemplateConfig lockscreenInfo2;
        WallpaperInfo wallpaperInfo2;
        CommonConfig commonConfig = this.templateConfig;
        boolean areEqual = Intrinsics.areEqual((commonConfig == null || (lockscreenInfo2 = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo2 = lockscreenInfo2.getWallpaperInfo()) == null) ? null : wallpaperInfo2.getResourceType(), "video");
        Wallpaper.Companion companion = Wallpaper.Companion;
        CommonConfig commonConfig2 = this.templateConfig;
        boolean isNormalLivePhotoResource = companion.isNormalLivePhotoResource((commonConfig2 == null || (lockscreenInfo = commonConfig2.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) ? null : Integer.valueOf(wallpaperInfo.getVideoType()));
        CombinedWallpaperView combinedWallpaperView = (CombinedWallpaperView) getWallpaperLayer();
        if (!isNormalLivePhotoResource || !areEqual) {
            Log.d("Keyguard-Editor-BaseTemplateView", "reset long click listener");
            if (combinedWallpaperView != null) {
                combinedWallpaperView.setWallpaperLongClickListener(null);
                return;
            }
            return;
        }
        Log.d("Keyguard-Editor-BaseTemplateView", "set long click listener for LivePhoto:" + (combinedWallpaperView != null));
        if (combinedWallpaperView != null) {
            combinedWallpaperView.setWallpaperLongClickListener(new View.OnLongClickListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda27
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean longClickListenerForLivePhoto$lambda$100;
                    longClickListenerForLivePhoto$lambda$100 = BaseTemplateView.setLongClickListenerForLivePhoto$lambda$100(BaseTemplateView.this, view);
                    return longClickListenerForLivePhoto$lambda$100;
                }
            });
        }
    }

    public static final boolean setLongClickListenerForLivePhoto$lambda$100(BaseTemplateView baseTemplateView, View view) {
        Log.d("Keyguard-Editor-BaseTemplateView", "replay live photo");
        baseTemplateView.startForcePlayerWithDepthVideo("long click");
        return true;
    }

    @Nullable
    public final <T extends IWallpaperLayer> T getWallpaperLayer() {
        KeyEvent.Callback callback = this.wallpaperLayer;
        if (callback instanceof IWallpaperLayer) {
            return (T) callback;
        }
        return null;
    }

    public final void setWallpaperLayer(@NotNull View wallpaperView) {
        Intrinsics.checkNotNullParameter(wallpaperView, "wallpaperView");
        this.wallpaperLayer = wallpaperView;
    }

    @Nullable
    /* renamed from: getDepthVideoForegroundLayer, reason: collision with other method in class */
    public final <T extends IWallpaperLayer> T m729getDepthVideoForegroundLayer() {
        KeyEvent.Callback callback = this.depthVideoForegroundLayer;
        if (callback instanceof IWallpaperLayer) {
            return (T) callback;
        }
        return null;
    }

    private final <T extends View> T getColorLayer() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            return (T) baseClockView.getColorLayer();
        }
        return null;
    }

    public static /* synthetic */ BaseClockView createClockLayer$default(BaseTemplateView baseTemplateView, Context context, String str, EditFragment editFragment, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createClockLayer");
        }
        if ((i & 4) != 0) {
            editFragment = null;
        }
        return baseTemplateView.createClockLayer(context, str, editFragment);
    }

    @Nullable
    public BaseClockView createClockLayer(@NotNull Context context, @Nullable String str, @Nullable EditFragment editFragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        BaseClockView create = TemplateViewFactory.INSTANCE.create(context, str);
        if (create == null) {
            return null;
        }
        create.init(this, editFragment);
        create.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        create.setFontStyleEditCallback(this.fontStyleEditCallback);
        return create;
    }

    @Nullable
    public final <T extends View> T getClockLayer() {
        BaseClockView baseClockView = this.miuiClockView;
        if (baseClockView != null) {
            return (T) baseClockView;
        }
        return null;
    }

    @Nullable
    public final <T extends View> T getHierarchyLayer() {
        T t = (T) this.hierarchyLayer;
        if (t != null) {
            return t;
        }
        return null;
    }

    @Nullable
    public final <T extends View> T getHomeWallpaperLayer() {
        T t = (T) this.homeWallpaperLayer;
        if (t != null) {
            return t;
        }
        return null;
    }

    public final boolean hierarchyEnable() {
        return this.hierarchyEnable;
    }

    @Nullable
    public final TemplateButtonBar getPrimaryButtonBar() {
        return this.primaryButtonBar;
    }

    public final boolean onApply(@Nullable Consumer<Object> consumer, @Nullable TemplateApplier.ApplyCallback applyCallback) {
        this.applyTransition = applyCallback;
        return ((EditorActivity.NavigationActionListener) this).onApply(consumer, null);
    }

    @Override // com.miui.keyguard.editor.EditorActivity.NavigationActionListener
    @CallSuper
    public final boolean onApply(@Nullable Consumer consumer, @Nullable LifecycleOwner lifecycleOwner) {
        this.navigationCallback = consumer;
        if (this.applying) {
            Log.i("Keyguard-Editor-BaseTemplateView", "applying config");
            return true;
        }
        tryApplyTemplate(consumer);
        return true;
    }

    public final void setApplyAnimationPerformer(@Nullable ExitAnimationPerformer exitAnimationPerformer) {
        this.applyAnimationPerformer = exitAnimationPerformer;
    }

    public final void tryApplyTemplate(Consumer consumer) {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        android.app.WallpaperInfo wallpaperInfo2;
        Log.i("Keyguard-Editor-BaseTemplateView", "apply template");
        CombinedWallpaperView combinedWallpaperView = (CombinedWallpaperView) getWallpaperLayer();
        if (combinedWallpaperView != null && combinedWallpaperView.isScrollingOrScaling()) {
            Log.i("Keyguard-Editor-BaseTemplateView", "tryApplyTemplate: isGesturing = true, so end apply");
            return;
        }
        this.navigationCallback = consumer;
        HashMap superWallpaperPackageHashMap = Wallpaper.Companion.getSuperWallpaperPackageHashMap();
        WallpaperManager wallpaperManager = WallpaperManager.getInstance(getContext());
        EditorActivityViewModel editorActivityViewModel = null;
        String str = (String) superWallpaperPackageHashMap.get((wallpaperManager == null || (wallpaperInfo2 = wallpaperManager.getWallpaperInfo()) == null) ? null : wallpaperInfo2.getPackageName());
        CommonConfig commonConfig = this.templateConfig;
        boolean z = !StringsKt.equals(str, (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) ? null : wallpaperInfo.getOriginResourcePath(), false);
        if (getContext() instanceof EditorActivity) {
            EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.miui.keyguard.editor.EditorActivity");
            editorActivityViewModel = companion.getViewModel((EditorActivity) context);
        }
        new TemplateApplier(this, this.applyAnimationPerformer, editorActivityViewModel).applyTemplate(this, z);
    }

    @Override // com.miui.keyguard.editor.edit.base.TemplateApplier.ApplyCallback
    public void onStartApply(boolean z) {
        TemplateApplier.ApplyCallback applyCallback = this.applyTransition;
        if (applyCallback != null) {
            applyCallback.onStartApply(z);
        }
    }

    @Override // com.miui.keyguard.editor.edit.base.TemplateApplier.ApplyCallback
    public void onApplySuccessBeforeExitAnim() {
        TemplateApplier.ApplyCallback applyCallback = this.applyTransition;
        if (applyCallback != null) {
            applyCallback.onApplySuccessBeforeExitAnim();
        }
    }

    @Override // com.miui.keyguard.editor.edit.base.TemplateApplier.ApplyCallback
    public void onApplied(boolean z, @Nullable TemplateApplier.ApplyCallback applyCallback, @Nullable ExitAnimationPerformer exitAnimationPerformer) {
        Consumer consumer;
        CombineEditView combineEditView;
        HomeTemplateView homeTemplateView;
        this.applying = false;
        TemplateApplier.ApplyCallback applyCallback2 = this.applyTransition;
        if (applyCallback2 != null) {
            applyCallback2.onApplied(z, applyCallback, exitAnimationPerformer);
        }
        if (z) {
            TrackHelper trackHelper = TrackHelper.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CommonConfig originTempConfig = originTempConfig();
            CommonConfig templateConfig = templateConfig();
            Boolean valueOf = Boolean.valueOf(isEdited());
            boolean isCut = isCut();
            boolean z2 = this.isWallpaperChanged;
            String str = this.trackId;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String videoStatus = getVideoStatus();
            EditFragment editFragment = this.editFragment;
            int followStatusIsChanged = (editFragment == null || (combineEditView = editFragment.getCombineEditView()) == null || (homeTemplateView = combineEditView.getHomeTemplateView()) == null) ? -1 : homeTemplateView.followStatusIsChanged();
            int blurStatus = getBlurStatus();
            BaseClockView baseClockView = (BaseClockView) getClockLayer();
            trackHelper.trackQuitEditMode(context, "应用", originTempConfig, templateConfig, valueOf, isCut, z2, str2, videoStatus, followStatusIsChanged, blurStatus, baseClockView != null ? baseClockView.getAllInOneSetWay() : 0);
            edited = false;
            if (!this.isCallingFromKeyguard && (consumer = this.navigationCallback) != null) {
                consumer.accept(Boolean.TRUE);
            }
        }
        BaseClockView baseClockView2 = (BaseClockView) getClockLayer();
        if (baseClockView2 != null) {
            baseClockView2.onApplied(z);
        }
    }

    @Override // com.miui.keyguard.editor.edit.base.TemplateApplier.ApplyCallback
    public void finish() {
        Consumer consumer = this.navigationCallback;
        if (consumer != null) {
            consumer.accept(Boolean.TRUE);
        }
    }

    @Override // com.miui.keyguard.editor.edit.base.TemplateApplier.ApplyCallback
    public void onPrepareApply() {
        this.applying = true;
        TemplateApplier.ApplyCallback applyCallback = this.applyTransition;
        if (applyCallback != null) {
            applyCallback.onPrepareApply();
        }
        applyTemplateInfo();
    }

    @Override // com.miui.keyguard.editor.EditorActivity.NavigationActionListener
    public boolean onCancel(@Nullable Consumer consumer) {
        EditFragment editFragment;
        Log.i("Keyguard-Editor-BaseTemplateView", "onCancel");
        if (this.applying) {
            Log.w("Keyguard-Editor-BaseTemplateView", "applying, can't cancel now");
            return true;
        }
        if (isEdited() && ((editFragment = this.editFragment) == null || editFragment.getTemplateStatus() != 1)) {
            showCancelDialog(consumer);
            return true;
        }
        Log.i("Keyguard-Editor-BaseTemplateView", "onCancel should handle by fragment");
        return false;
    }

    public boolean showBottomSheetModal() {
        CombineEditView combineEditView;
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null && baseClockView.showBottomSheetModal()) {
            return true;
        }
        EditFragment editFragment = this.editFragment;
        return (editFragment == null || (combineEditView = editFragment.getCombineEditView()) == null || combineEditView.getTemplateStatus() != 2) ? false : true;
    }

    public final void dismissCancelDialog() {
        AlertDialog alertDialog = this.alertDialog;
        if (alertDialog != null) {
            if (alertDialog != null) {
                alertDialog.dismissWithoutAnimation();
            }
            this.alertDialog = null;
        }
    }

    public final void showCancelDialog(Consumer consumer) {
        int i;
        if (this.cancelDialogShow) {
            return;
        }
        dismissCancelDialog();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = consumer;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ActivityUIAdapter.Companion companion = ActivityUIAdapter.Companion;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (companion.isLightTheme(context2)) {
            i = miuix.appcompat.R.style.AlertDialog_Theme_Light_Danger;
        } else {
            i = miuix.appcompat.R.style.AlertDialog_Theme_Dark_Danger;
        }
        AlertDialog show = new AlertDialogBuilder(context, i).setTitle(R.string.kg_discard_changes_text).setPositiveButton(R.string.kg_dialog_fashion_gallery_button_abandon, new DialogInterface.OnClickListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                BaseTemplateView.showCancelDialog$lambda$103(BaseTemplateView.this, objectRef, dialogInterface, i2);
            }
        }).setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                BaseTemplateView.this.cancelDialogShow = true;
            }
        }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                BaseTemplateView.this.cancelDialogShow = false;
            }
        }).setNegativeButton(R.string.kg_dialog_fashion_gallery_button_positive, new DialogInterface.OnClickListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                BaseTemplateView.showCancelDialog$lambda$106(BaseTemplateView.this, dialogInterface, i2);
            }
        }).show();
        AlertDialogsKtKt.adaptN8AlertDialog(show, true, false, false);
        this.alertDialog = show;
    }

    public static final void showCancelDialog$lambda$103(BaseTemplateView baseTemplateView, Ref.ObjectRef objectRef, DialogInterface dialogInterface, int i) {
        Consumer consumer = (Consumer) objectRef.element;
        if (consumer != null) {
            consumer.accept(Boolean.FALSE);
        }
        objectRef.element = null;
    }

    public static final void showCancelDialog$lambda$106(BaseTemplateView baseTemplateView, DialogInterface dialogInterface, int i) {
        Function0 function0 = baseTemplateView.onCancelDialogNegativeClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void controlTopButtonState(boolean z) {
        FrameLayout frameLayout = this.topButtonBar;
        if (frameLayout != null) {
            AnimatorKt.alphaTo(frameLayout, z ? 1.0f : TextStyleCategoryInfo.MAX_TEXTSIZE, 0.95f, 0.35f, null);
        }
        TextView textView = (TextView) getRootView().findViewById(R.id.kg_btn_editor_cancel);
        if (textView != null) {
            textView.setClickable(z);
        }
        TextView textView2 = (TextView) getRootView().findViewById(R.id.kg_btn_editor_apply);
        if (textView2 != null) {
            textView2.setClickable(z);
        }
    }

    public final void setCombineAnimListener(@Nullable CombineEditListener combineEditListener) {
        this.combineEditListener = combineEditListener;
    }

    public final void setOnceWallpaperReadyListener(@Nullable Function0<Unit> function0) {
        if (function0 != null && (this.templateReadyIds.contains(1) || this.templateReadyIds.contains(2))) {
            function0.invoke();
        } else {
            this.onceWallpaperReadyListener = function0;
        }
    }

    public final int getTemplateDialogOffset() {
        CombineEditListener combineEditListener = this.combineEditListener;
        if (combineEditListener != null) {
            return combineEditListener.getDialogOffset();
        }
        return 0;
    }

    @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
    public void onShowBottomSheet() {
        FrameLayout root;
        Log.d("Keyguard-Editor-BaseTemplateView", "onShowBottomSheet: combineEditListener=" + (this.combineEditListener != null));
        TextView textView = this.templateTitle;
        if (textView != null) {
            AnimatorKt.alphaTo(textView, TextStyleCategoryInfo.MAX_TEXTSIZE, 1.0f, 0.15f, null);
        }
        scaleTipsIsVisible(false);
        CombineEditListener combineEditListener = this.combineEditListener;
        if (combineEditListener != null) {
            combineEditListener.onShowBottomSheet();
        }
        TemplateButtonBar primaryButtonBar = getPrimaryButtonBar();
        if (primaryButtonBar == null || (root = primaryButtonBar.getRoot()) == null) {
            return;
        }
        root.setVisibility(8);
    }

    @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
    public void onDismissBottomSheetForScreenChange(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        CombineEditListener combineEditListener = this.combineEditListener;
        if (combineEditListener != null) {
            combineEditListener.onDismissBottomSheetForScreenChange(newConfig);
        }
    }

    @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
    public void onDismissBottomSheet() {
        FrameLayout root;
        if (!this.isExit && this.isDismissTemplateTitle) {
            postDelayed(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda25
                @Override // java.lang.Runnable
                public final void run() {
                    BaseTemplateView.onDismissBottomSheet$lambda$108(BaseTemplateView.this);
                }
            }, 150L);
        }
        this.isDismissTemplateTitle = true;
        CombineEditListener combineEditListener = this.combineEditListener;
        if (combineEditListener != null) {
            combineEditListener.onDismissBottomSheet();
        }
        scaleTipsIsVisible(true);
        controlTopButtonState(true);
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (!deviceUtil.isPad()) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!deviceUtil.isFoldLargeScreen(context)) {
                TemplateButtonBar primaryButtonBar = getPrimaryButtonBar();
                if (primaryButtonBar == null || (root = primaryButtonBar.getRoot()) == null) {
                    return;
                }
                root.setVisibility(0);
                return;
            }
        }
        EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        BuildersKt.launch(companion.getCoroutineScope(context2), Dispatchers.getMain(), null, new BaseTemplateView$onDismissBottomSheet$2(this, null));
    }

    public static final void onDismissBottomSheet$lambda$108(BaseTemplateView baseTemplateView) {
        TextView textView = baseTemplateView.templateTitle;
        if (textView != null) {
            AnimatorKt.alphaTo(textView, 1.0f, 0.95f, 0.35f, null);
        }
    }

    public void onShowButtonBar(float f) {
        TemplateButtonBar templateButtonBar = this.primaryButtonBar;
        if (templateButtonBar != null) {
            templateButtonBar.changeAlpha(RangesKt.coerceAtLeast(RangesKt.coerceAtMost(f, 1.0f), TextStyleCategoryInfo.MAX_TEXTSIZE));
        }
    }

    public final void onShowTitleText() {
        TextView textView = this.templateTitle;
        if (textView == null || textView.getVisibility() == 0) {
            return;
        }
        textView.setVisibility(0);
    }

    @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
    public void onPreviewChanged(boolean z, boolean z2) {
        BaseClockView baseClockView = this.miuiClockView;
        if (baseClockView != null) {
            CombineEditListener.DefaultImpls.onPreviewChanged(baseClockView, z, false);
        }
        if (z) {
            TemplateButtonBar templateButtonBar = this.primaryButtonBar;
            if (templateButtonBar != null) {
                templateButtonBar.changeAlpha(TextStyleCategoryInfo.MAX_TEXTSIZE);
                return;
            }
            return;
        }
        TemplateButtonBar templateButtonBar2 = this.primaryButtonBar;
        if (templateButtonBar2 != null) {
            templateButtonBar2.changeAlpha(1.0f);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        BaseClockView baseClockView;
        KgVisualCheckBox wallpaperPickerButton;
        KgVisualCheckBox wallpaperPickerButton2;
        super.onWindowFocusChanged(z);
        if (z) {
            TemplateButtonBar templateButtonBar = this.primaryButtonBar;
            if (templateButtonBar != null && (wallpaperPickerButton2 = templateButtonBar.getWallpaperPickerButton()) != null) {
                wallpaperPickerButton2.setClickable(true);
            }
            if (BaseTemplateView.this.isDepthProgressInterrupted) {
                dismissDepthVideoProgressDialogOnInterrupt();
            }
        }
        if (reloadTemplate(z) || !z) {
            return;
        }
        TemplateButtonBar primaryButtonBar = getPrimaryButtonBar();
        if (primaryButtonBar != null && (wallpaperPickerButton = primaryButtonBar.getWallpaperPickerButton()) != null && wallpaperPickerButton.isChecked()) {
            wallpaperPickerButton.setChecked(false);
        }
        AutoBottomSheet autoBottomSheet = this.wallpaperFilterAutoBottomSheet;
        if (autoBottomSheet == null || !autoBottomSheet.isShowing()) {
            BaseClockView baseClockView2 = (BaseClockView) getClockLayer();
            if ((baseClockView2 != null && baseClockView2.showBottomSheetModal()) || this.isExit || this.applying || (baseClockView = (BaseClockView) getClockLayer()) == null) {
                return;
            }
            baseClockView.onEditorSubUIDismissed();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean reloadTemplate(boolean z) {
        Integer num;
        CommonConfig commonConfig;
        TemplateConfig lockscreenInfo = null;
        String readTemplateInfo = null;
        CommonConfig commonConfig2;
        TemplateConfig lockscreenInfo2;
        WallpaperInfo wallpaperInfo;
        if (this.isAodDialogTemplate && indexOfChild(this.wallpaperLayer) != -1) {
            removeView(this.wallpaperLayer);
            View view = this.wallpaperLayer;
            if (view != null) {
                addViewToTemplate(view, 0);
            }
        }
        if (z) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            boolean isDualClockAvailable = DualClockManager.isDualClockAvailable(context);
            boolean z2 = this.isDualClock;
            if (isDualClockAvailable != z2) {
                this.isDualClock = !z2;
                BaseClockView baseClockView = (BaseClockView) getClockLayer();
                if (baseClockView != null) {
                    baseClockView.updateIsDualClock(this.isDualClock);
                }
                WallpaperInfo wallpaperInfo2 = null;
                this.colorModes = null;
                try {
                    TemplateApi.Companion companion = TemplateApi.Companion;
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    readTemplateInfo = companion.getInstance(context2).readTemplateInfo();
                } catch (Exception e) {
                    Log.w("Keyguard-Editor-BaseTemplateView", "reloadTemplate: failed to parse saved template info", e);
                }
                if (readTemplateInfo != null && (commonConfig2 = (CommonConfig) GsonSingletonKt.getGSON_SINGLETON().fromJson(readTemplateInfo, CommonConfig.class)) != null && (lockscreenInfo2 = commonConfig2.getLockscreenInfo()) != null && (wallpaperInfo = lockscreenInfo2.getWallpaperInfo()) != null) {
                    num = Integer.valueOf(wallpaperInfo.getMagicType());
                    commonConfig = this.templateConfig;
                    if (commonConfig != null && (lockscreenInfo = commonConfig.getLockscreenInfo()) != null) {
                        wallpaperInfo2 = lockscreenInfo.getWallpaperInfo();
                    }
                    if (num != null && wallpaperInfo2 != null) {
                        wallpaperInfo2.updateMagicType(num.intValue());
                        DataUtil dataUtil = DataUtil.INSTANCE;
                        Context context3 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        dataUtil.resetWallpaperInfoMagicType(wallpaperInfo2, wallpaperInfo2, context3);
                    }
                    if (this.editable) {
                        FrameLayout frameLayout = this.topButtonBar;
                        if (frameLayout != null) {
                            frameLayout.setTranslationY(TextStyleCategoryInfo.MAX_TEXTSIZE);
                        }
                        setOutlineProvider(new RoundOutlineProvider(getResources().getDimension(R.dimen.kg_template_view_radius)));
                        if (edited) {
                            applyTemplateInfo();
                        }
                    }
                    loadTemplate(this.templateConfig, true);
                    return true;
                }
                num = null;
                commonConfig = this.templateConfig;
                if (commonConfig != null) {
                    wallpaperInfo2 = lockscreenInfo.getWallpaperInfo();
                }
                if (num != null) {
                    wallpaperInfo2.updateMagicType(num.intValue());
                    DataUtil dataUtil2 = DataUtil.INSTANCE;
                    Context context32 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context32, "getContext(...)");
                    dataUtil2.resetWallpaperInfoMagicType(wallpaperInfo2, wallpaperInfo2, context32);
                }
                if (this.editable) {
                }
                loadTemplate(this.templateConfig, true);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Job job = this.wallpaperDarkResultJob;
        if (job != null) {
            job.cancel(null);
        }
        this.wallpaperDarkResultJob = null;
        unRegisterTimeUpdateBroadcast();
        ImageSegmentHandler.INSTANCE.removeVideoSegmentServiceListener(this.depthVideoAiServiceListener);
        if (this.editable) {
            ColorPickerCache.INSTANCE.cacheAodColorData(null);
        }
    }

    public final void onReceiveActivityResult(int i, int i2, @Nullable Intent intent) {
        WallpaperEditor wallpaperEditor = this.wallpaperEditor;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        wallpaperEditor.handleThemePickerResult(i, i2, intent, context);
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.onEditorSubUIDismissed();
        }
    }

    public final void clearEditeStatus() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.clearEditeStatus();
        }
    }

    public final void clearGalleryContent() {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        CommonConfig commonConfig = this.templateConfig;
        if (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) {
            return;
        }
        wallpaperInfo.setGalleryContent("");
    }

    @Override // com.miui.keyguard.editor.edit.base.EditCallback
    @Nullable
    public Object getData(@NotNull String key, @NotNull Object... params) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(key, MagicType.MAGIC_TYPE)) {
            IWallpaperLayer wallpaperLayer = getWallpaperLayer();
            if (wallpaperLayer != null) {
                return Integer.valueOf(wallpaperLayer.currentMagicType());
            }
            return null;
        }
        return EditCallback.DefaultImpls.getData(this, key, params);
    }

    public final void updateHierarchyStatus(int i) {
        EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.editFragment);
        if (viewModel != null) {
            viewModel.updateHierarchyStatus(i, false, true, false);
        }
    }

    public final boolean isGlassClockEffect() {
        EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.editFragment);
        return viewModel != null && viewModel.getFontFilterId() == 5;
    }

    public final boolean shouldEnableHierarchy() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        return DeviceUtil.INSTANCE.isSupportHierarchyDevices() && (baseClockView != null ? baseClockView.supportHierarchy() : true) && !isInternationalGalleryOpen();
    }

    public final boolean shouldOpenVideoDepth() {
        CommonConfig commonConfig;
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        return (!FileUtil.isSupportVideoDepth() || (commonConfig = this.templateConfig) == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null || !wallpaperInfo.isDepthVideo()) ? false : true;
    }

    public final boolean getVideoProcessedByAI() {
        return this.videoProcessedByAI;
    }

    public final void setVideoProcessedByAI(boolean z) {
        this.videoProcessedByAI = z;
    }

    public final boolean shouldEnableVideoDepthWithCloseStatus() {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        Wallpaper.Companion companion = Wallpaper.Companion;
        CommonConfig commonConfig = this.templateConfig;
        return companion.isLivePhotoResource((commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) ? null : Integer.valueOf(wallpaperInfo.getVideoType())) && FileUtil.isSupportVideoDepth() && !this.videoProcessedByAI;
    }

    @Override // com.miui.keyguard.editor.edit.base.EditCallback
    public void onEdited(int i, @Nullable Object obj) {
        EditFragmentViewModel viewModel;
        TemplateChangeRecorder templateChangeRecorder;
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        TemplateConfig lockscreenInfo2;
        WallpaperInfo wallpaperInfo2;
        TemplateConfig lockscreenInfo3;
        WallpaperInfo wallpaperInfo3;
        TemplateConfig lockscreenInfo4 = null;
        TemplateConfig lockscreenInfo5;
        WallpaperInfo wallpaperInfo4;
        TemplateConfig lockscreenInfo6;
        HierarchyImageAvoidController avoidController;
        TemplateConfig lockscreenInfo7;
        WallpaperInfo wallpaperInfo5;
        TemplateConfig lockscreenInfo8;
        TemplateConfig lockscreenInfo9;
        TemplateConfig lockscreenInfo10;
        TemplateConfig lockscreenInfo11;
        TemplateConfig lockscreenInfo12;
        WallpaperInfo wallpaperInfoForVideo;
        TemplateConfig lockscreenInfo13;
        WallpaperInfo wallpaperInfo6;
        TemplateConfig lockscreenInfo14;
        TemplateConfig lockscreenInfo15 = null;
        TemplateConfig lockscreenInfo16;
        WallpaperInfo wallpaperInfo7;
        TemplateConfig lockscreenInfo17;
        TemplateConfig lockscreenInfo18;
        WallpaperInfo wallpaperInfo8;
        Bitmap currentWallpaper;
        TemplateConfig lockscreenInfo19;
        WallpaperInfo wallpaperInfo9;
        CommonConfig commonConfig;
        TemplateConfig lockscreenInfo20;
        WallpaperInfo wallpaperInfo10;
        TemplateConfig lockscreenInfo21;
        WallpaperInfo wallpaperInfo11;
        TemplateConfig lockscreenInfo22;
        TemplateConfig lockscreenInfo23;
        TemplateConfig lockscreenInfo24;
        TemplateConfig lockscreenInfo25;
        TemplateConfig lockscreenInfo26;
        Log.i("Keyguard-Editor-BaseTemplateView", "onEdited: " + i + ", " + obj + " " + this.initFinish);
        markEdited();
        if (i == 30) {
            WallpaperTypeInfo wallpaperTypeInfo = (WallpaperTypeInfo) obj;
            if (!Intrinsics.areEqual(wallpaperTypeInfo != null ? wallpaperTypeInfo.getType() : null, "image") && (viewModel = EditFragmentViewModel.Companion.getViewModel(this.editFragment)) != null && (templateChangeRecorder = viewModel.getTemplateChangeRecorder()) != null) {
                templateChangeRecorder.clearAllRecord();
            }
            clearGalleryContent();
            this.isWallpaperChanged = true;
            onWallpaperSelected(wallpaperTypeInfo);
            clearSubjectWhenSuperWallpaper(wallpaperTypeInfo);
            this.shouldSetColorSelectionToAuto = true;
            BaseClockView baseClockView = (BaseClockView) getClockLayer();
            if (baseClockView != null) {
                baseClockView.resetStyleEditor();
            }
        } else if (i == 31) {
            BaseTemplateView.this.isDepthProgressInterrupted = false;
            ImageSegmentHandler.INSTANCE.removeVideoSegmentServiceListener(this.depthVideoAiServiceListener);
            AlertDialog alertDialog = BaseTemplateView.this.depthVideoProgressDialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            onDepthVideoProduced((String) obj);
            resetClockFontColor();
        } else if (i != 71) {
            switch (i) {
                case 35:
                    CommonConfig commonConfig2 = this.templateConfig;
                    if (commonConfig2 != null && (lockscreenInfo = commonConfig2.getLockscreenInfo()) != null && (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) != null) {
                        wallpaperInfo.updateMagicType(0);
                    }
                    setForegroundVisibleWithDepthVideo();
                    resetClockFontColor();
                    break;
                case 36:
                    CommonConfig commonConfig3 = this.templateConfig;
                    if (commonConfig3 != null && (lockscreenInfo2 = commonConfig3.getLockscreenInfo()) != null && (wallpaperInfo2 = lockscreenInfo2.getWallpaperInfo()) != null) {
                        wallpaperInfo2.updateMagicType(MagicType.TYPE_DEPTH_VIDEO);
                    }
                    setForegroundVisibleWithDepthVideo();
                    resetClockFontColor();
                    break;
                case 37:
                    CommonConfig commonConfig4 = this.templateConfig;
                    if (((commonConfig4 == null || (lockscreenInfo14 = commonConfig4.getLockscreenInfo()) == null) ? null : lockscreenInfo14.getWallpaperInfo()) != null && (getWallpaperLayer() instanceof CombinedWallpaperView)) {
                        CommonConfig commonConfig5 = this.templateConfig;
                        if (commonConfig5 != null && (lockscreenInfo12 = commonConfig5.getLockscreenInfo()) != null && (wallpaperInfoForVideo = lockscreenInfo12.getWallpaperInfoForVideo()) != null) {
                            CommonConfig commonConfig6 = this.templateConfig;
                            wallpaperInfoForVideo.setCurrentWallpaper((commonConfig6 == null || (lockscreenInfo13 = commonConfig6.getLockscreenInfo()) == null || (wallpaperInfo6 = lockscreenInfo13.getWallpaperInfo()) == null) ? null : wallpaperInfo6.getCurrentWallpaper());
                        }
                        CommonConfig commonConfig7 = this.templateConfig;
                        WallpaperInfo wallpaperInfo12 = (commonConfig7 == null || (lockscreenInfo11 = commonConfig7.getLockscreenInfo()) == null) ? null : lockscreenInfo11.getWallpaperInfo();
                        CommonConfig commonConfig8 = this.templateConfig;
                        if (commonConfig8 != null && (lockscreenInfo9 = commonConfig8.getLockscreenInfo()) != null) {
                            CommonConfig commonConfig9 = this.templateConfig;
                            lockscreenInfo9.setWallpaperInfo((commonConfig9 == null || (lockscreenInfo10 = commonConfig9.getLockscreenInfo()) == null) ? null : lockscreenInfo10.getWallpaperInfoForVideo());
                        }
                        CommonConfig commonConfig10 = this.templateConfig;
                        if (commonConfig10 != null && (lockscreenInfo8 = commonConfig10.getLockscreenInfo()) != null) {
                            lockscreenInfo8.setWallpaperInfoForVideo(wallpaperInfo12);
                        }
                        if (shouldOpenVideoDepth()) {
                            CommonConfig commonConfig11 = this.templateConfig;
                            if (commonConfig11 != null && (lockscreenInfo7 = commonConfig11.getLockscreenInfo()) != null && (wallpaperInfo5 = lockscreenInfo7.getWallpaperInfo()) != null) {
                                wallpaperInfo5.updateMagicType(MagicType.TYPE_DEPTH_VIDEO);
                            }
                            HierarchyImageView hierarchyImageView = (HierarchyImageView) getHierarchyLayer();
                            if (hierarchyImageView != null && (avoidController = hierarchyImageView.getAvoidController()) != null) {
                                avoidController.setUserOpenDepthVideo(true);
                            }
                        } else {
                            CommonConfig commonConfig12 = this.templateConfig;
                            if (commonConfig12 != null && (lockscreenInfo3 = commonConfig12.getLockscreenInfo()) != null && (wallpaperInfo3 = lockscreenInfo3.getWallpaperInfo()) != null) {
                                wallpaperInfo3.resetMagicType("image to video: not depth video");
                            }
                        }
                        IWallpaperLayer wallpaperLayer = getWallpaperLayer();
                        Intrinsics.checkNotNull(wallpaperLayer, "null cannot be cast to non-null type com.miui.keyguard.editor.edit.wallpaper.CombinedWallpaperView");
                        CombinedWallpaperView combinedWallpaperView = (CombinedWallpaperView) wallpaperLayer;
                        CommonConfig commonConfig13 = this.templateConfig;
                        WallpaperInfo wallpaperInfo13 = (commonConfig13 == null || (lockscreenInfo6 = commonConfig13.getLockscreenInfo()) == null) ? null : lockscreenInfo6.getWallpaperInfo();
                        Intrinsics.checkNotNull(wallpaperInfo13);
                        CommonConfig commonConfig14 = this.templateConfig;
                        combinedWallpaperView.switchWallpaperView(wallpaperInfo13, (commonConfig14 == null || (lockscreenInfo5 = commonConfig14.getLockscreenInfo()) == null || (wallpaperInfo4 = lockscreenInfo5.getWallpaperInfo()) == null) ? null : wallpaperInfo4.getCurrentWallpaper(), null, false, false, null, true);
                        if (this.transitionBackground == null) {
                            this.needResetBackground = true;
                        } else {
                            combinedWallpaperView.setBackgroundDrawable(new BitmapDrawable(getResources(), this.transitionBackground));
                            this.needRemoveBackground = true;
                        }
                        startForcePlayerWithDepthVideo("img to video");
                        BaseClockView baseClockView2 = (BaseClockView) getClockLayer();
                        if (baseClockView2 != null) {
                            baseClockView2.switchTips(false);
                        }
                        setLongClickListenerForLivePhoto();
                        resetClockFontColor();
                        CommonConfig commonConfig15 = this.templateConfig;
                        if (commonConfig15 != null && (lockscreenInfo4 = commonConfig15.getLockscreenInfo()) != null) {
                            WallpaperInfo r5 = lockscreenInfo4.getWallpaperInfo();
                        }
                        Log.d("AIWallPaperManager", "video to image " + (lockscreenInfo4 != null ? lockscreenInfo4.getWallpaperInfo() : null));
                    }
                    BaseClockView baseClockView3 = (BaseClockView) getClockLayer();
                    if (baseClockView3 != null) {
                        baseClockView3.resetStyleEditor();
                        break;
                    }
                    break;
                case 38:
                    CommonConfig commonConfig16 = this.templateConfig;
                    if (((commonConfig16 == null || (lockscreenInfo26 = commonConfig16.getLockscreenInfo()) == null) ? null : lockscreenInfo26.getWallpaperInfo()) != null && (getWallpaperLayer() instanceof CombinedWallpaperView)) {
                        CommonConfig commonConfig17 = this.templateConfig;
                        WallpaperInfo wallpaperInfoForVideo2 = (commonConfig17 == null || (lockscreenInfo25 = commonConfig17.getLockscreenInfo()) == null) ? null : lockscreenInfo25.getWallpaperInfoForVideo();
                        CommonConfig commonConfig18 = this.templateConfig;
                        if (commonConfig18 != null && (lockscreenInfo23 = commonConfig18.getLockscreenInfo()) != null) {
                            CommonConfig commonConfig19 = this.templateConfig;
                            lockscreenInfo23.setWallpaperInfoForVideo((commonConfig19 == null || (lockscreenInfo24 = commonConfig19.getLockscreenInfo()) == null) ? null : lockscreenInfo24.getWallpaperInfo());
                        }
                        CommonConfig commonConfig20 = this.templateConfig;
                        if (commonConfig20 != null && (lockscreenInfo22 = commonConfig20.getLockscreenInfo()) != null) {
                            lockscreenInfo22.setWallpaperInfo(wallpaperInfoForVideo2);
                        }
                        CommonConfig commonConfig21 = this.templateConfig;
                        if (commonConfig21 != null && (lockscreenInfo19 = commonConfig21.getLockscreenInfo()) != null && (wallpaperInfo9 = lockscreenInfo19.getWallpaperInfo()) != null && wallpaperInfo9.getSupportSubject()) {
                            CommonConfig commonConfig22 = this.templateConfig;
                            if (((commonConfig22 == null || (lockscreenInfo21 = commonConfig22.getLockscreenInfo()) == null || (wallpaperInfo11 = lockscreenInfo21.getWallpaperInfo()) == null) ? null : wallpaperInfo11.getSubjectBitmap()) != null && shouldEnableHierarchy() && (commonConfig = this.templateConfig) != null && (lockscreenInfo20 = commonConfig.getLockscreenInfo()) != null && (wallpaperInfo10 = lockscreenInfo20.getWallpaperInfo()) != null) {
                                wallpaperInfo10.updateMagicType(MagicType.TYPE_DEPTH);
                            }
                        }
                        setLongClickListenerForLivePhoto();
                        IWallpaperLayer wallpaperLayer2 = getWallpaperLayer();
                        Intrinsics.checkNotNull(wallpaperLayer2, "null cannot be cast to non-null type com.miui.keyguard.editor.edit.wallpaper.CombinedWallpaperView");
                        CombinedWallpaperView combinedWallpaperView2 = (CombinedWallpaperView) wallpaperLayer2;
                        if (this.transitionBackground == null) {
                            CommonConfig commonConfig23 = this.templateConfig;
                            if (commonConfig23 != null && (lockscreenInfo18 = commonConfig23.getLockscreenInfo()) != null && (wallpaperInfo8 = lockscreenInfo18.getWallpaperInfo()) != null && (currentWallpaper = wallpaperInfo8.getCurrentWallpaper()) != null) {
                                combinedWallpaperView2.setBackgroundDrawable(new CenterCropDrawable(currentWallpaper));
                            }
                            this.needResetBackground = true;
                        } else {
                            combinedWallpaperView2.setBackgroundDrawable(new BitmapDrawable(getResources(), this.transitionBackground));
                            this.needRemoveBackground = true;
                        }
                        CommonConfig commonConfig24 = this.templateConfig;
                        WallpaperInfo wallpaperInfo14 = (commonConfig24 == null || (lockscreenInfo17 = commonConfig24.getLockscreenInfo()) == null) ? null : lockscreenInfo17.getWallpaperInfo();
                        Intrinsics.checkNotNull(wallpaperInfo14);
                        CommonConfig commonConfig25 = this.templateConfig;
                        combinedWallpaperView2.switchWallpaperView(wallpaperInfo14, (commonConfig25 == null || (lockscreenInfo16 = commonConfig25.getLockscreenInfo()) == null || (wallpaperInfo7 = lockscreenInfo16.getWallpaperInfo()) == null) ? null : wallpaperInfo7.getCurrentWallpaper(), null, false, false, null, true);
                        View view = this.depthVideoForegroundLayer;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        stopForcePlayerWithDepthVideo();
                        BaseClockView baseClockView4 = (BaseClockView) getClockLayer();
                        if (baseClockView4 != null) {
                            baseClockView4.switchTips(true);
                        }
                        resetClockFontColor();
                        CommonConfig commonConfig26 = this.templateConfig;
                        if (commonConfig26 != null && (lockscreenInfo15 = commonConfig26.getLockscreenInfo()) != null) {
                            WallpaperInfo r5 = lockscreenInfo15.getWallpaperInfo();
                        }
                        Log.d("AIWallPaperManager", " image to video " + (lockscreenInfo15 != null ? lockscreenInfo15.getWallpaperInfo() : null));
                    }
                    BaseClockView baseClockView5 = (BaseClockView) getClockLayer();
                    if (baseClockView5 != null) {
                        baseClockView5.resetStyleEditor();
                        break;
                    }
                    break;
            }
        } else if (!(obj instanceof ColorSelectBean)) {
            return;
        }
        FollowSystemListener followSystemListener = this.followSystemListener;
        if (followSystemListener != null) {
            followSystemListener.trigger(2, new EditData(i, obj));
        }
    }

    @NotNull
    public final DynamicSwitchCallback getDynamicSwitchCallback() {
        return this.dynamicSwitchCallback;
    }

    public final void resetClockFontColor() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.resetClockFontColor();
        }
    }

    public final void dismissDepthVideoProgressDialogOnInterrupt() {
        Log.i("Keyguard-Editor-BaseTemplateView", "dismissDepthVideoProgressDialogOnInterrupt");
        BaseTemplateView.this.isDepthProgressInterrupted = false;
        ImageSegmentHandler.INSTANCE.removeVideoSegmentServiceListener(this.depthVideoAiServiceListener);
        VideoSegmentAbility videoSegmentAbility = this.videoSegmentAbility;
        if (videoSegmentAbility != null && videoSegmentAbility.isSupport()) {
            VideoSegmentAbility videoSegmentAbility2 = this.videoSegmentAbility;
            if (videoSegmentAbility2 != null) {
                videoSegmentAbility2.destroy();
            }
        } else {
            FastPlayer fastPlayer = this.produceVideoFastPlayer;
            if (fastPlayer != null) {
                fastPlayer.release();
            }
        }
        AlertDialog alertDialog = BaseTemplateView.this.depthVideoProgressDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            alertDialog.dismiss();
        }
        EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.editFragment);
        if (viewModel != null) {
            viewModel.updateHierarchyStatus(6, false, true, false);
        }
    }

    public final void showProduceDepthVideoProgressDialog(int i) {
        if (BaseTemplateView.this.depthVideoProgressDialog == null) {
            View inflate = View.inflate(getContext(), R.layout.kg_depth_video_progress_dialog_view, null);
            BaseTemplateView.this.depthVideoProgressDialogPercent = (TextView) inflate.findViewById(R.id.depthVideoProgressDialogPercent);
            BaseTemplateView.this.depthVideoProgressDialogProgress = (ProgressBar) inflate.findViewById(R.id.depthVideoProgressDialogProgress);
            TextView textView = BaseTemplateView.this.depthVideoProgressDialogPercent;
            if (textView != null) {
                textView.setText(i + "%");
            }
            ProgressBar progressBar = BaseTemplateView.this.depthVideoProgressDialogProgress;
            if (progressBar != null) {
                progressBar.setProgress(i);
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BaseTemplateView.this.depthVideoProgressDialog = new AlertDialogBuilder(context, miuix.appcompat.R.style.AlertDialog_Theme_DayNight_Danger).setView(inflate).setCancelable(false).setNegativeButton(R.string.kg_dialog_apply_super_wallpaper_negative_button, new DialogInterface.OnClickListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda9
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    BaseTemplateView.showProduceDepthVideoProgressDialog$lambda$117(BaseTemplateView.this, dialogInterface, i2);
                }
            }).setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda10
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    BaseTemplateView.this.cancelDialogShow = true;
                }
            }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda11
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    BaseTemplateView.this.cancelDialogShow = false;
                }
            }).show();
            return;
        }
        TextView textView2 = BaseTemplateView.this.depthVideoProgressDialogPercent;
        if (textView2 != null) {
            textView2.setText(i + "%");
        }
        ProgressBar progressBar2 = BaseTemplateView.this.depthVideoProgressDialogProgress;
        if (progressBar2 != null) {
            progressBar2.setProgress(i);
        }
        AlertDialog alertDialog = BaseTemplateView.this.depthVideoProgressDialog;
        Intrinsics.checkNotNull(alertDialog);
        if (alertDialog.isShowing()) {
            return;
        }
        AlertDialog alertDialog2 = BaseTemplateView.this.depthVideoProgressDialog;
        Intrinsics.checkNotNull(alertDialog2);
        alertDialog2.show();
    }

    public static final void showProduceDepthVideoProgressDialog$lambda$117(BaseTemplateView baseTemplateView, DialogInterface dialogInterface, int i) {
        baseTemplateView.isDepthProgressInterrupted = false;
        ImageSegmentHandler.INSTANCE.removeVideoSegmentServiceListener(baseTemplateView.depthVideoAiServiceListener);
        VideoSegmentAbility videoSegmentAbility = baseTemplateView.videoSegmentAbility;
        if (videoSegmentAbility != null && videoSegmentAbility.isSupport()) {
            VideoSegmentAbility videoSegmentAbility2 = baseTemplateView.videoSegmentAbility;
            if (videoSegmentAbility2 != null) {
                videoSegmentAbility2.destroy();
            }
        } else {
            FastPlayer fastPlayer = baseTemplateView.produceVideoFastPlayer;
            if (fastPlayer != null) {
                fastPlayer.release();
            }
        }
        dialogInterface.dismiss();
    }

    public final void interruptProduceDepthVideoProgressDialog(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        BaseTemplateView.this.isDepthProgressInterrupted = false;
        ImageSegmentHandler.INSTANCE.removeVideoSegmentServiceListener(this.depthVideoAiServiceListener);
        AlertDialog alertDialog = BaseTemplateView.this.depthVideoProgressDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.editFragment);
        if (viewModel != null) {
            viewModel.updateHierarchyStatus(6, false, true, false);
        }
    }

    public final void clearSubjectWhenSuperWallpaper(WallpaperTypeInfo wallpaperTypeInfo) {
        CommonConfig commonConfig;
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        if (!StringsKt.equals(wallpaperTypeInfo != null ? wallpaperTypeInfo.getType() : null, CategoryConstants.CATEGORY_SUPER_WALLPAPER, false) || (commonConfig = this.templateConfig) == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) {
            return;
        }
        wallpaperInfo.setSubject(null);
        wallpaperInfo.resetMagicType("clear subject");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[RETURN] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WallpaperPositionInfo getPositionInfo(@Nullable WallpaperInfo wallpaperInfo) {
        Bitmap currentWallpaper;
        IWallpaperLayer wallpaperLayer;
        Wallpaper.Companion companion = Wallpaper.Companion;
        String resourceType = wallpaperInfo != null ? wallpaperInfo.getResourceType() : null;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (companion.needSmallSensorWallpaper(resourceType, context)) {
            if ((wallpaperInfo != null ? wallpaperInfo.getCurrentSmallSensorWallpaper() : null) != null) {
                currentWallpaper = wallpaperInfo.getCurrentSmallSensorWallpaper();
                wallpaperLayer = getWallpaperLayer();
                if (wallpaperLayer == null) {
                    return wallpaperLayer.getPosition(currentWallpaper);
                }
                return null;
            }
        }
        currentWallpaper = wallpaperInfo != null ? wallpaperInfo.getCurrentWallpaper() : null;
        wallpaperLayer = getWallpaperLayer();
        if (wallpaperLayer == null) {
        }
        return null;
    }

    public void onWallpaperSelected(@Nullable WallpaperTypeInfo wallpaperTypeInfo) {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        TemplateConfig lockscreenInfo2;
        WallpaperInfo wallpaperInfo2;
        TemplateConfig lockscreenInfo3;
        WallpaperInfo wallpaperInfo3;
        TemplateConfig lockscreenInfo4;
        TemplateConfig lockscreenInfo5;
        TemplateConfig lockscreenInfo6;
        WallpaperInfo wallpaperInfo4;
        TemplateConfig lockscreenInfo7;
        WallpaperInfo wallpaperInfo5;
        Integer videoType;
        TemplateConfig lockscreenInfo8;
        WallpaperInfo wallpaperInfo6;
        Boolean isSupportLoop;
        TemplateConfig lockscreenInfo9;
        WallpaperInfo wallpaperInfo7;
        TemplateConfig lockscreenInfo10;
        WallpaperInfo wallpaperInfo8;
        TemplateConfig lockscreenInfo11;
        WallpaperInfo wallpaperInfo9;
        TemplateConfig lockscreenInfo12;
        WallpaperInfo wallpaperInfo10;
        TemplateConfig lockscreenInfo13;
        WallpaperInfo wallpaperInfo11;
        TemplateConfig lockscreenInfo14;
        WallpaperInfo wallpaperInfo12;
        TemplateConfig lockscreenInfo15;
        WallpaperInfo wallpaperInfo13;
        TemplateConfig lockscreenInfo16;
        WallpaperInfo wallpaperInfo14;
        String str;
        TemplateConfig lockscreenInfo17;
        WallpaperInfo wallpaperInfo15;
        TemplateConfig lockscreenInfo18;
        WallpaperInfo wallpaperInfo16;
        TemplateConfig lockscreenInfo19;
        WallpaperInfo wallpaperInfo17;
        SensorWallpaperPrams sensorWallpaperPrams;
        TemplateConfig lockscreenInfo20;
        WallpaperInfo wallpaperInfo18;
        CommonConfig commonConfig = this.templateConfig;
        if (commonConfig != null && (lockscreenInfo20 = commonConfig.getLockscreenInfo()) != null && (wallpaperInfo18 = lockscreenInfo20.getWallpaperInfo()) != null) {
            wallpaperInfo18.setCurrentWallpaper(wallpaperTypeInfo != null ? wallpaperTypeInfo.getBitmap() : null);
        }
        CommonConfig commonConfig2 = this.templateConfig;
        if (commonConfig2 != null && (lockscreenInfo19 = commonConfig2.getLockscreenInfo()) != null && (wallpaperInfo17 = lockscreenInfo19.getWallpaperInfo()) != null) {
            wallpaperInfo17.setCurrentSmallSensorWallpaper((wallpaperTypeInfo == null || (sensorWallpaperPrams = wallpaperTypeInfo.getSensorWallpaperPrams()) == null) ? null : sensorWallpaperPrams.getCurrentSmallSensorWallpaper());
        }
        CommonConfig commonConfig3 = this.templateConfig;
        if (commonConfig3 != null && (lockscreenInfo18 = commonConfig3.getLockscreenInfo()) != null && (wallpaperInfo16 = lockscreenInfo18.getWallpaperInfo()) != null) {
            wallpaperInfo16.setResourceType(wallpaperTypeInfo != null ? wallpaperTypeInfo.getType() : null);
        }
        CommonConfig commonConfig4 = this.templateConfig;
        if (commonConfig4 != null && (lockscreenInfo17 = commonConfig4.getLockscreenInfo()) != null && (wallpaperInfo15 = lockscreenInfo17.getWallpaperInfo()) != null) {
            wallpaperInfo15.setOriginResourcePath(wallpaperTypeInfo != null ? wallpaperTypeInfo.getResourcePath() : null);
        }
        CommonConfig commonConfig5 = this.templateConfig;
        if (commonConfig5 != null && (lockscreenInfo16 = commonConfig5.getLockscreenInfo()) != null && (wallpaperInfo14 = lockscreenInfo16.getWallpaperInfo()) != null) {
            if (wallpaperTypeInfo == null || (str = wallpaperTypeInfo.getResourcePath()) == null) {
                str = "";
            }
            wallpaperInfo14.setSource(str);
        }
        CommonConfig commonConfig6 = this.templateConfig;
        if (commonConfig6 != null && (lockscreenInfo15 = commonConfig6.getLockscreenInfo()) != null && (wallpaperInfo13 = lockscreenInfo15.getWallpaperInfo()) != null) {
            wallpaperInfo13.setMask(wallpaperTypeInfo != null ? wallpaperTypeInfo.getMaskPath() : null);
        }
        CommonConfig commonConfig7 = this.templateConfig;
        if (commonConfig7 != null && (lockscreenInfo14 = commonConfig7.getLockscreenInfo()) != null && (wallpaperInfo12 = lockscreenInfo14.getWallpaperInfo()) != null) {
            wallpaperInfo12.setSensorWallpaperPrams(wallpaperTypeInfo != null ? wallpaperTypeInfo.getSensorWallpaperPrams() : null);
        }
        CommonConfig commonConfig8 = this.templateConfig;
        if (commonConfig8 != null && (lockscreenInfo13 = commonConfig8.getLockscreenInfo()) != null && (wallpaperInfo11 = lockscreenInfo13.getWallpaperInfo()) != null) {
            wallpaperInfo11.setPositionInfo(null);
        }
        CommonConfig commonConfig9 = this.templateConfig;
        if (commonConfig9 != null && (lockscreenInfo12 = commonConfig9.getLockscreenInfo()) != null && (wallpaperInfo10 = lockscreenInfo12.getWallpaperInfo()) != null) {
            wallpaperInfo10.setNeedDark(wallpaperTypeInfo != null ? wallpaperTypeInfo.isNeedDark() : false);
        }
        CommonConfig commonConfig10 = this.templateConfig;
        boolean enableBlur = (commonConfig10 == null || (lockscreenInfo11 = commonConfig10.getLockscreenInfo()) == null || (wallpaperInfo9 = lockscreenInfo11.getWallpaperInfo()) == null) ? false : wallpaperInfo9.getEnableBlur();
        CommonConfig commonConfig11 = this.templateConfig;
        boolean z = true;
        if (commonConfig11 != null && (lockscreenInfo10 = commonConfig11.getLockscreenInfo()) != null && (wallpaperInfo8 = lockscreenInfo10.getWallpaperInfo()) != null) {
            wallpaperInfo8.setEnableBlur((wallpaperTypeInfo != null ? wallpaperTypeInfo.getEnableBlur() : false) && enableBlur);
        }
        CommonConfig commonConfig12 = this.templateConfig;
        if (commonConfig12 != null && (lockscreenInfo9 = commonConfig12.getLockscreenInfo()) != null && (wallpaperInfo7 = lockscreenInfo9.getWallpaperInfo()) != null) {
            boolean enableBlur2 = wallpaperInfo7.getEnableBlur();
            if (wallpaperTypeInfo != null) {
                wallpaperTypeInfo.setEnableBlur(enableBlur2);
            }
        }
        CommonConfig commonConfig13 = this.templateConfig;
        if (commonConfig13 != null && (lockscreenInfo8 = commonConfig13.getLockscreenInfo()) != null && (wallpaperInfo6 = lockscreenInfo8.getWallpaperInfo()) != null) {
            if (wallpaperTypeInfo != null && (isSupportLoop = wallpaperTypeInfo.isSupportLoop()) != null) {
                z = isSupportLoop.booleanValue();
            }
            wallpaperInfo6.setSupportLoop(z);
        }
        CommonConfig commonConfig14 = this.templateConfig;
        if (commonConfig14 != null && (lockscreenInfo7 = commonConfig14.getLockscreenInfo()) != null && (wallpaperInfo5 = lockscreenInfo7.getWallpaperInfo()) != null) {
            wallpaperInfo5.setVideoType((wallpaperTypeInfo == null || (videoType = wallpaperTypeInfo.getVideoType()) == null) ? 0 : videoType.intValue());
        }
        CommonConfig commonConfig15 = this.templateConfig;
        if (commonConfig15 != null && (lockscreenInfo6 = commonConfig15.getLockscreenInfo()) != null && (wallpaperInfo4 = lockscreenInfo6.getWallpaperInfo()) != null) {
            wallpaperInfo4.setAiGenerated(wallpaperTypeInfo != null ? wallpaperTypeInfo.isAiGenerated() : false);
        }
        CommonConfig commonConfig16 = this.templateConfig;
        if (commonConfig16 != null && (lockscreenInfo5 = commonConfig16.getLockscreenInfo()) != null) {
            lockscreenInfo5.setDarkenWallpaper(null);
        }
        CommonConfig commonConfig17 = this.templateConfig;
        if (commonConfig17 != null && (lockscreenInfo4 = commonConfig17.getLockscreenInfo()) != null) {
            lockscreenInfo4.setWallpaperInfoForVideo(null);
        }
        CommonConfig commonConfig18 = this.templateConfig;
        if (commonConfig18 != null && (lockscreenInfo3 = commonConfig18.getLockscreenInfo()) != null && (wallpaperInfo3 = lockscreenInfo3.getWallpaperInfo()) != null) {
            wallpaperInfo3.setDirectGenerate(wallpaperTypeInfo != null ? wallpaperTypeInfo.isDirectGenerate() : false);
        }
        CommonConfig commonConfig19 = this.templateConfig;
        if (commonConfig19 != null && (lockscreenInfo2 = commonConfig19.getLockscreenInfo()) != null && (wallpaperInfo2 = lockscreenInfo2.getWallpaperInfo()) != null) {
            wallpaperInfo2.setMattingMode(wallpaperTypeInfo != null ? wallpaperTypeInfo.getMattingMode() : 0);
        }
        CommonConfig commonConfig20 = this.templateConfig;
        if (commonConfig20 != null && (lockscreenInfo = commonConfig20.getLockscreenInfo()) != null && (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) != null) {
            wallpaperInfo.setSupportFullScreenAod(wallpaperTypeInfo != null ? wallpaperTypeInfo.isSupportFullScreenAod() : null);
        }
        IWallpaperLayer wallpaperLayer = getWallpaperLayer();
        if (wallpaperLayer != null) {
            wallpaperLayer.onWallpaperSelected(wallpaperTypeInfo, getFromWhereTag());
        }
    }

    public final void onDepthVideoProduced(String str) {
        HierarchyImageAvoidController avoidController;
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        TemplateConfig lockscreenInfo2;
        WallpaperInfo wallpaperInfo2;
        TemplateConfig lockscreenInfo3;
        WallpaperInfo wallpaperInfo3;
        TemplateConfig lockscreenInfo4;
        WallpaperInfo wallpaperInfo4;
        CommonConfig commonConfig = this.templateConfig;
        if (commonConfig != null && (lockscreenInfo4 = commonConfig.getLockscreenInfo()) != null && (wallpaperInfo4 = lockscreenInfo4.getWallpaperInfo()) != null) {
            wallpaperInfo4.setDepthVideo(str);
        }
        CommonConfig commonConfig2 = this.templateConfig;
        if (commonConfig2 != null && (lockscreenInfo3 = commonConfig2.getLockscreenInfo()) != null && (wallpaperInfo3 = lockscreenInfo3.getWallpaperInfo()) != null) {
            wallpaperInfo3.setOriginResourcePath(str);
        }
        CommonConfig commonConfig3 = this.templateConfig;
        if (commonConfig3 != null && (lockscreenInfo2 = commonConfig3.getLockscreenInfo()) != null && (wallpaperInfo2 = lockscreenInfo2.getWallpaperInfo()) != null) {
            wallpaperInfo2.setDepthVideo(true);
        }
        CommonConfig commonConfig4 = this.templateConfig;
        if (commonConfig4 != null && (lockscreenInfo = commonConfig4.getLockscreenInfo()) != null && (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) != null) {
            wallpaperInfo.updateMagicType(MagicType.TYPE_DEPTH_VIDEO);
        }
        HierarchyImageView hierarchyImageView = (HierarchyImageView) getHierarchyLayer();
        if (hierarchyImageView != null && (avoidController = hierarchyImageView.getAvoidController()) != null) {
            avoidController.setUserOpenDepthVideo(true);
        }
        EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.editFragment);
        if (viewModel != null) {
            viewModel.updateHierarchyStatus(5, false, true, false);
        }
        startForcePlayerWithDepthVideo("produced depth");
    }

    public void applyTemplateInfo() {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        TemplateConfig lockscreenInfo2;
        WallpaperInfo wallpaperInfo2;
        IWallpaperLayer wallpaperLayer;
        WallpaperPositionInfo position = null;
        TemplateConfig lockscreenInfo3;
        WallpaperInfo wallpaperInfo3;
        TemplateConfig lockscreenInfo4;
        WallpaperInfo wallpaperInfo4;
        BaseClockView baseClockView = this.miuiClockView;
        Bitmap bitmap = null;
        if (baseClockView != null) {
            CommonConfig commonConfig = this.templateConfig;
            baseClockView.applyTemplateInfo(commonConfig != null ? commonConfig.getLockscreenInfo() : null);
        }
        CommonConfig commonConfig2 = this.templateConfig;
        if (commonConfig2 == null || (lockscreenInfo = commonConfig2.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) {
            return;
        }
        SegmentInfo subjectInfo = getSubjectInfo();
        wallpaperInfo.setSubjectBitmap(subjectInfo != null ? subjectInfo.getBitmap() : null);
        Wallpaper.Companion companion = Wallpaper.Companion;
        String resourceType = wallpaperInfo.getResourceType();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (companion.needSmallSensorWallpaper(resourceType, context)) {
            CommonConfig commonConfig3 = this.templateConfig;
            if (((commonConfig3 == null || (lockscreenInfo4 = commonConfig3.getLockscreenInfo()) == null || (wallpaperInfo4 = lockscreenInfo4.getWallpaperInfo()) == null) ? null : wallpaperInfo4.getCurrentSmallSensorWallpaper()) != null) {
                CommonConfig commonConfig4 = this.templateConfig;
                if (commonConfig4 != null && (lockscreenInfo3 = commonConfig4.getLockscreenInfo()) != null && (wallpaperInfo3 = lockscreenInfo3.getWallpaperInfo()) != null) {
                    bitmap = wallpaperInfo3.getCurrentSmallSensorWallpaper();
                }
                wallpaperLayer = getWallpaperLayer();
                if (wallpaperLayer != null || (position = wallpaperLayer.getPosition(bitmap)) == null) {
                }
                wallpaperInfo.setPositionInfo(position);
                return;
            }
        }
        CommonConfig commonConfig5 = this.templateConfig;
        if (commonConfig5 != null && (lockscreenInfo2 = commonConfig5.getLockscreenInfo()) != null && (wallpaperInfo2 = lockscreenInfo2.getWallpaperInfo()) != null) {
            bitmap = wallpaperInfo2.getCurrentWallpaper();
        }
        wallpaperLayer = getWallpaperLayer();
        if (wallpaperLayer != null) {
        }
    }

    public final void markEdited() {
        EditFragment editFragment = this.editFragment;
        if (editFragment == null || !editFragment.isUserOperation()) {
            return;
        }
        edited = this.initFinish;
    }

    public final void markClockTemplateChanged(boolean z) {
        this.isClockTemplateChanged = z;
    }

    public void onStart() {
        CombinedWallpaperView combinedWallpaperView = (CombinedWallpaperView) getWallpaperLayer();
        if (combinedWallpaperView != null) {
            combinedWallpaperView.requestRender();
        }
    }

    public void onDestroy() {
        TemplateConfig lockscreenInfo;
        ClockInfo clockInfo;
        CommonConfig commonConfig = this.templateConfig;
        Log.i("Keyguard-Editor-BaseTemplateView", "Template " + ((commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (clockInfo = lockscreenInfo.getClockInfo()) == null) ? null : clockInfo.getTemplateId()) + " Destroyed");
        this.isTemplateSwitching = false;
        this.pendingDismissAfterSwitch = false;
        removeClockLoadListener();
        setEditModeChangedListener(null);
        this.applyAnimationPerformer = null;
        setWallpaperPickerLauncher(null);
        CombinedWallpaperView combinedWallpaperView = (CombinedWallpaperView) getWallpaperLayer();
        if (combinedWallpaperView != null) {
            combinedWallpaperView.releaseRender();
        }
        CombinedWallpaperView combinedWallpaperView2 = (CombinedWallpaperView) getHomeWallpaperLayer();
        if (combinedWallpaperView2 != null) {
            combinedWallpaperView2.releaseRender();
        }
        this.onCancelDialogNegativeClick = null;
        Folme.clean(this);
        releaseFastPlayer();
        FastPlayer fastPlayer = this.produceVideoFastPlayer;
        if (fastPlayer != null) {
            fastPlayer.release();
        }
        HandlerThread handlerThread = this.worker;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        dismissCancelDialog();
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.destroy();
            baseClockView.resetAllBottomSheet();
        }
    }

    public final void removeClockLoadListener() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.removeClockLoadListener();
        }
    }

    public void addMiuiClockViewInitListener(@NotNull Runnable listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.addMiuiClockViewInitListener(listener);
        }
    }

    @CallSuper
    public void resetAllBottomSheet() {
        this.isDismissTemplateTitle = true;
        AutoBottomSheet autoBottomSheet = this.wallpaperFilterAutoBottomSheet;
        if (autoBottomSheet != null) {
            autoBottomSheet.reset(true);
        }
        this.wallpaperFilterAutoBottomSheet = null;
        this.wallpaperFilterView = null;
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.resetAllBottomSheet();
        }
        CombineEditListener combineEditListener = this.combineEditListener;
        if (combineEditListener != null) {
            combineEditListener.onDismissKeyboard();
        }
    }

    public final void resetStyleEditor() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.resetStyleEditor();
        }
    }

    private final int sheetMarginBottom() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            return baseClockView.sheetMarginBottom();
        }
        return 0;
    }

    @CallSuper
    public void initTemplateBean(@NotNull TemplateConfig templateConfig) {
        Intrinsics.checkNotNullParameter(templateConfig, "templateConfig");
        initTemplateBean(this.miuiClockView, templateConfig);
    }

    public final void initTemplateBean(BaseClockView baseClockView, TemplateConfig templateConfig) {
        if (baseClockView != null) {
            baseClockView.setDisplayClockEffect(this.displayClockEffect);
        }
        if (baseClockView != null) {
            baseClockView.initTemplateBean(templateConfig);
        }
    }

    public final void updateDisplayClockEffect() {
        TemplateConfig lockscreenInfo;
        ClockInfo clockInfo;
        CommonConfig commonConfig = this.templateConfig;
        if (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (clockInfo = lockscreenInfo.getClockInfo()) == null) {
            return;
        }
        int clockEffect = clockInfo.getClockEffect();
        EditFragmentViewModel.Companion companion = EditFragmentViewModel.Companion;
        if (companion.glassEffectDisable(clockEffect, this.templateConfig)) {
            this.displayClockEffect = 1;
            EditFragmentViewModel viewModel = companion.getViewModel(this.editFragment);
            if ((viewModel != null ? viewModel.getOldPrimaryFontFilter() : null) == null) {
                if (viewModel != null) {
                    viewModel.setOldPrimaryFontFilter(new FontFilterData(clockEffect, clockInfo.getPrimaryFontColorPanelId(), clockInfo.getPrimaryColor(), false, 8, null));
                }
                if (viewModel != null) {
                    viewModel.setOldSecondaryFontFilter(new FontFilterData(clockEffect, clockInfo.getSecondaryFontColorPanelId(), clockInfo.getSecondaryColor(), false, 8, null));
                    return;
                }
                return;
            }
            return;
        }
        this.displayClockEffect = clockEffect;
    }

    public final void beginDrawing(@NotNull Canvas canvas) {
        List<View> hideViewInScreenShot;
        List<View> filterNotNull;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.isEnterSecond || (hideViewInScreenShot = getHideViewInScreenShot()) == null || (filterNotNull = CollectionsKt.filterNotNull(hideViewInScreenShot)) == null) {
            return;
        }
        for (View view : filterNotNull) {
            RectF rectF = new RectF();
            ViewUtil.INSTANCE.getShowRect(view, rectF, getScaleX(), getScaleY());
            Matrix matrix = new Matrix();
            Matrix matrix2 = new Matrix();
            matrix.postScale(getScaleX(), getScaleY(), getPivotX(), getPivotY());
            matrix.invert(matrix2);
            matrix2.mapRect(rectF);
            canvas.clipOutRect(rectF);
        }
    }

    private final void exitEdite() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.exitEdite();
        }
    }

    @Nullable
    public List<View> getHideViewInScreenShot() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            return baseClockView.getHideViewInScreenShot();
        }
        return null;
    }

    public void switchTips(boolean z) {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.switchTips(z);
        }
    }

    public void hideAllFrame() {
        BaseClockView baseClockView;
        if (!this.editable || (baseClockView = (BaseClockView) getClockLayer()) == null) {
            return;
        }
        baseClockView.hideAllFrame(false);
    }

    public void showAllFrame() {
        BaseClockView baseClockView;
        if (!this.editable || (baseClockView = (BaseClockView) getClockLayer()) == null) {
            return;
        }
        baseClockView.showAllFrame();
    }

    public void scaleTipsIsVisible(boolean z) {
        BaseClockView baseClockView;
        if (!this.editable || (baseClockView = (BaseClockView) getClockLayer()) == null) {
            return;
        }
        baseClockView.scaleTipsIsVisible(z);
    }

    private final void exitEditFrame() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.exitEditFrame();
        }
    }

    public final void setExtraParameters(@Nullable Bundle bundle) {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.setExtraParameters(bundle);
        }
    }

    public void checkColorModesChanged(@Nullable Bitmap bitmap, boolean z) {
        EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BuildersKt.launch(companion.getCoroutineScope(context), null, null, new BaseTemplateView$checkColorModesChanged$1(this, bitmap, z, null));
    }

    public final Bitmap getActualBitmap(Bitmap bitmap) {
        GestureManager gestureManager;
        RectF positionRect;
        if (bitmap == null) {
            Log.d("Keyguard-Editor-BaseTemplateView", "getActualBitmap bitmap is null");
            return null;
        }
        if (DeviceUtil.INSTANCE.isPad()) {
            IWallpaperLayer wallpaperLayer = getWallpaperLayer();
            CombinedWallpaperView combinedWallpaperView = wallpaperLayer instanceof CombinedWallpaperView ? (CombinedWallpaperView) wallpaperLayer : null;
            if (combinedWallpaperView != null && (gestureManager = combinedWallpaperView.getGestureManager()) != null && (positionRect = gestureManager.getPositionRect(bitmap)) != null) {
                Log.d("Keyguard-Editor-BaseTemplateView", "rectF=" + positionRect + " bitmap.width=" + bitmap.getWidth() + " bitmap.height=" + bitmap.getHeight());
                if (bitmap.getWidth() >= positionRect.right) {
                    float height = bitmap.getHeight();
                    float f = positionRect.bottom;
                    if (height >= f) {
                        Bitmap cropBitmap = BitmapUtil.INSTANCE.cropBitmap(bitmap, (int) positionRect.left, (int) positionRect.right, (int) positionRect.top, (int) f);
                        return cropBitmap == null ? bitmap : cropBitmap;
                    }
                }
            }
        }
        return bitmap;
    }

    public int backgroundColorMode() {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        Bitmap currentWallpaper;
        CommonConfig commonConfig = this.templateConfig;
        if (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null || (currentWallpaper = wallpaperInfo.getCurrentWallpaper()) == null) {
            return 0;
        }
        return BitmapUtil.INSTANCE.getColorMode(currentWallpaper);
    }

    public void resetColorModes() {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        ColorModes colorModes = this.colorModes;
        if (colorModes != null) {
            onColorModesChanged(colorModes);
        }
        CommonConfig commonConfig = this.templateConfig;
        checkColorModesChanged((commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) ? null : wallpaperInfo.getCurrentWallpaper(), false);
    }

    public void onColorModesChanged(@NotNull ColorModes colorModes) {
        BaseClockView baseClockView;
        Intrinsics.checkNotNullParameter(colorModes, "colorModes");
        if (!this.isDualClock && (baseClockView = this.miuiClockView) != null) {
            baseClockView.setColorMode(colorModes.getWallpaper());
        }
        View clockLayer = getClockLayer();
        AllInOneTemplateView allInOneTemplateView = clockLayer instanceof AllInOneTemplateView ? (AllInOneTemplateView) clockLayer : null;
        if (allInOneTemplateView != null) {
            allInOneTemplateView.updateHandleDrawablesForColorMode(colorModes.getWallpaper());
        }
        BaseClockView baseClockView2 = this.miuiClockView;
        if (baseClockView2 != null) {
            baseClockView2.setScaleTipsColorMode(colorModes.getScaleHint());
        }
    }

    public void inTalkBackCloseDialogs(@NotNull AutoBottomSheet... dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        AutoBottomSheet[] autoBottomSheetList = baseClockView != null ? baseClockView.getAutoBottomSheetList() : null;
        TalkBackUtil talkBackUtil = TalkBackUtil.INSTANCE;
        Object systemService = getContext().getSystemService("accessibility");
        if (talkBackUtil.isTalkBackEnabled(systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null)) {
            DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
            if (!deviceUtil.isPad()) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (!deviceUtil.isFoldLargeScreen(context)) {
                    return;
                }
            }
            if (autoBottomSheetList != null) {
                for (AutoBottomSheet autoBottomSheet : autoBottomSheetList) {
                    this.isDismissTemplateTitle = false;
                    if (autoBottomSheet != null) {
                        autoBottomSheet.dismiss();
                    }
                }
            }
            this.isDismissTemplateTitle = false;
            AutoBottomSheet autoBottomSheet2 = this.wallpaperFilterAutoBottomSheet;
            if (autoBottomSheet2 != null) {
                autoBottomSheet2.dismiss();
            }
            BaseClockView baseClockView2 = (BaseClockView) getClockLayer();
            if (baseClockView2 != null) {
                baseClockView2.resetSpecialBottomSheet(true);
            }
        }
    }

    public void applyPrimaryMode() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.applyPrimaryMode();
        }
    }

    public void applySecondaryMode() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.applySecondaryMode();
        }
    }

    @Nullable
    public ColorPickHandler createColorPickHandler() {
        ColorPickHandler createColorPickHandler;
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView == null || (createColorPickHandler = baseClockView.createColorPickHandler()) == null) {
            return null;
        }
        return createColorPickHandler;
    }

    @Nullable
    public AutoColorPicker createAutoColorPicker() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            return baseClockView.createAutoColorPicker();
        }
        return null;
    }

    public void onClockInfoUpdate() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.onClockInfoUpdate();
        }
    }

    @Override // com.miui.keyguard.editor.base.ExitAnimationPerformer
    public void startExitTransformerAnimation(boolean z, @Nullable TemplateApplier.ApplyCallback applyCallback, @Nullable ExitAnimationPerformer exitAnimationPerformer) {
        if (z) {
            AnimState add = new AnimState("alpha_dismiss").add(ViewProperty.ALPHA, TextStyleCategoryInfo.MAX_TEXTSIZE, new long[0]);
            AnimConfig ease = new AnimConfig().setEase(EaseManager.getStyle(-2, 1.0f, 0.45f));
            Iterator<View> it = aboveWallpaperLayers().iterator();
            while (it.hasNext()) {
                Folme.useAt((View) it.next()).state().to(add, ease);
            }
        } else {
            switchTips(false);
            hideAllFrame();
            BaseClockView baseClockView = (BaseClockView) getClockLayer();
            if (baseClockView != null) {
                baseClockView.onExitTransform();
            }
        }
        TemplateButtonBar templateButtonBar = this.primaryButtonBar;
        if (templateButtonBar != null) {
            templateButtonBar.exitForApply(z);
        }
    }

    @NotNull
    public List<View> aboveWallpaperLayers() {
        List listOfNotNull;
        List<View> emptyList;
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (Intrinsics.areEqual(getTemplateId(), "doodle")) {
            listOfNotNull = CollectionsKt.listOfNotNull((Object[]) new View[]{baseClockView != null ? baseClockView.getBackContentLayer() : null, baseClockView != null ? baseClockView.getForeContentLayer() : null});
        } else {
            listOfNotNull = CollectionsKt.listOfNotNull((Object[]) new View[]{baseClockView != null ? baseClockView.getBackContentLayer() : null, getHierarchyLayer(), baseClockView != null ? baseClockView.getForeContentLayer() : null});
        }
        if (baseClockView == null || (emptyList = baseClockView.getAdditionalExitLayers()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        return CollectionsKt.plus((Collection) listOfNotNull, (Iterable) emptyList);
    }

    @NotNull
    public List<View> getLayersForScreenshot() {
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        return CollectionsKt.listOfNotNull((Object[]) new View[]{baseClockView != null ? baseClockView.getBackContentLayer() : null, getHierarchyLayer(), baseClockView != null ? baseClockView.getForeContentLayer() : null});
    }

    public void onForwardTransitionComplete() {
        refreshBar();
        enterFullScreen();
    }

    public void onBackwardTransitionStart() {
        exitFullScreen(false);
    }

    public final void updateEditorTime() {
        RealtimeStyleEditor realtimeEditor;
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView == null || (realtimeEditor = baseClockView.getRealtimeEditor()) == null) {
            return;
        }
        realtimeEditor.onTimeUpdate();
    }

    public final void updateFilterButtonVisible() {
        String str;
        TemplateConfig lockscreenInfo;
        ClockInfo clockInfo;
        CommonConfig commonConfig = this.templateConfig;
        if (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null || (clockInfo = lockscreenInfo.getClockInfo()) == null || (str = clockInfo.getTemplateId()) == null) {
            str = "";
        }
        boolean areEqual = Intrinsics.areEqual(str, "doodle");
        KgVisualCheckBox kgVisualCheckBox = this.filterBtn;
        if (kgVisualCheckBox != null) {
            kgVisualCheckBox.setVisibility(!areEqual ? 0 : 8);
        }
        handleDoodleTemplate(areEqual, str);
        post(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda36
            @Override // java.lang.Runnable
            public final void run() {
                BaseTemplateView.updateFilterButtonVisible$lambda$129(BaseTemplateView.this);
            }
        });
        this.previousTemplateId = str;
    }

    public static final void updateFilterButtonVisible$lambda$129(BaseTemplateView baseTemplateView) {
        TemplateButtonBar templateButtonBar = baseTemplateView.primaryButtonBar;
        if (templateButtonBar != null) {
            templateButtonBar.updateButtonGroupRec();
        }
    }

    public final void handleDoodleTemplate(boolean z, String str) {
        IWallpaperLayer wallpaperLayer;
        if (z && !Intrinsics.areEqual(this.previousTemplateId, "doodle")) {
            IWallpaperLayer wallpaperLayer2 = getWallpaperLayer();
            this.previousMagicType = wallpaperLayer2 != null ? wallpaperLayer2.currentMagicType() : 0;
        }
        if (!z) {
            if (!Intrinsics.areEqual(this.previousTemplateId, "doodle") || Intrinsics.areEqual(str, "doodle") || (wallpaperLayer = getWallpaperLayer()) == null) {
                return;
            }
            wallpaperLayer.switchGlassShader(this.previousMagicType, null);
            return;
        }
        IWallpaperLayer wallpaperLayer3 = getWallpaperLayer();
        if (wallpaperLayer3 != null) {
            wallpaperLayer3.switchGlassShader(0, null);
        }
    }

    public final void registerTimeUpdateBroadcast() {
        Log.i("Keyguard-Editor-BaseTemplateView", "registerTimeUpdateBroadcast: editable=" + this.editable);
        if (this.editable) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_TICK");
            intentFilter.addAction("android.intent.action.TIME_SET");
            try {
                getContext().registerReceiver(this.timeUpdateReceiver, intentFilter);
            } catch (Exception e) {
                Log.e("Keyguard-Editor-BaseTemplateView", "registerTimeUpdateBroadcast: ", e);
            }
        }
    }

    public final void unRegisterTimeUpdateBroadcast() {
        Log.i("Keyguard-Editor-BaseTemplateView", "unRegisterTimeUpdateBroadcast: editable=" + this.editable);
        if (this.editable) {
            try {
                getContext().unregisterReceiver(this.timeUpdateReceiver);
            } catch (Exception e) {
                Log.e("Keyguard-Editor-BaseTemplateView", "unRegisterTimeUpdateBroadcast: ", e);
            }
        }
    }

    /* compiled from: BaseTemplateView.kt */
    @Metadata
    public final class TimeUpdateReceiver extends BroadcastReceiver {
        public TimeUpdateReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent != null ? intent.getAction() : null;
            if (Intrinsics.areEqual(action, "android.intent.action.TIME_TICK") || Intrinsics.areEqual(action, "android.intent.action.TIME_SET")) {
                BaseTemplateView.this.updateEditorTime();
            }
        }
    }

    public final boolean isCreateForScreenShot() {
        return getContext() instanceof DeviceScreenshotHelper.ScreenshotContext;
    }

    public final void updateWallPaper(@Nullable WallpaperInfo wallpaperInfo) {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo2;
        Bitmap currentWallpaper;
        TemplateConfig lockscreenInfo2;
        WallpaperInfo wallpaperInfo3;
        TemplateConfig lockscreenInfo3;
        TemplateConfig lockscreenInfo4;
        if (wallpaperInfo != null) {
            CommonConfig commonConfig = this.templateConfig;
            if (commonConfig != null && (lockscreenInfo4 = commonConfig.getLockscreenInfo()) != null) {
                lockscreenInfo4.setWallpaperInfo(wallpaperInfo);
            }
            IWallpaperLayer wallpaperLayer = getWallpaperLayer();
            if (wallpaperLayer == null || !(wallpaperLayer instanceof CombinedWallpaperView)) {
                return;
            }
            CombinedWallpaperView combinedWallpaperView = (CombinedWallpaperView) wallpaperLayer;
            CommonConfig commonConfig2 = this.templateConfig;
            Bitmap bitmap = null;
            WallpaperInfo wallpaperInfo4 = (commonConfig2 == null || (lockscreenInfo3 = commonConfig2.getLockscreenInfo()) == null) ? null : lockscreenInfo3.getWallpaperInfo();
            Intrinsics.checkNotNull(wallpaperInfo4);
            CommonConfig commonConfig3 = this.templateConfig;
            if (commonConfig3 != null && (lockscreenInfo2 = commonConfig3.getLockscreenInfo()) != null && (wallpaperInfo3 = lockscreenInfo2.getWallpaperInfo()) != null) {
                bitmap = wallpaperInfo3.getCurrentWallpaper();
            }
            combinedWallpaperView.switchWallpaperView(wallpaperInfo4, bitmap, null, false, false, null, this.editable);
            CommonConfig commonConfig4 = this.templateConfig;
            if (commonConfig4 == null || (lockscreenInfo = commonConfig4.getLockscreenInfo()) == null || (wallpaperInfo2 = lockscreenInfo.getWallpaperInfo()) == null || (currentWallpaper = wallpaperInfo2.getCurrentWallpaper()) == null) {
                return;
            }
            combinedWallpaperView.setBackgroundDrawable(new CenterCropDrawable(currentWallpaper));
        }
    }

    public final void updataClockConfig(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.dispatchConfigurationChanged(newConfig);
        }
        onConfigurationChanged(newConfig);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(@NotNull Configuration newConfig) {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        WallpaperInfo wallpaperInfo2;
        HomeConfig homeInfo;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        onScreenSizeChanged(newConfig);
        if (this.editable) {
            if (!DeviceUtil.INSTANCE.isPhone()) {
                ActivityUIAdapter.Companion.correctActivityResource(getContext());
            }
            updatePivot();
            if (!this.isDualClock) {
                onScreenSizeChangedWhenEditable(newConfig);
            }
            ColorPickHandler colorPickHandler = this.colorPickHandler;
            if (colorPickHandler != null) {
                colorPickHandler.onConfigurationChanged();
            }
            WallpaperInfo wallpaperInfo3 = getWallpaperInfo();
            if ((wallpaperInfo3 != null ? wallpaperInfo3.getInfoType() : null) == WallpaperInfoType.HOME_WALLPAPER && !getHomeFollowWapper()) {
                CommonConfig commonConfig = this.templateConfig;
                if (commonConfig != null && (homeInfo = commonConfig.getHomeInfo()) != null) {
                    wallpaperInfo = homeInfo.getWallpaperInfo();
                    wallpaperInfo2 = wallpaperInfo;
                }
                wallpaperInfo2 = null;
            } else {
                CommonConfig commonConfig2 = this.templateConfig;
                if (commonConfig2 != null && (lockscreenInfo = commonConfig2.getLockscreenInfo()) != null) {
                    wallpaperInfo = lockscreenInfo.getWallpaperInfo();
                    wallpaperInfo2 = wallpaperInfo;
                }
                wallpaperInfo2 = null;
            }
            if (wallpaperInfo2 != null && Intrinsics.areEqual(wallpaperInfo2.getResourceType(), "video")) {
                releaseFastPlayer();
                IWallpaperLayer wallpaperLayer = getWallpaperLayer();
                Intrinsics.checkNotNull(wallpaperLayer, "null cannot be cast to non-null type com.miui.keyguard.editor.edit.wallpaper.CombinedWallpaperView");
                CombinedWallpaperView combinedWallpaperView = (CombinedWallpaperView) wallpaperLayer;
                combinedWallpaperView.switchWallpaperView(wallpaperInfo2, wallpaperInfo2.getCurrentWallpaper(), null, false, false, null, true);
                BaseClockView baseClockView = (BaseClockView) getClockLayer();
                boolean supportHierarchy = baseClockView != null ? baseClockView.supportHierarchy() : false;
                Bitmap currentWallpaper = wallpaperInfo2.getCurrentWallpaper();
                if (currentWallpaper != null) {
                    combinedWallpaperView.setBackgroundDrawable(new CenterCropDrawable(currentWallpaper));
                }
                if (MagicType.INSTANCE.isDepthVideo(Integer.valueOf(wallpaperInfo2.getMagicType())) && supportHierarchy) {
                    String depthVideo = wallpaperInfo2.getDepthVideo();
                    boolean isSelect = isSelect();
                    WallpaperInfo wallpaperInfo4 = getWallpaperInfo();
                    startForcePlayerWithDepthVideo(depthVideo, true, isSelect, "config_changed_" + (wallpaperInfo4 != null ? wallpaperInfo4.getInfoType() : null) + "_show");
                } else if (wallpaperInfo2.isDepthVideo() && supportHierarchy && FileUtil.isSupportVideoDepth()) {
                    String originResourcePath = wallpaperInfo2.getOriginResourcePath();
                    boolean isSelect2 = isSelect();
                    WallpaperInfo wallpaperInfo5 = getWallpaperInfo();
                    startForcePlayerWithDepthVideo(originResourcePath, false, isSelect2, "config_changed_" + (wallpaperInfo5 != null ? wallpaperInfo5.getInfoType() : null) + "_hide");
                } else {
                    String originResourcePath2 = wallpaperInfo2.getOriginResourcePath();
                    boolean isSelect3 = isSelect();
                    WallpaperInfo wallpaperInfo6 = getWallpaperInfo();
                    startForcePlayerWithNormalVideo(originResourcePath2, isSelect3, "config_changed_" + (wallpaperInfo6 != null ? wallpaperInfo6.getInfoType() : null) + " normal");
                }
            }
            post(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$$ExternalSyntheticLambda29
                @Override // java.lang.Runnable
                public final void run() {
                    BaseTemplateView.this.resetAllBottomSheet();
                }
            });
        }
        dismissCancelDialog();
    }

    public final boolean getHomeFollowWapper() {
        IntWrapper followStatus;
        EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.editFragment);
        int intValue = (viewModel == null || (followStatus = viewModel.getFollowStatus()) == null) ? 0 : followStatus.getIntValue();
        return intValue == 2 || intValue == 1;
    }

    public final boolean isSelect() {
        EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.editFragment);
        WallpaperInfo wallpaperInfo = getWallpaperInfo();
        return (wallpaperInfo != null ? wallpaperInfo.getInfoType() : null) == WallpaperInfoType.LOCK_WALLPAPER ? viewModel != null && viewModel.getSelectTemplate() == 0 : viewModel != null && viewModel.getSelectTemplate() == 1;
    }

    public void onScreenSizeChanged(@NotNull Configuration newConfig) {
        CombineEditView combineEditView;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.onScreenSizeChanged(newConfig);
        }
        EditFragment editFragment = this.editFragment;
        if (editFragment == null || (combineEditView = editFragment.getCombineEditView()) == null) {
            return;
        }
        float combineEditorViewY = combineEditView.getCombineEditorViewY();
        TemplateButtonBar templateButtonBar = this.primaryButtonBar;
        if (templateButtonBar != null) {
            templateButtonBar.updateTemplateTitle(combineEditorViewY);
        }
    }

    public void onScreenSizeChangedWhenEditable(@NotNull Configuration newConfig) {
        CombineEditView combineEditView;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        BaseClockView baseClockView = (BaseClockView) getClockLayer();
        if (baseClockView != null) {
            baseClockView.onScreenSizeChangedWhenEditable(newConfig);
        }
        EditFragment editFragment = this.editFragment;
        if (editFragment == null || (combineEditView = editFragment.getCombineEditView()) == null) {
            return;
        }
        float combineEditorViewY = combineEditView.getCombineEditorViewY();
        TemplateButtonBar templateButtonBar = this.primaryButtonBar;
        if (templateButtonBar != null) {
            templateButtonBar.resetMarginTop(combineEditorViewY);
        }
    }

    public final void updatePivot() {
        setPivotX((getWidth() * 1.0f) / 2.0f);
        setPivotY(getResources().getInteger(R.integer.kg_combine_edit_template_offset_y) + (getHeight() / 2.0f));
    }

    @Nullable
    public WallpaperInfo getCurrentWallpaperInfo() {
        TemplateConfig lockscreenInfo;
        CommonConfig commonConfig = this.templateConfig;
        if (commonConfig == null || (lockscreenInfo = commonConfig.getLockscreenInfo()) == null) {
            return null;
        }
        return lockscreenInfo.getWallpaperInfo();
    }

    public final Object getCurCropWallpaper(Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new BaseTemplateView$getCurCropWallpaper$2(this, null), continuation);
    }
    /* CountDownLatch.await throws InterruptedException; embed in a helper to
       keep the lambda signatures unchanged. */
    private static boolean awaitQuietly(java.util.concurrent.CountDownLatch latch, long timeout, java.util.concurrent.TimeUnit unit) {
        try {
            return latch.await(timeout, unit);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

}
