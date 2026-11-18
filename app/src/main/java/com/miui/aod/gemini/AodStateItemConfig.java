package com.miui.aod.gemini;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AodConfig.kt */
@Metadata
/* loaded from: classes.dex */
public final class AodStateItemConfig {
    private final boolean enabled;

    @NotNull
    private final String hintText;

    @NotNull
    private final String screenKey;

    @NotNull
    private final String settingKey;

    public static /* synthetic */ AodStateItemConfig copy$default(AodStateItemConfig aodStateItemConfig, boolean z, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = aodStateItemConfig.enabled;
        }
        if ((i & 2) != 0) {
            str = aodStateItemConfig.settingKey;
        }
        if ((i & 4) != 0) {
            str2 = aodStateItemConfig.screenKey;
        }
        if ((i & 8) != 0) {
            str3 = aodStateItemConfig.hintText;
        }
        return aodStateItemConfig.copy(z, str, str2, str3);
    }

    public final boolean component1() {
        return this.enabled;
    }

    @NotNull
    public final String component2() {
        return this.settingKey;
    }

    @NotNull
    public final String component3() {
        return this.screenKey;
    }

    @NotNull
    public final String component4() {
        return this.hintText;
    }

    @NotNull
    public final AodStateItemConfig copy(boolean z, @NotNull String settingKey, @NotNull String screenKey, @NotNull String hintText) {
        Intrinsics.checkNotNullParameter(settingKey, "settingKey");
        Intrinsics.checkNotNullParameter(screenKey, "screenKey");
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        return new AodStateItemConfig(z, settingKey, screenKey, hintText);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AodStateItemConfig)) {
            return false;
        }
        AodStateItemConfig aodStateItemConfig = (AodStateItemConfig) obj;
        return this.enabled == aodStateItemConfig.enabled && Intrinsics.areEqual(this.settingKey, aodStateItemConfig.settingKey) && Intrinsics.areEqual(this.screenKey, aodStateItemConfig.screenKey) && Intrinsics.areEqual(this.hintText, aodStateItemConfig.hintText);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.enabled) * 31) + this.settingKey.hashCode()) * 31) + this.screenKey.hashCode()) * 31) + this.hintText.hashCode();
    }

    @NotNull
    public String toString() {
        return "AodStateItemConfig(enabled=" + this.enabled + ", settingKey=" + this.settingKey + ", screenKey=" + this.screenKey + ", hintText=" + this.hintText + ")";
    }

    public AodStateItemConfig(boolean z, @NotNull String settingKey, @NotNull String screenKey, @NotNull String hintText) {
        Intrinsics.checkNotNullParameter(settingKey, "settingKey");
        Intrinsics.checkNotNullParameter(screenKey, "screenKey");
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        this.enabled = z;
        this.settingKey = settingKey;
        this.screenKey = screenKey;
        this.hintText = hintText;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final String getSettingKey() {
        return this.settingKey;
    }

    @NotNull
    public final String getScreenKey() {
        return this.screenKey;
    }

    public /* synthetic */ AodStateItemConfig(boolean z, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, str2, (i & 8) != 0 ? "" : str3);
    }

    @NotNull
    public final String getHintText() {
        return this.hintText;
    }
}
