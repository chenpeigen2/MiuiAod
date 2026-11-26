package com.miui.keyguard.editor.settings.data;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.data.bean.DoodleInfo;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.data.template.CurrentTemplateApi;
import com.miui.keyguard.editor.data.template.TemplateApi;
import com.miui.keyguard.editor.homepage.bean.TemplateItemBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: CurrentTemplateDataSource.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CurrentTemplateDataSource {
    public static final Companion Companion = new Companion(null);
    public static boolean applyingMaml;
    public final Context context;
    public CurrentTemplateApi currentTemplateApi;
    public boolean isCurrentConfigChanged;
    public CommonConfig lastConfig;

    public CurrentTemplateDataSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.currentTemplateApi = new CurrentTemplateApi(context);
        this.isCurrentConfigChanged = true;
    }

    public final Flow getCurrentTemplateFlow() {
        return FlowKt.flowOn(FlowKt.onEmpty(catchFlow(FlowKt.flow(new CurrentTemplateDataSource$getCurrentTemplateFlow$1(this, null)), new CurrentTemplateDataSource$getCurrentTemplateFlow$2(null)), new CurrentTemplateDataSource$getCurrentTemplateFlow$3(null)), Dispatchers.getIO());
    }

    public final TemplateItemBean getCurrentTemplate() {
        WallpaperInfo wallpaperInfo;
        Log.i("CurrentTemplateDataSource", "currentTemplateTask start applyingMaml=" + applyingMaml);
        long uptimeMillis = SystemClock.uptimeMillis();
        TemplateApi companion = TemplateApi.Companion.getInstance(this.context);
        if ((!companion.isLockSetPkgSupportDepth() || !companion.isHomeSetPkgSupportDepth()) && !applyingMaml) {
            refreshCurrentTemplateByProvider();
        }
        CommonConfig requireCurrentTemplate$default = this.currentTemplateApi.requireCurrentTemplate("wallpaper_for_screenshot");
        if (requireCurrentTemplate$default == null) {
            return null;
        }
        Log.i("CurrentTemplateDataSource", "currentTemplateTask completed, duration =" + (SystemClock.uptimeMillis() - uptimeMillis) + ", currentTemplate = " + requireCurrentTemplate$default);
        boolean isConfigDiff = Companion.isConfigDiff(requireCurrentTemplate$default, this.lastConfig);
        this.isCurrentConfigChanged = isConfigDiff;
        Log.d("CurrentTemplateDataSource", "isConfigDiff: changed=" + isConfigDiff);
        this.lastConfig = requireCurrentTemplate$default;
        WallpaperInfo wallpaperInfo2 = requireCurrentTemplate$default.getLockscreenInfo().getWallpaperInfo();
        Bitmap currentWallpaper = wallpaperInfo2 != null ? wallpaperInfo2.getCurrentWallpaper() : null;
        WallpaperInfo wallpaperInfo3 = requireCurrentTemplate$default.getHomeInfo().getWallpaperInfo();
        boolean sameAs = currentWallpaper != null ? currentWallpaper.sameAs(wallpaperInfo3 != null ? wallpaperInfo3.getCurrentWallpaper() : null) : false;
        Log.i("CurrentTemplateDataSource", "currentTemplateTask completed, lockBitmap and homeBitmap is same: " + sameAs);
        if (sameAs && (wallpaperInfo = requireCurrentTemplate$default.getHomeInfo().getWallpaperInfo()) != null) {
            wallpaperInfo.setCurrentWallpaper(currentWallpaper);
        }
        return new TemplateItemBean(1, 0, Integer.valueOf(R.string.kg_template_title_mine_collocation), null, null, null, requireCurrentTemplate$default, null, null, false, false, false, false, 8112, null);
    }

    public final void refreshCurrentTemplateByProvider() {
        try {
            Log.i("CurrentTemplateDataSource", "refreshCurrentTemplateByProvider");
            this.context.getContentResolver().call(Uri.parse("content://miui.keyguard.editor.templatefileprovider"), "callRefreshCurrentTemplate", (String) null, (Bundle) null);
        } catch (Exception e) {
            Log.e("CurrentTemplateDataSource", "refreshCurrentTemplateByProvider failed: " + e);
        }
    }

    public final boolean isCurrentConfigChanged() {
        return this.isCurrentConfigChanged;
    }

    /* compiled from: CurrentTemplateDataSource.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final boolean getApplyingMaml() {
            return CurrentTemplateDataSource.applyingMaml;
        }

        public final boolean isConfigDiff(CommonConfig commonConfig, CommonConfig commonConfig2) {
            boolean z;
            TemplateConfig lockscreenInfo;
            TemplateConfig lockscreenInfo2;
            TemplateConfig lockscreenInfo3;
            if (commonConfig2 != null) {
                TemplateConfig lockscreenInfo4 = commonConfig2.getLockscreenInfo();
                DoodleInfo doodleInfo = null;
                if (Intrinsics.areEqual(lockscreenInfo4 != null ? lockscreenInfo4.getClockInfo() : null, (commonConfig == null || (lockscreenInfo3 = commonConfig.getLockscreenInfo()) == null) ? null : lockscreenInfo3.getClockInfo())) {
                    TemplateConfig lockscreenInfo5 = commonConfig2.getLockscreenInfo();
                    if (Intrinsics.areEqual(lockscreenInfo5 != null ? lockscreenInfo5.getSignatureInfo() : null, (commonConfig == null || (lockscreenInfo2 = commonConfig.getLockscreenInfo()) == null) ? null : lockscreenInfo2.getSignatureInfo())) {
                        TemplateConfig lockscreenInfo6 = commonConfig2.getLockscreenInfo();
                        DoodleInfo doodle = lockscreenInfo6 != null ? lockscreenInfo6.getDoodle() : null;
                        if (commonConfig != null && (lockscreenInfo = commonConfig.getLockscreenInfo()) != null) {
                            doodleInfo = lockscreenInfo.getDoodle();
                        }
                        if (Intrinsics.areEqual(doodle, doodleInfo)) {
                            z = false;
                            Log.d("CurrentTemplateDataSource", "isConfigDiff: changed=" + z);
                            return z;
                        }
                    }
                }
            }
            z = true;
            Log.d("CurrentTemplateDataSource", "isConfigDiff: changed=" + z);
            return z;
        }
    }
    private static kotlinx.coroutines.flow.Flow catchFlow(kotlinx.coroutines.flow.Flow flow, kotlin.jvm.functions.Function3 action) {
        try {
            java.lang.reflect.Method m = FlowKt.class.getMethod("catch", kotlinx.coroutines.flow.Flow.class, kotlin.jvm.functions.Function3.class);
            return (kotlinx.coroutines.flow.Flow) m.invoke(null, flow, action);
        } catch (Exception e) { throw new RuntimeException(e); }
    }
}
