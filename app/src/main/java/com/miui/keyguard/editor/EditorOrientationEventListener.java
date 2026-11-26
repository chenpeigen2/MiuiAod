package com.miui.keyguard.editor;

import android.content.Context;
import android.view.OrientationEventListener;
import com.miui.keyguard.editor.utils.DeviceUtil;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class EditorOrientationEventListener {
    public final WeakReference editorActivityWeak;
    public OrientationEventListener orientationListener;

    public EditorOrientationEventListener(WeakReference editorActivityWeak) {
        Intrinsics.checkNotNullParameter(editorActivityWeak, "editorActivityWeak");
        this.editorActivityWeak = editorActivityWeak;
    }

    public final WeakReference getEditorActivityWeak() {
        return this.editorActivityWeak;
    }

    public final void registerListener() {
        OrientationEventListener orientationEventListener;
        final Context applicationContext;
        if (this.orientationListener == null) {
            EditorActivity editorActivity = (EditorActivity) this.editorActivityWeak.get();
            if (editorActivity == null || (applicationContext = editorActivity.getApplicationContext()) == null) {
                return;
            } else {
                this.orientationListener = new OrientationEventListener(applicationContext) { // from class: com.miui.keyguard.editor.EditorOrientationEventListener$registerListener$1
                    @Override // android.view.OrientationEventListener
                    public void onOrientationChanged(int i) {
                        EditorActivity editorActivity2;
                        EditorActivity editorActivity3 = (EditorActivity) EditorOrientationEventListener.this.getEditorActivityWeak().get();
                        if (editorActivity3 == null || editorActivity3.getOnConfigChanging() || (editorActivity2 = (EditorActivity) EditorOrientationEventListener.this.getEditorActivityWeak().get()) == null) {
                            return;
                        }
                        editorActivity2.onOrientationChange();
                    }
                };
            }
        }
        EditorActivity editorActivity2 = (EditorActivity) this.editorActivityWeak.get();
        if (editorActivity2 != null) {
            editorActivity2.setOrientation(DeviceUtil.INSTANCE.getScreenOrientation(editorActivity2));
        }
        OrientationEventListener orientationEventListener2 = this.orientationListener;
        if (orientationEventListener2 == null || orientationEventListener2 == null || !orientationEventListener2.canDetectOrientation() || (orientationEventListener = this.orientationListener) == null) {
            return;
        }
        orientationEventListener.enable();
    }

    public final void unregisterListener() {
        OrientationEventListener orientationEventListener = this.orientationListener;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.orientationListener = null;
    }
}
