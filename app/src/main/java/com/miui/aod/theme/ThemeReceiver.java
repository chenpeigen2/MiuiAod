package com.miui.aod.theme;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.miui.aod.AODApplication;
import com.miui.aod.AODStyleController;
import com.miui.aod.Utils;
import com.miui.aod.common.BaseBroadcastReceiver;
import com.miui.aod.db.HistoryEntity;
import com.miui.aod.db.HistoryProviderHelper;
import com.miui.aod.theme.beans.ThemeBean;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* loaded from: classes.dex */
public class ThemeReceiver extends BaseBroadcastReceiver {
    @Override // com.miui.aod.common.BaseBroadcastReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean exists;
        String str;
        boolean z;
        ThemeBean themeBean;
        String str2;
        String str3;
        onReceiveBefore();
        String stringExtra = intent.getStringExtra("theme_path");
        String stringExtra2 = intent.getStringExtra("identity");
        String stringExtra3 = intent.getStringExtra("meta");
        boolean booleanExtra = intent.getBooleanExtra("add_history", true);
        boolean z2 = !booleanExtra;
        boolean booleanExtra2 = intent.getBooleanExtra("is_debug", false);
        boolean booleanExtra3 = intent.getBooleanExtra("is_restore", false);
        boolean booleanExtra4 = intent.getBooleanExtra("hasLockScreen", false);
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = "/data/system/theme/aod";
        }
        if (new File("/data/system/theme_magic/spaod").exists()) {
            exists = true;
            stringExtra = "/data/system/theme_magic/spaod";
            str = "/data/system/theme/aod";
            z = true;
        } else {
            exists = new File(stringExtra).exists();
            str = "/data/system/theme/aod";
            z = false;
        }
        if (!exists || booleanExtra3) {
            String str4 = stringExtra;
            Log.w("AodThemeReceiver", str4 + " themeAodExist " + exists + " isRestore " + booleanExtra3);
            if (str.equals(str4) && booleanExtra3 && (themeBean = AODStyleController.getStyleInfo(context).getThemeBean()) != null && themeBean.mTemporaryTheme == 1) {
                List preHistories = HistoryProviderHelper.getInstance(AODApplication.sInstance).getPreHistories(1);
                if (preHistories.isEmpty()) {
                    str2 = null;
                    str3 = null;
                } else {
                    HistoryEntity historyEntity = (HistoryEntity) preHistories.get(0);
                    str2 = historyEntity.getCateName();
                    str3 = historyEntity.getJsonParameter();
                }
                Utils.setAodUsingCategory(context, str2, str3);
            }
        } else {
            if (TextUtils.isEmpty(stringExtra2)) {
                Log.e("AodThemeReceiver", "onReceive: identity null, generate Random identity");
                stringExtra2 = String.valueOf(Math.abs(new Random().nextLong()));
            }
            Log.w("AodThemeReceiver", "onReceive: identity " + stringExtra2 + " path: " + stringExtra + " meta: " + stringExtra3 + " temporaryTheme " + z2 + " hasLockscreen " + booleanExtra4 + " isDebug " + booleanExtra2);
            ArrayList arrayList = new ArrayList();
            if (Utils.isUri(stringExtra3)) {
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("preview");
                if (stringArrayListExtra == null || stringArrayListExtra.size() <= 0) {
                    Log.e("AodThemeReceiver", "onReceive: preview Array empty!");
                } else {
                    Iterator<String> it = stringArrayListExtra.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (next.contains("preview_aod") || next.contains("preview_spaod")) {
                            arrayList.add(next);
                        }
                    }
                }
            } else {
                String stringExtra4 = intent.getStringExtra("preview");
                if (TextUtils.isEmpty(stringExtra4)) {
                    Log.e("AodThemeReceiver", "onReceive: previewDirPath null");
                } else {
                    File file = new File(stringExtra4);
                    if (!file.exists()) {
                        Log.e("AodThemeReceiver", "onReceive: previewDir not exist");
                    } else {
                        File[] listFiles = file.listFiles();
                        if (listFiles == null || listFiles.length <= 0) {
                            Log.e("AodThemeReceiver", "onReceive: listFiles null or empty ");
                        } else {
                            for (File file2 : listFiles) {
                                if (file2.getName().contains("preview_aod") || file2.getName().contains("preview_spaod")) {
                                    arrayList.add(file2.getAbsolutePath());
                                }
                            }
                        }
                    }
                }
            }
            ThemeDataManager.getInstance(context).loadTheme(stringExtra, stringExtra2, stringExtra3, arrayList, !booleanExtra || booleanExtra2, z);
            if (!booleanExtra4) {
                Utils.setFsAodStyle(context, 0);
            }
        }
        onReceiveAfter();
    }
}
