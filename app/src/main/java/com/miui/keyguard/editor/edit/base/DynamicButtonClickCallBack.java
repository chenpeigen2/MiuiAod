package com.miui.keyguard.editor.edit.base;

import com.miui.keyguard.editor.utils.ClickUtil;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DynamicSwitchButton.kt */
@Metadata
/* loaded from: classes2.dex */
public class DynamicButtonClickCallBack {
    public final WeakReference templateViewWeak;

    public DynamicButtonClickCallBack(WeakReference templateViewWeak) {
        Intrinsics.checkNotNullParameter(templateViewWeak, "templateViewWeak");
        this.templateViewWeak = templateViewWeak;
    }

    public final WeakReference getTemplateViewWeak() {
        return this.templateViewWeak;
    }

    public void onClick(int i) {
        BaseTemplateView baseTemplateView = (BaseTemplateView) this.templateViewWeak.get();
        if (baseTemplateView != null) {
            baseTemplateView.updateVideoOrImageStatus(i);
        }
    }

    public final boolean allowToClickDynamicSwitchBtn() {
        BaseTemplateView baseTemplateView = (BaseTemplateView) this.templateViewWeak.get();
        return (baseTemplateView == null || baseTemplateView.getAllowToClickDynamicSwitchBtn()) && !ClickUtil.INSTANCE.isFastDoubleClick();
    }
}
