package com.miui.keyguard.editor.edit.base;

import android.graphics.Point;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.edit.EditFragment;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CombineEditView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CombineEditParam {
    public final WeakReference editFragmentWeak;
    public Point screenSize;
    public CommonConfig templateConfig;
    public EditFragment.TemplateData templateData;
    public Long templateSource;
    public final CombineSpringTouchManager touchManager;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CombineEditParam)) {
            return false;
        }
        CombineEditParam combineEditParam = (CombineEditParam) obj;
        return Intrinsics.areEqual(this.editFragmentWeak, combineEditParam.editFragmentWeak) && Intrinsics.areEqual(this.touchManager, combineEditParam.touchManager) && Intrinsics.areEqual(this.screenSize, combineEditParam.screenSize) && Intrinsics.areEqual(this.templateConfig, combineEditParam.templateConfig) && Intrinsics.areEqual(this.templateData, combineEditParam.templateData) && Intrinsics.areEqual(this.templateSource, combineEditParam.templateSource);
    }

    public int hashCode() {
        int hashCode = ((((this.editFragmentWeak.hashCode() * 31) + this.touchManager.hashCode()) * 31) + this.screenSize.hashCode()) * 31;
        CommonConfig commonConfig = this.templateConfig;
        int hashCode2 = (hashCode + (commonConfig == null ? 0 : commonConfig.hashCode())) * 31;
        EditFragment.TemplateData templateData = this.templateData;
        int hashCode3 = (hashCode2 + (templateData == null ? 0 : templateData.hashCode())) * 31;
        Long l = this.templateSource;
        return hashCode3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "CombineEditParam(editFragmentWeak=" + this.editFragmentWeak + ", touchManager=" + this.touchManager + ", screenSize=" + this.screenSize + ", templateConfig=" + this.templateConfig + ", templateData=" + this.templateData + ", templateSource=" + this.templateSource + ")";
    }

    public CombineEditParam(WeakReference editFragmentWeak, CombineSpringTouchManager touchManager, Point screenSize, CommonConfig commonConfig, EditFragment.TemplateData templateData, Long l) {
        Intrinsics.checkNotNullParameter(editFragmentWeak, "editFragmentWeak");
        Intrinsics.checkNotNullParameter(touchManager, "touchManager");
        Intrinsics.checkNotNullParameter(screenSize, "screenSize");
        this.editFragmentWeak = editFragmentWeak;
        this.touchManager = touchManager;
        this.screenSize = screenSize;
        this.templateConfig = commonConfig;
        this.templateData = templateData;
        this.templateSource = l;
    }

    public /* synthetic */ CombineEditParam(WeakReference weakReference, CombineSpringTouchManager combineSpringTouchManager, Point point, CommonConfig commonConfig, EditFragment.TemplateData templateData, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(weakReference, combineSpringTouchManager, point, (i & 8) != 0 ? null : commonConfig, (i & 16) != 0 ? null : templateData, (i & 32) != 0 ? null : l);
    }

    public final WeakReference getEditFragmentWeak() {
        return this.editFragmentWeak;
    }

    public final Point getScreenSize() {
        return this.screenSize;
    }

    public final void setScreenSize(Point point) {
        Intrinsics.checkNotNullParameter(point, "<set-?>");
        this.screenSize = point;
    }

    public final CommonConfig getTemplateConfig() {
        return this.templateConfig;
    }

    public final void setTemplateConfig(CommonConfig commonConfig) {
        this.templateConfig = commonConfig;
    }

    public final EditFragment.TemplateData getTemplateData() {
        return this.templateData;
    }

    public final void setTemplateData(EditFragment.TemplateData templateData) {
        this.templateData = templateData;
    }

    public final Long getTemplateSource() {
        return this.templateSource;
    }

    public final void setTemplateSource(Long l) {
        this.templateSource = l;
    }
}
