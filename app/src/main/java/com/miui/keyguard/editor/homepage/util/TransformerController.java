package com.miui.keyguard.editor.homepage.util;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.miui.keyguard.editor.homepage.bean.FloorItemBean;
import com.miui.keyguard.editor.homepage.bean.TemplateItemBean;
import com.miui.keyguard.editor.homepage.model.CrossListDataModel;
import com.miui.keyguard.editor.homepage.view.CrossViewPager;
import com.miui.keyguard.editor.view.LockScreenTransformerController;
import com.miui.keyguard.editor.view.TransformerInfo;
import com.miui.keyguard.editor.view.TransformerPositionInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformerController.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TransformerController {
    public final FragmentActivity activity;
    public final CrossViewPager crossViewPager;
    public Bitmap currentHomeTemplateScreenshot;
    public Bitmap currentLockTemplateScreenshot;
    public final CrossListDataModel dataModel;

    public TransformerController(FragmentActivity activity, CrossListDataModel crossListDataModel, CrossViewPager crossViewPager) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(crossViewPager, "crossViewPager");
        this.activity = activity;
        this.dataModel = crossListDataModel;
        this.crossViewPager = crossViewPager;
    }

    public final TransformerInfo generateTransformerInfo(int i, int i2) {
        TemplateItemBean item = this.crossViewPager.getItem(i, i2);
        return new TransformerInfo(item != null ? item.getTitleRes() : null, item != null ? item.getDescriptionRes() : null, generateTransformerPositionInfo(item, true), generateTransformerPositionInfo(this.crossViewPager.getItem(i - 1, i2), true), generateTransformerPositionInfo(this.crossViewPager.getItem(i + 1, i2), true), generateTransformerPositionInfo(this.crossViewPager.getSelectedItemForFloor(i2 + 1), true));
    }

    public final TransformerInfo generateTransformerInfo(List list) {
        if (list.size() < 2) {
            return null;
        }
        FloorItemBean floorItemBean = (FloorItemBean) list.get(0);
        FloorItemBean floorItemBean2 = (FloorItemBean) list.get(1);
        if (floorItemBean.getItems().isEmpty()) {
            return null;
        }
        TemplateItemBean templateItemBean = (TemplateItemBean) floorItemBean.getItems().get(1);
        return new TransformerInfo(templateItemBean.getTitleRes(), templateItemBean.getDescriptionRes(), generateTransformerPositionInfo(templateItemBean, false), generateTransformerPositionInfo((TemplateItemBean) floorItemBean.getItems().get(0), false), floorItemBean.getItems().size() > 2 ? generateTransformerPositionInfo((TemplateItemBean) floorItemBean.getItems().get(2), false) : null, floorItemBean2.getItems().isEmpty() ? null : generateTransformerPositionInfo((TemplateItemBean) floorItemBean2.getItems().get(0), false));
    }

    public final void onDataLoadCompleted(List list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        KeyEventDispatcher.Component component = this.activity;
        if (component instanceof LockScreenTransformerController) {
            ((LockScreenTransformerController) component).onDataLoadCompleted(generateTransformerInfo(list), z);
        }
    }

    public final TransformerPositionInfo generateTransformerPositionInfo(TemplateItemBean templateItemBean, boolean z) {
        Integer valueOf = templateItemBean != null ? Integer.valueOf(templateItemBean.getItemType()) : null;
        if (valueOf != null && valueOf.intValue() == 1) {
            return new TransformerPositionInfo(valueOf.intValue(), this.currentLockTemplateScreenshot, this.currentHomeTemplateScreenshot, null, null, templateItemBean != null ? templateItemBean.getCurrent() : null, 24, null);
        }
        if (valueOf != null && valueOf.intValue() == 2) {
            CrossListDataModel crossListDataModel = this.dataModel;
            boolean isHistoryTemplateExists = crossListDataModel != null ? crossListDataModel.isHistoryTemplateExists(templateItemBean) : false;
            Log.i("Keyguard-Editor-TransformerController", "generateTransformerPositionInfo -> checkHistoryExists = " + z + ", isHistoryTemplateExists = " + isHistoryTemplateExists);
            if (isHistoryTemplateExists || !z) {
                return new TransformerPositionInfo(valueOf.intValue(), null, null, null, templateItemBean, templateItemBean.getCurrent(), 14, null);
            }
            return null;
        }
        if ((valueOf != null && valueOf.intValue() == -1) || ((valueOf != null && valueOf.intValue() == 3) || (valueOf != null && valueOf.intValue() == 4))) {
            return new TransformerPositionInfo(valueOf.intValue(), null, null, null, templateItemBean, null, 46, null);
        }
        return null;
    }
}
