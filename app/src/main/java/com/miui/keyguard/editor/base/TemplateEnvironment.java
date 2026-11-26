package com.miui.keyguard.editor.base;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: TemplateEnvironment.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class TemplateEnvironment {
    public final int flag;

    public /* synthetic */ TemplateEnvironment(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    /* compiled from: TemplateEnvironment.kt */
    @Metadata
    public static final class MainFragmentEnvironment extends TemplateEnvironment {
        public static final MainFragmentEnvironment INSTANCE = new MainFragmentEnvironment();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MainFragmentEnvironment);
        }

        public int hashCode() {
            return -1229150206;
        }

        public String toString() {
            return "MainFragmentEnvironment";
        }

        public MainFragmentEnvironment() {
            super(1, null);
        }
    }

    public TemplateEnvironment(int i) {
        this.flag = i;
    }

    /* compiled from: TemplateEnvironment.kt */
    @Metadata
    public static final class EditFragmentEnvironment extends TemplateEnvironment {
        public static final EditFragmentEnvironment INSTANCE = new EditFragmentEnvironment();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof EditFragmentEnvironment);
        }

        public int hashCode() {
            return 1720456209;
        }

        public String toString() {
            return "EditFragmentEnvironment";
        }

        public EditFragmentEnvironment() {
            super(2, null);
        }
    }
}
