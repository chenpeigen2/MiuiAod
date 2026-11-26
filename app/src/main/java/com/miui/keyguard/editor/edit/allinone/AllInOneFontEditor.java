package com.miui.keyguard.editor.edit.allinone;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.AbstractPopupEditor;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.style.FontStyleEditCallback;
import com.miui.keyguard.editor.edit.view.DrawableSelectorAdapter;
import com.miui.keyguard.editor.edit.view.StyleSelectorHorizontalView;
import com.miui.keyguard.editor.utils.ToastUtil;
import com.miui.keyguard.editor.view.FilterIconLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import miuix.androidbasewidget.widget.SeekBar;

/* compiled from: AllInOneFontEditor.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class AllInOneFontEditor extends AbstractPopupEditor {
    public final View container;
    public int currentFontWeight;
    public final DrawableSelectorAdapter fontAdapter;
    public final DrawableSelectorAdapter hollowAdapter;
    public final StyleSelectorHorizontalView hollowSelectorView;
    public final View hollowStyleContainer;
    public List hollowStyleDrawables;
    public boolean isDarkMode;
    public int restoreHollowIndexAfterFontBack;
    public int savedPreHollowWeight;
    public final miuix.androidbasewidget.widget.SeekBar seekBar;
    public int selectedFontStyle;
    public final View selectorContainer;
    public final StyleSelectorHorizontalView selectorView;
    public final int weightRange;
    public static final Companion Companion = new Companion(null);
    public static final int FONT_WEIGHT_LEAST = 220;
    public static final int FONT_WEIGHT_MAX = TextStyleCategoryInfo.MAX_FONT_WEIGHT;
    public static final List ALL_IN_ONE_FONT_STYLES = CollectionsKt.listOf((Object[]) new Integer[]{21, 22, 23, 24, 25});
    public static final List ALL_IN_ONE_FONT_STYLE_DRAWABLES = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.kg_font_mi_sans_a), Integer.valueOf(R.drawable.kg_font_mi_sans_b), Integer.valueOf(R.drawable.kg_font_mi_sans_c), Integer.valueOf(R.drawable.kg_font_mi_sans_d), Integer.valueOf(R.drawable.kg_font_mi_sans_e)});
    public static final List ALL_IN_ONE_FONT_STYLE_NAMES = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.kg_allinone_font_type_MiSans_RC), Integer.valueOf(R.string.kg_allinone_font_type_MiSans_Rounded), Integer.valueOf(R.string.kg_allinone_font_type_MiSerif), Integer.valueOf(R.string.kg_allinone_font_type_MiSans_Square), Integer.valueOf(R.string.kg_allinone_font_type_MiHaus)});
    public static final List ALL_IN_ONE_FONT_HOLLOW_STYLE_DRAWABLES_LIGHT = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.kg_allinone_hollow_preview_style_no_light), Integer.valueOf(R.drawable.kg_allinone_hollow_preview_style_hour_light), Integer.valueOf(R.drawable.kg_allinone_hollow_preview_style_minute_light), Integer.valueOf(R.drawable.kg_allinone_hollow_preview_style_all_light)});
    public static final List ALL_IN_ONE_FONT_HOLLOW_STYLE_DRAWABLES_DARK = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.kg_allinone_hollow_preview_style_no_dark), Integer.valueOf(R.drawable.kg_allinone_hollow_preview_style_hour_dark), Integer.valueOf(R.drawable.kg_allinone_hollow_preview_style_minute_dark), Integer.valueOf(R.drawable.kg_allinone_hollow_preview_style_all_dark)});
    public static final List ALL_IN_ONE_FONT_HOLLOW_STYLE_NAMES = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.kg_allinone_hollow_style_none), Integer.valueOf(R.string.kg_allinone_hollow_style_hour), Integer.valueOf(R.string.kg_allinone_hollow_style_minute), Integer.valueOf(R.string.kg_allinone_hollow_style_both)});
    public static final List ALL_IN_ONE_FONT_HOLLOW_STYLE = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4});

    public static final void _init_$lambda$0(View view) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllInOneFontEditor(FrameLayout templateView, int i, final EditCallback editCallback, int i2, int i3, FontStyleEditCallback fontStyleEditCallback, View hollowStyleContainer) {
        super(templateView, editCallback, fontStyleEditCallback);
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        Intrinsics.checkNotNullParameter(hollowStyleContainer, "hollowStyleContainer");
        this.selectedFontStyle = i;
        this.hollowStyleContainer = hollowStyleContainer;
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.kg_layout_font_editor, (ViewGroup) templateView, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.container = inflate;
        View findViewById = inflate.findViewById(R.id.container);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.selectorContainer = findViewById;
        View findViewById2 = inflate.findViewById(R.id.selector);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        StyleSelectorHorizontalView styleSelectorHorizontalView = (StyleSelectorHorizontalView) findViewById2;
        this.selectorView = styleSelectorHorizontalView;
        View findViewById3 = hollowStyleContainer.findViewById(R.id.hollow_style_selector);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        StyleSelectorHorizontalView styleSelectorHorizontalView2 = (StyleSelectorHorizontalView) findViewById3;
        this.hollowSelectorView = styleSelectorHorizontalView2;
        View findViewById4 = inflate.findViewById(R.id.font_size_seekbar);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.seekBar = (miuix.androidbasewidget.widget.SeekBar) findViewById4;
        this.weightRange = FONT_WEIGHT_MAX - FONT_WEIGHT_LEAST;
        this.currentFontWeight = i2;
        boolean z = (getContext().getApplicationContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.isDarkMode = z;
        this.hollowStyleDrawables = z ? ALL_IN_ONE_FONT_HOLLOW_STYLE_DRAWABLES_DARK : ALL_IN_ONE_FONT_HOLLOW_STYLE_DRAWABLES_LIGHT;
        this.restoreHollowIndexAfterFontBack = -1;
        this.savedPreHollowWeight = i2;
        final List list = ALL_IN_ONE_FONT_STYLE_DRAWABLES;
        DrawableSelectorAdapter drawableSelectorAdapter = new DrawableSelectorAdapter(list) { // from class: com.miui.keyguard.editor.edit.allinone.AllInOneFontEditor$fontAdapter$1
            @Override // com.miui.keyguard.editor.edit.view.DrawableSelectorAdapter, com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
            public int itemLayoutId() {
                return R.layout.kg_layout_drawable_selector_item_no_padding;
            }

            @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
            public void onItemSelect(View view, int i4) {
                int i5;
                List list2;
                int i6;
                boolean isFontStyleSupportHollow;
                int i7;
                DrawableSelectorAdapter drawableSelectorAdapter2;
                int i8;
                boolean isFontStyleSupportHollow2;
                int i9;
                int i10;
                DrawableSelectorAdapter drawableSelectorAdapter3;
                DrawableSelectorAdapter drawableSelectorAdapter4;
                List list3;
                DrawableSelectorAdapter drawableSelectorAdapter5;
                DrawableSelectorAdapter drawableSelectorAdapter6;
                DrawableSelectorAdapter drawableSelectorAdapter7;
                List list4;
                DrawableSelectorAdapter drawableSelectorAdapter8;
                DrawableSelectorAdapter drawableSelectorAdapter9;
                i5 = AllInOneFontEditor.this.selectedFontStyle;
                super.onItemSelect(view, i4);
                AllInOneFontEditor allInOneFontEditor = AllInOneFontEditor.this;
                list2 = AllInOneFontEditor.ALL_IN_ONE_FONT_STYLES;
                allInOneFontEditor.selectedFontStyle = ((Number) list2.get(i4)).intValue();
                i6 = AllInOneFontEditor.this.selectedFontStyle;
                isFontStyleSupportHollow = AllInOneFontEditor.this.isFontStyleSupportHollow();
                i7 = AllInOneFontEditor.this.currentFontWeight;
                drawableSelectorAdapter2 = AllInOneFontEditor.this.hollowAdapter;
                Log.i("AllInOneFontEditor", "[FontSwitch] onItemSelect: oldFont=" + i5 + " -> newFont=" + i6 + ", index=" + i4 + ", supportHollow=" + isFontStyleSupportHollow + ", currentWeight=" + i7 + ", hollowIndex=" + drawableSelectorAdapter2.getSelectedIndex());
                EditCallback editCallback2 = editCallback;
                i8 = AllInOneFontEditor.this.selectedFontStyle;
                editCallback2.onEdited(232, Integer.valueOf(i8));
                AllInOneFontEditor.this.updateHollowStyleAvailability();
                isFontStyleSupportHollow2 = AllInOneFontEditor.this.isFontStyleSupportHollow();
                if (!isFontStyleSupportHollow2) {
                    drawableSelectorAdapter6 = AllInOneFontEditor.this.hollowAdapter;
                    Log.i("AllInOneFontEditor", "[FontSwitch] font not support hollow, saving hollowIndex=" + drawableSelectorAdapter6.getSelectedIndex() + ", reset to 0");
                    drawableSelectorAdapter7 = AllInOneFontEditor.this.hollowAdapter;
                    if (drawableSelectorAdapter7.getSelectedIndex() > 0) {
                        AllInOneFontEditor allInOneFontEditor2 = AllInOneFontEditor.this;
                        drawableSelectorAdapter9 = allInOneFontEditor2.hollowAdapter;
                        allInOneFontEditor2.restoreHollowIndexAfterFontBack = drawableSelectorAdapter9.getSelectedIndex();
                    }
                    EditCallback editCallback3 = editCallback;
                    list4 = AllInOneFontEditor.ALL_IN_ONE_FONT_HOLLOW_STYLE;
                    editCallback3.onEdited(231, list4.get(0));
                    AllInOneFontEditor allInOneFontEditor3 = AllInOneFontEditor.this;
                    drawableSelectorAdapter8 = allInOneFontEditor3.hollowAdapter;
                    allInOneFontEditor3.select(drawableSelectorAdapter8, 0);
                    return;
                }
                i9 = AllInOneFontEditor.this.restoreHollowIndexAfterFontBack;
                if (i9 > 0) {
                    i10 = AllInOneFontEditor.this.restoreHollowIndexAfterFontBack;
                    AllInOneFontEditor.this.restoreHollowIndexAfterFontBack = -1;
                    drawableSelectorAdapter3 = AllInOneFontEditor.this.hollowAdapter;
                    if (drawableSelectorAdapter3.getSelectedIndex() != i10) {
                        drawableSelectorAdapter4 = AllInOneFontEditor.this.hollowAdapter;
                        Log.i("AllInOneFontEditor", "[FontSwitch] restoring hollow: current=" + drawableSelectorAdapter4.getSelectedIndex() + " -> restore=" + i10);
                        EditCallback editCallback4 = editCallback;
                        list3 = AllInOneFontEditor.ALL_IN_ONE_FONT_HOLLOW_STYLE;
                        editCallback4.onEdited(231, list3.get(i10));
                        AllInOneFontEditor allInOneFontEditor4 = AllInOneFontEditor.this;
                        drawableSelectorAdapter5 = allInOneFontEditor4.hollowAdapter;
                        allInOneFontEditor4.select(drawableSelectorAdapter5, i10);
                        AllInOneFontEditor.this.restoreMaxFontWeight(i10);
                    }
                }
            }

            @Override // com.miui.keyguard.editor.edit.view.DrawableSelectorAdapter, com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
            public void onBind(View view, int i4) {
                Context context;
                List list2;
                super.onBind(view, i4);
                ImageView imageView = view != null ? (ImageView) view.findViewById(R.id.drawable_selector_item_icon) : null;
                AllInOneFontEditor allInOneFontEditor = AllInOneFontEditor.this;
                if (imageView != null) {
                    context = allInOneFontEditor.getContext();
                    list2 = AllInOneFontEditor.ALL_IN_ONE_FONT_STYLE_NAMES;
                    imageView.setContentDescription(context.getString(((Number) list2.get(i4)).intValue()));
                }
                if (view != null) {
                    FilterIconLayout filterIconLayout = view instanceof FilterIconLayout ? (FilterIconLayout) view : null;
                    if (filterIconLayout != null) {
                        filterIconLayout.setRadius(view.getContext().getResources().getDimensionPixelSize(R.dimen.kg_classic_clock_font_select_radius));
                    }
                }
            }
        };
        this.fontAdapter = drawableSelectorAdapter;
        final List list2 = this.hollowStyleDrawables;
        DrawableSelectorAdapter drawableSelectorAdapter2 = new DrawableSelectorAdapter(list2) { // from class: com.miui.keyguard.editor.edit.allinone.AllInOneFontEditor$hollowAdapter$1
            @Override // com.miui.keyguard.editor.edit.view.DrawableSelectorAdapter, com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
            public int itemLayoutId() {
                return R.layout.kg_layout_drawable_selector_item_hollow;
            }

            @Override // com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
            public void onItemSelect(View view, int i4) {
                boolean isFontStyleSupportHollow;
                List list3;
                int i5;
                int i6;
                List list4;
                int i7;
                int i8;
                int i9;
                Context context;
                isFontStyleSupportHollow = AllInOneFontEditor.this.isFontStyleSupportHollow();
                if (!isFontStyleSupportHollow) {
                    i9 = AllInOneFontEditor.this.selectedFontStyle;
                    Log.d("AllInOneFontEditor", "[HollowSwitch] blocked: font=" + i9 + " not support hollow");
                    ToastUtil toastUtil = ToastUtil.INSTANCE;
                    context = AllInOneFontEditor.this.getContext();
                    toastUtil.showText(context, R.string.kg_allinone_hollow_not_support_current_font);
                    return;
                }
                int selectedIndex = getSelectedIndex();
                if (selectedIndex == 0 && i4 > 0) {
                    AllInOneFontEditor allInOneFontEditor = AllInOneFontEditor.this;
                    i7 = allInOneFontEditor.currentFontWeight;
                    allInOneFontEditor.savedPreHollowWeight = i7;
                    i8 = AllInOneFontEditor.this.savedPreHollowWeight;
                    Log.i("AllInOneFontEditor", "[HollowSwitch] saving pre-hollow weight=" + i8);
                }
                super.onItemSelect(view, i4);
                notifyDataSetChanged();
                list3 = AllInOneFontEditor.ALL_IN_ONE_FONT_HOLLOW_STYLE;
                Object obj = list3.get(i4);
                i5 = AllInOneFontEditor.this.selectedFontStyle;
                i6 = AllInOneFontEditor.this.currentFontWeight;
                Log.i("AllInOneFontEditor", "[HollowSwitch] onItemSelect: oldIndex=" + selectedIndex + " -> newIndex=" + i4 + ", hollowStyle=" + obj + ", font=" + i5 + ", weight=" + i6);
                EditCallback editCallback2 = editCallback;
                list4 = AllInOneFontEditor.ALL_IN_ONE_FONT_HOLLOW_STYLE;
                editCallback2.onEdited(231, list4.get(i4));
                if (selectedIndex <= 0 || i4 != 0) {
                    AllInOneFontEditor.this.restoreMaxFontWeight(i4);
                } else {
                    AllInOneFontEditor.this.restorePreHollowWeight();
                }
            }

            @Override // com.miui.keyguard.editor.edit.view.DrawableSelectorAdapter, com.miui.keyguard.editor.edit.view.StyleSelectorAdapter
            public void onBind(View view, int i4) {
                List list3;
                String string;
                ImageView imageView;
                super.onBind(view, i4);
                if (view != null && (imageView = (ImageView) view.findViewById(R.id.drawable_selector_item_icon)) != null) {
                    imageView.setImportantForAccessibility(4);
                }
                if (view != null) {
                    FilterIconLayout filterIconLayout = view instanceof FilterIconLayout ? (FilterIconLayout) view : null;
                    if (filterIconLayout != null) {
                        filterIconLayout.setRadius(view.getContext().getResources().getDimensionPixelSize(R.dimen.kg_classic_clock_font_select_radius));
                    }
                    Context context = view.getContext();
                    list3 = AllInOneFontEditor.ALL_IN_ONE_FONT_HOLLOW_STYLE_NAMES;
                    String string2 = context.getString(((Number) list3.get(i4)).intValue());
                    if (i4 == getSelectedIndex()) {
                        string = view.getContext().getString(R.string.kg_talkback_selected);
                    } else {
                        string = view.getContext().getString(R.string.kg_talkback_not_selected);
                    }
                    view.setContentDescription(string + ", " + string2);
                }
            }
        };
        this.hollowAdapter = drawableSelectorAdapter2;
        int i4 = this.selectedFontStyle;
        Log.i("AllInOneFontEditor", "[Init] AllInOneFontEditor: fontStyle=" + i4 + ", weight=" + i2 + ", hollowStyle=" + i3 + ", supportHollow=" + (i4 != 23));
        styleSelectorHorizontalView.setAdapter(drawableSelectorAdapter);
        select(drawableSelectorAdapter, findIndex(ALL_IN_ONE_FONT_STYLES, this.selectedFontStyle));
        setFontDefaultWeight(i2);
        styleSelectorHorizontalView.scrollToPositionWithOffset(drawableSelectorAdapter.getSelectedIndex(), getContext().getResources().getDimensionPixelOffset(getItemTopAndBottomOffsetResId()));
        styleSelectorHorizontalView2.setAdapter(drawableSelectorAdapter2);
        select(drawableSelectorAdapter2, findIndex(ALL_IN_ONE_FONT_HOLLOW_STYLE, i3));
        styleSelectorHorizontalView2.scrollToPositionWithOffset(drawableSelectorAdapter2.getSelectedIndex(), getContext().getResources().getDimensionPixelOffset(getItemTopAndBottomOffsetResId()));
        hollowStyleContainer.setVisibility(0);
        updateHollowStyleAvailability();
        initListener();
        hollowStyleContainer.setOnClickListener(new View.OnClickListener() { // from class: com.miui.keyguard.editor.edit.allinone.AllInOneFontEditor$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AllInOneFontEditor._init_$lambda$0(view);
            }
        });
    }

    public final View getContainer() {
        return this.container;
    }

    public final void select(DrawableSelectorAdapter adapter, int i) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        adapter.setSelectedIndex(i);
        adapter.notifyDataSetChanged();
    }

    public final int findIndex(List list, int i) {
        int indexOf = list.indexOf(Integer.valueOf(i));
        if (indexOf == -1) {
            return 0;
        }
        return indexOf;
    }

    public final void setFontDefaultWeight(int i) {
        this.seekBar.setMiddleEnabled(true);
        miuix.androidbasewidget.widget.SeekBar seekBar = this.seekBar;
        if (seekBar != null) {
            seekBar.setProgress(((i - FONT_WEIGHT_LEAST) * 100) / this.weightRange);
        }
        this.currentFontWeight = i;
        updateHollowStyleAvailability();
    }

    public final void initListener() {
        this.seekBar.setOnSeekBarChangeListener(new miuix.androidbasewidget.widget.SeekBar.OnSeekBarChangeListener() { // from class: com.miui.keyguard.editor.edit.allinone.AllInOneFontEditor$initListener$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(android.widget.SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(android.widget.SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(android.widget.SeekBar seekBar, int i, boolean z) {
                int i2;
                EditCallback editCallback;
                boolean isFontStyleSupportHollow;
                DrawableSelectorAdapter drawableSelectorAdapter;
                EditCallback editCallback2;
                List list;
                DrawableSelectorAdapter drawableSelectorAdapter2;
                boolean isFontStyleSupportHollow2;
                boolean isMaxFontWeight;
                boolean isMaxFontWeight2;
                DrawableSelectorAdapter drawableSelectorAdapter3;
                i2 = AllInOneFontEditor.this.currentFontWeight;
                int fontWeight = AllInOneFontEditor.this.getFontWeight(i);
                editCallback = AllInOneFontEditor.this.getEditCallback();
                editCallback.onEdited(112, Integer.valueOf(fontWeight));
                AllInOneFontEditor.this.currentFontWeight = fontWeight;
                AllInOneFontEditor.this.updateHollowStyleAvailability();
                if (z) {
                    drawableSelectorAdapter3 = AllInOneFontEditor.this.hollowAdapter;
                    if (drawableSelectorAdapter3.getSelectedIndex() == 0) {
                        AllInOneFontEditor.this.savedPreHollowWeight = fontWeight;
                    }
                }
                isFontStyleSupportHollow = AllInOneFontEditor.this.isFontStyleSupportHollow();
                if (isFontStyleSupportHollow) {
                    isMaxFontWeight2 = AllInOneFontEditor.this.isMaxFontWeight();
                    if (isMaxFontWeight2) {
                        return;
                    }
                }
                drawableSelectorAdapter = AllInOneFontEditor.this.hollowAdapter;
                if (drawableSelectorAdapter.getSelectedIndex() != 0) {
                    isFontStyleSupportHollow2 = AllInOneFontEditor.this.isFontStyleSupportHollow();
                    isMaxFontWeight = AllInOneFontEditor.this.isMaxFontWeight();
                    Log.i("AllInOneFontEditor", "[WeightChange] reset hollow: weight " + i2 + "->" + fontWeight + ", supportHollow=" + isFontStyleSupportHollow2 + ", isMax=" + isMaxFontWeight);
                }
                editCallback2 = AllInOneFontEditor.this.getEditCallback();
                list = AllInOneFontEditor.ALL_IN_ONE_FONT_HOLLOW_STYLE;
                editCallback2.onEdited(231, list.get(0));
                AllInOneFontEditor allInOneFontEditor = AllInOneFontEditor.this;
                drawableSelectorAdapter2 = allInOneFontEditor.hollowAdapter;
                allInOneFontEditor.select(drawableSelectorAdapter2, 0);
            }
        });
        miuix.androidbasewidget.widget.SeekBar seekBar = this.seekBar;
        if (seekBar != null) {
            seekBar.setContentDescription(getContext().getString(R.string.kg_allinone_weight_title));
        }
    }

    public final boolean isMaxFontWeight() {
        return this.currentFontWeight >= FONT_WEIGHT_MAX;
    }

    public final boolean isFontStyleSupportHollow() {
        return this.selectedFontStyle != 23;
    }

    public final void updateHollowStyleAvailability() {
        this.hollowStyleContainer.setAlpha(isFontStyleSupportHollow() ? 1.0f : 0.4f);
    }

    public final int getFontWeight(int i) {
        return ((this.weightRange * i) / 100) + FONT_WEIGHT_LEAST;
    }

    public final int getItemTopAndBottomOffsetResId() {
        return R.dimen.kg_classic_text_editor_top_and_bottom_offset;
    }

    public final void restoreMaxFontWeight(int i) {
        miuix.androidbasewidget.widget.SeekBar seekBar;
        if (i <= 0 || isMaxFontWeight() || (seekBar = this.seekBar) == null) {
            return;
        }
        seekBar.setProgress(100);
    }

    public final void restorePreHollowWeight() {
        int i = this.savedPreHollowWeight;
        Log.i("AllInOneFontEditor", "[HollowSwitch] restoring pre-hollow weight=" + i);
        miuix.androidbasewidget.widget.SeekBar seekBar = this.seekBar;
        if (seekBar != null) {
            seekBar.setProgress(((i - FONT_WEIGHT_LEAST) * 100) / this.weightRange);
        }
    }

    /* compiled from: AllInOneFontEditor.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
