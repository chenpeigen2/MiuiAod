package com.miui.keyguard.editor.homepage.view.viewpager;

import kotlin.Metadata;

/* compiled from: ScrollHelper.kt */
@Metadata
/* loaded from: classes2.dex */
public interface ScrollCallback {

    /* compiled from: ScrollHelper.kt */
    @Metadata
    public static final class DefaultImpls {
        public static void onFling(ScrollCallback scrollCallback, int i, int i2) {
        }

        public static void onPageScrollStateChanged(ScrollCallback scrollCallback, int i) {
        }

        public static void onPageScrolled(ScrollCallback scrollCallback, int i, int i2, int i3) {
        }

        public static void onPageSelectChanged(ScrollCallback scrollCallback, int i) {
        }
    }

    void onFling(int i, int i2);

    void onPageScrollStateChanged(int i);

    void onPageScrolled(int i, int i2, int i3);

    void onPageSelectChanged(int i);
}
