package com.miui.keyguard.editor.utils;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.miui.keyguard.editor.EditorActivity;
import com.miui.keyguard.editor.EditorServiceManager;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.base.BaseFragment;
import com.miui.keyguard.editor.homepage.util.ResourcesProvider;
import com.miui.keyguard.editor.view.LockScreenTransformerLayer;
import com.miui.keyguard.editor.view.TransformerEventListener;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;

/* compiled from: MultiDeviceAdaptHelper.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class MultiDeviceAdaptHelper implements TransformerEventListener {
    public final String TAG;
    public final Context applicationContext;
    public View applyButton;
    public View buttonBar;
    public View cancelButton;
    public ComponentCallbacks componentCallback;
    public boolean configurationChangedOnAnimRunning;
    public Configuration currentConfiguration;
    public final EditorActivity editor;
    public final Resources resources;
    public AccelerometerRotationObserver rotationChangeObserver;
    public LockScreenTransformerLayer transformerLayer;

    public MultiDeviceAdaptHelper(EditorActivity editor) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.editor = editor;
        this.TAG = "Keyguard-Editor-MultiDeviceAdaptHelper";
        this.applicationContext = editor.getApplicationContext();
        this.resources = editor.getResources();
    }

    public final void attachButtonBar(View buttonBar, View cancelButton, View applyButton) {
        Intrinsics.checkNotNullParameter(buttonBar, "buttonBar");
        Intrinsics.checkNotNullParameter(cancelButton, "cancelButton");
        Intrinsics.checkNotNullParameter(applyButton, "applyButton");
        this.buttonBar = buttonBar;
        this.cancelButton = cancelButton;
        this.applyButton = applyButton;
    }

    public final void attachTransformerLayer(LockScreenTransformerLayer lockScreenTransformerLayer) {
        this.transformerLayer = lockScreenTransformerLayer;
        if (lockScreenTransformerLayer != null) {
            lockScreenTransformerLayer.addEventListener(this);
        }
    }

    public final void onActivityCreate() {
        this.currentConfiguration = new Configuration(this.resources.getConfiguration());
        initAccelerometerRotationObserver();
        initComponentCallbacks();
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        checkDeviceOrSetScreenRotatable$default(this, applicationContext, true, null, 4, null);
    }

    public final void initAccelerometerRotationObserver() {
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPhone() || deviceUtil.isJ18()) {
            return;
        }
        AccelerometerRotationObserver accelerometerRotationObserver = new AccelerometerRotationObserver(new WeakReference(this.editor.getApplicationContext()), new Function1() { // from class: com.miui.keyguard.editor.utils.MultiDeviceAdaptHelper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit initAccelerometerRotationObserver$lambda$0;
                initAccelerometerRotationObserver$lambda$0 = MultiDeviceAdaptHelper.initAccelerometerRotationObserver$lambda$0(MultiDeviceAdaptHelper.this, ((Boolean) obj).booleanValue());
                return initAccelerometerRotationObserver$lambda$0;
            }
        });
        this.rotationChangeObserver = accelerometerRotationObserver;
        accelerometerRotationObserver.register();
    }

    public static final Unit initAccelerometerRotationObserver$lambda$0(MultiDeviceAdaptHelper multiDeviceAdaptHelper, boolean z) {
        Log.i(multiDeviceAdaptHelper.TAG, "AccelerometerRotationObserver@onChange: isScreenOrientationLocked = " + z);
        Context applicationContext = multiDeviceAdaptHelper.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        multiDeviceAdaptHelper.checkDeviceOrSetScreenRotatable(applicationContext, z ^ true, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public final void initComponentCallbacks() {
        ensureComponentCallbacks();
        this.applicationContext.registerComponentCallbacks(this.componentCallback);
    }

    public final void ensureComponentCallbacks() {
        if (this.componentCallback != null) {
            return;
        }
        this.componentCallback = new ComponentCallbacks() { // from class: com.miui.keyguard.editor.utils.MultiDeviceAdaptHelper$ensureComponentCallbacks$1
            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration newConfig) {
                EditorActivity editorActivity;
                String str;
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                editorActivity = MultiDeviceAdaptHelper.this.editor;
                Lifecycle.State currentState = editorActivity.getLifecycle().getCurrentState();
                if (currentState.isAtLeast(Lifecycle.State.STARTED)) {
                    str = MultiDeviceAdaptHelper.this.TAG;
                    Log.w(str, "Component.ConfigurationChanged: is active, not dispatched! currentState = " + currentState);
                    return;
                }
                MultiDeviceAdaptHelper.this.onConfigurationChangedOnBackground(newConfig);
            }
        };
    }

    public final void onActivityDestroy() {
        Context context;
        AccelerometerRotationObserver accelerometerRotationObserver = this.rotationChangeObserver;
        if (accelerometerRotationObserver != null) {
            accelerometerRotationObserver.unregister();
        }
        ComponentCallbacks componentCallbacks = this.componentCallback;
        if (componentCallbacks == null || (context = this.applicationContext) == null) {
            return;
        }
        context.unregisterComponentCallbacks(componentCallbacks);
    }

    public final void onConfigurationChanged(Configuration newConfig) {
        MultiDeviceAdaptHelper multiDeviceAdaptHelper;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Configuration configuration = this.currentConfiguration;
        if (configuration == null) {
            Log.w(this.TAG, "onConfigurationChanged: currentConfiguration = null");
            return;
        }
        Intrinsics.checkNotNull(configuration);
        int updateFrom = configuration.updateFrom(newConfig);
        boolean z = (updateFrom & 128) != 0;
        boolean z2 = (updateFrom & 1024) != 0;
        Log.i(this.TAG, "onConfigurationChanged: orientationChanged = " + z + ", screenSizeChanged = " + z2 + ", newConfig = " + newConfig);
        if (z2) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            multiDeviceAdaptHelper = this;
            checkDeviceOrSetScreenRotatable$default(multiDeviceAdaptHelper, applicationContext, true, null, 4, null);
        } else {
            multiDeviceAdaptHelper = this;
        }
        if (z | z2) {
            ResourcesProvider.INSTANCE.clearDimenResources();
            multiDeviceAdaptHelper.dispatchFragmentConfigurationChanged(z, z2);
            multiDeviceAdaptHelper.onConfigurationChangedInternal(z, z2);
        }
        multiDeviceAdaptHelper.resetTopButtonBarDimens();
    }

    public final void onConfigurationChangedOnBackground(Configuration configuration) {
        Configuration configuration2 = this.currentConfiguration;
        if (configuration2 == null) {
            Log.w(this.TAG, "onConfigurationChangedOnBackground: currentConfiguration = null");
            return;
        }
        Intrinsics.checkNotNull(configuration2);
        int diff = configuration2.diff(configuration);
        boolean z = (diff & 128) != 0;
        boolean z2 = (diff & 1024) != 0;
        Log.i(this.TAG, "onConfigurationChangedOnBackground: newConfig = " + configuration + ", orientationChanged = " + z + ", screenSizeChanged = " + z2);
        if (z || z2) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            checkDeviceOrSetScreenRotatable$default(this, applicationContext, true, null, 4, null);
        }
    }

    public final void dispatchFragmentConfigurationChanged(boolean z, boolean z2) {
        List<Fragment> fragments = this.editor.getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof BaseFragment) {
                ((BaseFragment) fragment).onScreenConfigurationChanged(z, z2);
            }
        }
    }

    public final void resetTopButtonBarDimens() {
        int dimensionPixelSize = this.resources.getDimensionPixelSize(R.dimen.kg_top_button_bar_padding_horizontal);
        int dimensionPixelSize2 = this.resources.getDimensionPixelSize(R.dimen.kg_top_button_bar_padding_bottom);
        View view = this.buttonBar;
        if (view != null) {
            view.setPadding(dimensionPixelSize, 0, dimensionPixelSize, dimensionPixelSize2);
        }
        int dimensionPixelSize3 = this.resources.getDimensionPixelSize(R.dimen.kg_top_button_padding_horizontal);
        int dimensionPixelSize4 = this.resources.getDimensionPixelSize(R.dimen.kg_top_button_padding_vertical);
        float dimension = this.resources.getDimension(R.dimen.kg_top_button_text_size);
        View view2 = this.applyButton;
        if (view2 != null) {
            view2.setPadding(dimensionPixelSize3, dimensionPixelSize4, dimensionPixelSize3, dimensionPixelSize4);
        }
        View view3 = this.cancelButton;
        if (view3 != null) {
            view3.setPadding(dimensionPixelSize3, dimensionPixelSize4, dimensionPixelSize3, dimensionPixelSize4);
        }
        View view4 = this.applyButton;
        if (view4 instanceof Button) {
            ((Button) view4).setTextSize(0, dimension);
        }
        View view5 = this.cancelButton;
        if (view5 instanceof Button) {
            ((Button) view5).setTextSize(0, dimension);
        }
    }

    public final void onConfigurationChangedInternal(boolean z, boolean z2) {
        if (this.transformerLayer == null) {
            return;
        }
        Log.i(this.TAG, "onConfigurationChangedInternal -> orientationChanged: " + z + ", screenSizeChanged: " + z2);
        LockScreenTransformerLayer lockScreenTransformerLayer = this.transformerLayer;
        Intrinsics.checkNotNull(lockScreenTransformerLayer);
        boolean isEnterAnimationStarted = lockScreenTransformerLayer.isEnterAnimationStarted();
        LockScreenTransformerLayer lockScreenTransformerLayer2 = this.transformerLayer;
        Intrinsics.checkNotNull(lockScreenTransformerLayer2);
        boolean isExitAnimationStarted = lockScreenTransformerLayer2.isExitAnimationStarted();
        Log.i(this.TAG, "isEnterAnimationStarted: " + isEnterAnimationStarted + ", isExitAnimationStarted: " + isExitAnimationStarted);
        if (isEnterAnimationStarted) {
            processConfigurationChangedWhenEntering(z, z2);
        } else {
            if (isExitAnimationStarted) {
                return;
            }
            processConfigurationChangedWhenAnimationFinished();
        }
    }

    public final void processConfigurationChangedWhenEntering(boolean z, boolean z2) {
        LockScreenTransformerLayer lockScreenTransformerLayer = this.transformerLayer;
        Intrinsics.checkNotNull(lockScreenTransformerLayer);
        boolean isUnlockAnimationStarted = lockScreenTransformerLayer.isUnlockAnimationStarted();
        LockScreenTransformerLayer lockScreenTransformerLayer2 = this.transformerLayer;
        Intrinsics.checkNotNull(lockScreenTransformerLayer2);
        boolean isUnlockEnterAnimationStarted = lockScreenTransformerLayer2.isUnlockEnterAnimationStarted();
        LockScreenTransformerLayer lockScreenTransformerLayer3 = this.transformerLayer;
        Intrinsics.checkNotNull(lockScreenTransformerLayer3);
        boolean isLockedEnterAnimationStarted = lockScreenTransformerLayer3.isLockedEnterAnimationStarted();
        Log.i(this.TAG, "isUnlockAnimationStarted: " + isUnlockAnimationStarted + ", isUnlockEnterAnimationStarted: " + isUnlockEnterAnimationStarted + ", isLockedEnterAnimationStarted: " + isLockedEnterAnimationStarted);
        if (isUnlockAnimationStarted || isLockedEnterAnimationStarted) {
            processConfigurationChangedWhenAnimationRunning(z, z2);
            return;
        }
        if (isUnlockEnterAnimationStarted) {
            LockScreenTransformerLayer lockScreenTransformerLayer4 = this.transformerLayer;
            if (lockScreenTransformerLayer4 != null) {
                lockScreenTransformerLayer4.onScreenConfigurationChanged(false);
            }
            LockScreenTransformerLayer lockScreenTransformerLayer5 = this.transformerLayer;
            if (lockScreenTransformerLayer5 != null) {
                lockScreenTransformerLayer5.reStartTransformerAnimation();
                return;
            }
            return;
        }
        Log.i(this.TAG, "unlock finished, stage in lock page.");
        LockScreenTransformerLayer lockScreenTransformerLayer6 = this.transformerLayer;
        if (lockScreenTransformerLayer6 != null) {
            lockScreenTransformerLayer6.onScreenConfigurationChanged(true);
        }
        if (DeviceUtil.INSTANCE.isFold()) {
            BuildersKt.launch(EditorActivityViewModel.Companion.getCoroutineScope(this.editor), null, null, new MultiDeviceAdaptHelper$processConfigurationChangedWhenEntering$1(this, null));
        }
    }

    public final void processConfigurationChangedWhenAnimationRunning(boolean z, boolean z2) {
        Log.i(this.TAG, "animation is running.");
        if (z2 || z) {
            this.configurationChangedOnAnimRunning = true;
        }
    }

    public final void processConfigurationChangedWhenAnimationFinished() {
        Log.i(this.TAG, "animation finished.");
        EditorServiceManager.Companion companion = EditorServiceManager.Companion;
        if (companion.getInstance().getCurrentState() == EditorServiceManager.EditorState.SHOWBOUNCER || companion.getInstance().getCurrentState() == EditorServiceManager.EditorState.READY) {
            LockScreenTransformerLayer lockScreenTransformerLayer = this.transformerLayer;
            if (lockScreenTransformerLayer != null) {
                lockScreenTransformerLayer.onScreenConfigurationChanged(true);
                return;
            }
            return;
        }
        LockScreenTransformerLayer lockScreenTransformerLayer2 = this.transformerLayer;
        if (lockScreenTransformerLayer2 != null) {
            lockScreenTransformerLayer2.onScreenConfigurationChanged(false);
        }
    }

    @Override // com.miui.keyguard.editor.view.TransformerEventListener
    public void onTransformerBegin(int i) {
        Log.i(this.TAG, "onTransformerBegin -> transformerType: " + i);
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        checkDeviceOrSetScreenRotatable$default(this, applicationContext, false, null, 4, null);
    }

    @Override // com.miui.keyguard.editor.view.TransformerEventListener
    public void onTransformerFinished(int i, boolean z) {
        Log.i(this.TAG, "onTransformerFinished -> transformerType: " + i);
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        checkDeviceOrSetScreenRotatable$default(this, applicationContext, true, null, 4, null);
        tryResetLayerDimensAfterAnimFinished(i);
    }

    public final void tryResetLayerDimensAfterAnimFinished(int i) {
        if ((i == 2 || i == 1 || i == 3) && this.configurationChangedOnAnimRunning) {
            boolean z = i == 2;
            this.configurationChangedOnAnimRunning = false;
            LockScreenTransformerLayer lockScreenTransformerLayer = this.transformerLayer;
            if (lockScreenTransformerLayer != null) {
                lockScreenTransformerLayer.onScreenConfigurationChanged(z);
            }
        }
    }

    public static /* synthetic */ void checkDeviceOrSetScreenRotatable$default(MultiDeviceAdaptHelper multiDeviceAdaptHelper, Context context, boolean z, Boolean bool, int i, Object obj) {
        if ((i & 4) != 0) {
            bool = null;
        }
        multiDeviceAdaptHelper.checkDeviceOrSetScreenRotatable(context, z, bool);
    }

    public final void checkDeviceOrSetScreenRotatable(Context context, boolean z, Boolean bool) {
        if (this.editor.isFinishing() || this.editor.isDestroyed()) {
            Log.w(this.TAG, "checkDeviceOrSetScreenRotatable failed: editor activity is destroyed.");
            return;
        }
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isPhone() || deviceUtil.isJ18() || (deviceUtil.isFold() && !deviceUtil.isLargeDisplay(context))) {
            this.editor.setRequestedOrientation(1);
            return;
        }
        if (bool != null ? bool.booleanValue() : deviceUtil.isScreenOrientationLocked(context)) {
            Log.i(this.TAG, "checkDeviceOrSetScreenRotatable ignored: isScreenOrientationLocked = true");
            this.editor.setRequestedOrientation(14);
        } else {
            this.editor.setRequestedOrientation(z ? 4 : 14);
        }
    }
}
