package com.miui.keyguard.editor.view;

import com.miui.keyguard.editor.data.bean.DoodleInfo;
import com.miui.lockscreeninfo.model.SignatureInfo;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: FontFilterView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MiuiClockViewSafeHolder {
    public final DoodleInfo doodleInfo;
    public final WeakReference primaryClockView;
    public final SignatureInfo signatureInfo;
    public final String templateId;

    public MiuiClockViewSafeHolder(String str, WeakReference weakReference, DoodleInfo doodleInfo, SignatureInfo signatureInfo) {
        this.templateId = str;
        this.primaryClockView = weakReference;
        this.doodleInfo = doodleInfo;
        this.signatureInfo = signatureInfo;
    }

    public /* synthetic */ MiuiClockViewSafeHolder(String str, WeakReference weakReference, DoodleInfo doodleInfo, SignatureInfo signatureInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : weakReference, (i & 4) != 0 ? null : doodleInfo, (i & 8) != 0 ? null : signatureInfo);
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final WeakReference getPrimaryClockView() {
        return this.primaryClockView;
    }

    public final DoodleInfo getDoodleInfo() {
        return this.doodleInfo;
    }

    public final SignatureInfo getSignatureInfo() {
        return this.signatureInfo;
    }
}
