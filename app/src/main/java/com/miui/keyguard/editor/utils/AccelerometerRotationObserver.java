package com.miui.keyguard.editor.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccelerometerRotationObserver.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AccelerometerRotationObserver extends ContentObserver {
    public ContentResolver contentResolver;
    public final WeakReference contextWeak;
    public final Function1 onAccelerometerRotationChanged;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccelerometerRotationObserver(WeakReference contextWeak, Function1 onAccelerometerRotationChanged) {
        super(new Handler(Looper.getMainLooper()));
        Intrinsics.checkNotNullParameter(contextWeak, "contextWeak");
        Intrinsics.checkNotNullParameter(onAccelerometerRotationChanged, "onAccelerometerRotationChanged");
        this.contextWeak = contextWeak;
        this.onAccelerometerRotationChanged = onAccelerometerRotationChanged;
    }

    public final void register() {
        if (this.contentResolver != null) {
            return;
        }
        Context context = (Context) this.contextWeak.get();
        ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
        this.contentResolver = contentResolver;
        if (contentResolver != null) {
            contentResolver.registerContentObserver(Settings.System.getUriFor("accelerometer_rotation"), false, this);
        }
    }

    public final void unregister() {
        ContentResolver contentResolver = this.contentResolver;
        if (contentResolver == null) {
            return;
        }
        if (contentResolver != null) {
            contentResolver.unregisterContentObserver(this);
        }
        this.contentResolver = null;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        Context context = (Context) this.contextWeak.get();
        if (context != null) {
            this.onAccelerometerRotationChanged.invoke(Boolean.valueOf(DeviceUtil.INSTANCE.isScreenOrientationLocked(context)));
        }
    }
}
