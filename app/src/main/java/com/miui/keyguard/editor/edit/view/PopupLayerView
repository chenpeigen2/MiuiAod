package com.miui.keyguard.editor.edit.view;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.homepage.util.ResourcesProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PopupLayerView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class PopupLayerView extends FrameLayout {
    public static final Companion Companion = new Companion(null);
    public static final List MUTABLE_HEIGHT_VIEW_IDS = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.signature_editor_container), Integer.valueOf(R.id.dual_color_selector_root_view), Integer.valueOf(R.id.single_color_selector_root_view)});
    public View anchorView;
    public PopupConfig config;
    public OnPopupListener popupListener;
    public View popupView;

    /* compiled from: PopupLayerView.kt */
    @Metadata
    public interface OnPopupListener {
    }

    /* compiled from: PopupLayerView.kt */
    @Metadata
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Gravity.values().length];
            try {
                iArr[Gravity.ABOVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Gravity.TOP_TO_TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Gravity.CENTER_WITH_ANCHOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Gravity.START_TO_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Gravity.END_TO_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Gravity.START_TO_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Gravity.END_TO_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopupLayerView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setBackground(null);
        setClipChildren(false);
    }

    public final void setPopupListener(@Nullable OnPopupListener onPopupListener) {
        this.popupListener = onPopupListener;
    }

    public static /* synthetic */ void updateLayout$default(PopupLayerView popupLayerView, PopupConfig popupConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            popupConfig = null;
        }
        popupLayerView.updateLayout(popupConfig);
    }

    public final void updateLayout(PopupConfig popupConfig) {
        View view = this.popupView;
        View view2 = this.anchorView;
        if (popupConfig == null) {
            popupConfig = this.config;
        }
        updateLayout(view, view2, popupConfig);
    }

    public final void updateLayout(View view, View view2, PopupConfig popupConfig) {
        if (view == null || popupConfig == null) {
            return;
        }
        this.popupView = view;
        this.anchorView = view2;
        this.config = popupConfig;
        int[] iArr = {view2 != null ? view2.getWidth() : 0, view2 != null ? view2.getHeight() : 0};
        int[] iArr2 = {view.getWidth(), view.getHeight()};
        int[] iArr3 = new int[2];
        if (view2 == null) {
            iArr3[0] = 0;
            iArr3[1] = getHeight();
        } else {
            view2.getLocationInWindow(iArr3);
        }
        int[] iArr4 = new int[2];
        getLocationOnScreen(iArr4);
        Integer fixedGap = popupConfig.getFixedGap();
        int intValue = fixedGap != null ? fixedGap.intValue() : getResources().getDimensionPixelOffset(R.dimen.kg_drawable_selector_popup_gap);
        int layoutTop = layoutTop(popupConfig, intValue, iArr4, iArr2, iArr, iArr3);
        int layoutLeft = layoutLeft(popupConfig, intValue, iArr4, iArr2, iArr, iArr3);
        ResourcesProvider resourcesProvider = ResourcesProvider.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i = resourcesProvider.provideRealSize(context).y;
        if (view.getHeight() + layoutTop + popupConfig.getBottomMargin() > i) {
            layoutTop = (i - popupConfig.getBottomMargin()) - view.getHeight();
        }
        view.layout(layoutLeft, layoutTop, view.getWidth() + layoutLeft, view.getHeight() + layoutTop);
        view.requestLayout();
    }

    public final int layoutTop(PopupConfig popupConfig, int i, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int i2;
        int verticalOffset = popupConfig.getVerticalOffset();
        int i3 = WhenMappings.$EnumSwitchMapping$0[popupConfig.getVerticalGravity().ordinal()];
        if (i3 == 1) {
            i2 = ((iArr4[1] - iArr[1]) - iArr2[1]) - i;
        } else if (i3 == 2) {
            i2 = iArr4[1];
        } else {
            i2 = (iArr4[1] - iArr[1]) + iArr3[1] + i;
        }
        return verticalOffset + i2;
    }

    public final int layoutLeft(PopupConfig popupConfig, int i, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[popupConfig.getHorizontalGravity().ordinal()];
        if (i2 == 3) {
            return (iArr4[0] - iArr[0]) + ((iArr3[0] - iArr2[0]) / 2);
        }
        if (i2 == 4) {
            return iArr4[0] - iArr[0];
        }
        if (i2 == 5) {
            return (iArr4[0] + iArr3[0]) - iArr2[0];
        }
        if (i2 == 6) {
            return iArr4[0] + popupConfig.getHorizontalOffset() + i + iArr3[0];
        }
        if (i2 == 7) {
            return ((iArr4[0] - iArr[0]) - iArr2[0]) - i;
        }
        return (getWidth() - iArr2[0]) / 2;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getRight() > 0 || childAt.getBottom() > 0) {
                if (childAt.getHeight() != childAt.getMeasuredHeight() && MUTABLE_HEIGHT_VIEW_IDS.contains(Integer.valueOf(childAt.getId()))) {
                    childAt.layout(childAt.getLeft(), childAt.getBottom() - childAt.getMeasuredHeight(), childAt.getRight(), childAt.getBottom());
                } else {
                    childAt.layout(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                }
            } else {
                childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
            }
        }
    }

    /* compiled from: PopupLayerView.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
