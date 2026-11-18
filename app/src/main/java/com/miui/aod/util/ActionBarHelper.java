package com.miui.aod.util;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.AppCompatActivity;

/* compiled from: ActionBarHelper.kt */
@Metadata
/* loaded from: classes.dex */
public final class ActionBarHelper {
    public static final ActionBarHelper INSTANCE = new ActionBarHelper();

    public static final void setupOverlayActionBar(AppCompatActivity activity, View scrollableView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scrollableView, "scrollableView");
        ActionBar appCompatActionBar = activity.getAppCompatActionBar();
        if (appCompatActionBar != null) {
            appCompatActionBar.setDisplayHomeAsUpEnabled(true);
            appCompatActionBar.setMaskColor(-16777216);
        }
        activity.registerCoordinateScrollView(scrollableView);
    }

    public static final void setupOverlayActionBarForPad(AppCompatActivity activity, View scrollableView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scrollableView, "scrollableView");
        ActionBar appCompatActionBar = activity.getAppCompatActionBar();
        if (appCompatActionBar != null) {
            appCompatActionBar.setDisplayHomeAsUpEnabled(true);
        }
        activity.registerCoordinateScrollView(scrollableView);
    }

    public static final void setupOverlayActionBarForFragment(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ActionBar appCompatActionBar = activity.getAppCompatActionBar();
        if (appCompatActionBar != null) {
            appCompatActionBar.setMaskColor(-16777216);
        }
    }
}
