package com.miui.keyguard.editor.settings;

import android.view.View;
import kotlin.Metadata;

/* compiled from: SettingsTemplateAdapterAndHoldImpl.kt */
@Metadata
/* loaded from: classes2.dex */
public interface ISettingsViewHolder {

    /* compiled from: SettingsTemplateAdapterAndHoldImpl.kt */
    @Metadata
    public static final class DefaultImpls {
        public static boolean isHomeDarkColor(ISettingsViewHolder iSettingsViewHolder) {
            return false;
        }

        public static boolean isLockDarkColor(ISettingsViewHolder iSettingsViewHolder) {
            return false;
        }
    }

    View getHomeTemplateView();

    View getLockTemplateView();

    View getSelfItemView();

    boolean isHomeDarkColor();

    boolean isLockDarkColor();
}
