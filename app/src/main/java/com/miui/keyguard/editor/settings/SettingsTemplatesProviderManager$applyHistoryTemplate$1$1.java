package com.miui.keyguard.editor.settings;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import com.miui.keyguard.editor.EditorApplicationProxy;
import com.miui.keyguard.editor.SettingsEditorServiceManager;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.data.bean.ScreenshotSource;
import com.miui.keyguard.editor.data.bean.TemplateHistoryConfig;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.data.template.TemplateApi;
import com.miui.keyguard.editor.data.template.TemplateDataUtil;
import com.miui.keyguard.editor.edit.wallpaper.FashionGalleryHelper;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperController;
import com.miui.keyguard.editor.homepage.model.CrossListPreloader;
import com.miui.keyguard.editor.utils.BitmapUtil;
import com.miui.keyguard.editor.utils.DeviceScreenshotHelper;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.SharedPreferencesUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SettingsTemplatesProviderManager.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.settings.SettingsTemplatesProviderManager$applyHistoryTemplate$1$1", f = "SettingsTemplatesProviderManager.kt", l = {176}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class SettingsTemplatesProviderManager$applyHistoryTemplate$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bundle $extras;
    public final /* synthetic */ Context $it;
    public final /* synthetic */ Bundle $result;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsTemplatesProviderManager$applyHistoryTemplate$1$1(Bundle bundle, Context context, Bundle bundle2, Continuation continuation) {
        super(2, continuation);
        this.$extras = bundle;
        this.$it = context;
        this.$result = bundle2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SettingsTemplatesProviderManager$applyHistoryTemplate$1$1(this.$extras, this.$it, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SettingsTemplatesProviderManager$applyHistoryTemplate$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Bitmap bitmap;
        Bundle bundle;
        Object applyHomePageTemplate;
        Context context;
        CrossListPreloader crossListPreloader;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Bundle bundle2 = this.$extras;
            if (bundle2 == null || (str = bundle2.getString("configUri")) == null) {
                str = "";
            }
            String str2 = str;
            Bundle bundle3 = this.$extras;
            int i2 = bundle3 != null ? bundle3.getInt("hideFlag") : 0;
            Bundle bundle4 = this.$extras;
            long j = bundle4 != null ? bundle4.getLong("entityId") : 0L;
            DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
            int screenStatus = deviceUtil.getScreenStatus(this.$it);
            Bundle bundle5 = this.$extras;
            boolean z = bundle5 != null ? bundle5.getBoolean("shouldApplyToAll") : true;
            CommonConfig templateConfig = TemplateDataUtil.getTemplateConfig(this.$it, str2, false, i2);
            if (templateConfig == null) {
                return null;
            }
            Context context2 = this.$it;
            Bundle bundle6 = this.$result;
            WallpaperInfo wallpaperInfo = templateConfig.getLockscreenInfo().getWallpaperInfo();
            if (deviceUtil.isHomeNeedUseOriginalEffect(WallpaperController.Companion.getInstance(context2), null, wallpaperInfo != null ? wallpaperInfo.getMagicType() : 0)) {
                BitmapUtil bitmapUtil = BitmapUtil.INSTANCE;
                WallpaperInfo wallpaperInfo2 = templateConfig.getLockscreenInfo().getWallpaperInfo();
                bitmap = bitmapUtil.fromFile(wallpaperInfo2 != null ? wallpaperInfo2.getSource() : null, -1, -1, null);
            } else {
                bitmap = null;
            }
            TemplateApi.Companion companion = TemplateApi.Companion;
            TemplateHistoryConfig historyTemplate = companion.getInstance(context2).getHistoryTemplate(j);
            BitmapUtil bitmapUtil2 = BitmapUtil.INSTANCE;
            Bitmap fromFile$default = bitmapUtil2.fromFile(historyTemplate != null ? historyTemplate.getSmallScreenshotUri() : null, -1, -1, null);
            Bitmap fromFile$default2 = bitmapUtil2.fromFile(historyTemplate != null ? historyTemplate.getLargePortraitScreenshotUri() : null, -1, -1, null);
            Bitmap fromFile$default3 = bitmapUtil2.fromFile(historyTemplate != null ? historyTemplate.getLargeLandscapeScreenshotUri() : null, -1, -1, null);
            Bitmap fromFile$default4 = bitmapUtil2.fromFile(historyTemplate != null ? historyTemplate.getSmallWallpaperScreenshotUri() : null, -1, -1, null);
            Bitmap fromFile$default5 = bitmapUtil2.fromFile(historyTemplate != null ? historyTemplate.getLargePortWallpaperScreenshotUri() : null, -1, -1, null);
            Bitmap fromFile$default6 = bitmapUtil2.fromFile(historyTemplate != null ? historyTemplate.getLargeLandWallpaperScreenshotUri() : null, -1, -1, null);
            ScreenshotSource screenshotSource = new ScreenshotSource(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
            boolean z2 = z;
            screenshotSource.setSmallScreenshot(fromFile$default);
            screenshotSource.setLargePortraitScreenshot(fromFile$default2);
            screenshotSource.setLargeLandscapeScreenshot(fromFile$default3);
            screenshotSource.setSmallWallpaperScreenshot(fromFile$default4);
            screenshotSource.setLargePortWallpaperScreenshot(fromFile$default5);
            screenshotSource.setLargeLandWallpaperScreenshot(fromFile$default6);
            screenshotSource.setHistoryWallpaper(bitmap);
            screenshotSource.setHistorySmallScreenshotUri(historyTemplate != null ? historyTemplate.getSmallScreenshotUri() : null);
            screenshotSource.setHistoryLargePortraitScreenshotUri(historyTemplate != null ? historyTemplate.getLargePortraitScreenshotUri() : null);
            screenshotSource.setHistoryLargeLandscapeScreenshotUri(historyTemplate != null ? historyTemplate.getLargeLandscapeScreenshotUri() : null);
            screenshotSource.setHistorySmallWallpaperScreenshotUri(historyTemplate != null ? historyTemplate.getSmallWallpaperScreenshotUri() : null);
            screenshotSource.setHistoryLargePortWallpaperScreenshotUri(historyTemplate != null ? historyTemplate.getLargePortWallpaperScreenshotUri() : null);
            screenshotSource.setHistoryLargeLandWallpaperScreenshotUri(historyTemplate != null ? historyTemplate.getLargeLandWallpaperScreenshotUri() : null);
            FashionGalleryHelper.INSTANCE.setCLOSE_SOURCE(2);
            TemplateApi companion2 = companion.getInstance(context2);
            this.L$0 = context2;
            this.L$1 = bundle6;
            this.label = 1;
            bundle = bundle6;
            applyHomePageTemplate = companion2.applyHomePageTemplate(str2, false, screenshotSource, j, z2, false, screenStatus, templateConfig, i2, this);
            if (applyHomePageTemplate == coroutine_suspended) {
                return coroutine_suspended;
            }
            context = context2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Bundle bundle7 = (Bundle) this.L$1;
            context = (Context) this.L$0;
            ResultKt.throwOnFailure(obj);
            bundle = bundle7;
            applyHomePageTemplate = obj;
        }
        boolean booleanValue = ((Boolean) applyHomePageTemplate).booleanValue();
        if (booleanValue && (crossListPreloader = EditorApplicationProxy.Companion.getCrossListPreloader()) != null) {
            Log.i("SettingsTemplatesProviderManager", "deleteHistoryTemplate: clear preloader");
            crossListPreloader.takeAllHistoryTemplates();
        }
        SharedPreferencesUtil.INSTANCE.setBoolean(context, "has_screenshot_for_external_template", true);
        SettingsEditorServiceManager.INSTANCE.updateCrossPager();
        Log.d("SettingsTemplatesProviderManager", "CALL_APPLY_HISTORY_TEMPLATE applyResult: " + booleanValue);
        bundle.putBoolean("resultApplyHistoryTemplate", booleanValue);
        SettingsTemplatesProviderManager.INSTANCE.setApplying(false);
        DeviceScreenshotHelper.INSTANCE.setFirstScreenshotFinished(false);
        return Unit.INSTANCE;
    }
}
