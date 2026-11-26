package com.miui.keyguard.editor;

import android.os.Bundle;
import android.util.Log;
import kotlin.Metadata;

/* compiled from: EditorActivityForSettings.kt */
@Metadata
/* loaded from: classes2.dex */
public final class EditorActivityForSettings extends EditorActivity {
    @Override // com.miui.keyguard.editor.EditorActivity
    public int getTheme(boolean z) {
        Log.d("EditorActivityForSettings", "getTheme: isNight=" + z);
        return z ? R.style.KgEditorActivityForSettingsThemeNight : R.style.KgEditorActivityForSettingsThemeLight;
    }

    @Override // com.miui.keyguard.editor.EditorActivity, miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        finishEditorTask();
    }
}
