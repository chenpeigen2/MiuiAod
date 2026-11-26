package com.miui.keyguard.editor.edit;

import android.content.Context;
import android.util.Log;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.data.bean.ExtraInfo;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.data.template.StatusRecord;
import com.miui.keyguard.editor.data.template.TemplateChangeRecorder;
import com.miui.keyguard.editor.edit.base.BaseTemplateView;
import com.miui.keyguard.editor.edit.base.TemplateButtonBar;
import com.miui.keyguard.editor.edit.wallpaper.FashionGalleryHelper;
import com.miui.keyguard.editor.homepage.bean.GalleryStatusBean;
import com.miui.keyguard.editor.utils.DeviceScreenshotHelper;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.TemplateSource;
import com.miui.keyguard.editor.view.KgVisualCheckBox;
import com.miui.keyguard.editor.viewmodel.EditFragmentViewModel;
import com.miui.keyguard.editor.viewmodel.IntWrapper;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: EditFragment.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.EditFragment$updateWallpaperFilterForGallery$1$1", f = "EditFragment.kt", l = {1334}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class EditFragment$updateWallpaperFilterForGallery$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $it;
    public int label;
    public final /* synthetic */ EditFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditFragment$updateWallpaperFilterForGallery$1$1(EditFragment editFragment, Context context, Continuation continuation) {
        super(2, continuation);
        this.this$0 = editFragment;
        this.$it = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditFragment$updateWallpaperFilterForGallery$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EditFragment$updateWallpaperFilterForGallery$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean isLoop;
        CommonConfig templateConfig;
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        ExtraInfo extraInfo;
        KgVisualCheckBox filterButton;
        TemplateChangeRecorder templateChangeRecorder;
        KgVisualCheckBox filterButton2;
        TemplateChangeRecorder templateChangeRecorder2;
        KgVisualCheckBox filterButton3;
        IntWrapper hierarchyStatus;
        IntWrapper wallpaperFilterId;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        StatusRecord statusRecord = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            EditFragment$updateWallpaperFilterForGallery$1$1$galleryStatusBean$1 editFragment$updateWallpaperFilterForGallery$1$1$galleryStatusBean$1 = new EditFragment$updateWallpaperFilterForGallery$1$1$galleryStatusBean$1(this.$it, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, editFragment$updateWallpaperFilterForGallery$1$1$galleryStatusBean$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        GalleryStatusBean galleryStatusBean = (GalleryStatusBean) obj;
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (!deviceUtil.isInternationalBuild()) {
            if (this.this$0.lockTemplateView != null) {
                TemplateSource templateSource = TemplateSource.INSTANCE;
                BaseTemplateView baseTemplateView = this.this$0.lockTemplateView;
                Intrinsics.checkNotNull(baseTemplateView);
                if (templateSource.isFromCurrentTemplate(baseTemplateView.getTemplateSource())) {
                    FashionGalleryHelper fashionGalleryHelper = FashionGalleryHelper.INSTANCE;
                    Context requireContext = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                    isLoop = fashionGalleryHelper.isLoop(requireContext, true, galleryStatusBean.getLoopType());
                }
            }
            FashionGalleryHelper fashionGalleryHelper2 = FashionGalleryHelper.INSTANCE;
            Context requireContext2 = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
            BaseTemplateView baseTemplateView2 = this.this$0.lockTemplateView;
            isLoop = fashionGalleryHelper2.isLoop(requireContext2, true, (baseTemplateView2 == null || (templateConfig = baseTemplateView2.templateConfig()) == null || (lockscreenInfo = templateConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null || (extraInfo = wallpaperInfo.getExtraInfo()) == null) ? null : extraInfo.getLoopType());
        } else {
            isLoop = FashionGalleryHelper.INSTANCE.isLoopTemplate(galleryStatusBean.getLoopType());
        }
        Log.d("EditFragment", "updateWallpaperFilterForGallery: isGalleryLockLoop=" + isLoop);
        EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.this$0);
        BaseTemplateView baseTemplateView3 = this.this$0.lockTemplateView;
        TemplateButtonBar primaryButtonBar = baseTemplateView3 != null ? baseTemplateView3.getPrimaryButtonBar() : null;
        if (isLoop) {
            BaseTemplateView baseTemplateView4 = this.this$0.lockTemplateView;
            if (baseTemplateView4 != null && !baseTemplateView4.isGalleryOpened()) {
                DeviceScreenshotHelper.INSTANCE.setFirstScreenshotCacheInvalid(true);
                int intValue = (viewModel == null || (wallpaperFilterId = viewModel.getWallpaperFilterId()) == null) ? 0 : wallpaperFilterId.getIntValue();
                int intValue2 = (viewModel == null || (hierarchyStatus = viewModel.getHierarchyStatus()) == null) ? 0 : hierarchyStatus.getIntValue();
                StatusRecord statusRecord2 = new StatusRecord(null, null, null, 7, null);
                if (intValue != 0) {
                    Log.d("EditFragment", "updateWallpaperFilterForGallery: reset wallpaper filter");
                    if (viewModel != null) {
                        viewModel.updateWallpaperFilterId(0, false);
                    }
                }
                if (deviceUtil.isInternationalBuild()) {
                    if (primaryButtonBar != null && (filterButton3 = primaryButtonBar.getFilterButton()) != null) {
                        filterButton3.setVisibility(8);
                    }
                    if (intValue2 != 2) {
                        statusRecord2.setHierarchyStatus(Boxing.boxInt(intValue2));
                        if (viewModel != null) {
                            viewModel.updateHierarchyStatus(2, false, true, false);
                        }
                    }
                } else {
                    if (primaryButtonBar != null && (filterButton2 = primaryButtonBar.getFilterButton()) != null) {
                        filterButton2.disable();
                    }
                    if (intValue2 != 0) {
                        statusRecord2.setHierarchyStatus(Boxing.boxInt(intValue2));
                        if (viewModel != null) {
                            viewModel.updateHierarchyStatus(0, false, true, false);
                        }
                    }
                }
                if (statusRecord2.isNotEmpty() && viewModel != null && (templateChangeRecorder2 = viewModel.getTemplateChangeRecorder()) != null) {
                    templateChangeRecorder2.putLastStatusRecord(0, statusRecord2);
                }
                BaseTemplateView baseTemplateView5 = this.this$0.lockTemplateView;
                if (baseTemplateView5 != null) {
                    baseTemplateView5.setGalleryOpened(true);
                }
            }
        } else {
            BaseTemplateView baseTemplateView6 = this.this$0.lockTemplateView;
            if (baseTemplateView6 != null && baseTemplateView6.isGalleryOpened()) {
                DeviceScreenshotHelper.INSTANCE.setFirstScreenshotCacheInvalid(true);
                if (viewModel != null && (templateChangeRecorder = viewModel.getTemplateChangeRecorder()) != null) {
                    statusRecord = templateChangeRecorder.getLastStatusRecord(0);
                }
                if (primaryButtonBar != null && (filterButton = primaryButtonBar.getFilterButton()) != null) {
                    filterButton.enable();
                }
                if (statusRecord != null && statusRecord.getHierarchyStatus() != null) {
                    viewModel.updateHierarchyStatus(2, false, true, false);
                }
                BaseTemplateView baseTemplateView7 = this.this$0.lockTemplateView;
                if (baseTemplateView7 != null) {
                    baseTemplateView7.setGalleryOpened(deviceUtil.isInternationalBuild() ? FashionGalleryHelper.INSTANCE.obtainFashionGalleryOpened(this.$it) : false);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
