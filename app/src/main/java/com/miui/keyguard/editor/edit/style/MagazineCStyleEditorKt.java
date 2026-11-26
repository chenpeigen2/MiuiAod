package com.miui.keyguard.editor.edit.style;

import com.miui.keyguard.editor.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* compiled from: MagazineCStyleEditor.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MagazineCStyleEditorKt {
    public static final List MAGAZINE_C_STYLE_LIST = CollectionsKt.listOf((Object[]) new Integer[]{7, 6, 8, 5, 9});
    public static final List MAGAZINE_C_STYLE_NAMES;

    static {
        int i = R.string.kg_magazine_c_clock_type_extra_bold;
        MAGAZINE_C_STYLE_NAMES = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i), Integer.valueOf(R.string.kg_magazine_c_clock_type_bold_stroke_combinatio), Integer.valueOf(R.string.kg_magazine_c_clock_type_stroke), Integer.valueOf(R.string.kg_magazine_c_clock_type_three_lines_bold), Integer.valueOf(i)});
    }
}
