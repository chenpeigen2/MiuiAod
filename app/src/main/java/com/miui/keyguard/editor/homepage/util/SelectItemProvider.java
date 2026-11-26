package com.miui.keyguard.editor.homepage.util;

import androidx.recyclerview.widget.RecyclerView;
import com.miui.keyguard.editor.homepage.bean.TemplateItemBean;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: TemplateApplyController.kt */
@Metadata
/* loaded from: classes2.dex */
public interface SelectItemProvider {
    TemplateItemBean getSelectedItem();

    RecyclerView.ViewHolder getSelectedViewHolder();

    Pair requireScreenshotPreview();
}
