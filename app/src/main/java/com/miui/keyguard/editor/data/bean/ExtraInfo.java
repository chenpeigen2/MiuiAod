package com.miui.keyguard.editor.data.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TemplateConfig.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ExtraInfo {

    @Nullable
    private Integer loopType;

    @Nullable
    private String originLivePhotoImagePath;

    /* JADX WARN: Multi-variable type inference failed */
    public ExtraInfo() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ ExtraInfo copy$default(ExtraInfo extraInfo, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = extraInfo.originLivePhotoImagePath;
        }
        if ((i & 2) != 0) {
            num = extraInfo.loopType;
        }
        return extraInfo.copy(str, num);
    }

    @Nullable
    public final String component1() {
        return this.originLivePhotoImagePath;
    }

    @Nullable
    public final Integer component2() {
        return this.loopType;
    }

    @NotNull
    public final ExtraInfo copy(@Nullable String str, @Nullable Integer num) {
        return new ExtraInfo(str, num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtraInfo)) {
            return false;
        }
        ExtraInfo extraInfo = (ExtraInfo) obj;
        return Intrinsics.areEqual(this.originLivePhotoImagePath, extraInfo.originLivePhotoImagePath) && Intrinsics.areEqual(this.loopType, extraInfo.loopType);
    }

    public int hashCode() {
        String str = this.originLivePhotoImagePath;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.loopType;
        return hashCode + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExtraInfo(originLivePhotoImagePath=" + this.originLivePhotoImagePath + ", loopType=" + this.loopType + ")";
    }

    public ExtraInfo(@Nullable String str, @Nullable Integer num) {
        this.originLivePhotoImagePath = str;
        this.loopType = num;
    }

    public /* synthetic */ ExtraInfo(String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num);
    }

    @Nullable
    public final String getOriginLivePhotoImagePath() {
        return this.originLivePhotoImagePath;
    }

    public final void setOriginLivePhotoImagePath(@Nullable String str) {
        this.originLivePhotoImagePath = str;
    }

    @Nullable
    public final Integer getLoopType() {
        return this.loopType;
    }

    public final void setLoopType(@Nullable Integer num) {
        this.loopType = num;
    }
}
