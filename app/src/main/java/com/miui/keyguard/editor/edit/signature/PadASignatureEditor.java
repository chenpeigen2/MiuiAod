package com.miui.keyguard.editor.edit.signature;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import com.miui.clock.module.ClockBean;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.edit.base.BaseClockView;
import com.miui.keyguard.editor.edit.base.EditCallback;
import com.miui.keyguard.editor.edit.view.EditorDialogTitleView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import miuix.androidbasewidget.widget.ClearableEditText;

/* compiled from: PadASignatureEditor.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class PadASignatureEditor extends SignatureEditor {
    public final ClockBean foreClockBean;
    public final ClearableEditText mSignatureInput1;
    public final ClearableEditText mSignatureInput2;
    public final ClearableEditText mSignatureInput3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadASignatureEditor(EditCallback editCallback, BaseClockView templateView, ClockBean clockBean) {
        super(templateView, editCallback);
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        this.foreClockBean = clockBean;
        View findViewById = getSignatureEditorScrollContainer().findViewById(R.id.signature_editor_input1);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.mSignatureInput1 = (ClearableEditText) findViewById;
        View findViewById2 = getSignatureEditorScrollContainer().findViewById(R.id.signature_editor_input2);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.mSignatureInput2 = (ClearableEditText) findViewById2;
        View findViewById3 = getSignatureEditorScrollContainer().findViewById(R.id.signature_editor_input3);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.mSignatureInput3 = (ClearableEditText) findViewById3;
        setBaseTemplateView(templateView);
        initTextInput();
        EditorDialogTitleView container = getContainer();
        String string = container.getContext().getString(R.string.kg_signature_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        container.setTitle(string, null, 0);
    }

    public final ClearableEditText getMSignatureInput1() {
        return this.mSignatureInput1;
    }

    public final ClearableEditText getMSignatureInput2() {
        return this.mSignatureInput2;
    }

    public final ClearableEditText getMSignatureInput3() {
        return this.mSignatureInput3;
    }

    public final void initTextInput() {
        ClearableEditText clearableEditText = this.mSignatureInput1;
        ClockBean clockBean = this.foreClockBean;
        clearableEditText.setText(clockBean != null ? clockBean.getSignatureLine1() : null);
        ClearableEditText clearableEditText2 = this.mSignatureInput2;
        ClockBean clockBean2 = this.foreClockBean;
        clearableEditText2.setText(clockBean2 != null ? clockBean2.getSignatureLine2() : null);
        ClearableEditText clearableEditText3 = this.mSignatureInput3;
        ClockBean clockBean3 = this.foreClockBean;
        clearableEditText3.setText(clockBean3 != null ? clockBean3.getSignatureLine3() : null);
        setSelection(this.mSignatureInput1);
        setSelection(this.mSignatureInput2);
        setSelection(this.mSignatureInput3);
        this.mSignatureInput1.addTextChangedListener(new TextWatcher() { // from class: com.miui.keyguard.editor.edit.signature.PadASignatureEditor$initTextInput$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int i, int i2, int i3) {
                EditCallback editCallback;
                Intrinsics.checkNotNullParameter(s, "s");
                editCallback = PadASignatureEditor.this.getEditCallback();
                editCallback.onEdited(63, s.toString());
            }
        });
        this.mSignatureInput2.addTextChangedListener(new TextWatcher() { // from class: com.miui.keyguard.editor.edit.signature.PadASignatureEditor$initTextInput$2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int i, int i2, int i3) {
                EditCallback editCallback;
                Intrinsics.checkNotNullParameter(s, "s");
                editCallback = PadASignatureEditor.this.getEditCallback();
                editCallback.onEdited(64, s.toString());
            }
        });
        this.mSignatureInput3.addTextChangedListener(new TextWatcher() { // from class: com.miui.keyguard.editor.edit.signature.PadASignatureEditor$initTextInput$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int i, int i2, int i3) {
                EditCallback editCallback;
                Intrinsics.checkNotNullParameter(s, "s");
                editCallback = PadASignatureEditor.this.getEditCallback();
                editCallback.onEdited(65, s.toString());
            }
        });
    }

    @Override // com.miui.keyguard.editor.edit.signature.SignatureEditor
    public int getLayoutById() {
        return R.layout.kg_layout_pad_a_signature_editor;
    }

    public final void setSelection(final ClearableEditText clearableEditText) {
        if (clearableEditText != null) {
            clearableEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.miui.keyguard.editor.edit.signature.PadASignatureEditor$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    PadASignatureEditor.setSelection$lambda$2(mSignatureInput1, view, z);
                }
            });
        }
    }

    public static final void setSelection$lambda$2(ClearableEditText clearableEditText, View view, boolean z) {
        Editable text;
        if (!z || clearableEditText == null || (text = clearableEditText.getText()) == null) {
            return;
        }
        clearableEditText.setSelection(text.length());
    }
}
