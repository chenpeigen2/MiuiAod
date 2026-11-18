package com.miui.aod.gemini;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AodConfig.kt */
@Metadata
/* loaded from: classes.dex */
public final class PredeterminedFinitePossibleValue {

    @NotNull
    private final PredeterminedFiniteDetail predeterminedFinite;

    public static /* synthetic */ PredeterminedFinitePossibleValue copy$default(PredeterminedFinitePossibleValue predeterminedFinitePossibleValue, PredeterminedFiniteDetail predeterminedFiniteDetail, int i, Object obj) {
        if ((i & 1) != 0) {
            predeterminedFiniteDetail = predeterminedFinitePossibleValue.predeterminedFinite;
        }
        return predeterminedFinitePossibleValue.copy(predeterminedFiniteDetail);
    }

    @NotNull
    public final PredeterminedFiniteDetail component1() {
        return this.predeterminedFinite;
    }

    @NotNull
    public final PredeterminedFinitePossibleValue copy(@NotNull PredeterminedFiniteDetail predeterminedFinite) {
        Intrinsics.checkNotNullParameter(predeterminedFinite, "predeterminedFinite");
        return new PredeterminedFinitePossibleValue(predeterminedFinite);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PredeterminedFinitePossibleValue) && Intrinsics.areEqual(this.predeterminedFinite, ((PredeterminedFinitePossibleValue) obj).predeterminedFinite);
    }

    public int hashCode() {
        return this.predeterminedFinite.hashCode();
    }

    @NotNull
    public String toString() {
        return "PredeterminedFinitePossibleValue(predeterminedFinite=" + this.predeterminedFinite + ")";
    }

    public PredeterminedFinitePossibleValue(@NotNull PredeterminedFiniteDetail predeterminedFinite) {
        Intrinsics.checkNotNullParameter(predeterminedFinite, "predeterminedFinite");
        this.predeterminedFinite = predeterminedFinite;
    }

    @NotNull
    public final PredeterminedFiniteDetail getPredeterminedFinite() {
        return this.predeterminedFinite;
    }

    /* compiled from: AodConfig.kt */
    @Metadata
    public static final class PredeterminedFiniteDetail {

        @NotNull
        private final String valueType;

        @NotNull
        private final List<String> values;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PredeterminedFiniteDetail copy$default(PredeterminedFiniteDetail predeterminedFiniteDetail, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = predeterminedFiniteDetail.valueType;
            }
            if ((i & 2) != 0) {
                list = predeterminedFiniteDetail.values;
            }
            return predeterminedFiniteDetail.copy(str, list);
        }

        @NotNull
        public final String component1() {
            return this.valueType;
        }

        @NotNull
        public final List<String> component2() {
            return this.values;
        }

        @NotNull
        public final PredeterminedFiniteDetail copy(@NotNull String valueType, @NotNull List<String> values) {
            Intrinsics.checkNotNullParameter(valueType, "valueType");
            Intrinsics.checkNotNullParameter(values, "values");
            return new PredeterminedFiniteDetail(valueType, values);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PredeterminedFiniteDetail)) {
                return false;
            }
            PredeterminedFiniteDetail predeterminedFiniteDetail = (PredeterminedFiniteDetail) obj;
            return Intrinsics.areEqual(this.valueType, predeterminedFiniteDetail.valueType) && Intrinsics.areEqual(this.values, predeterminedFiniteDetail.values);
        }

        public int hashCode() {
            return (this.valueType.hashCode() * 31) + this.values.hashCode();
        }

        @NotNull
        public String toString() {
            return "PredeterminedFiniteDetail(valueType=" + this.valueType + ", values=" + this.values + ")";
        }

        public PredeterminedFiniteDetail(@NotNull String valueType, @NotNull List<String> values) {
            Intrinsics.checkNotNullParameter(valueType, "valueType");
            Intrinsics.checkNotNullParameter(values, "values");
            this.valueType = valueType;
            this.values = values;
        }

        public /* synthetic */ PredeterminedFiniteDetail(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "STRING" : str, list);
        }

        @NotNull
        public final String getValueType() {
            return this.valueType;
        }

        @NotNull
        public final List<String> getValues() {
            return this.values;
        }
    }
}
