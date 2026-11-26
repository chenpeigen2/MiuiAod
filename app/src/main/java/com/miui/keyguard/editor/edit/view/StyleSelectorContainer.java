package com.miui.keyguard.editor.edit.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.utils.BlendColorInfo;
import com.miui.keyguard.editor.utils.BlendMode;
import com.miui.keyguard.editor.utils.ViewUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: StyleSelectorContainer.kt */
@Metadata
/* loaded from: classes2.dex */
public class StyleSelectorContainer extends LinearLayout {
    public static final void _init_$lambda$0(View view) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleSelectorContainer(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleSelectorContainer(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.StyleSelectorContainer);
        boolean z = obtainStyledAttributes.getBoolean(R.styleable.StyleSelectorContainer_fixedPaddingVetical, true);
        boolean z2 = obtainStyledAttributes.getBoolean(R.styleable.StyleSelectorContainer_smallCorner, false);
        obtainStyledAttributes.recycle();
        setFixPaddingVertical(z);
        setDecorateBackground(z2);
        setOnClickListener(new View.OnClickListener() { // from class: com.miui.keyguard.editor.edit.view.StyleSelectorContainer$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StyleSelectorContainer._init_$lambda$0(view);
            }
        });
    }

    public final void setFixPaddingVertical(boolean z) {
        if (z) {
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.kg_editor_container_padding);
            setPadding(0, dimensionPixelOffset, 0, dimensionPixelOffset);
        }
    }

    public final void setDecorateBackground(boolean z) {
        int i;
        ViewUtil viewUtil = ViewUtil.INSTANCE;
        Resources resources = getResources();
        if (z) {
            i = R.dimen.kg_style_selector_corner_radius_small;
        } else {
            i = R.dimen.kg_style_selector_corner_radius_large;
        }
        viewUtil.decorateBackground(this, resources.getDimension(i), new BlendColorInfo[]{new BlendColorInfo(viewUtil.getColor(this, R.color.kg_popup_blend_color1), BlendMode.LINEAR_LIGHT), new BlendColorInfo(viewUtil.getColor(this, R.color.kg_popup_blend_color2), BlendMode.LAB)}, 0, true, TextStyleCategoryInfo.MAX_TEXTSIZE);
    }
}
