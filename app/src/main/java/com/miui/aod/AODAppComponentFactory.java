package com.miui.aod;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Intent;
import androidx.core.app.AppComponentFactory;
import androidx.fragment.app.FragmentActivity;
import com.miui.aod.common.BaseBroadcastReceiver;

/* loaded from: classes.dex */
public class AODAppComponentFactory extends AppComponentFactory {
    @Override // androidx.core.app.AppComponentFactory
    public Activity instantiateActivityCompat(ClassLoader classLoader, String str, Intent intent) {
        Activity instantiateActivityCompat = super.instantiateActivityCompat(classLoader, str, intent);
        if (!str.contains("Edit") && !"com.miui.aod:tinykeyguardeditor".equals(Application.getProcessName()) && (instantiateActivityCompat instanceof FragmentActivity)) {
            ((FragmentActivity) instantiateActivityCompat).getLifecycle().addObserver(LifeCycleObserver.INSTANCE);
        }
        return instantiateActivityCompat;
    }

    @Override // androidx.core.app.AppComponentFactory
    public BroadcastReceiver instantiateReceiverCompat(ClassLoader classLoader, String str, Intent intent) {
        BroadcastReceiver instantiateReceiverCompat = super.instantiateReceiverCompat(classLoader, str, intent);
        if (instantiateReceiverCompat instanceof BaseBroadcastReceiver) {
            ((BaseBroadcastReceiver) instantiateReceiverCompat).getLifecycle().addObserver(LifeCycleObserver.INSTANCE);
        }
        return instantiateReceiverCompat;
    }
}
