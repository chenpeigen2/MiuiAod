package com.miui.keyguard.editor.homepage.view;

import android.content.Context;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.miui.keyguard.editor.R;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CustomButtonView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CustomButtonView extends AppCompatTextView {
    public final float width;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomButtonView(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomButtonView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CustomButtonView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomButtonView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.width = getResources().getDimension(R.dimen.kg_main_item_container_width) - (2 * (((getResources().getDimension(R.dimen.kg_main_item_depth_video_icon_margin_end) + getResources().getDimension(R.dimen.kg_main_item_depth_video_icon_width)) + getResources().getDimension(R.dimen.kg_main_item_container_padding)) + getResources().getDimension(R.dimen.kg_main_item_custom_button_padding_horizontal)));
    }


    public final void resetTextSize() {
        TextPaint paint = getPaint();
        while (Layout.getDesiredWidth(getText().toString(), 0, getText().length(), paint) > this.width) {
            setTextSize(0, (float) (getTextSize() - 0.5d));
        }
    }
}
