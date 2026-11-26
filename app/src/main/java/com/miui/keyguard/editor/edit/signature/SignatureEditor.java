package com.miui.keyguard.editor.edit.signature;

import android.animation.ObjectAnimator;
import android.graphics.Insets;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.data.preset.FilterTypeSelectInfo;
import com.miui.keyguard.editor.data.preset.FontFilter;
import com.miui.keyguard.editor.edit.base.AbstractPopupEditor;
import com.miui.keyguard.editor.edit.base.BaseClockView;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.style.PagerContentController;
import com.miui.keyguard.editor.edit.view.EditorDialogTitleView;
import com.miui.keyguard.editor.edit.view.PopupLayerView;
import com.miui.keyguard.editor.homepage.util.CrossListViewUtil;
import com.miui.keyguard.editor.homepage.view.adapter.EditorDialogViewPagerAdapter;
import com.miui.keyguard.editor.view.AutoBottomSheet;
import com.miui.keyguard.editor.view.ColorModificationTarget;
import com.miui.keyguard.editor.view.FontFilterView;
import com.miui.keyguard.editor.view.MiuiClockViewSafeHolder;
import com.miui.keyguard.editor.viewmodel.EditFragmentViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import miuix.core.widget.NestedScrollView;

/* compiled from: SignatureEditor.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class SignatureEditor extends AbstractPopupEditor implements View.OnApplyWindowInsetsListener, TextWatcher {
    public BaseClockView baseTemplateView;
    public ColorModificationTarget colorModificationTarget;
    public EditorDialogTitleView container;
    public final LinearLayout editorFontContent;
    public final View editorPagerContentWrapper;
    public final ViewPager2 editorViewPager;
    public final EditorDialogViewPagerAdapter editorViewPagerAdapter;
    public AutoBottomSheet hostBottomSheet;
    public int keyboardHeight;
    public PagerContentController pagerContentController;
    public final View signatureEditorScrollContainer;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public abstract int getLayoutById();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignatureEditor(BaseClockView templateView, EditCallback editCallback) {
        super(templateView, editCallback, null);
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        this.baseTemplateView = templateView;
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.kg_layout_drawable_editor, (ViewGroup) templateView, false);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type com.miui.keyguard.editor.edit.view.EditorDialogTitleView");
        this.container = (EditorDialogTitleView) inflate;
        View inflate2 = LayoutInflater.from(getContext()).inflate(getLayoutById(), (ViewGroup) templateView, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        this.signatureEditorScrollContainer = inflate2;
        View inflate3 = LayoutInflater.from(getContext()).inflate(R.layout.kg_editor_dialog_font_scroll_view, (ViewGroup) templateView, false);
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
        this.editorPagerContentWrapper = inflate3;
        View findViewById = this.container.findViewById(R.id.editor_dialog_viewpager);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        ViewPager2 viewPager2 = (ViewPager2) findViewById;
        this.editorViewPager = viewPager2;
        this.pagerContentController = new PagerContentController() { // from class: com.miui.keyguard.editor.edit.signature.SignatureEditor$pagerContentController$1
            @Override // com.miui.keyguard.editor.edit.style.PagerContentController
            public View loadClockTemplateEditorContent() {
                return PagerContentController.DefaultImpls.loadClockTemplateEditorContent(this);
            }

            @Override // com.miui.keyguard.editor.edit.style.PagerContentController
            public View loadSignatureEditorContent() {
                return SignatureEditor.this.getSignatureEditorScrollContainer();
            }

            @Override // com.miui.keyguard.editor.edit.style.PagerContentController
            public View loadFontEditorContent() {
                return SignatureEditor.this.getFontFilterView() == null ? SignatureEditor.this.createFontEditorContent() : SignatureEditor.this.getEditorPagerContentWrapper();
            }
        };
        this.colorModificationTarget = getColorModificationTarget();
        EditorDialogViewPagerAdapter createEditorDialogViewPagerAdapter = createEditorDialogViewPagerAdapter();
        this.editorViewPagerAdapter = createEditorDialogViewPagerAdapter;
        viewPager2.setAdapter(createEditorDialogViewPagerAdapter);
        viewPager2.setUserInputEnabled(false);
        this.editorFontContent = (LinearLayout) inflate3.findViewById(R.id.drawable_font_container);
        this.container.setViewPager(viewPager2, 0);
        templateView.setOnApplyWindowInsetsListener(this);
        View findViewById2 = inflate2.findViewById(R.id.signature_editor_container);
        NestedScrollView nestedScrollView = findViewById2 instanceof NestedScrollView ? (NestedScrollView) findViewById2 : null;
        if (nestedScrollView != null) {
            keepTouchInsideContent(nestedScrollView);
        }
        View findViewById3 = inflate3.findViewById(R.id.drawable_scroll_container);
        if (findViewById3 != null) {
            keepTouchInsideContent(findViewById3);
        }
        createFontEditorContent();
    }

    public final void setBaseTemplateView(BaseClockView baseClockView) {
        Intrinsics.checkNotNullParameter(baseClockView, "<set-?>");
        this.baseTemplateView = baseClockView;
    }

    public final void setHostBottomSheet(AutoBottomSheet autoBottomSheet) {
        this.hostBottomSheet = autoBottomSheet;
    }

    public final EditorDialogTitleView getContainer() {
        return this.container;
    }

    public final View getSignatureEditorScrollContainer() {
        return this.signatureEditorScrollContainer;
    }

    public final View getEditorPagerContentWrapper() {
        return this.editorPagerContentWrapper;
    }

    public final void keepTouchInsideContent(View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.miui.keyguard.editor.edit.signature.SignatureEditor$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean keepTouchInsideContent$lambda$0;
                keepTouchInsideContent$lambda$0 = SignatureEditor.keepTouchInsideContent$lambda$0(view2, motionEvent);
                return keepTouchInsideContent$lambda$0;
            }
        });
    }

    public static final boolean keepTouchInsideContent$lambda$0(View view, MotionEvent motionEvent) {
        ViewParent parent;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            ViewParent parent2 = view.getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(true);
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && (parent = view.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        return false;
    }

    public ColorModificationTarget getColorModificationTarget() {
        return ColorModificationTarget.SECONDARY_PART;
    }

    @Override // com.miui.keyguard.editor.edit.base.AbstractPopupEditor
    public View createFontEditorContent() {
        if (getFontFilterView() == null) {
            FontFilterView fontFilterView = new FontFilterView(getContext());
            FontFilter fontFilter = this.baseTemplateView.getFontFilter();
            FilterTypeSelectInfo[] fontFilterColorSelectInfo = this.baseTemplateView.getFontFilterColorSelectInfo();
            MiuiClockViewSafeHolder miuiClockViewSafeHolder = this.baseTemplateView.getMiuiClockViewSafeHolder();
            boolean isEnableAlphaTitle = this.baseTemplateView.isEnableAlphaTitle();
            boolean isGlassDisabled = this.baseTemplateView.isGlassDisabled();
            float lastStyleGlassTransparency = this.baseTemplateView.getLastStyleGlassTransparency();
            EditFragmentViewModel viewModel = EditFragmentViewModel.Companion.getViewModel(this.baseTemplateView.getEditFragment());
            Intrinsics.checkNotNull(viewModel);
            fontFilterView.setFontFilterData(fontFilter, fontFilterColorSelectInfo, miuiClockViewSafeHolder, isEnableAlphaTitle, isGlassDisabled, lastStyleGlassTransparency, viewModel, this.colorModificationTarget);
            fontFilterView.setCustomColorBottomSheet(this.baseTemplateView.getCustomFontBottomSheet());
            setFontFilterView(fontFilterView);
            this.editorFontContent.addView(getFontFilterView());
        }
        return this.editorPagerContentWrapper;
    }

    private final EditorDialogViewPagerAdapter createEditorDialogViewPagerAdapter() {
        return new EditorDialogViewPagerAdapter(false, this.pagerContentController);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String str;
        Log.i("SignatureEditor", "onTextChanged: " + ((Object) charSequence));
        EditCallback editCallback = getEditCallback();
        if (charSequence == null || (str = charSequence.toString()) == null) {
            str = "";
        }
        editCallback.onEdited(60, str);
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsets.Type.ime());
        int i = this.keyboardHeight;
        int i2 = insets2.bottom;
        if (i != i2) {
            this.keyboardHeight = i2;
            Log.i("SignatureEditor", "keyboardHeight=" + i2);
            onSoftKeyboardVisibleChanged(this.keyboardHeight > 0);
            AutoBottomSheet autoBottomSheet = this.hostBottomSheet;
            if (autoBottomSheet != null) {
                autoBottomSheet.onImeKeyboardHeightChanged(this.keyboardHeight);
            }
        }
        return insets;
    }

    public final void setEditorViewPagerHeight(int i) {
        ViewGroup.LayoutParams layoutParams = this.container.getLayoutParams();
        layoutParams.height = i;
        this.container.setLayoutParams(layoutParams);
        FontFilterView fontFilterView = getFontFilterView();
        if (fontFilterView != null) {
            fontFilterView.setHslPagerHeight(i);
        }
    }

    public final void onSoftKeyboardVisibleChanged(boolean z) {
        int i;
        if (z) {
            int dimensionPixelOffset = (CrossListViewUtil.INSTANCE.requireDisplayRealSize(getContext()).y - this.keyboardHeight) - getContext().getResources().getDimensionPixelOffset(R.dimen.kg_signature_editor_margin_bottom_soft_keyboard);
            if (dimensionPixelOffset < this.signatureEditorScrollContainer.getBottom()) {
                i = dimensionPixelOffset - this.signatureEditorScrollContainer.getBottom();
                Log.i("SignatureEditor", "[Keyboard] visible=" + z + ", keyboardHeight=" + this.keyboardHeight + ", offsetVertical=" + i + ", containerBottom=" + this.signatureEditorScrollContainer.getBottom());
                updateContainerPosition(i);
            }
        }
        i = 0;
        Log.i("SignatureEditor", "[Keyboard] visible=" + z + ", keyboardHeight=" + this.keyboardHeight + ", offsetVertical=" + i + ", containerBottom=" + this.signatureEditorScrollContainer.getBottom());
        updateContainerPosition(i);
    }

    public final void updateContainerPosition(int i) {
        PopupLayerView popupLayerView = popupLayerView();
        float f = i;
        if (popupLayerView.getTranslationY() == f) {
            return;
        }
        Log.i("SignatureEditor", "[ContainerPos] animating translationY: " + popupLayerView.getTranslationY() + " -> " + f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(popupLayerView, "translationY", popupLayerView.getTranslationY(), f);
        ofFloat.setInterpolator(new DecelerateInterpolator(1.5f));
        ofFloat.setDuration(300L);
        ofFloat.start();
    }
}
