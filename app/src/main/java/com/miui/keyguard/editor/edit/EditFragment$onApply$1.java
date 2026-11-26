package com.miui.keyguard.editor.edit;

import android.util.Log;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.miui.keyguard.editor.CommonEditorActivity;
import com.miui.keyguard.editor.EditorActivity;
import com.miui.keyguard.editor.edit.EditFragment;
import com.miui.keyguard.editor.viewmodel.EditorActivityViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditFragment.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.edit.EditFragment$onApply$1", f = "EditFragment.kt", l = {1110}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class EditFragment$onApply$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $applyResult;
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public int label;
    public final /* synthetic */ EditFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditFragment$onApply$1(EditFragment editFragment, LifecycleOwner lifecycleOwner, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = editFragment;
        this.$lifecycleOwner = lifecycleOwner;
        this.$applyResult = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditFragment$onApply$1(this.this$0, this.$lifecycleOwner, this.$applyResult, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EditFragment$onApply$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
    
        r3 = r3.this$0.getOnBackPressedCallback();
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        OnBackPressedCallback onBackPressedCallback = this.this$0.getOnBackPressedCallback();
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            EditFragment editFragment = this.this$0;
            this.label = 1;
            obj = editFragment.isInLockMode(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue() && (this.this$0.getActivity() instanceof EditorActivity) && this.$lifecycleOwner != null) {
            EditorActivityViewModel.Companion companion = EditorActivityViewModel.Companion;
            FragmentActivity activity = this.this$0.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.miui.keyguard.editor.EditorActivity");
            final EditorActivityViewModel viewModel = companion.getViewModel((EditorActivity) activity);
            LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
            final EditFragment editFragment2 = this.this$0;
            viewModel.observeApplyStatus(lifecycleOwner, new Observer() { // from class: com.miui.keyguard.editor.edit.EditFragment$onApply$1$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    EditFragment$onApply$1.invokeSuspend$lambda$0(viewModel, editFragment2, ((Integer) obj2).intValue());
                }
            });
            return Unit.INSTANCE;
        }
        if (this.$applyResult && onBackPressedCallback != null) {
            onBackPressedCallback.handleOnBackPressed();
        }
        return Unit.INSTANCE;
    }

    public static final void invokeSuspend$lambda$0(EditorActivityViewModel editorActivityViewModel, EditFragment editFragment, int i) {
        OnBackPressedCallback onBackPressedCallback;
        EditorActivity editorActivity;
        if (i == 2) {
            Log.i("Keyguard-Editor-EditFragment", "onApply: END");
            editorActivityViewModel.updateApplyStatus(0);
            onBackPressedCallback = editFragment.getOnBackPressedCallback();
            Intrinsics.checkNotNull(onBackPressedCallback, "null cannot be cast to non-null type com.miui.keyguard.editor.edit.EditFragment.BackPressedCallback");
            ((EditFragment.BackPressedCallback) onBackPressedCallback).handleOnBackPressed();
            if (!(editFragment.getActivity() instanceof CommonEditorActivity)) {
                FragmentActivity activity = editFragment.getActivity();
                editorActivity = activity instanceof EditorActivity ? (EditorActivity) activity : null;
                if (editorActivity != null) {
                    editorActivity.onApplyEndWhenPinned();
                    return;
                }
                return;
            }
            FragmentActivity activity2 = editFragment.getActivity();
            editorActivity = activity2 instanceof EditorActivity ? (EditorActivity) activity2 : null;
            if (editorActivity != null) {
                editorActivity.onApplyEndFromCommonEditorActivity();
            }
        }
    }
}
