package com.miui.keyguard.editor;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.miui.keyguardeditor.IMiuiKeyguardEditorCallback;
import com.miui.keyguardeditor.IMiuiKeyguardEditorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: KeyguardEditorService.kt */
@Metadata
/* loaded from: classes2.dex */
public final class KeyguardEditorService extends Service {
    public final String TAG = "KeyguardEditorService";
    public final IMiuiKeyguardEditorService.Stub mBinder = new IMiuiKeyguardEditorService.Stub() { // from class: com.miui.keyguard.editor.KeyguardEditorService$mBinder$1
        @Override // com.miui.keyguardeditor.IMiuiKeyguardEditorService
        public void registerCallback(IMiuiKeyguardEditorCallback callback) {
            String str;
            Intrinsics.checkNotNullParameter(callback, "callback");
            str = KeyguardEditorService.this.TAG;
            Log.d(str, "registerCallback");
            EditorServiceManager.Companion.getInstance().setIMiuiKeyguardEditorCallback(callback);
        }

        @Override // com.miui.keyguardeditor.IMiuiKeyguardEditorService
        public void unregisterCallback() {
            String str;
            str = KeyguardEditorService.this.TAG;
            Log.d(str, "unregisterCallback");
            EditorServiceManager.Companion.getInstance().setIMiuiKeyguardEditorCallback(null);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
         */
        @Override // com.miui.keyguardeditor.IMiuiKeyguardEditorService
        public void sendCommand(String action, Bundle bundle) {
            String str;
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            str = KeyguardEditorService.this.TAG;
            Log.d(str, "editor service action " + action);
            switch (action.hashCode()) {
                case -1440369352:
                    if (action.equals("action_start_transformer_animation")) {
                        EditorServiceManager.Companion.getInstance().onReceivedStartTransformerAnimation(bundle.getBoolean("isUnlock"), bundle.getLong("startTouchTime"), bundle.getLong("startAnimTime"));
                        break;
                    }
                    break;
                case -1146553965:
                    if (action.equals("action_keyguard_unlocked")) {
                        EditorServiceManager.Companion.getInstance().onReceiveKeyguardUnlocked();
                        break;
                    }
                    break;
                case -257625501:
                    if (action.equals("action_start_exit_transformer_animation")) {
                        EditorServiceManager.Companion.getInstance().onReceivedStartExitTransformerAnimation();
                        break;
                    }
                    break;
                case 207574099:
                    if (action.equals("action_exit_without_unlock")) {
                        EditorServiceManager.Companion.getInstance().onReceiveExitWithoutUnLockCommand();
                        break;
                    }
                    break;
                case 788205648:
                    if (action.equals("action_finish_editor")) {
                        EditorServiceManager.Companion.getInstance().onReceiveFinishCommand();
                        break;
                    }
                    break;
                case 1209939624:
                    if (action.equals("action_hide_loading")) {
                        EditorServiceManager.Companion.getInstance().onReceiveHideLoadingCommand();
                        break;
                    }
                    break;
            }
        }
    };

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.d(this.TAG, "onCreate");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Log.d(this.TAG, "onDestroy");
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Log.d(this.TAG, "onBind");
        return this.mBinder;
    }
}
