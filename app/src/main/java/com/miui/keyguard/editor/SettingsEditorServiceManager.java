package com.miui.keyguard.editor;

import android.util.Log;
import com.miui.keyguard.editor.homepage.MainFragment;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsEditorServiceManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SettingsEditorServiceManager {
    public static final SettingsEditorServiceManager INSTANCE = new SettingsEditorServiceManager();
    public static final String TAG = "SettingsKeyguardEditorServiceManager";
    public static WeakReference activityReference;

    public final void setActivity(EditorActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference weakReference = activityReference;
        if (weakReference == null) {
            activityReference = new WeakReference(activity);
            return;
        }
        Log.d(TAG, "already have activity=" + (weakReference != null ? (EditorActivity) weakReference.get() : null));
        activityReference = new WeakReference(activity);
    }

    public final void updateCrossPager() {
        EditorActivity editorActivity;
        MainFragment mainFragment;
        WeakReference weakReference = activityReference;
        if (weakReference == null || (editorActivity = (EditorActivity) weakReference.get()) == null || (mainFragment = editorActivity.getMainFragment()) == null) {
            return;
        }
        mainFragment.reloadAllData();
    }
}
