package com.miui.keyguard.editor.edit.wallpaper;

import android.view.MotionEvent;
import kotlin.Metadata;

/* compiled from: CombinedWallpaperView.kt */
@Metadata
/* loaded from: classes2.dex */
public interface ObserverGestureListener extends ObserverClickListener {
    void onObserveTouchEvent(MotionEvent motionEvent);
}
