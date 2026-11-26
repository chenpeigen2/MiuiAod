package com.miui.keyguard.editor.edit.style;

import android.view.View;
import kotlin.Metadata;

/* compiled from: ViewStyleEditor.kt */
@Metadata
/* loaded from: classes2.dex */
public interface PagerContentController {

    /* compiled from: ViewStyleEditor.kt */
    @Metadata
    public static final class DefaultImpls {
        public static View loadClockTemplateEditorContent(PagerContentController pagerContentController) {
            return null;
        }

        public static View loadSignatureEditorContent(PagerContentController pagerContentController) {
            return null;
        }
    }

    View loadClockTemplateEditorContent();

    View loadFontEditorContent();

    View loadSignatureEditorContent();
}
