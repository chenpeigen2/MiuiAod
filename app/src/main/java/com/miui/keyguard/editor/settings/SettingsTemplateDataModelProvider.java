package com.miui.keyguard.editor.settings;

import android.content.Context;
import android.util.Log;
import com.miui.aod.category.CategoryConstants;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.homepage.bean.TemplateItemBean;
import com.miui.keyguard.editor.settings.data.CurrentTemplateDataSource;
import com.miui.keyguard.editor.settings.data.HistoryTemplateDataSource;
import com.miui.keyguard.editor.settings.data.SettingsConfigChangeDataSource;
import com.miui.keyguard.editor.settings.data.ThirdThemeDataSource;
import com.miui.keyguard.editor.settings.data.WallpaperChangeNotifyDataSource;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* compiled from: SettingsTemplateDataProvider.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class SettingsTemplateDataModelProvider {
    public static final Companion Companion = new Companion(null);
    public final MutableSharedFlow _applyPositionFlow;
    public final Flow appPositionFlow;
    public final Context context;
    public final CurrentTemplateDataSource currentTemplateDataSource;
    public volatile boolean galleryOpenState;
    public final HistoryTemplateDataSource historyTemplateDataSource;
    public int previewHeight;
    public int previewWidth;
    public final SettingsConfigChangeDataSource settingsConfigChangeDataSource;
    public final ThirdThemeDataSource thirdThemeDataSource;
    public final WallpaperChangeNotifyDataSource wallpaperChangedDataSource;

    public SettingsTemplateDataModelProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        SettingsResourceProvider settingsResourceProvider = SettingsResourceProvider.INSTANCE;
        this.previewWidth = settingsResourceProvider.provideTemplateContainerWidth(context);
        this.previewHeight = settingsResourceProvider.provideTemplateContainerHeight(context);
        this.thirdThemeDataSource = new ThirdThemeDataSource(context);
        this.currentTemplateDataSource = new CurrentTemplateDataSource(context);
        this.historyTemplateDataSource = new HistoryTemplateDataSource(context);
        this.wallpaperChangedDataSource = new WallpaperChangeNotifyDataSource(context);
        this.settingsConfigChangeDataSource = new SettingsConfigChangeDataSource(context);
        MutableSharedFlow MutableSharedFlow$default = SharedFlowKt.MutableSharedFlow(1, 0, BufferOverflow.DROP_OLDEST);
        this._applyPositionFlow = MutableSharedFlow$default;
        this.appPositionFlow = MutableSharedFlow$default;
        refreshData$default(this, 0, 1, null);
    }

    public final boolean getGalleryOpenState() {
        return this.galleryOpenState;
    }

    public final void setGalleryOpenState(boolean z) {
        this.galleryOpenState = z;
    }

    public final CurrentTemplateDataSource getCurrentTemplateDataSource() {
        return this.currentTemplateDataSource;
    }

    public final Flow mergeWallPaperAndSettingsConfigChange() {
        return FlowKt.flowOn(FlowKt.merge(this.wallpaperChangedDataSource.getWallPaperChangedEventFlow(), this.settingsConfigChangeDataSource.getSettingsConfigChangedEventFlow(), this.historyTemplateDataSource.getHistoryTemplatesChangedEventFlow()), Dispatchers.getIO());
    }

    public final Flow getRefreshTemplatesFlow() {
        return FlowKt.flowOn(FlowKt.transformLatest(this.appPositionFlow, new SettingsTemplateDataModelProvider$getRefreshTemplatesFlow$$inlined$flatMapLatest$1(null, this)), Dispatchers.getIO());
    }

    public final Flow getResultTemplatesFlow(int i) {
        return FlowKt.combine(this.thirdThemeDataSource.getThirdThemeTemplateFlow(this.previewWidth, this.previewHeight), this.currentTemplateDataSource.getCurrentTemplateFlow(), this.historyTemplateDataSource.getHistoryTemplatesFlow(), new SettingsTemplateDataModelProvider$getResultTemplatesFlow$1(this, i, null));
    }

    public final List composeAllInternal(int i, TemplateItemBean templateItemBean, TemplateItemBean templateItemBean2, List list) {
        Log.i("SettingsTemplateDataModel", "composeAllInternal start");
        LinkedList linkedList = new LinkedList();
        linkedList.add(new TemplateItemBean(-1, 0, Integer.valueOf(R.string.kg_template_title_mine_collocation), null, null, null, null, null, null, false, false, false, false, 8176, null));
        if (templateItemBean != null || templateItemBean2 != null || !list.isEmpty()) {
            if (i <= 0) {
                if (templateItemBean != null) {
                    linkedList.add(templateItemBean);
                }
                if (templateItemBean2 != null) {
                    linkedList.add(templateItemBean2);
                }
                if (!list.isEmpty()) {
                    linkedList.addAll(list);
                }
            } else {
                linkedList.addAll(list);
                if (i >= linkedList.size()) {
                    if (templateItemBean != null) {
                        linkedList.add(templateItemBean);
                    }
                    if (templateItemBean2 != null) {
                        linkedList.add(templateItemBean2);
                    }
                } else {
                    if (templateItemBean2 != null) {
                        linkedList.add(i, templateItemBean2);
                    }
                    if (templateItemBean != null) {
                        linkedList.add(i, templateItemBean);
                    }
                }
            }
            Log.i("SettingsTemplateDataModel", "composeAllInternal -> myTemplateList = " + linkedList.size());
        }
        return filterSpecialWallpapers(linkedList);
    }

    public final LinkedList filterSpecialWallpapers(LinkedList linkedList) {
        TemplateItemBean templateItemBean;
        TemplateItemBean templateItemBean2;
        int hashCode;
        CommonConfig current;
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        if (linkedList.size() > 2 && (templateItemBean = (TemplateItemBean) linkedList.get(0)) != null && templateItemBean.getItemType() == -1 && (templateItemBean2 = (TemplateItemBean) linkedList.get(1)) != null && templateItemBean2.getItemType() == 4) {
            TemplateItemBean templateItemBean3 = (TemplateItemBean) linkedList.get(2);
            String resourceType = (templateItemBean3 == null || (current = templateItemBean3.getCurrent()) == null || (lockscreenInfo = current.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) ? null : wallpaperInfo.getResourceType();
            if (resourceType != null && ((hashCode = resourceType.hashCode()) == 3343923 ? resourceType.equals(CategoryConstants.CATEGORY_MAML) : hashCode == 1196792382 ? resourceType.equals(CategoryConstants.CATEGORY_SUPER_WALLPAPER) : !(hashCode != 1564712577 || !resourceType.equals("linkage_video")))) {
                linkedList.remove(2);
            }
        }
        return linkedList;
    }

    public final void processScreenConfigurationChanged() {
        SettingsResourceProvider settingsResourceProvider = SettingsResourceProvider.INSTANCE;
        this.previewWidth = settingsResourceProvider.provideTemplateContainerWidth(this.context);
        this.previewHeight = settingsResourceProvider.provideTemplateContainerHeight(this.context);
    }

    public static /* synthetic */ void refreshData$default(SettingsTemplateDataModelProvider settingsTemplateDataModelProvider, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        settingsTemplateDataModelProvider.refreshData(i);
    }

    public final void refreshData(int i) {
        Log.i("SettingsTemplateDataModel", "_applyPositionFlow.tryEmit(applyPosition) -> applyPosition = " + i + ", emitResult=" + this._applyPositionFlow.tryEmit(Integer.valueOf(i)));
    }

    public final void refreshMiuiWallpaperInfo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt.launch(EditorActivityViewModel.Companion.getCoroutineScope(context), null, null, new SettingsTemplateDataModelProvider$refreshMiuiWallpaperInfo$1(context, null));
    }

    public final Object getHistoryLockAndHomeBitmap(Context context, TemplateItemBean templateItemBean, int i, int i2, Continuation continuation) {
        return this.historyTemplateDataSource.getHistoryTemplateBitmap(context, templateItemBean, i, i2, continuation);
    }

    public final Object deleteHistory(TemplateItemBean templateItemBean, Continuation continuation) {
        return this.historyTemplateDataSource.deleteHistory(templateItemBean, continuation);
    }

    /* compiled from: SettingsTemplateDataProvider.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
