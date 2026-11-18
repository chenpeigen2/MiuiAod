package com.miui.aod.settings;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.recyclerview.widget.GridLayoutManager;
import com.miui.aod.ImageShareReceiver;
import com.miui.aod.R;
import com.miui.aod.Utils;
import com.miui.aod.analy.AnalyticManager;
import com.miui.aod.category.ImageSelectorCategoryInfo;
import com.miui.aod.common.BaseActivity;
import com.miui.aod.common.StyleInfo;
import com.miui.aod.history.EditActionController;
import com.miui.aod.history.GridSpaceItemDecoration;
import com.miui.aod.history.HistoryEditAdapter;
import com.miui.aod.history.HistoryEditViewModel;
import com.miui.aod.util.ActionBarHelper;
import java.util.ArrayList;
import java.util.List;
import miuix.appcompat.app.ProgressDialog;
import miuix.recyclerview.widget.MiuiDefaultItemAnimator;
import miuix.recyclerview.widget.MiuiScaleItemAnimator;
import miuix.recyclerview.widget.RecyclerView;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class HistoryListActivity extends BaseActivity {
    public Dialog mDialog;
    public EditActionController mEditActionController;
    public Handler mHandler;
    public HistoryEditAdapter mHistoryEditAdapter;
    public HistoryEditViewModel mHistoryEditViewModel;
    public OnBackPressedCallback mOnBackCallback;
    public ShareTask mShareTask;
    public final Runnable showLoadingDialogRunnable = new Runnable() { // from class: com.miui.aod.settings.HistoryListActivity$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            HistoryListActivity.this.showLoadingDialog();
        }
    };

    @Override // com.miui.aod.common.BaseActivity
    public boolean needHandleUpdateTime() {
        return true;
    }

    @Override // com.miui.aod.common.BaseActivity
    public boolean useEventBus() {
        return true;
    }

    @Override // com.miui.aod.common.BaseActivity, miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        boolean z = true;
        attributes.layoutInDisplayCutoutMode = 1;
        window.setAttributes(attributes);
        setContentView(R.layout.layout_history_activity);
        this.mHandler = new Handler(getMainLooper());
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.categories_container);
        recyclerView.setItemAnimator(new MiuiScaleItemAnimator());
        HistoryEditAdapter historyEditAdapter = new HistoryEditAdapter(this);
        this.mHistoryEditAdapter = historyEditAdapter;
        int i = historyEditAdapter.firstItemSpace;
        recyclerView.setPadding(i, i, i, i);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new GridLayoutManager(this, Utils.inLargeScreen(this) ? 4 : 3));
        recyclerView.addItemDecoration(new GridSpaceItemDecoration(Utils.inLargeScreen(this) ? 4 : 3, this.mHistoryEditAdapter.itemSpace, false));
        HistoryEditViewModel newInstance = HistoryEditViewModel.newInstance(this);
        this.mHistoryEditViewModel = newInstance;
        newInstance.observe(this, this.mHistoryEditAdapter);
        EditActionController newInstance2 = EditActionController.newInstance(this);
        this.mEditActionController = newInstance2;
        this.mHistoryEditViewModel.observe(this, newInstance2);
        ActionBarHelper.setupOverlayActionBar(this, recyclerView);
        recyclerView.setAdapter(this.mHistoryEditAdapter);
        recyclerView.setItemAnimator(new MiuiDefaultItemAnimator());
        AnalyticManager.getInstance(this).trackAodStyleHistoryPage();
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        OnBackPressedCallback onBackPressedCallback = new OnBackPressedCallback(z) { // from class: com.miui.aod.settings.HistoryListActivity.1
            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                if (HistoryListActivity.this.mEditActionController.isEditMode()) {
                    HistoryListActivity.this.switchEditMode(false);
                } else {
                    setEnabled(false);
                    HistoryListActivity.this.getOnBackPressedDispatcher().onBackPressed();
                }
            }
        };
        this.mOnBackCallback = onBackPressedCallback;
        onBackPressedDispatcher.addCallback(this, onBackPressedCallback);
    }

    @Override // com.miui.aod.common.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        OnBackPressedCallback onBackPressedCallback = this.mOnBackCallback;
        if (onBackPressedCallback != null) {
            onBackPressedCallback.setEnabled(true);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onSwitchModeEvent(HistoryEditViewModel.SwitchModeEvent switchModeEvent) {
        switchEditMode(switchModeEvent.mEnterEditMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchEditMode(boolean z) {
        if (z) {
            this.mEditActionController.enterEditMode();
        } else {
            this.mHistoryEditViewModel.selectAll(false);
            this.mEditActionController.exitEditMode();
        }
        this.mHistoryEditAdapter.switchEditMode(z);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onClickEvent(HistoryEditAdapter.ClickEvent clickEvent) {
        if (this.mEditActionController.isEditMode()) {
            this.mHistoryEditViewModel.switchSelectState(clickEvent.mPosition);
        } else {
            AodStyleSelectActivity.start(this, clickEvent.mData.getCategoryInfo(), "HistoryPage", clickEvent.mView);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onSelectEvent(HistoryEditViewModel.SelectEvent selectEvent) {
        if (this.mEditActionController.isEditMode()) {
            this.mHistoryEditViewModel.selectData(selectEvent.mPosition, selectEvent.mChecked);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onDeleteEvent(HistoryEditViewModel.DeleteEvent deleteEvent) {
        if (this.mEditActionController.isEditMode()) {
            this.mHistoryEditViewModel.delete();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onNoDataEvent(HistoryEditViewModel.NoDataEvent noDataEvent) {
        finish();
    }

    @Override // com.miui.aod.common.BaseActivity
    public void onTimeTick() {
        this.mHistoryEditAdapter.onTimeTick();
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        cancelDialog();
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        cancelShareTask();
    }

    public final void showLoadingDialog() {
        Dialog dialog = this.mDialog;
        if (dialog == null || !dialog.isShowing()) {
            ProgressDialog progressDialog = new ProgressDialog(this);
            progressDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.miui.aod.settings.HistoryListActivity$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    HistoryListActivity.$r8$lambda$fMCMZ7_KYtUzlqfOOosdpHSdHLE(HistoryListActivity.this, dialogInterface);
                }
            });
            progressDialog.setCanceledOnTouchOutside(false);
            progressDialog.setIndeterminate(true);
            this.mDialog = progressDialog;
            progressDialog.show();
        }
    }

    public static /* synthetic */ void $r8$lambda$fMCMZ7_KYtUzlqfOOosdpHSdHLE(HistoryListActivity historyListActivity, DialogInterface dialogInterface) {
        ShareTask shareTask = historyListActivity.mShareTask;
        if (shareTask != null) {
            shareTask.cancel(true);
            historyListActivity.mShareTask = null;
        }
    }

    public final void cancelShareTask() {
        ShareTask shareTask = this.mShareTask;
        if (shareTask != null) {
            shareTask.cancel(true);
            this.mShareTask = null;
        }
    }

    public final void cancelDialog() {
        this.mHandler.removeCallbacks(this.showLoadingDialogRunnable);
        Dialog dialog = this.mDialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.mDialog.cancel();
    }

    public class ShareTask extends AsyncTask<List<StyleInfo>, Void, ArrayList<String>> {

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ ArrayList<String> doInBackground(List<StyleInfo>[] listArr) {
            return doInBackground2((List[]) listArr);
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ void onPostExecute(ArrayList<String> arrayList) {
            onPostExecute2((ArrayList) arrayList);
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
            HistoryListActivity.this.mHandler.postDelayed(HistoryListActivity.this.showLoadingDialogRunnable, 500L);
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public ArrayList doInBackground2(List... listArr) {
            List<String> fillImageUri;
            if (isCancelled() || HistoryListActivity.this.isFinishing() || (fillImageUri = ImageSelectorCategoryInfo.fillImageUri(listArr[0])) == null || fillImageUri.isEmpty()) {
                return null;
            }
            return new ArrayList(fillImageUri);
        }

        /* renamed from: onPostExecute, reason: avoid collision after fix types in other method */
        public void onPostExecute2(ArrayList arrayList) {
            super.onPostExecute(arrayList);
            if (isCancelled() || HistoryListActivity.this.isFinishing() || arrayList == null) {
                return;
            }
            Utils.stepToImageShare(HistoryListActivity.this.getApplicationContext(), arrayList);
            ImageShareReceiver.registerImageShareReceiver(HistoryListActivity.this.getApplicationContext());
        }
    }
}
