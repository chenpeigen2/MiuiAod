package com.miui.keyguard.editor.edit.base;

import android.graphics.Matrix;
import android.util.Log;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import com.miui.keyguard.editor.data.bean.WallpaperInfo;
import com.miui.keyguard.editor.edit.wallpaper.WallpaperChangedListener;
import kotlin.Metadata;

/* compiled from: BaseTemplateView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class BaseTemplateView$wallpaperChangedListener$1 implements WallpaperChangedListener {
    public final /* synthetic */ BaseTemplateView this$0;

    public BaseTemplateView$wallpaperChangedListener$1(BaseTemplateView baseTemplateView) {
        this.this$0 = baseTemplateView;
    }

    @Override // com.miui.keyguard.editor.edit.wallpaper.WallpaperChangedListener
    public void onChanged(Matrix matrix) {
        TemplateConfig lockscreenInfo;
        WallpaperInfo wallpaperInfo;
        BaseTemplateView baseTemplateView = this.this$0;
        CommonConfig templateConfig = baseTemplateView.getTemplateConfig();
        final Matrix obtainGlassMatrix = baseTemplateView.obtainGlassMatrix(matrix, (templateConfig == null || (lockscreenInfo = templateConfig.getLockscreenInfo()) == null || (wallpaperInfo = lockscreenInfo.getWallpaperInfo()) == null) ? 0 : wallpaperInfo.getMagicType());
        WallpaperInfo wallpaperInfo2 = this.this$0.getWallpaperInfo();
        Log.d("Keyguard-Editor-BaseTemplateView", "matrix is " + matrix + ",new matrix is " + obtainGlassMatrix + " " + (wallpaperInfo2 != null ? wallpaperInfo2.getInfoType() : null));
        if (obtainGlassMatrix != null) {
            final BaseTemplateView baseTemplateView2 = this.this$0;
            baseTemplateView2.post(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.BaseTemplateView$wallpaperChangedListener$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BaseTemplateView$wallpaperChangedListener$1.onChanged$lambda$1$lambda$0(baseTemplateView2, obtainGlassMatrix);
                }
            });
        }
    }

    public static final void onChanged$lambda$1$lambda$0(BaseTemplateView baseTemplateView, Matrix matrix) {
        FollowSystemListener followSystemListener;
        followSystemListener = baseTemplateView.followSystemListener;
        if (followSystemListener != null) {
            followSystemListener.trigger(1, matrix);
        }
    }
}
