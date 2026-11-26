package com.miui.keyguard.editor.edit.base;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.core.view.ViewGroupKt;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.CommonEditorActivity;
import com.miui.keyguard.editor.EditorActivity;
import com.miui.keyguard.editor.EditorServiceManager;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.base.ExitAnimationPerformer;
import com.miui.keyguard.editor.base.TransitionKt;
import com.miui.keyguard.editor.base.TransitionLayer;
import com.miui.keyguard.editor.base.TransitionPerformer;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.edit.EditFragment;
import com.miui.keyguard.editor.edit.allinone.AllInOneTemplateView;
import com.miui.keyguard.editor.edit.base.CombineEditListener;
import com.miui.keyguard.editor.edit.base.CombineSpringTouchManager;
import com.miui.keyguard.editor.edit.base.TemplateApplier;
import com.miui.keyguard.editor.edit.wallpaper.CombinedWallpaperView;
import com.miui.keyguard.editor.homepage.util.ResourcesProvider;
import com.miui.keyguard.editor.track.TrackHelper;
import com.miui.keyguard.editor.utils.DeviceScreenshotHelper;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.TemplateRadiusAnimationListener;
import com.miui.keyguard.editor.utils.ViewUtil;
import com.miui.keyguard.editor.view.RoundOutlineProvider;
import com.miui.keyguard.editor.viewmodel.EditFragmentViewModel;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;
import miuix.animation.Folme;
import miuix.animation.IStateStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.ViewProperty;
import miuix.core.util.MiuixUIUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CombineEditView.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class CombineEditView extends ViewGroup implements OnScrollStatusChanged, ExitAnimationPerformer {
    public boolean clickSelect;
    public boolean clickUnselect;
    public CombineEditListener combineEditListener;
    public IStateStyle dialogAnim;
    public volatile boolean dialogInShow;
    public volatile float dialogProcess;
    public boolean dismissDialogWhenScreenChange;
    public CombineEditAdapter editAdapter;
    public WeakReference editFragmentWeak;
    public final EditViewHolder[] editHolders;
    public float editTemplateTop;
    public EditFragmentViewModel editViewModel;
    public boolean framesLoadCompleted;
    public boolean inAnim;
    public final float[] interpolatedRadii;
    public Job loadingJob;
    public long loadingTimeStamp;
    public boolean needDispatchChild;
    public int orientation;
    public boolean pendingExitPreview;
    public volatile int previewOffset;
    public Point screenSize;
    public int screenWidthDp;
    public Set scrollListeners;
    public volatile int selectOffset;
    public final RectF selectTemplateRectF;
    public CombineSpringTouchManager springTouchManager;
    public AtomicInteger templateReadyCount;
    public int templateStatus;
    public final RectF unselectTemplateRectF;

    @Override // com.miui.keyguard.editor.edit.base.OnScrollStatusChanged
    public void onScroll(int i) {
    }

    public /* synthetic */ CombineEditView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.miui.keyguard.editor.edit.base.CombineEditView$combineEditListener$1] */
    public CombineEditView(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.orientation = context.getResources().getConfiguration().orientation;
        this.screenWidthDp = context.getResources().getConfiguration().screenWidthDp;
        this.scrollListeners = new LinkedHashSet();
        this.templateReadyCount = new AtomicInteger(0);
        this.combineEditListener = new CombineEditListener() { // from class: com.miui.keyguard.editor.edit.base.CombineEditView$combineEditListener$1
            @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
            public void onPreviewChanged(boolean z, boolean z2) {
                CombineEditListener.DefaultImpls.onPreviewChanged(this, z, z2);
            }

            @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
            public void onScrolledChanged(boolean z, boolean z2) {
                CombineEditListener.DefaultImpls.onScrolledChanged(this, z, z2);
            }

            @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
            public void onShowBottomSheet() {
                CombineEditView.this.animToDialog(true);
            }

            /* JADX WARN: Code restructure failed: missing block: B:4:0x005f, code lost:
            
                if (r1 != r7) goto L6;
             */
            @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onDismissBottomSheetForScreenChange(Configuration newConfig) {
                int i = 0;
                int i2;
                int i3;
                int i4;
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                int i5 = newConfig.orientation;
                int i6 = newConfig.screenWidthDp;
                i = CombineEditView.this.orientation;
                i2 = CombineEditView.this.screenWidthDp;
                Log.d("CombineEditView", "onDismissBottomSheetForScreenChange, orientation: " + i + ", newOrientation: " + i5 + ", screenWidthDp: " + i2 + ", newScreenWidthDp=" + i6 + ", templateStatus: " + CombineEditView.this.getTemplateStatus());
                i3 = CombineEditView.this.orientation;
                if (i3 == i5) {
                    i4 = CombineEditView.this.screenWidthDp;
                }
                CombineEditView combineEditView = CombineEditView.this;
                combineEditView.dismissDialogWhenScreenChange = combineEditView.getTemplateStatus() == 2;
                CombineEditView.this.cancelDialogAnimIfRunning();
                CombineEditView.this.orientation = i5;
                CombineEditView.this.screenWidthDp = i6;
            }

            @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
            public void onDismissBottomSheet() {
                CombineEditView.this.animToDialog(false);
            }

            @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
            public void onDismissKeyboard() {
                boolean z = false;
                z = CombineEditView.this.dismissDialogWhenScreenChange;
                if (z) {
                    Log.d("CombineEditView", "resetAnimationStatus for dismiss Keyboard");
                    CombineEditView.this.resetAnimationStatus(false);
                }
            }

            @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
            public int getCurrentSelect() {
                return CombineEditView.this.getSelectIndexByOffset();
            }

            @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
            public int getDialogOffset() {
                return CombineEditView.this.getDialogOffset();
            }

            @Override // com.miui.keyguard.editor.edit.base.CombineEditListener
            public void onTemplateReady(int i) {
                AtomicInteger atomicInteger;
                AtomicInteger atomicInteger2;
                Job job;
                int templateStatus = CombineEditView.this.getTemplateStatus();
                atomicInteger = CombineEditView.this.templateReadyCount;
                Log.d("CombineEditView", "onTemplateReady: templateStatus=" + templateStatus + " count=" + atomicInteger.get() + " id=" + i);
                BaseTemplateView lockTemplateView = CombineEditView.this.getLockTemplateView();
                if (lockTemplateView != null) {
                    lockTemplateView.waitTemplateInit();
                }
                HomeTemplateView homeTemplateView = CombineEditView.this.getHomeTemplateView();
                if (homeTemplateView != null) {
                    homeTemplateView.waitTemplateInit();
                }
                if (CombineEditView.this.getTemplateStatus() == -1) {
                    atomicInteger2 = CombineEditView.this.templateReadyCount;
                    if (atomicInteger2.incrementAndGet() == 4) {
                        job = CombineEditView.this.loadingJob;
                        if (job != null) {
                            job.cancel(null);
                        }
                        BuildersKt.launch(EditFragmentViewModel.Companion.getCoroutineScope(context), null, null, new CombineEditView$combineEditListener$1$onTemplateReady$1(CombineEditView.this, context, null));
                    }
                }
            }
        };
        this.selectTemplateRectF = new RectF();
        this.unselectTemplateRectF = new RectF();
        this.interpolatedRadii = new float[8];
        EditViewHolder[] editViewHolderArr = new EditViewHolder[2];
        for (int i = 0; i < 2; i++) {
            editViewHolderArr[i] = null;
        }
        this.editHolders = editViewHolderArr;
        this.screenSize = new Point();
        setBackgroundColor(0);
    }

    @Nullable
    public final WeakReference<EditFragment> getEditFragmentWeak() {
        return this.editFragmentWeak;
    }

    public final void setEditFragmentWeak(@Nullable WeakReference<EditFragment> weakReference) {
        this.editFragmentWeak = weakReference;
    }

    public final int getTemplateStatus() {
        return this.templateStatus;
    }

    public final void setTemplateStatus(int i) {
        this.templateStatus = i;
    }

    public final int getSelectOffset() {
        return this.selectOffset;
    }

    public final void setSelectOffset(int i) {
        this.selectOffset = i;
    }

    public final int getPreviewOffset() {
        return this.previewOffset;
    }

    public final void setPreviewOffset(int i) {
        this.previewOffset = i;
    }

    @NotNull
    public final Point getScreenSize() {
        return this.screenSize;
    }

    public final void setScreenSize(@NotNull Point point) {
        Intrinsics.checkNotNullParameter(point, "<set-?>");
        this.screenSize = point;
    }

    public final void loadTemplate(CommonConfig templateConfig, EditFragment.TemplateData templateData, long j) {
        BaseTemplateView itemView;
        CombineEditParam param;
        CombineEditParam param2;
        CombineEditParam param3;
        Intrinsics.checkNotNullParameter(templateConfig, "templateConfig");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        CombineEditAdapter combineEditAdapter = this.editAdapter;
        if (combineEditAdapter != null && (param3 = combineEditAdapter.getParam()) != null) {
            param3.setTemplateConfig(templateConfig);
        }
        CombineEditAdapter combineEditAdapter2 = this.editAdapter;
        if (combineEditAdapter2 != null && (param2 = combineEditAdapter2.getParam()) != null) {
            param2.setTemplateData(templateData);
        }
        CombineEditAdapter combineEditAdapter3 = this.editAdapter;
        if (combineEditAdapter3 != null && (param = combineEditAdapter3.getParam()) != null) {
            param.setTemplateSource(Long.valueOf(j));
        }
        List reversed = ArraysKt.reversed(this.editHolders);
        int size = reversed.size();
        for (int i = 0; i < size; i++) {
            EditViewHolder editViewHolder = (EditViewHolder) reversed.get(i);
            CombineEditAdapter combineEditAdapter4 = this.editAdapter;
            Intrinsics.checkNotNull(combineEditAdapter4);
            Intrinsics.checkNotNull(editViewHolder);
            combineEditAdapter4.onBindViewHolder(this, editViewHolder.getItemView(), editViewHolder.getViewType());
            if (this.templateStatus != -1) {
                editViewHolder.getItemView().setAlpha(TextStyleCategoryInfo.MAX_TEXTSIZE);
            }
        }
        EditViewHolder[] editViewHolderArr = this.editHolders;
        CombineSpringTouchManager combineSpringTouchManager = this.springTouchManager;
        Intrinsics.checkNotNull(combineSpringTouchManager);
        EditViewHolder editViewHolder2 = editViewHolderArr[combineSpringTouchManager.getSelectViewPosition()];
        if (editViewHolder2 == null || (itemView = editViewHolder2.getItemView()) == null) {
            return;
        }
        itemView.post(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.CombineEditView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CombineEditView.loadTemplate$lambda$1$lambda$0(CombineEditView.this);
            }
        });
    }

    public static final void loadTemplate$lambda$1$lambda$0(CombineEditView combineEditView) {
        if (combineEditView.templateStatus != -1) {
            combineEditView.performForwardTransition();
        }
        CombineSpringTouchManager combineSpringTouchManager = combineEditView.springTouchManager;
        float f = (combineSpringTouchManager == null || combineSpringTouchManager.getSelectViewPosition() != 0) ? TextStyleCategoryInfo.MAX_TEXTSIZE : 1.0f;
        BaseTemplateView lockTemplateView = combineEditView.getLockTemplateView();
        if (lockTemplateView != null) {
            lockTemplateView.onShowButtonBar(f);
        }
        HomeTemplateView homeTemplateView = combineEditView.getHomeTemplateView();
        if (homeTemplateView != null) {
            homeTemplateView.onShowButtonBar(1 - f);
        }
        combineEditView.updateTemplateRect();
        combineEditView.updateEditTemplateTop();
    }

    public final void init(EditFragment editFragment, int i) {
        Job launch$default;
        BaseTemplateView itemView;
        Intrinsics.checkNotNullParameter(editFragment, "editFragment");
        this.editFragmentWeak = new WeakReference(editFragment);
        EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(editFragment);
        this.editViewModel = viewModel;
        if (viewModel != null) {
            viewModel.setSelectTemplate(i);
        }
        this.screenSize = DeviceUtil.INSTANCE.getScreenSize(getContext());
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        CombineSpringTouchManager combineSpringTouchManager = new CombineSpringTouchManager(new WeakReference(this));
        combineSpringTouchManager.setSelectViewPosition(i);
        combineSpringTouchManager.setOnWallpaperScaleChangedListener(new CombineSpringTouchManager.WallpaperScaleChangedListener() { // from class: com.miui.keyguard.editor.edit.base.CombineEditView$$ExternalSyntheticLambda0
            @Override // com.miui.keyguard.editor.edit.base.CombineSpringTouchManager.WallpaperScaleChangedListener
            public final void onWallpaperScaleChanged(boolean z) {
                CombineEditView.init$lambda$3$lambda$2(CombineEditView.this, z);
            }
        });
        this.springTouchManager = combineSpringTouchManager;
        WeakReference weakReference = this.editFragmentWeak;
        Intrinsics.checkNotNull(weakReference);
        CombineSpringTouchManager combineSpringTouchManager2 = this.springTouchManager;
        Intrinsics.checkNotNull(combineSpringTouchManager2);
        this.editAdapter = new CombineEditAdapter(new CombineEditParam(weakReference, combineSpringTouchManager2, this.screenSize, null, null, null, 56, null));
        this.selectOffset = getSelectOffsetInit();
        CombineEditAdapter combineEditAdapter = this.editAdapter;
        Intrinsics.checkNotNull(combineEditAdapter);
        for (int itemCount = combineEditAdapter.getItemCount() - 1; -1 < itemCount; itemCount--) {
            EditViewHolder[] editViewHolderArr = this.editHolders;
            CombineEditAdapter combineEditAdapter2 = this.editAdapter;
            Intrinsics.checkNotNull(combineEditAdapter2);
            CombineEditAdapter combineEditAdapter3 = this.editAdapter;
            Intrinsics.checkNotNull(combineEditAdapter3);
            editViewHolderArr[itemCount] = combineEditAdapter2.onCreateViewHolder(this, combineEditAdapter3.getItemViewType(itemCount));
            EditViewHolder editViewHolder = this.editHolders[itemCount];
            if (editViewHolder != null && (itemView = editViewHolder.getItemView()) != null) {
                itemView.setCombineAnimListener(this.combineEditListener);
            }
        }
        if (getContext() instanceof CommonEditorActivity) {
            this.templateStatus = -1;
            BaseTemplateView lockTemplateView = getLockTemplateView();
            if (lockTemplateView != null) {
                lockTemplateView.initLoading();
            }
            HomeTemplateView homeTemplateView = getHomeTemplateView();
            if (homeTemplateView != null) {
                homeTemplateView.initLoading();
            }
            Context context = getContext();
            EditorActivity editorActivity = context instanceof EditorActivity ? (EditorActivity) context : null;
            if (editorActivity != null) {
                editorActivity.setApplyButtonEnabled(false);
            }
            EditFragmentViewModel.Companion companion = EditFragmentViewModel.Companion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            launch$default = BuildersKt.launch(companion.getCoroutineScope(context2), null, null, new CombineEditView$init$2(this, null));
            this.loadingJob = launch$default;
        }
        addOnScrollStatusListener(this);
        setFocusableInTouchMode(false);
        setFocusable(false);
        setImportantForAccessibility(2);
    }

    public static final void init$lambda$3$lambda$2(CombineEditView combineEditView, boolean z) {
        BaseTemplateView lockTemplateView = combineEditView.getLockTemplateView();
        if (lockTemplateView != null) {
            lockTemplateView.onWallpaperScaleChanged(z);
        }
        HomeTemplateView homeTemplateView = combineEditView.getHomeTemplateView();
        if (homeTemplateView != null) {
            homeTemplateView.onWallpaperScaleChanged(z);
        }
    }

    public final int getDialogOffset() {
        return (int) (-(this.editTemplateTop - MiuixUIUtils.getStatusBarHeight(getContext())));
    }

    public final void setFramesLoadCompleted(boolean z) {
        this.framesLoadCompleted = z;
    }

    public final boolean getFramesLoadCompleted() {
        return this.framesLoadCompleted;
    }

    public final void performForwardTransition() {
        if (getContext() instanceof TransitionLayer) {
            Object context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.miui.keyguard.editor.base.TransitionLayer");
            TransitionPerformer transitionPerformer = ((TransitionLayer) context).getTransitionPerformer();
            BaseTemplateView lockTemplateView = getLockTemplateView();
            Intrinsics.checkNotNull(lockTemplateView);
            HomeTemplateView homeTemplateView = getHomeTemplateView();
            Intrinsics.checkNotNull(homeTemplateView);
            transitionPerformer.performForwardTransition(lockTemplateView, homeTemplateView, getContext() instanceof CommonEditorActivity);
        }
    }

    public final void updateEditTemplateTop() {
        Pair pair;
        Point point = this.screenSize;
        float f = point.x;
        float f2 = point.y;
        Float valueOf = Float.valueOf(TextStyleCategoryInfo.MAX_TEXTSIZE);
        RectF rectF = new RectF(TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE, f, f2);
        Matrix matrix = new Matrix();
        CombineEditAdapter combineEditAdapter = this.editAdapter;
        float templateScale = combineEditAdapter != null ? combineEditAdapter.getTemplateScale() : 1.0f;
        CombineEditAdapter combineEditAdapter2 = this.editAdapter;
        if (combineEditAdapter2 == null || (pair = combineEditAdapter2.getTemplateScaleCenter()) == null) {
            pair = new Pair(valueOf, valueOf);
        }
        matrix.postScale(templateScale, templateScale, ((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
        matrix.mapRect(rectF);
        this.editTemplateTop = rectF.top;
    }

    public final void updateTemplateRect() {
        CombineSpringTouchManager combineSpringTouchManager = this.springTouchManager;
        if (combineSpringTouchManager != null && combineSpringTouchManager.getSelectViewPosition() == 0) {
            BaseTemplateView lockTemplateView = getLockTemplateView();
            if (lockTemplateView != null) {
                ViewUtil.INSTANCE.getShowRect(lockTemplateView, this.selectTemplateRectF, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE);
                TemplateButtonBar primaryButtonBar = lockTemplateView.getPrimaryButtonBar();
                if (primaryButtonBar != null) {
                    primaryButtonBar.updateButtonGroupRec();
                }
            }
            HomeTemplateView homeTemplateView = getHomeTemplateView();
            if (homeTemplateView != null) {
                ViewUtil.INSTANCE.getShowRect(homeTemplateView, this.unselectTemplateRectF, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE);
                return;
            }
            return;
        }
        HomeTemplateView homeTemplateView2 = getHomeTemplateView();
        if (homeTemplateView2 != null) {
            ViewUtil.INSTANCE.getShowRect(homeTemplateView2, this.selectTemplateRectF, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE);
            TemplateButtonBar primaryButtonBar2 = homeTemplateView2.getPrimaryButtonBar();
            if (primaryButtonBar2 != null) {
                primaryButtonBar2.updateButtonGroupRec();
            }
        }
        BaseTemplateView lockTemplateView2 = getLockTemplateView();
        if (lockTemplateView2 != null) {
            ViewUtil.INSTANCE.getShowRect(lockTemplateView2, this.unselectTemplateRectF, TextStyleCategoryInfo.MAX_TEXTSIZE, TextStyleCategoryInfo.MAX_TEXTSIZE);
        }
    }

    public final void updateLoadingView() {
        BaseTemplateView lockTemplateView = getLockTemplateView();
        if (lockTemplateView != null) {
            lockTemplateView.updateLoadingView();
        }
        HomeTemplateView homeTemplateView = getHomeTemplateView();
        if (homeTemplateView != null) {
            homeTemplateView.updateLoadingView();
        }
    }

    public final int getOverOffset() {
        CombineEditAdapter combineEditAdapter = this.editAdapter;
        if (combineEditAdapter != null) {
            return combineEditAdapter.getTemplateMarginOffset();
        }
        return 0;
    }

    public final void updateConfiguration(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        BaseTemplateView itemView;
        BaseTemplateView itemView2;
        BaseTemplateView itemView3;
        BaseTemplateView itemView4;
        super.onConfigurationChanged(configuration);
        Point screenSize = DeviceUtil.INSTANCE.getScreenSize(getContext());
        this.screenSize = screenSize;
        CombineEditAdapter combineEditAdapter = this.editAdapter;
        if (combineEditAdapter != null) {
            combineEditAdapter.onScreenSizeChanged(screenSize, this.editHolders, this.templateStatus);
        }
        this.selectOffset = getSelectOffsetInit();
        int i = 0;
        if (this.templateStatus == 2) {
            CombineSpringTouchManager combineSpringTouchManager = this.springTouchManager;
            if (combineSpringTouchManager != null && combineSpringTouchManager.getSelectViewPosition() == 0) {
                EditViewHolder editViewHolder = this.editHolders[0];
                if (editViewHolder != null && (itemView4 = editViewHolder.getItemView()) != null) {
                    itemView4.setTranslationY(TextStyleCategoryInfo.MAX_TEXTSIZE);
                }
                EditViewHolder editViewHolder2 = this.editHolders[1];
                if (editViewHolder2 != null && (itemView3 = editViewHolder2.getItemView()) != null) {
                    itemView3.setAlpha(1.0f);
                }
                HomeTemplateView homeTemplateView = getHomeTemplateView();
                if (homeTemplateView != null && homeTemplateView.getVisibility() != 0) {
                    homeTemplateView.setVisibility(0);
                }
            } else {
                EditViewHolder editViewHolder3 = this.editHolders[1];
                if (editViewHolder3 != null && (itemView2 = editViewHolder3.getItemView()) != null) {
                    itemView2.setTranslationY(TextStyleCategoryInfo.MAX_TEXTSIZE);
                }
                EditViewHolder editViewHolder4 = this.editHolders[0];
                if (editViewHolder4 != null && (itemView = editViewHolder4.getItemView()) != null) {
                    itemView.setAlpha(1.0f);
                }
                BaseTemplateView lockTemplateView = getLockTemplateView();
                if (lockTemplateView != null && lockTemplateView.getVisibility() != 0) {
                    lockTemplateView.setVisibility(0);
                }
            }
            this.templateStatus = 0;
        }
        if (this.templateStatus == 1) {
            CombineEditAdapter combineEditAdapter2 = this.editAdapter;
            Intrinsics.checkNotNull(combineEditAdapter2);
            i = combineEditAdapter2.getTemplateMarginOffset();
        }
        this.previewOffset = i;
        post(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.CombineEditView$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                CombineEditView.onConfigurationChanged$lambda$9(CombineEditView.this);
            }
        });
    }

    public static final void onConfigurationChanged$lambda$9(CombineEditView combineEditView) {
        BaseTemplateView itemView;
        CombineEditSnapHelper snapHelper;
        combineEditView.updateTemplateRect();
        combineEditView.updateEditTemplateTop();
        combineEditView.updateLoadingView();
        CombineSpringTouchManager combineSpringTouchManager = combineEditView.springTouchManager;
        if (combineSpringTouchManager != null && (snapHelper = combineSpringTouchManager.getSnapHelper()) != null) {
            snapHelper.snapToTargetExistingView();
        }
        if (combineEditView.templateStatus == 1) {
            for (EditViewHolder editViewHolder : combineEditView.editHolders) {
                if (editViewHolder != null && (itemView = editViewHolder.getItemView()) != null) {
                    ViewOutlineProvider outlineProvider = itemView.getOutlineProvider();
                    RoundOutlineProvider roundOutlineProvider = outlineProvider instanceof RoundOutlineProvider ? (RoundOutlineProvider) outlineProvider : null;
                    if (roundOutlineProvider != null) {
                        roundOutlineProvider.setRadii(DeviceUtil.INSTANCE.screenRadii(itemView));
                        itemView.invalidateOutline();
                    }
                }
            }
        }
        Log.d("CombineEditView", "onConfigurationChanged: isRtl=" + ViewUtil.INSTANCE.isRtl(combineEditView) + " screenSize=" + combineEditView.screenSize + " selectOffset=" + combineEditView.selectOffset + " previewOffset=" + combineEditView.previewOffset + " templateStatus=" + combineEditView.templateStatus);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Iterator it = ViewGroupKt.getChildren(this).iterator();
        while (it.hasNext()) {
            ((View) it.next()).measure(i, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        FrameLayout root;
        int i6;
        FrameLayout root2;
        if (this.inAnim) {
            return;
        }
        CombineSpringTouchManager combineSpringTouchManager = this.springTouchManager;
        Intrinsics.checkNotNull(combineSpringTouchManager);
        boolean z2 = combineSpringTouchManager.getSelectViewPosition() == 0;
        BaseTemplateView lockTemplateView = getLockTemplateView();
        if (lockTemplateView != null) {
            if (z2) {
                i6 = 0;
            } else {
                i6 = ViewUtil.INSTANCE.isRtl(this) ? this.previewOffset : -this.previewOffset;
            }
            int i7 = this.selectOffset;
            ViewGroup.LayoutParams layoutParams = lockTemplateView.getLayoutParams();
            int marginStart = i7 + (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() : 0) + i6;
            int i8 = i + marginStart;
            int i9 = marginStart + i3;
            lockTemplateView.layout(i8, i2, i9, i4);
            TemplateButtonBar primaryButtonBar = lockTemplateView.getPrimaryButtonBar();
            if (primaryButtonBar != null && (root2 = primaryButtonBar.getRoot()) != null) {
                root2.layout(i8, i2, i9, i4);
            }
        }
        HomeTemplateView homeTemplateView = getHomeTemplateView();
        if (homeTemplateView != null) {
            if (z2) {
                i5 = ViewUtil.INSTANCE.isRtl(this) ? -this.previewOffset : this.previewOffset;
            } else {
                i5 = 0;
            }
            int i10 = this.selectOffset;
            ViewGroup.LayoutParams layoutParams2 = homeTemplateView.getLayoutParams();
            int marginStart2 = i10 + (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginStart() : 0) + i5;
            boolean isRtl = ViewUtil.INSTANCE.isRtl(this);
            int i11 = this.screenSize.x;
            if (isRtl) {
                i11 = -i11;
            }
            int i12 = marginStart2 + i11;
            int i13 = i + i12;
            int i14 = i3 + i12;
            homeTemplateView.layout(i13, i2, i14, i4);
            TemplateButtonBar primaryButtonBar2 = homeTemplateView.getPrimaryButtonBar();
            if (primaryButtonBar2 == null || (root = primaryButtonBar2.getRoot()) == null) {
                return;
            }
            root.layout(i13, i2, i14, i4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x00c6, code lost:
    
        if (r3.inButtonGroup(r7.getX(), r7.getY()) == true) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i = 0;
        boolean z = false;
        BaseTemplateView homeTemplateView = null;
        CombineSpringTouchManager combineSpringTouchManager;
        int i2;
        boolean z2;
        boolean z3 = false;
        CombineSpringTouchManager combineSpringTouchManager2;
        CombineSpringTouchManager combineSpringTouchManager3;
        CombineSpringTouchManager combineSpringTouchManager4;
        BaseTemplateView lockTemplateView;
        HomeTemplateView homeTemplateView2;
        CombineSpringTouchManager combineSpringTouchManager5;
        CombinedWallpaperView combinedWallpaperView = null;
        CombinedWallpaperView combinedWallpaperView2 = null;
        CombineSpringTouchManager combineSpringTouchManager6;
        CombineSpringTouchManager combineSpringTouchManager7;
        CombineSpringTouchManager combineSpringTouchManager8;
        CombineSpringTouchManager combineSpringTouchManager9 = null;
        CombinedWallpaperView combinedWallpaperView3 = null;
        BaseTemplateView itemView;
        View clockLayer;
        if (this.inAnim || motionEvent == null || (i = this.templateStatus) == -1) {
            return true;
        }
        if (i == 2) {
            this.needDispatchChild = true;
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.clickSelect = this.selectTemplateRectF.contains(motionEvent.getRawX(), motionEvent.getRawY());
            this.clickUnselect = this.unselectTemplateRectF.contains(motionEvent.getRawX(), motionEvent.getRawY());
        }
        EditViewHolder[] editViewHolderArr = this.editHolders;
        CombineSpringTouchManager combineSpringTouchManager10 = this.springTouchManager;
        Intrinsics.checkNotNull(combineSpringTouchManager10);
        EditViewHolder editViewHolder = editViewHolderArr[combineSpringTouchManager10.getSelectViewPosition()];
        if (editViewHolder != null && (itemView = editViewHolder.getItemView()) != null && (clockLayer = itemView.getClockLayer()) != null) {
            AllInOneTemplateView allInOneTemplateView = clockLayer instanceof AllInOneTemplateView ? (AllInOneTemplateView) clockLayer : null;
            if (allInOneTemplateView != null && allInOneTemplateView.isDragClockMode()) {
                z = true;
                CombineSpringTouchManager combineSpringTouchManager11 = this.springTouchManager;
                Intrinsics.checkNotNull(combineSpringTouchManager11);
                homeTemplateView = combineSpringTouchManager11.getSelectViewPosition() != 0 ? getHomeTemplateView() : getLockTemplateView();
                if (homeTemplateView != null && (combinedWallpaperView3 = (CombinedWallpaperView) homeTemplateView.getWallpaperLayer()) != null) {
                    combinedWallpaperView3.setBlockSelfGestures(z);
                }
                combineSpringTouchManager = this.springTouchManager;
                if (combineSpringTouchManager != null) {
                    combineSpringTouchManager.onTouchEventDispatch(motionEvent, z);
                }
                i2 = this.templateStatus;
                if (i2 == 0 || !this.clickSelect) {
                    if (i2 != 1) {
                        EditViewHolder[] editViewHolderArr2 = this.editHolders;
                        CombineSpringTouchManager combineSpringTouchManager12 = this.springTouchManager;
                        Intrinsics.checkNotNull(combineSpringTouchManager12);
                        EditViewHolder editViewHolder2 = editViewHolderArr2[combineSpringTouchManager12.getSelectViewPosition()];
                        if (editViewHolder2 != null) {
                            BaseTemplateView itemView2 = editViewHolder2.getItemView();
                            if (itemView2 != null) {
                                TemplateButtonBar primaryButtonBar = itemView2.getPrimaryButtonBar();
                                if (primaryButtonBar != null) {
                                }
                            }
                        }
                    }
                    z2 = false;
                    this.needDispatchChild = z2;
                    if (z2) {
                        z3 = super.dispatchTouchEvent(motionEvent);
                    } else {
                        CombineSpringTouchManager combineSpringTouchManager13 = this.springTouchManager;
                        if (combineSpringTouchManager13 == null || !combineSpringTouchManager13.isInterceptTouchEvent()) {
                            z3 = true;
                        } else {
                            CombineSpringTouchManager combineSpringTouchManager14 = this.springTouchManager;
                            Intrinsics.checkNotNull(combineSpringTouchManager14);
                            z3 = combineSpringTouchManager14.onTouchEvent(motionEvent);
                        }
                    }
                    if (z && this.clickSelect) {
                        z3 = true;
                    }
                    if (!z3 && (((combineSpringTouchManager8 = this.springTouchManager) == null || combineSpringTouchManager8.getMScrollState() != 0) && (combineSpringTouchManager9 = this.springTouchManager) != null)) {
                        combineSpringTouchManager9.updateScrollState(0);
                    }
                    if (1 == motionEvent.getAction() && (combineSpringTouchManager2 = this.springTouchManager) != null && combineSpringTouchManager2.isValidTouch()) {
                        combineSpringTouchManager3 = this.springTouchManager;
                        if (combineSpringTouchManager3 == null && !combineSpringTouchManager3.isWallpaperScale() && ((this.clickSelect && !z3) || (this.templateStatus == 1 && (combineSpringTouchManager7 = this.springTouchManager) != null && !combineSpringTouchManager7.isEditTouchEvent()))) {
                            animSwitchPreview();
                        } else {
                            combineSpringTouchManager4 = this.springTouchManager;
                            if (combineSpringTouchManager4 != null && !combineSpringTouchManager4.isEditTouchEvent() && this.clickUnselect && this.unselectTemplateRectF.contains(motionEvent.getRawX(), motionEvent.getRawY())) {
                                lockTemplateView = getLockTemplateView();
                                if (lockTemplateView != null && (combinedWallpaperView2 = (CombinedWallpaperView) lockTemplateView.getWallpaperLayer()) != null) {
                                    combinedWallpaperView2.setBlockSelfGestures(false);
                                }
                                homeTemplateView2 = getHomeTemplateView();
                                if (homeTemplateView2 != null && (combinedWallpaperView = (CombinedWallpaperView) homeTemplateView2.getWallpaperLayer()) != null) {
                                    combinedWallpaperView.setBlockSelfGestures(false);
                                }
                                combineSpringTouchManager5 = this.springTouchManager;
                                if (combineSpringTouchManager5 != null) {
                                    combineSpringTouchManager5.snapToSelectTemplate((combineSpringTouchManager5 == null || combineSpringTouchManager5.getSelectViewPosition() != 0) ? 0 : 1);
                                }
                            }
                        }
                        this.clickSelect = false;
                        this.clickUnselect = false;
                        combineSpringTouchManager6 = this.springTouchManager;
                        if (combineSpringTouchManager6 != null) {
                            combineSpringTouchManager6.resetTouchFlow();
                        }
                    }
                    return false;
                }
                z2 = true;
                this.needDispatchChild = z2;
                if (z2) {
                }
                if (z) {
                    z3 = true;
                }
                if (!z3) {
                    combineSpringTouchManager9.updateScrollState(0);
                }
                if (1 == motionEvent.getAction()) {
                    combineSpringTouchManager3 = this.springTouchManager;
                    if (combineSpringTouchManager3 == null) {
                    }
                    combineSpringTouchManager4 = this.springTouchManager;
                    if (combineSpringTouchManager4 != null) {
                        lockTemplateView = getLockTemplateView();
                        if (lockTemplateView != null) {
                            combinedWallpaperView2.setBlockSelfGestures(false);
                        }
                        homeTemplateView2 = getHomeTemplateView();
                        if (homeTemplateView2 != null) {
                            combinedWallpaperView.setBlockSelfGestures(false);
                        }
                        combineSpringTouchManager5 = this.springTouchManager;
                        if (combineSpringTouchManager5 != null) {
                        }
                    }
                    this.clickSelect = false;
                    this.clickUnselect = false;
                    combineSpringTouchManager6 = this.springTouchManager;
                    if (combineSpringTouchManager6 != null) {
                    }
                }
                return false;
            }
        }
        z = false;
        CombineSpringTouchManager combineSpringTouchManager112 = this.springTouchManager;
        Intrinsics.checkNotNull(combineSpringTouchManager112);
        if (combineSpringTouchManager112.getSelectViewPosition() != 0) {
        }
        if (homeTemplateView != null) {
            combinedWallpaperView3.setBlockSelfGestures(z);
        }
        combineSpringTouchManager = this.springTouchManager;
        if (combineSpringTouchManager != null) {
        }
        i2 = this.templateStatus;
        if (i2 == 0) {
        }
        if (i2 != 1) {
        }
        z2 = false;
        this.needDispatchChild = z2;
        if (z2) {
        }
        if (z) {
        }
        if (!z3) {
        }
        if (1 == motionEvent.getAction()) {
        }
        return false;
    }

    public final void onReceiveActivityResult(int i, int i2, Intent intent) {
        if (WallpaperEditor.Companion.isLockPick()) {
            BaseTemplateView lockTemplateView = getLockTemplateView();
            if (lockTemplateView != null) {
                lockTemplateView.onReceiveActivityResult(i, i2, intent);
                return;
            }
            return;
        }
        HomeTemplateView homeTemplateView = getHomeTemplateView();
        if (homeTemplateView != null) {
            homeTemplateView.onReceiveActivityResult(i, i2, intent);
        }
    }

    public final void onCancel() {
        CombineEditSnapHelper snapHelper;
        CombineSpringTouchManager combineSpringTouchManager = this.springTouchManager;
        if (combineSpringTouchManager == null || (snapHelper = combineSpringTouchManager.getSnapHelper()) == null) {
            return;
        }
        snapHelper.stopFling();
    }

    public final boolean onApply(Consumer consumer, TemplateApplier.ApplyCallback applyCallback) {
        HomeTemplateView homeTemplateView = getHomeTemplateView();
        if (homeTemplateView != null) {
            homeTemplateView.onPrepareApply();
        }
        DeviceScreenshotHelper.INSTANCE.setCurrentHomeTemplateWeak(new WeakReference(getHomeTemplateView()));
        BaseTemplateView lockTemplateView = getLockTemplateView();
        if (lockTemplateView != null) {
            return lockTemplateView.onApply((Consumer<Object>) consumer, applyCallback);
        }
        return false;
    }

    public final boolean isAllInOneDragging() {
        View clockLayer;
        BaseTemplateView lockTemplateView = getLockTemplateView();
        if (lockTemplateView != null && (clockLayer = lockTemplateView.getClockLayer()) != null) {
            AllInOneTemplateView allInOneTemplateView = clockLayer instanceof AllInOneTemplateView ? (AllInOneTemplateView) clockLayer : null;
            if (allInOneTemplateView != null && allInOneTemplateView.isDragClockMode()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        CombineSpringTouchManager combineSpringTouchManager = this.springTouchManager;
        boolean isInterceptTouchEvent = combineSpringTouchManager != null ? combineSpringTouchManager.isInterceptTouchEvent() : false;
        if (this.needDispatchChild) {
            if (!(isInterceptTouchEvent ? true : super.onInterceptTouchEvent(motionEvent))) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        CombineSpringTouchManager combineSpringTouchManager = this.springTouchManager;
        Intrinsics.checkNotNull(combineSpringTouchManager);
        if (combineSpringTouchManager.isInterceptTouchEvent()) {
            CombineSpringTouchManager combineSpringTouchManager2 = this.springTouchManager;
            Intrinsics.checkNotNull(combineSpringTouchManager2);
            return combineSpringTouchManager2.onTouchEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (i == -1) {
            EditViewHolder editViewHolder = this.editHolders[ViewUtil.INSTANCE.isRtl(this) ? 1 : 0];
            Intrinsics.checkNotNull(editViewHolder);
            return editViewHolder.getItemView().getLeft() < 0;
        }
        if (i != 1) {
            return true;
        }
        EditViewHolder editViewHolder2 = this.editHolders[!ViewUtil.INSTANCE.isRtl(this) ? 1 : 0];
        Intrinsics.checkNotNull(editViewHolder2);
        return editViewHolder2.getItemView().getRight() > this.screenSize.x;
    }

    private final int getSelectOffsetInit() {
        int i = 0;
        int i2 = this.screenSize.x;
        CombineEditAdapter combineEditAdapter = this.editAdapter;
        Intrinsics.checkNotNull(combineEditAdapter);
        int templateMarginOffset = i2 - combineEditAdapter.getTemplateMarginOffset();
        if (ViewUtil.INSTANCE.isRtl(this)) {
            CombineSpringTouchManager combineSpringTouchManager = this.springTouchManager;
            Intrinsics.checkNotNull(combineSpringTouchManager);
            i = combineSpringTouchManager.getSelectViewPosition();
        } else {
            CombineSpringTouchManager combineSpringTouchManager2 = this.springTouchManager;
            Intrinsics.checkNotNull(combineSpringTouchManager2);
            i = -combineSpringTouchManager2.getSelectViewPosition();
        }
        return templateMarginOffset * i;
    }

    public final void animToDialog(final boolean z) {
        BaseTemplateView homeTemplateView = null;
        BaseTemplateView lockTemplateView;
        float f;
        final float f2;
        Log.d("CombineEditView", "animToDialog: showDialog=" + z + ", templateStatus=" + this.templateStatus + " (EDIT=0, DIALOG=2)");
        int i = this.templateStatus;
        final int i2 = 2;
        if ((i != 0 || !z) && (i != 2 || z)) {
            Log.w("CombineEditView", "animToDialog: BLOCKED by templateStatus guard, templateStatus=" + i + ", showDialog=" + z);
            return;
        }
        if (!z && this.dismissDialogWhenScreenChange) {
            Log.d("CombineEditView", "animToDialog: cancel for screen changed");
            resetAnimationStatus(z);
            requestLayout();
            return;
        }
        this.inAnim = true;
        this.dialogInShow = z;
        final int dialogOffset = getDialogOffset();
        if (selectLockByOffset()) {
            homeTemplateView = getLockTemplateView();
            Intrinsics.checkNotNull(homeTemplateView);
            lockTemplateView = getHomeTemplateView();
            Intrinsics.checkNotNull(lockTemplateView);
        } else {
            homeTemplateView = getHomeTemplateView();
            Intrinsics.checkNotNull(homeTemplateView);
            lockTemplateView = getLockTemplateView();
            Intrinsics.checkNotNull(lockTemplateView);
        }
        final BaseTemplateView baseTemplateView = lockTemplateView;
        final BaseTemplateView baseTemplateView2 = homeTemplateView;
        IStateStyle iStateStyle = this.dialogAnim;
        if (iStateStyle != null) {
            Folme.clean(iStateStyle);
        }
        if (z) {
            f = this.dialogProcess;
            f2 = 1.0f;
        } else {
            f = this.dialogProcess;
            baseTemplateView.setVisibility(0);
            f2 = TextStyleCategoryInfo.MAX_TEXTSIZE;
            // i2 = 0; (jadx branch; final value 2 preserved)
        }
        float f3 = f;
        final Function1 function1 = new Function1() { // from class: com.miui.keyguard.editor.edit.base.CombineEditView$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit animToDialog$lambda$15;
                animToDialog$lambda$15 = CombineEditView.animToDialog$lambda$15(CombineEditView.this, f2, i2, baseTemplateView, baseTemplateView2, dialogOffset, ((Boolean) obj).booleanValue());
                return animToDialog$lambda$15;
            }
        };
        Log.d("CombineEditView", "animToDialog: startProcess=" + f3 + " endProcess=" + f2 + " endStatus=" + i2 + " dialogOffset=" + dialogOffset + " templateStatus=" + this.templateStatus + " dialogOffset=" + dialogOffset);
        IStateStyle to = Folme.useValue(new Object[0]).setTo("process", Float.valueOf(f3));
        Float valueOf = Float.valueOf(f2);
        final int i3 = i2;
        this.dialogAnim = to.to("process", valueOf, TransitionKt.getAnimConfig(1.0f, 0.28f, new TransitionListener() { // from class: com.miui.keyguard.editor.edit.base.CombineEditView$animToDialog$2
            @Override // miuix.animation.listener.TransitionListener
            public void onBegin(Object obj) {
                super.onBegin(obj);
                CombineEditView.this.setTemplateStatus(i3);
            }

            @Override // miuix.animation.listener.TransitionListener
            public void onUpdate(Object obj, Collection collection) {
                boolean z2;
                float f4;
                float f5;
                z2 = CombineEditView.this.dialogInShow;
                if (z2 == z) {
                    CombineEditView.this.requestLayout();
                    CombineEditView.this.dialogProcess = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(UpdateInfo.findByName(collection, "process").getFloatValue(), TextStyleCategoryInfo.MAX_TEXTSIZE), 1.0f);
                    f4 = CombineEditView.this.dialogProcess;
                    f5 = CombineEditView.this.dialogProcess;
                    float coerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(1 - f5, TextStyleCategoryInfo.MAX_TEXTSIZE), 1.0f);
                    baseTemplateView2.setTranslationY(f4 * dialogOffset);
                    baseTemplateView.setAlpha(coerceAtMost);
                }
            }

            @Override // miuix.animation.listener.TransitionListener
            public void onComplete(Object obj) {
                boolean z2;
                super.onComplete(obj);
                Function1 function12 = function1;
                z2 = CombineEditView.this.dialogInShow;
                function12.invoke(Boolean.valueOf(z2 != z));
            }
        }));
    }

    public static final Unit animToDialog$lambda$15(CombineEditView combineEditView, float f, int i, BaseTemplateView baseTemplateView, BaseTemplateView baseTemplateView2, int i2, boolean z) {
        if (!z) {
            combineEditView.dialogProcess = f;
            combineEditView.templateStatus = i;
            baseTemplateView.setAlpha(RangesKt.coerceAtMost(RangesKt.coerceAtLeast(1 - combineEditView.dialogProcess, TextStyleCategoryInfo.MAX_TEXTSIZE), 1.0f));
            baseTemplateView.setVisibility(baseTemplateView.getAlpha() == 1.0f ? 0 : 8);
            baseTemplateView2.setTranslationY(i2 * combineEditView.dialogProcess);
            combineEditView.dialogAnim = null;
            combineEditView.inAnim = false;
            combineEditView.requestLayout();
        }
        return Unit.INSTANCE;
    }

    public final void resetAnimationStatus(boolean z) {
        this.dismissDialogWhenScreenChange = false;
        this.dialogAnim = null;
        this.dialogInShow = z;
        this.dialogProcess = z ? 1.0f : TextStyleCategoryInfo.MAX_TEXTSIZE;
        this.inAnim = false;
    }

    public final void cancelDialogAnimIfRunning() {
        if (this.dialogAnim == null) {
            return;
        }
        Log.d("CombineEditView", "cancelDialogAnimIfRunning: dialogProcess=" + this.dialogProcess);
        Folme.clean(this.dialogAnim);
        BaseTemplateView lockTemplateView = getLockTemplateView();
        if (lockTemplateView != null) {
            lockTemplateView.setTranslationY(TextStyleCategoryInfo.MAX_TEXTSIZE);
        }
        HomeTemplateView homeTemplateView = getHomeTemplateView();
        if (homeTemplateView != null) {
            homeTemplateView.setTranslationY(TextStyleCategoryInfo.MAX_TEXTSIZE);
        }
        resetAnimationStatus(false);
    }

    public final boolean isInAnim() {
        return this.inAnim;
    }

    public final void setPendingExitPreview(boolean z) {
        this.pendingExitPreview = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x00b0, code lost:
    
        if (com.miui.keyguard.editor.utils.ViewUtil.INSTANCE.isRtl(r31) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
    
        if (com.miui.keyguard.editor.utils.ViewUtil.INSTANCE.isRtl(r31) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        r7 = r5;
        r5 = r0;
        r0 = r7;
        r7 = r2;
        r17 = false;
        r2 = 1;
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x007b, code lost:
    
        if (com.miui.keyguard.editor.utils.ViewUtil.INSTANCE.isRtl(r31) != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x007d, code lost:
    
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0080, code lost:
    
        r11 = r5;
        r5 = r0;
        r0 = r11;
        r11 = 0;
        r17 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x007f, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x00a7, code lost:
    
        if (com.miui.keyguard.editor.utils.ViewUtil.INSTANCE.isRtl(r31) != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void animSwitchPreview() {
        BaseTemplateView itemView;
        BaseTemplateView itemView2;
        final int i = 0;
        BaseTemplateView baseTemplateView = null;
        BaseTemplateView baseTemplateView2 = null;
        int i2 = 0;
        boolean z = false;
        float dimension;
        Pair pair;
        RoundOutlineProvider roundOutlineProvider;
        final RoundOutlineProvider roundOutlineProvider2;
        BaseTemplateView baseTemplateView3;
        RoundOutlineProvider roundOutlineProvider3;
        float f;
        Function0 function0;
        String str;
        CombineSpringTouchManager combineSpringTouchManager = this.springTouchManager;
        if (combineSpringTouchManager == null || combineSpringTouchManager.getMScrollState() != 0 || !getFramesLoadCompleted() || this.inAnim) {
            return;
        }
        int i3 = this.templateStatus;
        if (i3 == 1 || i3 == 0) {
            this.inAnim = true;
            CombineEditAdapter combineEditAdapter = this.editAdapter;
            Intrinsics.checkNotNull(combineEditAdapter);
            float templateScale = 1.0f - combineEditAdapter.getTemplateScale();
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            CombineEditAdapter combineEditAdapter2 = this.editAdapter;
            Intrinsics.checkNotNull(combineEditAdapter2);
            final int templateMarginOffset = combineEditAdapter2.getTemplateMarginOffset();
            CombineSpringTouchManager combineSpringTouchManager2 = this.springTouchManager;
            int i4 = -1;
            if (combineSpringTouchManager2 != null && combineSpringTouchManager2.getSelectViewPosition() == 0) {
                EditViewHolder editViewHolder = this.editHolders[0];
                Intrinsics.checkNotNull(editViewHolder);
                itemView = editViewHolder.getItemView();
                EditViewHolder editViewHolder2 = this.editHolders[1];
                Intrinsics.checkNotNull(editViewHolder2);
                itemView2 = editViewHolder2.getItemView();
                if (this.templateStatus == 0) {
                }
            } else {
                EditViewHolder editViewHolder3 = this.editHolders[1];
                Intrinsics.checkNotNull(editViewHolder3);
                itemView = editViewHolder3.getItemView();
                EditViewHolder editViewHolder4 = this.editHolders[0];
                Intrinsics.checkNotNull(editViewHolder4);
                itemView2 = editViewHolder4.getItemView();
                if (this.templateStatus == 0) {
                }
            }
            final float scaleX = baseTemplateView.getScaleX();
            TemplateButtonBar primaryButtonBar = baseTemplateView2.getPrimaryButtonBar();
            FrameLayout root = primaryButtonBar != null ? primaryButtonBar.getRoot() : null;
            DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
            float[] screenRadii = deviceUtil.screenRadii(baseTemplateView);
            if (!deviceUtil.isQ18()) {
                ResourcesProvider resourcesProvider = ResourcesProvider.INSTANCE;
                Context context = baseTemplateView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                dimension = resourcesProvider.providePreviewRadius(context);
            } else {
                dimension = getResources().getDimension(R.dimen.kg_template_view_radius);
            }
            float[] fArr = new float[8];
            final int i5 = i4;
            for (int i6 = 0; i6 < 8; i6++) {
                fArr[i6] = dimension;
            }
            if (this.templateStatus == 0) {
                pair = TuplesKt.to(fArr, screenRadii);
            } else {
                pair = TuplesKt.to(screenRadii, fArr);
            }
            final float[] fArr2 = (float[]) pair.component1();
            final float[] fArr3 = (float[]) pair.component2();
            if (baseTemplateView.getOutlineProvider() instanceof RoundOutlineProvider) {
                ViewOutlineProvider outlineProvider = baseTemplateView.getOutlineProvider();
                Intrinsics.checkNotNull(outlineProvider, "null cannot be cast to non-null type com.miui.keyguard.editor.view.RoundOutlineProvider");
                roundOutlineProvider = (RoundOutlineProvider) outlineProvider;
            } else {
                roundOutlineProvider = new RoundOutlineProvider(fArr2);
                baseTemplateView.setOutlineProvider(roundOutlineProvider);
            }
            if (baseTemplateView2.getOutlineProvider() instanceof RoundOutlineProvider) {
                ViewOutlineProvider outlineProvider2 = baseTemplateView2.getOutlineProvider();
                Intrinsics.checkNotNull(outlineProvider2, "null cannot be cast to non-null type com.miui.keyguard.editor.view.RoundOutlineProvider");
                roundOutlineProvider2 = (RoundOutlineProvider) outlineProvider2;
            } else {
                roundOutlineProvider2 = new RoundOutlineProvider(fArr2);
                baseTemplateView2.setOutlineProvider(roundOutlineProvider2);
            }
            baseTemplateView.setClipToOutline(true);
            baseTemplateView2.setClipToOutline(true);
            if (i2 == 1) {
                BaseTemplateView lockTemplateView = getLockTemplateView();
                if (lockTemplateView != null) {
                    lockTemplateView.clearEditeStatus();
                }
                TrackHelper trackHelper = TrackHelper.INSTANCE;
                baseTemplateView3 = baseTemplateView2;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                CombineSpringTouchManager combineSpringTouchManager3 = this.springTouchManager;
                int selectViewPosition = combineSpringTouchManager3 != null ? combineSpringTouchManager3.getSelectViewPosition() : 0;
                BaseTemplateView lockTemplateView2 = getLockTemplateView();
                if (lockTemplateView2 != null) {
                    String templateId = lockTemplateView2.getTemplateId();
                    roundOutlineProvider3 = roundOutlineProvider;
                    str = templateId;
                } else {
                    roundOutlineProvider3 = roundOutlineProvider;
                    str = null;
                }
                f = templateScale;
                trackHelper.trackEditorEnterPreview(context2, selectViewPosition, str, EditorActivity.Companion.getTackId());
            } else {
                baseTemplateView3 = baseTemplateView2;
                roundOutlineProvider3 = roundOutlineProvider;
                f = templateScale;
            }
            final BaseTemplateView baseTemplateView4 = baseTemplateView;
            final FrameLayout frameLayout = root;
            final BaseTemplateView baseTemplateView5 = baseTemplateView3;
            final RoundOutlineProvider roundOutlineProvider4 = roundOutlineProvider3;
            final float f2 = f;
            Function0 function02 = new Function0() { // from class: com.miui.keyguard.editor.edit.base.CombineEditView$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit animSwitchPreview$lambda$18;
                    animSwitchPreview$lambda$18 = CombineEditView.animSwitchPreview$lambda$18(baseTemplateView5, scaleX, f2, i5, baseTemplateView5, templateMarginOffset, i, floatRef, frameLayout, CombineEditView.this, i2, roundOutlineProvider4, fArr3, roundOutlineProvider2);
                    return animSwitchPreview$lambda$18;
                }
            };
            final int i7 = i;
            Object context3 = getContext();
            CombineEditListener combineEditListener = context3 instanceof CombineEditListener ? (CombineEditListener) context3 : null;
            if (combineEditListener != null) {
                function0 = function02;
                combineEditListener.onPreviewChanged(i2 == 1, baseTemplateView4.isDarkWallpaper());
            } else {
                function0 = function02;
            }
            CombineEditListener.DefaultImpls.onPreviewChanged(baseTemplateView4, i2 == 1, false);
            TemplateButtonBar primaryButtonBar2 = baseTemplateView4.getPrimaryButtonBar();
            if (primaryButtonBar2 != null) {
                primaryButtonBar2.switchButton(z, true, null);
            }
            CombineEditListener.DefaultImpls.onPreviewChanged(baseTemplateView5, i2 == 1, false);
            baseTemplateView5.onShowButtonBar(TextStyleCategoryInfo.MAX_TEXTSIZE);
            TemplateButtonBar primaryButtonBar3 = baseTemplateView5.getPrimaryButtonBar();
            if (primaryButtonBar3 != null) {
                primaryButtonBar3.switchButton(z, false, null);
            }
            final Function0 function03 = function0;
            Folme.useValue(new Object[0]).setTo("process", Float.valueOf(TextStyleCategoryInfo.MAX_TEXTSIZE)).to("process", Float.valueOf(1.0f), TransitionKt.getAnimConfig(1.0f, 0.28f, new TransitionListener() { // from class: com.miui.keyguard.editor.edit.base.CombineEditView$animSwitchPreview$3
                @Override // miuix.animation.listener.TransitionListener
                public void onUpdate(Object obj, Collection collection) {
                    float[] interpolateFloatArray;
                    float coerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(UpdateInfo.findByName(collection, "process").getFloatValue(), TextStyleCategoryInfo.MAX_TEXTSIZE), 1.0f);
                    float f3 = f2 * coerceAtMost * i5;
                    baseTemplateView4.setScaleX(scaleX + f3);
                    baseTemplateView4.setScaleY(scaleX + f3);
                    baseTemplateView5.setScaleX(scaleX + f3);
                    baseTemplateView5.setScaleY(scaleX + f3);
                    int roundToInt = MathKt.roundToInt(((templateMarginOffset * coerceAtMost) * i7) - floatRef.element);
                    baseTemplateView5.offsetLeftAndRight(roundToInt);
                    View view = frameLayout;
                    if (view != null) {
                        view.offsetLeftAndRight(roundToInt);
                    }
                    floatRef.element += roundToInt;
                    interpolateFloatArray = CombineEditView.this.interpolateFloatArray(fArr2, fArr3, coerceAtMost);
                    roundOutlineProvider4.setRadii(interpolateFloatArray);
                    roundOutlineProvider2.setRadii(interpolateFloatArray);
                    baseTemplateView4.invalidateOutline();
                    baseTemplateView5.invalidateOutline();
                }

                @Override // miuix.animation.listener.TransitionListener
                public void onCancel(Object obj) {
                    super.onCancel(obj);
                    function03.invoke();
                }

                @Override // miuix.animation.listener.TransitionListener
                public void onComplete(Object obj) {
                    super.onComplete(obj);
                    function03.invoke();
                }
            }));
        }
    }

    public static final Unit animSwitchPreview$lambda$18(BaseTemplateView baseTemplateView, float f, float f2, int i, BaseTemplateView baseTemplateView2, int i2, int i3, Ref.FloatRef floatRef, View view, CombineEditView combineEditView, int i4, RoundOutlineProvider roundOutlineProvider, float[] fArr, RoundOutlineProvider roundOutlineProvider2) {
        float f3 = (i * f2) + f;
        baseTemplateView.setScaleX(f3);
        baseTemplateView.setScaleY(f3);
        baseTemplateView2.setScaleX(f3);
        baseTemplateView2.setScaleY(f3);
        int i5 = (int) ((i2 * i3) - floatRef.element);
        baseTemplateView2.offsetLeftAndRight(i5);
        if (view != null) {
            view.offsetLeftAndRight(i5);
        }
        combineEditView.updateTemplateRect();
        combineEditView.previewOffset = i4 == 0 ? 0 : i2;
        combineEditView.templateStatus = i4;
        combineEditView.inAnim = false;
        combineEditView.requestLayout();
        roundOutlineProvider.setRadii(fArr);
        roundOutlineProvider2.setRadii(fArr);
        baseTemplateView.invalidateOutline();
        baseTemplateView2.invalidateOutline();
        int i6 = combineEditView.templateStatus;
        CombineSpringTouchManager combineSpringTouchManager = combineEditView.springTouchManager;
        Integer valueOf = combineSpringTouchManager != null ? Integer.valueOf(combineSpringTouchManager.getSelectViewPosition()) : null;
        Log.d("CombineEditView", "animSwitchPreview: templateStatus=" + i6 + " select=" + valueOf + " direction=" + i3 + " scaleDiff=" + f2 + " scaleDirection=" + i + " xBase=" + floatRef.element + " xDiff=" + i2 + " scaleBase=" + f + " endStatus=" + i4 + " previewOffset=" + combineEditView.previewOffset + " pendingExitPreview=" + combineEditView.pendingExitPreview);
        if (combineEditView.pendingExitPreview) {
            combineEditView.pendingExitPreview = false;
            combineEditView.animSwitchPreview();
        }
        return Unit.INSTANCE;
    }

    public final float[] interpolateFloatArray(float[] fArr, float[] fArr2, float f) {
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            float[] fArr3 = this.interpolatedRadii;
            float f2 = fArr[i];
            fArr3[i] = f2 + ((fArr2[i] - f2) * f);
        }
        return this.interpolatedRadii;
    }

    public final int getHorizontalRealOffset(int i) {
        EditViewHolder editViewHolder;
        EditViewHolder editViewHolder2;
        char c = i > 0 ? (char) 65535 : (char) 1;
        BaseTemplateView baseTemplateView = null;
        if (c == 65535) {
            boolean isRtl = ViewUtil.INSTANCE.isRtl(this);
            EditViewHolder[] editViewHolderArr = this.editHolders;
            if (!isRtl ? (editViewHolder = editViewHolderArr[0]) != null : (editViewHolder = editViewHolderArr[1]) != null) {
                baseTemplateView = editViewHolder.getItemView();
            }
            Intrinsics.checkNotNull(baseTemplateView);
            int left = 0 - baseTemplateView.getLeft();
            if (left <= i) {
                return left;
            }
        } else {
            if (c != 1) {
                return 0;
            }
            if (!ViewUtil.INSTANCE.isRtl(this) ? (editViewHolder2 = this.editHolders[1]) != null : (editViewHolder2 = this.editHolders[0]) != null) {
                baseTemplateView = editViewHolder2.getItemView();
            }
            int i2 = this.screenSize.x;
            Intrinsics.checkNotNull(baseTemplateView);
            int right = i2 - baseTemplateView.getRight();
            if (right > i) {
                return right;
            }
        }
        return 0;
    }

    @Override // android.view.View
    public void offsetLeftAndRight(int i) {
        int i2;
        this.selectOffset += i;
        if (this.templateStatus == 0) {
            float f = this.screenSize.x;
            Intrinsics.checkNotNull(this.editAdapter);
            float templateMarginOffset = f - this.editAdapter.getTemplateMarginOffset();
            int i3 = this.screenSize.x;
            CombineEditAdapter combineEditAdapter = this.editAdapter;
            Intrinsics.checkNotNull(combineEditAdapter);
            int templateMarginOffset2 = i3 - combineEditAdapter.getTemplateMarginOffset();
            if (ViewUtil.INSTANCE.isRtl(this)) {
                i2 = templateMarginOffset2 - this.selectOffset;
            } else {
                i2 = templateMarginOffset2 + this.selectOffset;
            }
            float f2 = i2 / templateMarginOffset;
            BaseTemplateView lockTemplateView = getLockTemplateView();
            if (lockTemplateView != null) {
                lockTemplateView.onShowButtonBar(f2);
            }
            HomeTemplateView homeTemplateView = getHomeTemplateView();
            if (homeTemplateView != null) {
                homeTemplateView.onShowButtonBar(1 - f2);
            }
        }
        Iterator it = ViewGroupKt.getChildren(this).iterator();
        while (it.hasNext()) {
            ((View) it.next()).offsetLeftAndRight(i);
        }
    }

    public final void addOnScrollStatusListener(OnScrollStatusChanged l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.scrollListeners.add(l);
    }

    public final void onScrollStatusChanged(int i) {
        BaseTemplateView lockTemplateView;
        if (i == 0) {
            EditFragmentViewModel editFragmentViewModel = this.editViewModel;
            boolean z = false;
            if (editFragmentViewModel != null) {
                CombineSpringTouchManager combineSpringTouchManager = this.springTouchManager;
                editFragmentViewModel.setSelectTemplate(combineSpringTouchManager != null ? combineSpringTouchManager.getSelectViewPosition() : 0);
            }
            this.selectOffset = getSelectOffsetInit();
            if (this.templateStatus == 0) {
                CombineSpringTouchManager combineSpringTouchManager2 = this.springTouchManager;
                if (combineSpringTouchManager2 != null && combineSpringTouchManager2.getSelectViewPosition() == 0) {
                    z = true;
                }
                BaseTemplateView lockTemplateView2 = getLockTemplateView();
                float f = TextStyleCategoryInfo.MAX_TEXTSIZE;
                if (lockTemplateView2 != null) {
                    lockTemplateView2.onShowButtonBar(z ? 1.0f : 0.0f);
                }
                HomeTemplateView homeTemplateView = getHomeTemplateView();
                if (homeTemplateView != null) {
                    if (!z) {
                        f = 1.0f;
                    }
                    homeTemplateView.onShowButtonBar(f);
                }
            }
            Iterator it = this.scrollListeners.iterator();
            while (it.hasNext()) {
                ((OnScrollStatusChanged) it.next()).onScroll(i);
                CombineSpringTouchManager combineSpringTouchManager3 = this.springTouchManager;
                if (combineSpringTouchManager3 != null) {
                    onPageSelect(combineSpringTouchManager3.getSelectViewPosition());
                }
            }
        }
        if (i == 1 && (lockTemplateView = getLockTemplateView()) != null) {
            lockTemplateView.onShowTitleText();
        }
        Iterator it2 = this.scrollListeners.iterator();
        while (it2.hasNext()) {
            ((OnScrollStatusChanged) it2.next()).onScroll(i);
        }
    }

    @NotNull
    public final Point getCenter() {
        Point point = new Point();
        point.x = getLeft() + (getWidth() / 2);
        point.y = getTop() + (getHeight() / 2);
        return point;
    }

    @Nullable
    public final BaseTemplateView getLockTemplateView() {
        View editView = getEditView(0);
        if (editView instanceof BaseTemplateView) {
            return (BaseTemplateView) editView;
        }
        return null;
    }

    @Nullable
    public final HomeTemplateView getHomeTemplateView() {
        View editView = getEditView(1);
        if (editView instanceof HomeTemplateView) {
            return (HomeTemplateView) editView;
        }
        return null;
    }

    @NotNull
    public final EditViewHolder[] getAllEditViewHolder() {
        return this.editHolders;
    }

    @Nullable
    public final EditViewHolder getSelectEditViewHolder() {
        EditViewHolder[] editViewHolderArr = this.editHolders;
        if (editViewHolderArr.length != 2) {
            return null;
        }
        CombineSpringTouchManager combineSpringTouchManager = this.springTouchManager;
        return editViewHolderArr[combineSpringTouchManager != null ? combineSpringTouchManager.getSelectViewPosition() : 0];
    }

    public final boolean selectLockByOffset() {
        return ViewUtil.INSTANCE.isRtl(this) ? this.selectOffset < ((this.screenSize.x - getOverOffset()) + Math.abs(this.previewOffset)) / 2 : this.selectOffset > (-((this.screenSize.x - getOverOffset()) + Math.abs(this.previewOffset))) / 2;
    }

    public final int getSelectIndexByOffset() {
        return !selectLockByOffset() ? 1 : 0;
    }

    public final View getEditView(int i) {
        if (i < 0 || i >= 2) {
            Log.e("CombineEditView", "getEditView: error viewType=" + i);
            return null;
        }
        EditViewHolder editViewHolder = this.editHolders[i];
        if (editViewHolder != null) {
            return editViewHolder.getItemView();
        }
        return null;
    }

    public void onPageSelect(int i) {
        CombineEditListener combineEditListener;
        HomeTemplateView homeTemplateView = getHomeTemplateView();
        BaseTemplateView lockTemplateView = getLockTemplateView();
        if (i == 0) {
            if (homeTemplateView != null) {
                homeTemplateView.pauseFastPlayer();
            }
            if (lockTemplateView != null) {
                lockTemplateView.startFastPlayer();
            }
            if (lockTemplateView != null) {
                Object context = getContext();
                combineEditListener = context instanceof CombineEditListener ? (CombineEditListener) context : null;
                if (combineEditListener != null) {
                    combineEditListener.onScrolledChanged(this.templateStatus == 1, lockTemplateView.isDarkWallpaper());
                    return;
                }
                return;
            }
            return;
        }
        if (i != 1) {
            return;
        }
        if (homeTemplateView != null) {
            homeTemplateView.startFastPlayer();
        }
        if (lockTemplateView != null) {
            lockTemplateView.pauseFastPlayer();
        }
        if (homeTemplateView != null) {
            Object context2 = getContext();
            combineEditListener = context2 instanceof CombineEditListener ? (CombineEditListener) context2 : null;
            if (combineEditListener != null) {
                combineEditListener.onScrolledChanged(this.templateStatus == 1, homeTemplateView.isDarkWallpaper());
            }
        }
        if (lockTemplateView != null) {
            lockTemplateView.clearEditeStatus();
        }
    }

    public final float getCombineEditorViewY() {
        RectF combineScreen;
        CombineEditAdapter combineEditAdapter = this.editAdapter;
        return (combineEditAdapter == null || (combineScreen = combineEditAdapter.getCombineScreen()) == null) ? TextStyleCategoryInfo.MAX_TEXTSIZE : combineScreen.top;
    }

    @Override // com.miui.keyguard.editor.base.ExitAnimationPerformer
    public void startExitTransformerAnimation(boolean z, final TemplateApplier.ApplyCallback applyCallback, final ExitAnimationPerformer exitAnimationPerformer) {
        this.inAnim = true;
        final BaseTemplateView lockTemplateView = getLockTemplateView();
        Intrinsics.checkNotNull(lockTemplateView);
        final HomeTemplateView homeTemplateView = getHomeTemplateView();
        Intrinsics.checkNotNull(homeTemplateView);
        if (z) {
            lockTemplateView.startExitTransformerAnimation(true, null, null);
            return;
        }
        Rect r5 = new Rect();
        ViewUtil.INSTANCE.getShowRect(lockTemplateView, r5);
        final float translationX = lockTemplateView.getTranslationX() + ((this.screenSize.x / 2) - r5.centerX());
        lockTemplateView.startExitTransformerAnimation(false, null, null);
        homeTemplateView.startExitTransformerAnimation(false, null, null);
        float dimension = getResources().getDimension(R.dimen.kg_template_view_radius);
        ViewProperty viewProperty = ViewProperty.SCALE_X;
        String name = viewProperty.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        TemplateRadiusAnimationListener templateRadiusAnimationListener = new TemplateRadiusAnimationListener(lockTemplateView, dimension, false, name);
        IStateStyle add = Folme.use((View) lockTemplateView).state().add((FloatProperty) viewProperty, 1.0f);
        ViewProperty viewProperty2 = ViewProperty.SCALE_Y;
        IStateStyle add2 = add.add((FloatProperty) viewProperty2, 1.0f).add(ViewProperty.TRANSLATION_X, translationX);
        AnimConfig animConfig = TransitionKt.getAnimConfig(0.95f, 0.3f);
        final float f = 0.9f;
        animConfig.addListeners(templateRadiusAnimationListener, new TransitionListener() { // from class: com.miui.keyguard.editor.edit.base.CombineEditView$startExitTransformerAnimation$1$1
            public final void requestExitAnim() {
                lockTemplateView.setScaleX(1.0f);
                lockTemplateView.setScaleY(1.0f);
                lockTemplateView.setTranslationX(translationX);
                homeTemplateView.setScaleX(f);
                homeTemplateView.setScaleY(f);
                EditorServiceManager.Companion.getInstance().sendStartAnimationRequest(lockTemplateView, false, applyCallback, exitAnimationPerformer);
            }

            @Override // miuix.animation.listener.TransitionListener
            public void onCancel(Object obj) {
                requestExitAnim();
            }

            @Override // miuix.animation.listener.TransitionListener
            public void onComplete(Object obj) {
                requestExitAnim();
            }
        });
        Unit unit = Unit.INSTANCE;
        add2.to("lock anim", animConfig);
        Folme.use((View) homeTemplateView).state().add((FloatProperty) viewProperty, 0.9f).add((FloatProperty) viewProperty2, 0.9f).add(ViewProperty.ALPHA, TextStyleCategoryInfo.MAX_TEXTSIZE).to("home scale", TransitionKt.getDefaultConfig());
    }
}
