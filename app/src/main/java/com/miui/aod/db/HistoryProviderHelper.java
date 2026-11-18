package com.miui.aod.db;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import com.miui.aod.category.CategoryConstants;
import com.miui.aod.category.CategoryFactory;
import com.miui.aod.common.StyleInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class HistoryProviderHelper {
    public static Uri URI_HISTORY = Uri.parse("content://com.miui.aod.StyleDataProvider/history");
    public static volatile HistoryProviderHelper sInstance;
    public final Context mContext;
    public final ContentResolver mResolver;

    public static HistoryProviderHelper getInstance(Context context) {
        if (sInstance == null) {
            synchronized (HistoryProviderHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new HistoryProviderHelper(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public HistoryProviderHelper(Context context) {
        this.mContext = context;
        this.mResolver = context.getContentResolver();
    }

    public List getAllHistories() {
        Cursor query = this.mResolver.query(URI_HISTORY, null, null, null, null);
        if (query != null) {
            try {
                if (query.getCount() > 0) {
                    ArrayList arrayList = new ArrayList();
                    HistoryDbController historyDbController = HistoryDbController.getInstance(this.mContext);
                    while (query.moveToNext()) {
                        arrayList.add(historyDbController.parseHistoryEntity(query));
                    }
                    query.close();
                    return arrayList;
                }
            } catch (Throwable th) {
                if (query == null) {
                    throw th;
                }
                try {
                    query.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        List list = Collections.EMPTY_LIST;
        if (query != null) {
            query.close();
        }
        return list;
    }

    public int getHistoryCount() {
        Cursor query = this.mResolver.query(URI_HISTORY, null, null, null, null);
        if (query == null) {
            if (query != null) {
                query.close();
            }
            return 0;
        }
        try {
            int count = query.getCount();
            query.close();
            return count;
        } finally {
        }
    }

    public List getPreHistories(int i) {
        Cursor query = this.mResolver.query(URI_HISTORY, null, null, null, null);
        if (query != null) {
            try {
                if (query.getCount() > 0) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (query.moveToNext()) {
                            arrayList.add(HistoryEntity.translateFromCursor(query));
                            if (arrayList.size() >= i) {
                                break;
                            }
                        }
                        query.close();
                        return arrayList;
                    } catch (Exception unused) {
                        List list = Collections.EMPTY_LIST;
                        query.close();
                        return list;
                    }
                }
            } finally {
            }
        }
        List list2 = Collections.EMPTY_LIST;
        if (query != null) {
            query.close();
        }
        return list2;
    }

    public List getAllHistoriesWithCateName(String str) {
        Cursor query = this.mResolver.query(URI_HISTORY, null, "cateName", new String[]{str}, null);
        if (query != null) {
            try {
                if (query.getCount() > 0) {
                    ArrayList arrayList = new ArrayList();
                    while (query.moveToNext()) {
                        arrayList.add(HistoryDbController.getInstance(this.mContext).parseHistoryEntity(query));
                    }
                    query.close();
                    return arrayList;
                }
            } catch (Throwable th) {
                if (query == null) {
                    throw th;
                }
                try {
                    query.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        List list = Collections.EMPTY_LIST;
        if (query != null) {
            query.close();
        }
        return list;
    }

    public void insert(HistoryEntity historyEntity) {
        if (historyEntity == null) {
            return;
        }
        this.mResolver.insert(URI_HISTORY, historyEntity.translateToContentValues());
    }

    public void insert(String str, String str2) {
        List<HistoryEntity> allHistoriesWithCateName = getAllHistoriesWithCateName(str);
        StyleInfo createStyleInfo = CategoryFactory.createStyleInfo(this.mContext, str, str2);
        ArrayList arrayList = new ArrayList();
        for (HistoryEntity historyEntity : allHistoriesWithCateName) {
            if (CategoryFactory.createStyleInfo(this.mContext, historyEntity.getCateName(), historyEntity.getJsonParameter()).isSameHistoryRecord(createStyleInfo)) {
                arrayList.add(historyEntity);
            }
        }
        deleteOldHistory(arrayList);
        insert(new HistoryEntity(null, Long.valueOf(System.currentTimeMillis()), str, str2));
        try {
            Cursor query = this.mResolver.query(URI_HISTORY, null, null, null, "asc");
            if (query != null) {
                try {
                    int count = query.getCount() - 50;
                    arrayList.clear();
                    if (count > 0) {
                        int i = 0;
                        while (query.moveToNext()) {
                            arrayList.add(HistoryDbController.getInstance(this.mContext).parseHistoryEntity(query));
                            i++;
                            if (i >= count) {
                                break;
                            }
                        }
                        delete(arrayList);
                    }
                } finally {
                }
            }
            if (query != null) {
                query.close();
            }
        } catch (Exception e) {
            Log.e("HistoryProviderHelper", "error...", e);
        }
    }

    public final void deleteOldHistory(List list) {
        delete(list, false);
    }

    public void delete(List list) {
        delete(list, true);
    }

    public final void delete(List list, boolean z) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HistoryEntity historyEntity = (HistoryEntity) it.next();
            StyleInfo createStyleInfo = CategoryFactory.createStyleInfo(this.mContext, historyEntity.getCateName(), historyEntity.getJsonParameter());
            if (createStyleInfo != null) {
                createStyleInfo.onDeleteHistoryRecord(this.mContext);
                if (z && createStyleInfo.getThemeBean() != null) {
                    arrayList.add(createStyleInfo.getThemeBean().mIdentity);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            String[] strArr = new String[size];
            for (int i = 0; i < size; i++) {
                strArr[i] = (String) arrayList.get(i);
            }
            this.mResolver.delete(ThemeProviderHelper.URI_THEME, "id", strArr);
        }
        String[] createHistoryIdArray = StyleDataProvider.createHistoryIdArray(list);
        if (createHistoryIdArray == null || createHistoryIdArray.length <= 0) {
            return;
        }
        this.mResolver.delete(URI_HISTORY, "id", createHistoryIdArray);
    }

    public void clearHistory() {
        this.mResolver.delete(URI_HISTORY, null, null);
    }

    public void clearSuperWallpaperHistory() {
        this.mResolver.delete(URI_HISTORY, "cateName", new String[]{CategoryConstants.CATEGORY_SUPER_WALLPAPER});
    }
}
