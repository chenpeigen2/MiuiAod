package com.miui.keyguard.editor.edit.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.viewpager2.widget.ViewPager2;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.EditorActivity;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.base.ActivityUIAdapter;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.TalkBackUtil;
import com.miui.keyguard.editor.utils.ViewStylerKt;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import miuix.core.util.MaterialConfig;
import miuix.core.util.MiShadowUtils;
import miuix.miuixbasewidget.widget.FilterSortView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: EditorDialogTitleView.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class EditorDialogTitleView extends LinearLayout {
    public static final Companion Companion = new Companion(null);
    public static Boolean sLastKnownLightTheme;
    public final Drawable cancelIcon;
    public final ImageView closeView;
    public ViewPager2 contentViewPager;
    public int curSelectIndex;
    public final View headerView;
    public FrameLayout mTitleFrameLayout;
    public WeakReference onCloseDialogListener;
    public ViewPager2.OnPageChangeCallback pageChangeCallback;
    public final FilterSortView slidingTitle;
    public FilterSortView.TabView[] tabViewList;

    /* compiled from: EditorDialogTitleView.kt */
    @Metadata
    public interface OnCloseDialogListener {
        void closeDialog();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public EditorDialogTitleView(@NotNull Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ EditorDialogTitleView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditorDialogTitleView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tabViewList = new FilterSortView.TabView[]{null, null};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.WallpaperFilterView, R.attr.wallpaperFilterViewStyle, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(R.styleable.WallpaperFilterView_wallpaperHeadCancelIcon);
        if (drawable == null) {
            drawable = getResources().getDrawable(R.drawable.miuix_action_icon_cancel_light);
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        }
        this.cancelIcon = drawable;
        obtainStyledAttributes.recycle();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(R.id.kg_editor_dialog_title_container);
        View inflate = LayoutInflater.from(context).inflate(R.layout.kg_editor_dialog_header, (ViewGroup) frameLayout, false);
        this.headerView = inflate;
        ImageView imageView = (ImageView) inflate.findViewById(R.id.cancel_icon);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.miui.keyguard.editor.edit.view.EditorDialogTitleView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditorDialogTitleView.mTitleFrameLayout$lambda$3$lambda$1$lambda$0(EditorDialogTitleView.this, view);
            }
        });
        TalkBackUtil talkBackUtil = TalkBackUtil.INSTANCE;
        Object systemService = context.getSystemService("accessibility");
        imageView.setFocusableInTouchMode(talkBackUtil.isTalkBackEnabled(systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null));
        this.closeView = imageView;
        FilterSortView filterSortView = (FilterSortView) inflate.findViewById(R.id.sliding_title);
        this.slidingTitle = filterSortView;
        if (!ViewStylerKt.canUseBlur(context)) {
            MiShadowUtils.setShadowConfig(filterSortView, new MaterialConfig.ShadowConfig(1493172224, TextStyleCategoryInfo.MAX_TEXTSIZE, frameLayout.getResources().getDimension(R.dimen.kg_filter_sort_view_shadow_offset_y), frameLayout.getResources().getDimension(R.dimen.kg_filter_sort_view_shadow_radius), 0.5f));
            frameLayout.post(new Runnable() { // from class: com.miui.keyguard.editor.edit.view.EditorDialogTitleView$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    EditorDialogTitleView.mTitleFrameLayout$lambda$3$lambda$2(EditorDialogTitleView.this);
                }
            });
        }
        if (ActivityUIAdapter.Companion.isLightTheme(context)) {
            imageView.setImageDrawable(frameLayout.getResources().getDrawable(R.drawable.miuix_action_icon_cancel_light));
        } else {
            imageView.setImageDrawable(frameLayout.getResources().getDrawable(R.drawable.miuix_action_icon_cancel_dark));
        }
        frameLayout.addView(inflate);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        layoutParams.topMargin = (deviceUtil.isPad() || deviceUtil.isFoldLargeScreen(context)) ? getResources().getDimensionPixelSize(R.dimen.kg_editor_dialog_header_margin_top) : 0;
        frameLayout.setLayoutParams(layoutParams);
        this.mTitleFrameLayout = frameLayout;
        setOrientation(1);
        addView(this.mTitleFrameLayout);
    }

    public static final void mTitleFrameLayout$lambda$3$lambda$1$lambda$0(EditorDialogTitleView editorDialogTitleView, View view) {
        OnCloseDialogListener onCloseDialogListener;
        WeakReference weakReference = editorDialogTitleView.onCloseDialogListener;
        if (weakReference == null || (onCloseDialogListener = (OnCloseDialogListener) weakReference.get()) == null) {
            return;
        }
        onCloseDialogListener.closeDialog();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x000f, code lost:
    
        r2 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void mTitleFrameLayout$lambda$3$lambda$2(EditorDialogTitleView editorDialogTitleView) {
        ViewGroup viewGroup;
        ViewParent parent = editorDialogTitleView.slidingTitle.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
            while (viewGroup != null) {
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
                ViewParent parent2 = viewGroup.getParent();
                if (parent2 instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent2;
                }
            }
            return;
        }
        viewGroup = null;
    }

    public static /* synthetic */ void setTitle$default(EditorDialogTitleView editorDialogTitleView, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            i = 1;
        }
        editorDialogTitleView.setTitle(str, str2, i);
    }

    public final void setTitle(@NotNull String nameFirst, @Nullable String str, int i) {
        Intrinsics.checkNotNullParameter(nameFirst, "nameFirst");
        this.curSelectIndex = i;
        this.headerView.setVisibility(0);
        this.slidingTitle.setVisibility(0);
        this.tabViewList[0] = this.slidingTitle.addTab(nameFirst);
        FilterSortView.TabView[] tabViewArr = this.tabViewList;
        FilterSortView filterSortView = this.slidingTitle;
        if (str == null) {
            str = getResources().getString(R.string.kg_title_font_name);
        }
        tabViewArr[1] = filterSortView.addTab(str);
        this.slidingTitle.setFilteredTab(this.curSelectIndex);
        FilterSortView.TabView tabView = this.tabViewList[0];
        if (tabView != null) {
            setupOnClickListener(tabView, 0);
        }
        FilterSortView.TabView tabView2 = this.tabViewList[1];
        if (tabView2 != null) {
            setupOnClickListener(tabView2, 1);
        }
        updateTabViewTextColor(i);
    }

    public final void setTitleVisible(boolean z) {
        if (z) {
            this.headerView.setVisibility(0);
            this.slidingTitle.setVisibility(0);
            this.closeView.setVisibility(0);
        } else {
            this.headerView.setVisibility(8);
            this.slidingTitle.setVisibility(8);
            this.closeView.setVisibility(8);
        }
    }

    public final void setOnCloseDialogListener(@NotNull OnCloseDialogListener onCloseDialogListener) {
        Intrinsics.checkNotNullParameter(onCloseDialogListener, "onCloseDialogListener");
        this.onCloseDialogListener = new WeakReference(onCloseDialogListener);
    }

    public static /* synthetic */ void setViewPager$default(EditorDialogTitleView editorDialogTitleView, ViewPager2 viewPager2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        editorDialogTitleView.setViewPager(viewPager2, i);
    }

    public final void setViewPager(@NotNull ViewPager2 viewPager, int i) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.contentViewPager = viewPager;
        ViewPager2.OnPageChangeCallback onPageChangeCallback = new ViewPager2.OnPageChangeCallback() { // from class: com.miui.keyguard.editor.edit.view.EditorDialogTitleView$setViewPager$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i2) {
                int i3;
                FilterSortView.TabView[] tabViewArr;
                FilterSortView filterSortView;
                super.onPageSelected(i2);
                i3 = EditorDialogTitleView.this.curSelectIndex;
                if (i3 == i2 || i2 < 0) {
                    return;
                }
                tabViewArr = EditorDialogTitleView.this.tabViewList;
                if (i2 < tabViewArr.length) {
                    EditorDialogTitleView.this.curSelectIndex = i2;
                    EditorDialogTitleView.this.updateTabViewTextColor(i2);
                    filterSortView = EditorDialogTitleView.this.slidingTitle;
                    filterSortView.setFilteredTab(i2);
                }
            }
        };
        this.pageChangeCallback = onPageChangeCallback;
        Intrinsics.checkNotNull(onPageChangeCallback);
        viewPager.registerOnPageChangeCallback(onPageChangeCallback);
        switchTarget(i, true, false);
    }

    public final void setupOnClickListener(FilterSortView.TabView tabView, final int i) {
        tabView.setOnClickListener(new View.OnClickListener() { // from class: com.miui.keyguard.editor.edit.view.EditorDialogTitleView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditorDialogTitleView.this.switchTarget(i, false, true);
            }
        });
    }

    public static /* synthetic */ void switchTarget$default(EditorDialogTitleView editorDialogTitleView, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        editorDialogTitleView.switchTarget(i, z, z2);
    }

    public final void switchTarget(int i, boolean z, boolean z2) {
        if (this.curSelectIndex != i || z) {
            updateTabViewTextColor(i);
            this.curSelectIndex = i;
            ViewPager2 viewPager2 = this.contentViewPager;
            if (viewPager2 != null) {
                viewPager2.setCurrentItem(i, z2);
            }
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
        BuildersKt.launch(companion.getCoroutineScope(context2), Dispatchers.getMain(), null, new EditorDialogTitleView$sendAccessibilityEvent$1(this, null));
    }

    public final void switchTargetWithTitle(int i) {
        this.slidingTitle.setFilteredTab(i);
        if (this.curSelectIndex == i) {
            return;
        }
        switchTarget(i, true, false);
    }

    public final void updateTabViewTextColor(int i) {
        TextView textView;
        TextView textView2;
        FilterSortView.TabView tabView = this.tabViewList[this.curSelectIndex];
        if (tabView != null && (textView2 = (TextView) tabView.findViewById(android.R.id.text1)) != null) {
            textView2.setActivated(false);
        }
        FilterSortView.TabView tabView2 = this.tabViewList[i];
        if (tabView2 == null || (textView = (TextView) tabView2.findViewById(android.R.id.text1)) == null) {
            return;
        }
        textView.setActivated(true);
    }

    public final void refreshThemeDependentViews() {
        int i;
        TextView textView;
        ActivityUIAdapter.Companion companion = ActivityUIAdapter.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean isLightTheme = companion.isLightTheme(context);
        if (isLightTheme) {
            this.closeView.setImageDrawable(getResources().getDrawable(R.drawable.miuix_action_icon_cancel_light, getContext().getTheme()));
        } else {
            this.closeView.setImageDrawable(getResources().getDrawable(R.drawable.miuix_action_icon_cancel_dark, getContext().getTheme()));
        }
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(R.attr.filterSortTabViewTextColor, typedValue, true)) {
            int i2 = typedValue.type;
            if (i2 >= 28 && i2 <= 31) {
                i = typedValue.data;
            } else {
                ColorStateList colorStateList = getResources().getColorStateList(typedValue.resourceId, getContext().getTheme());
                if (colorStateList != null) {
                    i = colorStateList.getDefaultColor();
                } else {
                    i = typedValue.data;
                }
            }
            for (FilterSortView.TabView tabView : this.tabViewList) {
                if (tabView != null && (textView = (TextView) tabView.findViewById(android.R.id.text1)) != null) {
                    textView.setTextColor(i);
                }
            }
        }
        sLastKnownLightTheme = Boolean.valueOf(isLightTheme);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        LifecycleCoroutineScope lifecycleScope;
        super.onAttachedToWindow();
        ImageView imageView = this.closeView;
        TalkBackUtil talkBackUtil = TalkBackUtil.INSTANCE;
        Object systemService = getContext().getSystemService("accessibility");
        imageView.setFocusableInTouchMode(talkBackUtil.isTalkBackEnabled(systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null));
        if (!DeviceUtil.INSTANCE.isPhone()) {
            Context context = getContext();
            EditorActivity editorActivity = context instanceof EditorActivity ? (EditorActivity) context : null;
            if (editorActivity != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(editorActivity)) != null) {
                BuildersKt.launch(lifecycleScope, Dispatchers.getMain(), null, new EditorDialogTitleView$onAttachedToWindow$1(this, null));
            }
        }
        ActivityUIAdapter.Companion companion = ActivityUIAdapter.Companion;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (Intrinsics.areEqual(sLastKnownLightTheme, Boolean.valueOf(companion.isLightTheme(context2)))) {
            return;
        }
        refreshThemeDependentViews();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ViewPager2 viewPager2;
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.pageChangeCallback;
        if (onPageChangeCallback != null && (viewPager2 = this.contentViewPager) != null) {
            viewPager2.unregisterOnPageChangeCallback(onPageChangeCallback);
        }
        this.pageChangeCallback = null;
        super.onDetachedFromWindow();
    }

    /* compiled from: EditorDialogTitleView.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
