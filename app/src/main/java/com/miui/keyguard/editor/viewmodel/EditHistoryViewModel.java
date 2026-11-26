package com.miui.keyguard.editor.viewmodel;

import android.content.Context;
import android.util.Log;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.miui.keyguard.editor.EditorActivity;
import com.miui.keyguard.editor.EditorApplicationProxy;
import com.miui.keyguard.editor.homepage.model.CrossListDataModel;
import com.miui.keyguard.editor.utils.DeviceScreenshotHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: EditHistoryViewModel.kt */
@Metadata
/* loaded from: classes2.dex */
public final class EditHistoryViewModel extends ViewModel {
    public static final Companion Companion = new Companion(null);
    public MutableLiveData _currentTemplatePosition;
    public final MutableLiveData _deleteMode;
    public final MutableLiveData _historyListLiveData;
    public final MutableLiveData _nightMode;
    public final MutableLiveData _selectAllLiveData;
    public final MutableLiveData _selectedListLiveData;
    public LiveData currentTemplatePosition;
    public final LiveData deleteMode;
    public final MutableLiveData historyCountLiveData;
    public final LiveData historyListLiveData;
    public CrossListDataModel mDataModel;
    public final LiveData nightMode;
    public final LiveData selectAll;
    public final LiveData selectedListLiveData;

    public EditHistoryViewModel() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._nightMode = mutableLiveData;
        this.nightMode = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._deleteMode = mutableLiveData2;
        this.deleteMode = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this._currentTemplatePosition = mutableLiveData3;
        this.currentTemplatePosition = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this._selectedListLiveData = mutableLiveData4;
        this.selectedListLiveData = mutableLiveData4;
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        this._historyListLiveData = mutableLiveData5;
        this.historyListLiveData = mutableLiveData5;
        this.historyCountLiveData = new MutableLiveData();
        MutableLiveData mutableLiveData6 = new MutableLiveData();
        this._selectAllLiveData = mutableLiveData6;
        this.selectAll = mutableLiveData6;
    }

    public final LiveData getNightMode() {
        return this.nightMode;
    }

    public final LiveData getDeleteMode() {
        return this.deleteMode;
    }

    public final LiveData getCurrentTemplatePosition() {
        return this.currentTemplatePosition;
    }

    public final LiveData getSelectedListLiveData() {
        return this.selectedListLiveData;
    }

    public final LiveData getHistoryListLiveData() {
        return this.historyListLiveData;
    }

    public final LiveData getSelectAll() {
        return this.selectAll;
    }

    public final void updateNightMode(boolean z) {
        this._nightMode.setValue(Boolean.valueOf(z));
    }

    public final void updateDeleteMode(boolean z) {
        this._deleteMode.setValue(Boolean.valueOf(z));
    }

    public final void updateCurrentTemplatePosition(int i) {
        this._currentTemplatePosition.setValue(Integer.valueOf(i));
    }

    public final void updateSelectedList(List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this._selectedListLiveData.setValue(data);
        MutableLiveData mutableLiveData = this._selectAllLiveData;
        int size = data.size();
        Integer num = (Integer) this.historyCountLiveData.getValue();
        mutableLiveData.setValue(Boolean.valueOf(num != null && size == num.intValue()));
    }

    public final void updateHistoryCount() {
        Integer num;
        MutableLiveData mutableLiveData = this.historyCountLiveData;
        Integer num2 = (Integer) mutableLiveData.getValue();
        if (num2 != null) {
            int intValue = num2.intValue();
            List list = (List) this._selectedListLiveData.getValue();
            num = Integer.valueOf(intValue - (list != null ? list.size() : 0));
        } else {
            num = null;
        }
        mutableLiveData.setValue(num);
    }

    public final void loadHistoryData(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt.launch(Companion.getCoroutineScope(context), null, null, new EditHistoryViewModel$loadHistoryData$1(this, context, null));
    }

    public final void ensureDataModel(Context context) {
        if (this.mDataModel == null) {
            this.mDataModel = new CrossListDataModel(context, EditorApplicationProxy.Companion.getCrossListPreloader());
        }
    }

    /* compiled from: EditHistoryViewModel.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final CoroutineScope getCoroutineScope(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (context instanceof LifecycleOwner) {
                return LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) context);
            }
            if (context instanceof DeviceScreenshotHelper.ScreenshotContext) {
                return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
            }
            throw new IllegalArgumentException("error context " + context);
        }

        public final EditHistoryViewModel getViewModel(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            EditorActivity editorActivity = context instanceof EditorActivity ? (EditorActivity) context : null;
            if (editorActivity == null) {
                Log.d("EditHistoryViewModel", "Convert context error:" + context);
                return null;
            }
            return (EditHistoryViewModel) new ViewModelProvider(editorActivity).get(EditHistoryViewModel.class);
        }
    }
}
