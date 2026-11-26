package com.miui.keyguard.editor.edit.clock;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClassicSelectorBean.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ClassicSelectorBean {
    public static final int CLASSIC_SELECTOR_BEAN_TYPE_NORMAL = 0;
    public final int beanType;
    public final ClassicDataType dateType;
    public int flag;
    public final int labelResId;
    public final int style;
    public static final Companion Companion = new Companion(null);
    public static final int CLASSIC_SELECTOR_BEAN_TYPE_LABEL = 1;
    public static final int CLASSIC_SELECTOR_BEAN_TYPE_ALL = 2;

    public ClassicSelectorBean(int i, int i2, ClassicDataType dateType, int i3) {
        Intrinsics.checkNotNullParameter(dateType, "dateType");
        this.labelResId = i;
        this.style = i2;
        this.dateType = dateType;
        this.beanType = i3;
    }

    public final int getLabelResId() {
        return this.labelResId;
    }

    public final int getStyle() {
        return this.style;
    }

    public final ClassicDataType getDateType() {
        return this.dateType;
    }

    public /* synthetic */ ClassicSelectorBean(int i, int i2, ClassicDataType classicDataType, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, classicDataType, (i4 & 8) != 0 ? CLASSIC_SELECTOR_BEAN_TYPE_NORMAL : i3);
    }

    public final int getBeanType() {
        return this.beanType;
    }

    /* compiled from: ClassicSelectorBean.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final int getCLASSIC_SELECTOR_BEAN_TYPE_NORMAL() {
            return ClassicSelectorBean.CLASSIC_SELECTOR_BEAN_TYPE_NORMAL;
        }

        public final int getCLASSIC_SELECTOR_BEAN_TYPE_LABEL() {
            return ClassicSelectorBean.CLASSIC_SELECTOR_BEAN_TYPE_LABEL;
        }

        public final int getCLASSIC_SELECTOR_BEAN_TYPE_ALL() {
            return ClassicSelectorBean.CLASSIC_SELECTOR_BEAN_TYPE_ALL;
        }
    }

    public final boolean supportGlobal() {
        return (this.flag & 1) == 0;
    }

    public final void updateFlags(boolean z, int i) {
        int i2;
        if (z) {
            i2 = this.flag | i;
        } else {
            i2 = this.flag & (~i);
        }
        this.flag = i2;
    }
}
