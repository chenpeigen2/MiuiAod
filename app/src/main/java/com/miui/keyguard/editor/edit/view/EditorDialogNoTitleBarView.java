package com.miui.keyguard.editor.edit.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: EditorDialogNoTitleBarView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class EditorDialogNoTitleBarView extends LinearLayout {
    public final Drawable cancelIcon;
    public final ImageView mCloseView;
    public FrameLayout mTitleFrameLayout;
    public final TextView mTitleTextView;
    public OnCloseDialogListener onCloseDialogListener;
    public final int titleColor;

    /* compiled from: EditorDialogNoTitleBarView.kt */
    @Metadata
    public interface OnCloseDialogListener {
        void closeDialog();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public EditorDialogNoTitleBarView(@NotNull Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ EditorDialogNoTitleBarView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditorDialogNoTitleBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.WallpaperFilterView, R.attr.wallpaperFilterViewStyle, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(R.styleable.WallpaperFilterView_wallpaperHeadCancelIcon);
        if (drawable == null) {
            drawable = getResources().getDrawable(R.drawable.miuix_action_icon_cancel_light);
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        }
        this.cancelIcon = drawable;
        int color = obtainStyledAttributes.getColor(R.styleable.WallpaperFilterView_wallpaperHeadTitleColor, -16777216);
        this.titleColor = color;
        obtainStyledAttributes.recycle();
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        Resources resources = imageView.getResources();
        int i = R.dimen.kg_editor_container_padding;
        layoutParams.leftMargin = resources.getDimensionPixelSize(i);
        layoutParams.rightMargin = imageView.getResources().getDimensionPixelSize(i);
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        layoutParams.gravity = deviceUtil.isRtl(context) ? 21 : 19;
        imageView.setLayoutParams(layoutParams);
        imageView.setBackground(drawable);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.miui.keyguard.editor.edit.view.EditorDialogNoTitleBarView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditorDialogNoTitleBarView.mTitleFrameLayout$lambda$5$lambda$2$lambda$1(EditorDialogNoTitleBarView.this, view);
            }
        });
        imageView.setVisibility(0);
        imageView.setContentDescription(imageView.getResources().getString(R.string.kg_exit));
        this.mCloseView = imageView;
        TextView textView = new TextView(context);
        textView.setText("Title");
        textView.setGravity(17);
        textView.setTextColor(color);
        textView.setTextSize(2, 20.0f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        textView.setLayoutParams(layoutParams2);
        textView.setTypeface(Typeface.create(textView.getResources().getString(R.string.kg_font_mi_sans_normal), 1));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        this.mTitleTextView = textView;
        frameLayout.addView(imageView);
        frameLayout.addView(textView);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen.kg_editor_container_title_high));
        layoutParams3.topMargin = (deviceUtil.isPad() || deviceUtil.isFoldLargeScreen(context)) ? getResources().getDimensionPixelSize(R.dimen.kg_editor_margin_top) : 0;
        layoutParams3.bottomMargin = 0;
        frameLayout.setLayoutParams(layoutParams3);
        this.mTitleFrameLayout = frameLayout;
        setOrientation(1);
        addView(this.mTitleFrameLayout);
    }

    public static final void mTitleFrameLayout$lambda$5$lambda$2$lambda$1(EditorDialogNoTitleBarView editorDialogNoTitleBarView, View view) {
        OnCloseDialogListener onCloseDialogListener = editorDialogNoTitleBarView.onCloseDialogListener;
        if (onCloseDialogListener != null) {
            onCloseDialogListener.closeDialog();
        }
    }

    public final void sendAccessibilityEvent() {
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (!deviceUtil.isPad()) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!deviceUtil.isFoldLargeScreen(context)) {
                return;
            }
        }
        EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        BuildersKt.launch(companion.getCoroutineScope(context2), Dispatchers.getMain(), null, new EditorDialogNoTitleBarView$sendAccessibilityEvent$1(this, null));
    }

    public final void setTitle(@NotNull String mName) {
        Intrinsics.checkNotNullParameter(mName, "mName");
        this.mTitleTextView.setText(mName);
    }

    public final void setTitleVisible(boolean z) {
        if (z) {
            this.mTitleTextView.setVisibility(0);
            this.mCloseView.setVisibility(0);
        } else {
            this.mTitleTextView.setVisibility(8);
            this.mCloseView.setVisibility(8);
            this.mTitleFrameLayout.setVisibility(8);
        }
    }

    public final void setOnCloseDialogListener(@NotNull OnCloseDialogListener onCloseDialogListener) {
        Intrinsics.checkNotNullParameter(onCloseDialogListener, "onCloseDialogListener");
        this.onCloseDialogListener = onCloseDialogListener;
    }

    public final void onDestroy() {
        this.onCloseDialogListener = null;
    }
}
