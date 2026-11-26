package com.miui.keyguard.editor.edit.base;

import android.content.Context;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import com.miui.keyguard.editor.edit.wallpaper.IWallpaperLayer;
import com.miui.keyguard.editor.utils.KeyguardEditorMiSightUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseTemplateView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class BaseTemplateView$startForcePlayerWithNormalVideo$2$1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ boolean $isStartPlayer;
    public final /* synthetic */ View $it;
    public final /* synthetic */ String $resourcePath;
    public final /* synthetic */ String $tag;
    public final /* synthetic */ BaseTemplateView this$0;

    public BaseTemplateView$startForcePlayerWithNormalVideo$2$1(View view, BaseTemplateView baseTemplateView, String str, boolean z, String str2) {
        this.$it = view;
        this.this$0 = baseTemplateView;
        this.$resourcePath = str;
        this.$isStartPlayer = z;
        this.$tag = str2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Log.d("Keyguard-Editor-BaseTemplateView", "startForcePlayerWithNormalVideo: " + view + " layout change");
        this.$it.removeOnLayoutChangeListener(this);
        final BaseTemplateView baseTemplateView = this.this$0;
        final String str = this.$resourcePath;
        final boolean z = this.$isStartPlayer;
        final String str2 = this.$tag;
        baseTemplateView.post(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$startForcePlayerWithNormalVideo$2$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BaseTemplateView$startForcePlayerWithNormalVideo$2$1.onLayoutChange$lambda$1(baseTemplateView, BaseTemplateView$startForcePlayerWithNormalVideo$2$1.this, str, z, str2);
            }
        });
    }

    public static final void onLayoutChange$lambda$1(BaseTemplateView baseTemplateView, BaseTemplateView$startForcePlayerWithNormalVideo$2$1 baseTemplateView$startForcePlayerWithNormalVideo$2$1, String str, boolean z, String str2) {
        Surface videoSurface;
        FirstFrameCallBack firstFrameCallBack;
        IWallpaperLayer wallpaperLayer = baseTemplateView.getWallpaperLayer();
        if (wallpaperLayer == null || (videoSurface = wallpaperLayer.getVideoSurface()) == null) {
            Log.e("Keyguard-Editor-BaseTemplateView", "startForcePlayerWithNormalVideo: normal wallpaper=" + baseTemplateView.getWallpaperLayer());
            try {
                KeyguardEditorMiSightUtil.INSTANCE.reportWallpaperNotDisplayed("BaseTemplateView.startForcePlayerWithNormalVideo_surface_null", null);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        FastPlayerManager fastPlayerManager = baseTemplateView.getFastPlayerManager();
        Context context = baseTemplateView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Intrinsics.checkNotNull(str);
        firstFrameCallBack = baseTemplateView.normalVideoFirstFrame;
        fastPlayerManager.startNormalVideo(context, videoSurface, str, firstFrameCallBack, z, str2);
    }
}
