package com.miui.keyguard.editor.data.bean;

import com.miui.miwallpaper.MiuiWallpaperManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: WallpaperWhich.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class WallpaperWhich {
    private final int which;

    public /* synthetic */ WallpaperWhich(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    /* compiled from: WallpaperWhich.kt */
    @Metadata
    public static final class AllWhich extends WallpaperWhich {

        @NotNull
        public static final AllWhich INSTANCE = new AllWhich();

        private AllWhich() {
            super(MiuiWallpaperManager.MI_WALLPAPER_WHICH_ALL, null);
        }
    }

    private WallpaperWhich(int i) {
        this.which = i;
    }

    public final int getWhich() {
        return this.which;
    }

    /* compiled from: WallpaperWhich.kt */
    @Metadata
    public static final class HomeWhich extends WallpaperWhich {

        @NotNull
        public static final HomeWhich INSTANCE = new HomeWhich();

        private HomeWhich() {
            super(1, null);
        }
    }

    /* compiled from: WallpaperWhich.kt */
    @Metadata
    public static final class LockWhich extends WallpaperWhich {

        @NotNull
        public static final LockWhich INSTANCE = new LockWhich();

        private LockWhich() {
            super(2, null);
        }
    }

    /* compiled from: WallpaperWhich.kt */
    @Metadata
    public static final class SmallHome extends WallpaperWhich {

        @NotNull
        public static final SmallHome INSTANCE = new SmallHome();

        private SmallHome() {
            super(4, null);
        }
    }

    /* compiled from: WallpaperWhich.kt */
    @Metadata
    public static final class SmallLock extends WallpaperWhich {

        @NotNull
        public static final SmallLock INSTANCE = new SmallLock();

        private SmallLock() {
            super(8, null);
        }
    }

    /* compiled from: WallpaperWhich.kt */
    @Metadata
    public static final class FoldHomeWhich extends WallpaperWhich {

        @NotNull
        public static final FoldHomeWhich INSTANCE = new FoldHomeWhich();

        private FoldHomeWhich() {
            super(5, null);
        }
    }

    /* compiled from: WallpaperWhich.kt */
    @Metadata
    public static final class FoldLockWhich extends WallpaperWhich {

        @NotNull
        public static final FoldLockWhich INSTANCE = new FoldLockWhich();

        private FoldLockWhich() {
            super(10, null);
        }
    }

    /* compiled from: WallpaperWhich.kt */
    @Metadata
    public static final class FlipAllWhich extends WallpaperWhich {

        @NotNull
        public static final FlipAllWhich INSTANCE = new FlipAllWhich();

        private FlipAllWhich() {
            super(3, null);
        }
    }
}
