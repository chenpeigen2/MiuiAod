package com.miui.keyguard.editor.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.lifecycle.LiveData;
import com.miui.keyguard.editor.BR;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.history.bean.HistoryItemBean;
import com.miui.keyguard.editor.history.common.BindAdapter;
import com.miui.keyguard.editor.viewmodel.EditHistoryViewModel;
import miuix.androidbasewidget.widget.ProgressBar;
import miuix.internal.widget.RoundFrameLayout;

/* loaded from: classes2.dex */
public class KgLayoutMyTemplateItemBindingImpl extends KgLayoutMyTemplateItemBinding {
    public static final ViewDataBinding.IncludedLayouts sIncludes = null;
    public static final SparseIntArray sViewsWithIds;
    public long mDirtyFlags;
    public final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.keyguard_container, 3);
        sparseIntArray.put(R.id.desk_container, 4);
        sparseIntArray.put(R.id.desk_click_view, 5);
    }

    public KgLayoutMyTemplateItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, sIncludes, sViewsWithIds));
    }

    public KgLayoutMyTemplateItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ProgressBar) objArr[2], (View) objArr[5], (RoundFrameLayout) objArr[4], (RoundFrameLayout) objArr[3], (AppCompatTextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.applyProgress.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvTemplateState.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.mDirtyFlags != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (BR.vm == i) {
            setVm((EditHistoryViewModel) obj);
            return true;
        }
        if (BR.dataBean != i) {
            return false;
        }
        setDataBean((HistoryItemBean) obj);
        return true;
    }

    @Override // com.miui.keyguard.editor.databinding.KgLayoutMyTemplateItemBinding
    public void setVm(EditHistoryViewModel editHistoryViewModel) {
        this.mVm = editHistoryViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.vm);
        super.requestRebind();
    }

    @Override // com.miui.keyguard.editor.databinding.KgLayoutMyTemplateItemBinding
    public void setDataBean(HistoryItemBean historyItemBean) {
        this.mDataBean = historyItemBean;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.dataBean);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangeVmDeleteMode((LiveData) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return onChangeVmNightMode((LiveData) obj, i2);
    }

    private boolean onChangeVmDeleteMode(LiveData liveData, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeVmNightMode(LiveData liveData, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        int i;
        LiveData liveData;
        LiveData liveData2;
        Drawable drawable;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        EditHistoryViewModel editHistoryViewModel = this.mVm;
        HistoryItemBean historyItemBean = this.mDataBean;
        Drawable drawable2 = null;
        int i2 = 0;
        if ((j & 31) != 0) {
            if (editHistoryViewModel != null) {
                liveData2 = editHistoryViewModel.getDeleteMode();
                liveData = editHistoryViewModel.getNightMode();
            } else {
                liveData = null;
                liveData2 = null;
            }
            updateLiveDataRegistration(0, liveData2);
            j2 = 0;
            updateLiveDataRegistration(1, liveData);
            Boolean bool = liveData2 != null ? (Boolean) liveData2.getValue() : null;
            Boolean bool2 = liveData != null ? (Boolean) liveData.getValue() : null;
            z2 = ViewDataBinding.safeUnbox(bool);
            z = ViewDataBinding.safeUnbox(bool2);
            if ((j & 22) != 0) {
                j |= z ? 1088L : 544L;
            }
            if ((j & 22) != 0) {
                i = ViewDataBinding.getColorFromResource(this.applyProgress, z ? R.color.kg_white_30 : R.color.kg_black_30);
                if (z) {
                    j3 = 31;
                    drawable = AppCompatResources.getDrawable(this.mboundView0.getContext(), R.drawable.kg_editor_history_item_bg_dark);
                } else {
                    j3 = 31;
                    drawable = AppCompatResources.getDrawable(this.mboundView0.getContext(), R.drawable.kg_editor_history_item_bg_light);
                }
                drawable2 = drawable;
            } else {
                j3 = 31;
                i = 0;
            }
            long j4 = j & 24;
            if (j4 != 0) {
                boolean z3 = (historyItemBean != null ? historyItemBean.getStatus() : 0) == 1;
                if (j4 != 0) {
                    j |= z3 ? 256L : 128L;
                }
                if (!z3) {
                    i2 = 8;
                }
            }
        } else {
            j2 = 0;
            j3 = 31;
            z = false;
            z2 = false;
            i = 0;
        }
        if ((j & 24) != j2) {
            this.applyProgress.setVisibility(i2);
        }
        if ((j & 22) != j2) {
            if (ViewDataBinding.getBuildSdkInt() >= 21) {
                this.applyProgress.setIndeterminateTintList(Converters.convertColorToColorStateList(i));
            }
            ViewBindingAdapter.setBackground(this.mboundView0, drawable2);
        }
        if ((j & j3) != j2) {
            BindAdapter.updateStatus(this.tvTemplateState, historyItemBean, z, z2);
        }
    }
}
