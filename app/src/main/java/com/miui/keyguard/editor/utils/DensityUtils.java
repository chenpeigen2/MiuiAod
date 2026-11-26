/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.util.DisplayMetrics
 *  kotlin.Metadata
 */
package com.miui.keyguard.editor.utils;

import android.util.DisplayMetrics;
import com.miui.keyguard.editor.EditorApplicationProxy;
import kotlin.Metadata;

@Metadata
public final class DensityUtils {
    public static final DensityUtils INSTANCE = new DensityUtils();
    public static DisplayMetrics mDisplayMetrics;

    public static final int dp2Px(int n) {
        DisplayMetrics displayMetrics = INSTANCE.getDefaultDisplayMetrics();
        int n2 = n;
        if (displayMetrics != null) {
            n2 = (int)((double)(displayMetrics.density * (float)n) + 0.5);
        }
        return n2;
    }

    public final DisplayMetrics getDefaultDisplayMetrics() {
        if (mDisplayMetrics == null) {
            mDisplayMetrics = EditorApplicationProxy.Companion.getApplication().getResources().getDisplayMetrics();
        }
        return mDisplayMetrics;
    }
}

