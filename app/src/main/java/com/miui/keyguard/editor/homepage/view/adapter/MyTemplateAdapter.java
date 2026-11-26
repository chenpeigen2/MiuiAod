package com.miui.keyguard.editor.homepage.view.adapter;

import com.miui.keyguard.editor.homepage.bean.TemplateItemBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: AdapterAndHolderImpl.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MyTemplateAdapter extends TemplateAdapter {
    @Override // com.miui.keyguard.editor.homepage.view.adapter.TemplateAdapter
    public boolean isPreset() {
        return false;
    }

    public MyTemplateAdapter(boolean z) {
        super(z);
    }

    public /* synthetic */ MyTemplateAdapter(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }

    public final TemplateItemBean removeAt(int i) {
        if (i < 0 || i >= getMData().size()) {
            return null;
        }
        return (TemplateItemBean) getMData().remove(i);
    }
}
