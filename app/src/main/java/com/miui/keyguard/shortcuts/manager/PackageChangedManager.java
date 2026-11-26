package com.miui.keyguard.shortcuts.manager;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.UserHandle;
import com.miui.keyguard.shortcuts.utils.LogUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: PackageChangedManager.kt */
@Metadata
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class PackageChangedManager {
    public static final Companion Companion = new Companion(null);
    public final Context context;
    public final List packageChangedCallbacks;
    public final PackageChangedReceiver packageChangedReceiver;

    /* compiled from: PackageChangedManager.kt */
    @Metadata
    public interface PackageChangedCallback {

        /* compiled from: PackageChangedManager.kt */
        @Metadata
        public static final class DefaultImpls {
        }

        void onPackageAdded(String str, List list);

        void onPackageDataCleared(String str);

        void onPackageRemoved(String str);

        void onPackageUpdate(String str, List list);
    }

    public PackageChangedManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.packageChangedReceiver = new PackageChangedReceiver();
        this.packageChangedCallbacks = new ArrayList();
        registerReceiver(context);
    }

    public final void release() {
        this.context.unregisterReceiver(this.packageChangedReceiver);
    }

    public final void addCallback(PackageChangedCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.packageChangedCallbacks.contains(callback)) {
            return;
        }
        this.packageChangedCallbacks.add(callback);
    }

    public final void removeCallback(PackageChangedCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.packageChangedCallbacks.remove(callback);
    }

    public final void registerReceiver(Context context) {
        PackageChangedReceiver packageChangedReceiver = this.packageChangedReceiver;
        UserHandle userHandle = UserHandle.CURRENT;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_DATA_CLEARED");
        intentFilter.addDataScheme("package");
        Unit unit = Unit.INSTANCE;
        context.registerReceiverAsUser(packageChangedReceiver, userHandle, intentFilter, null, null);
    }

    /* compiled from: PackageChangedManager.kt */
    @Metadata
    public final class PackageChangedReceiver extends BroadcastReceiver {
        public PackageChangedReceiver() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Uri data;
            String schemeSpecificPart;
            Uri data2;
            String schemeSpecificPart2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                switch (action.hashCode()) {
                    case -810471698:
                        if (action.equals("android.intent.action.PACKAGE_REPLACED") && (data = intent.getData()) != null && (schemeSpecificPart = data.getSchemeSpecificPart()) != null) {
                            PackageChangedManager.this.handlePackageAddedOrUpdated(context, schemeSpecificPart, true);
                            break;
                        }
                        break;
                    case 267468725:
                        if (action.equals("android.intent.action.PACKAGE_DATA_CLEARED")) {
                            PackageChangedManager.this.handlePackageDataCleared(intent);
                            break;
                        }
                        break;
                    case 525384130:
                        if (action.equals("android.intent.action.PACKAGE_REMOVED") && !PackageChangedManager.this.isReplacing(intent)) {
                            PackageChangedManager.this.handlePackageRemoved(intent);
                            break;
                        }
                        break;
                    case 1544582882:
                        if (action.equals("android.intent.action.PACKAGE_ADDED") && !PackageChangedManager.this.isReplacing(intent) && (data2 = intent.getData()) != null && (schemeSpecificPart2 = data2.getSchemeSpecificPart()) != null) {
                            PackageChangedManager.this.handlePackageAddedOrUpdated(context, schemeSpecificPart2, false);
                            break;
                        }
                        break;
                }
            }
        }
    }

    public final boolean isReplacing(Intent intent) {
        return intent.getBooleanExtra("android.intent.extra.REPLACING", false);
    }

    public final void handlePackageAddedOrUpdated(Context context, String str, boolean z) {
        BuildersKt.launch(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new PackageChangedManager$handlePackageAddedOrUpdated$1(z, str, context, this, null));
    }

    public final void handlePackageRemoved(Intent intent) {
        String schemeSpecificPart;
        Uri data = intent.getData();
        if (data == null || (schemeSpecificPart = data.getSchemeSpecificPart()) == null) {
            return;
        }
        LogUtils.INSTANCE.logD("PackageChangedManager", "uninstall success : " + schemeSpecificPart, null);
        Iterator it = this.packageChangedCallbacks.iterator();
        while (it.hasNext()) {
            ((PackageChangedCallback) it.next()).onPackageRemoved(schemeSpecificPart);
        }
    }

    public final void handlePackageDataCleared(Intent intent) {
        String schemeSpecificPart;
        Uri data = intent.getData();
        if (data == null || (schemeSpecificPart = data.getSchemeSpecificPart()) == null) {
            return;
        }
        LogUtils.INSTANCE.logD("PackageChangedManager", "clear data success : " + schemeSpecificPart, null);
        Iterator it = this.packageChangedCallbacks.iterator();
        while (it.hasNext()) {
            ((PackageChangedCallback) it.next()).onPackageDataCleared(schemeSpecificPart);
        }
    }

    /* compiled from: PackageChangedManager.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
