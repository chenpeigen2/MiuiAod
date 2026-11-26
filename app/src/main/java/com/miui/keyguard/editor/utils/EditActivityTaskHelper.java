package com.miui.keyguard.editor.utils;

import android.content.Context;
import android.database.ContentObserver;
import android.provider.Settings;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.miui.keyguard.editor.EditorActivity;
import com.miui.keyguard.editor.utils.task.Task;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import miuix.autodensity.DensityConfigManager;

/* compiled from: EditActivityTaskHelper.kt */
@Metadata
/* loaded from: classes2.dex */
public final class EditActivityTaskHelper implements LifecycleEventObserver {
    public final WeakReference editorActivityWeak;
    public volatile boolean isCanRegisterObserver;
    public volatile boolean isRegisteredMiuiOpObserver;
    public final ContentObserver miuiOptimizationObserver;

    /* compiled from: EditActivityTaskHelper.kt */
    @Metadata
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public EditActivityTaskHelper(WeakReference editorActivityWeak) {
        Intrinsics.checkNotNullParameter(editorActivityWeak, "editorActivityWeak");
        this.editorActivityWeak = editorActivityWeak;
        this.isCanRegisterObserver = true;
        avoidAutoDensityCausingCrash(true);
        this.miuiOptimizationObserver = new ContentObserver(null) { // from class: com.miui.keyguard.editor.utils.EditActivityTaskHelper$miuiOptimizationObserver$1

            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                WeakReference weakReference;
                weakReference = EditActivityTaskHelper.this.editorActivityWeak;
                EditorActivity editorActivity = (EditorActivity) weakReference.get();
                if (editorActivity == null) {
                    return;
                }
                boolean z2 = Settings.Secure.getInt(editorActivity.getContentResolver(), "background_blur_enable", 0) == 1;
                Log.i("Keyguard-Editor-:EditActivityTaskHelper", "registerMiuiOptimizationObserver selfChange=" + z + " backgroundBlurEnable=" + EditorActivity.backgroundBlurEnable);
                if (!editorActivity.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED) && z2 != EditorActivity.backgroundBlurEnable) {
                    editorActivity.finish();
                } else {
                    EditorActivity.backgroundBlurEnable = z2;
                }
            }
        };
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        EditorActivity editorActivity = (EditorActivity) this.editorActivityWeak.get();
        if (editorActivity == null) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1) {
            registerMiuiOptimizationObserver(editorActivity);
        } else {
            if (i != 2) {
                return;
            }
            this.isCanRegisterObserver = false;
            unRegisterMiuiOptimizationObserver(editorActivity);
        }
    }

    public final void avoidAutoDensityCausingCrash(boolean z) {
        boolean z2;
        z2 = EditActivityTaskHelperKt.isAvoidAutoDensityCausingCrash;
        if (z2) {
            return;
        }
        if (!z) {
            EditActivityTaskHelperKt.isAvoidAutoDensityCausingCrash = avoidAutoDensityCausingCrash();
        } else {
            Task.submit(new Callable() { // from class: com.miui.keyguard.editor.utils.EditActivityTaskHelper$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Unit avoidAutoDensityCausingCrash$lambda$0;
                    avoidAutoDensityCausingCrash$lambda$0 = EditActivityTaskHelper.avoidAutoDensityCausingCrash$lambda$0(EditActivityTaskHelper.this);
                    return avoidAutoDensityCausingCrash$lambda$0;
                }
            });
        }
    }

    public static final Unit avoidAutoDensityCausingCrash$lambda$0(EditActivityTaskHelper editActivityTaskHelper) {
        boolean z = false;
        EditActivityTaskHelperKt.isAvoidAutoDensityCausingCrash = editActivityTaskHelper.avoidAutoDensityCausingCrash();
        z = EditActivityTaskHelperKt.isAvoidAutoDensityCausingCrash;
        if (z) {
            Log.i("Keyguard-Editor-:EditActivityTaskHelper", "avoidAutoDensityCausingCrash in worker thread");
        }
        return Unit.INSTANCE;
    }

    public final boolean avoidAutoDensityCausingCrash() {
        try {
            Field declaredField = DensityConfigManager.class.getDeclaredField("mAutoDensityEnable");
            declaredField.setAccessible(true);
            declaredField.setBoolean(DensityConfigManager.getInstance(), false);
            return true;
        } catch (Exception e) {
            Log.e("Keyguard-Editor-:EditActivityTaskHelper", "avoidAutoDensityCausingCrash error", e);
            return false;
        }
    }

    public final void registerMiuiOptimizationObserver(Context context) {
        BuildersKt.launch(EditorActivityViewModel.Companion.getCoroutineScope(context), Dispatchers.getIO(), null, new EditActivityTaskHelper$registerMiuiOptimizationObserver$1(this, context, null));
    }

    public final void unRegisterMiuiOptimizationObserver(Context context) {
        if (this.isRegisteredMiuiOpObserver) {
            context.getContentResolver().unregisterContentObserver(this.miuiOptimizationObserver);
        }
    }
}
