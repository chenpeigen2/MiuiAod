package com.miui.keyguard.editor.edit.wallpaper;

import android.content.Context;
import com.miui.keyguard.editor.data.bean.WallpaperWhich;
import kotlin.Metadata;

/* compiled from: WallpaperController.kt */
@Metadata
/* loaded from: classes2.dex */
public interface IWallpaperController {
    void applySuperWallpaper(String str, Context context, boolean z);

    void applyVideoWallpaper(String str, Object obj, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i2, Boolean bool);

    String getVideoWallpaperOriginPath(WallpaperWhich wallpaperWhich);

    /* compiled from: WallpaperController.kt */
    @Metadata
    public static final class DefaultImpls {
        public static /* synthetic */ void applyVideoWallpaper$default(IWallpaperController iWallpaperController, String str, Object obj, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i2, Boolean bool, int i3, Object obj2) {
            boolean z6;
            IWallpaperController iWallpaperController2;
            String str2;
            Object obj3;
            int i4;
            boolean z7;
            boolean z8;
            int i5;
            Boolean bool2;
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyVideoWallpaper");
            }
            boolean z9 = (i3 & 32) != 0 ? true : z3;
            boolean z10 = (i3 & 64) != 0 ? false : z4;
            if ((i3 & 128) != 0) {
                z6 = false;
                str2 = str;
                obj3 = obj;
                i4 = i;
                z7 = z;
                z8 = z2;
                i5 = i2;
                bool2 = bool;
                iWallpaperController2 = iWallpaperController;
            } else {
                z6 = z5;
                iWallpaperController2 = iWallpaperController;
                str2 = str;
                obj3 = obj;
                i4 = i;
                z7 = z;
                z8 = z2;
                i5 = i2;
                bool2 = bool;
            }
            iWallpaperController2.applyVideoWallpaper(str2, obj3, i4, z7, z8, z9, z10, z6, i5, bool2);
        }

        public static /* synthetic */ void applySuperWallpaper$default(IWallpaperController iWallpaperController, String str, Context context, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applySuperWallpaper");
            }
            if ((i & 4) != 0) {
                z = false;
            }
            iWallpaperController.applySuperWallpaper(str, context, z);
        }

        public static /* synthetic */ String getVideoWallpaperOriginPath$default(IWallpaperController iWallpaperController, WallpaperWhich wallpaperWhich, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVideoWallpaperOriginPath");
            }
            if ((i & 1) != 0) {
                wallpaperWhich = WallpaperWhich.LockWhich.INSTANCE;
            }
            return iWallpaperController.getVideoWallpaperOriginPath(wallpaperWhich);
        }
    }
}
