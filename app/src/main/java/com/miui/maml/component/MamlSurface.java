package com.miui.maml.component;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.service.wallpaper.WallpaperService;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import com.miui.maml.RendererController;
import com.miui.maml.ResourceLoader;
import com.miui.maml.ResourceManager;
import com.miui.maml.ScreenContext;
import com.miui.maml.ScreenElementRoot;
import com.miui.maml.data.Variables;
import com.miui.maml.util.AssetsResourceLoader;
import com.miui.maml.util.FolderResourceLoader;
import com.miui.maml.util.MamlLog;
import com.miui.maml.util.ZipResourceLoader;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class MamlSurface implements RendererController.IRenderable {
    public static final int MODE_ASSETS_FOLDER = 2;
    public static final int MODE_FOLDER = 3;
    public static final int MODE_ZIP = 1;
    private static final String TAG = "MamlSurface";
    private final ScreenElementRoot.OnExternCommandListener mCommandListener;
    private WallpaperService.Engine mEngine;
    private WeakReference<OnExternCommandListener> mExternCommandListener;
    private volatile boolean mFinished;
    private boolean mIsSuperWallpaper;
    private ScreenElementRoot mRoot;
    private SurfaceHolder mSurfaceHolder;
    private boolean mUseHardwareCanvas;

    public interface OnExternCommandListener {
        void onCommand(String str, Double d, String str2);
    }

    public SurfaceControl getParentSurfaceControl() {
        return null;
    }

    public MamlSurface(Context context, String str, int i, WallpaperService.Engine engine) {
        this(context, str, null, i, engine, false);
    }

    public MamlSurface(Context context, String str, int i, WallpaperService.Engine engine, boolean z) {
        this(context, str, null, i, engine, z);
    }

    public MamlSurface(Context context, String str, String str2, int i, WallpaperService.Engine engine, boolean z) {
        this(context, str, str2, i, engine, z, false);
    }

    public MamlSurface(Context context, String str, String str2, int i, WallpaperService.Engine engine, boolean z, boolean z2) {
        this.mUseHardwareCanvas = false;
        this.mCommandListener = new ScreenElementRoot.OnExternCommandListener() { // from class: com.miui.maml.component.MamlSurface.1
            @Override // com.miui.maml.ScreenElementRoot.OnExternCommandListener
            public void onCommand(String str3, Double d, String str4) {
                OnExternCommandListener onExternCommandListener;
                if (MamlSurface.this.mExternCommandListener == null || (onExternCommandListener = (OnExternCommandListener) MamlSurface.this.mExternCommandListener.get()) == null) {
                    return;
                }
                onExternCommandListener.onCommand(str3, d, str4);
            }
        };
        this.mUseHardwareCanvas = z2;
        load(context, getResourceLoader(context, str, str2, i), engine, z);
    }

    public MamlSurface(Context context, ResourceLoader resourceLoader, WallpaperService.Engine engine) {
        this(context, resourceLoader, engine, false);
    }

    public MamlSurface(Context context, ResourceLoader resourceLoader, WallpaperService.Engine engine, boolean z) {
        this.mUseHardwareCanvas = false;
        this.mCommandListener = new ScreenElementRoot.OnExternCommandListener() { // from class: com.miui.maml.component.MamlSurface.1
            @Override // com.miui.maml.ScreenElementRoot.OnExternCommandListener
            public void onCommand(String str3, Double d, String str4) {
                OnExternCommandListener onExternCommandListener;
                if (MamlSurface.this.mExternCommandListener == null || (onExternCommandListener = (OnExternCommandListener) MamlSurface.this.mExternCommandListener.get()) == null) {
                    return;
                }
                onExternCommandListener.onCommand(str3, d, str4);
            }
        };
        this.mUseHardwareCanvas = z;
        load(context, resourceLoader, engine, false);
    }

    public void onPause() {
        MamlLog.d(TAG, "onPause");
        ScreenElementRoot screenElementRoot = this.mRoot;
        if (screenElementRoot != null) {
            screenElementRoot.selfPause();
        }
    }

    public void onResume() {
        MamlLog.d(TAG, "onResume");
        ScreenElementRoot screenElementRoot = this.mRoot;
        if (screenElementRoot != null) {
            screenElementRoot.selfResume();
        }
    }

    public void onDestroy() {
        MamlLog.d(TAG, "onDestroy");
        finish();
    }

    public ScreenElementRoot getRoot() {
        return this.mRoot;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        ScreenElementRoot screenElementRoot = this.mRoot;
        if (screenElementRoot != null) {
            return screenElementRoot.onTouch(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030 A[Catch: all -> 0x0021, OutOfMemoryError -> 0x0023, Exception -> 0x0025, TRY_LEAVE, TryCatch #3 {Exception -> 0x0025, blocks: (B:8:0x000e, B:10:0x0014, B:13:0x0019, B:16:0x0030, B:27:0x0042, B:33:0x0027), top: B:7:0x000e, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042 A[Catch: all -> 0x0021, OutOfMemoryError -> 0x0023, Exception -> 0x0025, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0025, blocks: (B:8:0x000e, B:10:0x0014, B:13:0x0019, B:16:0x0030, B:27:0x0042, B:33:0x0027), top: B:7:0x000e, outer: #1 }] */
    @Override // com.miui.maml.RendererController.IRenderable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void doRender() {
        Canvas lockHardwareCanvas;
        Canvas canvas;
        ScreenElementRoot screenElementRoot = this.mRoot;
        if (screenElementRoot == null || this.mSurfaceHolder == null) {
            return;
        }
        try {
            try {
                try {
                    try {
                    } catch (Throwable th) {
                        if (0 != 0) {
                            try {
                                this.mSurfaceHolder.unlockCanvasAndPost(null);
                            } catch (Exception e) {
                                MamlLog.e(TAG, "unlockCanvasAndPost exception.", e);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    MamlLog.e(TAG, "render exception.", e2);
                    if (0 != 0) {
                        this.mSurfaceHolder.unlockCanvasAndPost(null);
                    }
                }
            } catch (OutOfMemoryError e3) {
                MamlLog.e(TAG, "render oom error.", e3);
                if (0 != 0) {
                    this.mSurfaceHolder.unlockCanvasAndPost(null);
                }
            }
        } catch (Exception e4) {
            MamlLog.e(TAG, "unlockCanvasAndPost exception.", e4);
        }
        if (!screenElementRoot.isUseHardwareCanvas() && !this.mUseHardwareCanvas) {
            lockHardwareCanvas = this.mSurfaceHolder.lockCanvas();
            canvas = lockHardwareCanvas;
            if (canvas == null) {
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                this.mRoot.render(canvas);
                this.mSurfaceHolder.unlockCanvasAndPost(canvas);
                this.mRoot.doneRender();
                return;
            }
            MamlLog.d(TAG, ":( fail to lock canvas.");
            if (canvas != null) {
                try {
                    this.mSurfaceHolder.unlockCanvasAndPost(canvas);
                    return;
                } catch (Exception e5) {
                    MamlLog.e(TAG, "unlockCanvasAndPost exception.", e5);
                    return;
                }
            }
            return;
        }
        lockHardwareCanvas = this.mSurfaceHolder.lockHardwareCanvas();
        canvas = lockHardwareCanvas;
        if (canvas == null) {
        }
    }

    public SurfaceHolder getSurfaceHolder() {
        return this.mSurfaceHolder;
    }

    public boolean isLoaded() {
        return this.mRoot != null;
    }

    public void setConfig(String str) {
        ScreenElementRoot screenElementRoot = this.mRoot;
        if (screenElementRoot != null) {
            screenElementRoot.setConfig(str);
        }
    }

    public void setAutoDarkenWallpaper(boolean z) {
        ScreenElementRoot screenElementRoot = this.mRoot;
        if (screenElementRoot != null) {
            screenElementRoot.setAutoDarkenWallpaper(true);
        }
    }

    public void requestUpdate() {
        ScreenElementRoot screenElementRoot = this.mRoot;
        if (screenElementRoot != null) {
            screenElementRoot.requestUpdate();
        }
    }

    public void setSaveConfigViaProvider(boolean z) {
        ScreenElementRoot screenElementRoot = this.mRoot;
        if (screenElementRoot != null) {
            screenElementRoot.setSaveConfigViaProvider(z);
        }
    }

    public void setSaveConfigOnlyInPause(boolean z) {
        ScreenElementRoot screenElementRoot = this.mRoot;
        if (screenElementRoot != null) {
            screenElementRoot.setSaveConfigViaProvider(z);
        }
    }

    public void doneRender() {
        ScreenElementRoot screenElementRoot = this.mRoot;
        if (screenElementRoot != null) {
            screenElementRoot.doneRender();
        }
    }

    public void sendCommand(String str) {
        ScreenElementRoot screenElementRoot = this.mRoot;
        if (screenElementRoot != null) {
            screenElementRoot.onCommand(str);
        }
    }

    public void setOnExternCommandListener(OnExternCommandListener onExternCommandListener) {
        this.mExternCommandListener = onExternCommandListener == null ? null : new WeakReference<>(onExternCommandListener);
    }

    public Variables getVariables() {
        ScreenElementRoot screenElementRoot = this.mRoot;
        if (screenElementRoot != null) {
            return screenElementRoot.getVariables();
        }
        return null;
    }

    public boolean isIsSuperWallpaper() {
        return this.mIsSuperWallpaper;
    }

    public void finalize() throws Throwable {
        finish();
        super.finalize();
    }

    private void load(Context context, ResourceLoader resourceLoader, WallpaperService.Engine engine, boolean z) {
        SurfaceHolder surfaceHolder;
        this.mSurfaceHolder = engine.getSurfaceHolder();
        this.mEngine = engine;
        this.mIsSuperWallpaper = z;
        if (resourceLoader != null) {
            ScreenElementRoot screenElementRoot = new ScreenElementRoot(new ScreenContext(context.getApplicationContext(), new ResourceManager(resourceLoader)));
            screenElementRoot.setMamlSurface(this);
            if (screenElementRoot.load()) {
                this.mRoot = screenElementRoot;
                screenElementRoot.setMamlSurfaceOnExternCommandListener(this.mCommandListener);
                this.mRoot.setRenderControllerRenderable(this);
                this.mRoot.attachToVsync();
                this.mRoot.selfInit();
                if (!this.mRoot.isTransparentSurface() || (surfaceHolder = this.mSurfaceHolder) == null) {
                    return;
                }
                surfaceHolder.setFormat(-2);
            }
        }
    }

    private ResourceLoader getResourceLoader(Context context, String str, String str2, int i) {
        if (i == 1) {
            return new ZipResourceLoader(str, str2);
        }
        if (i == 2) {
            return new AssetsResourceLoader(context, str);
        }
        if (i != 3) {
            return null;
        }
        return new FolderResourceLoader(str);
    }

    private void finish() {
        if (this.mFinished) {
            return;
        }
        this.mFinished = true;
        this.mEngine = null;
        ScreenElementRoot screenElementRoot = this.mRoot;
        if (screenElementRoot != null) {
            screenElementRoot.selfFinish();
            this.mRoot.detachFromVsync();
            this.mRoot.getVariables().reset();
            ResourceManager resourceManager = this.mRoot.getContext().mResourceManager;
            ResourceManager.clear();
            this.mRoot = null;
        }
    }
}
