package com.miui.aod.db;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class ThemeProviderHelper {
    public static final Uri URI_THEME = Uri.parse("content://com.miui.aod.StyleDataProvider/theme");
    public static volatile ThemeProviderHelper sInstance;
    public final Context mContext;
    public final ContentResolver mResolver;

    public static ThemeProviderHelper getInstance(Context context) {
        if (sInstance == null) {
            synchronized (ThemeProviderHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ThemeProviderHelper(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public ThemeProviderHelper(Context context) {
        this.mContext = context;
        this.mResolver = context.getContentResolver();
    }

    public List getAllThemes() {
        Cursor query = this.mResolver.query(URI_THEME, null, null, null, null);
        if (query != null) {
            try {
                if (query.getCount() > 0) {
                    ArrayList arrayList = new ArrayList();
                    while (query.moveToNext()) {
                        arrayList.add(ThemeDbController.getInstance(this.mContext).parseThemeEntity(query));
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

    public ThemeEntity getThemeByIdentity(String str) {
        Cursor query = this.mResolver.query(URI_THEME, null, null, new String[]{str}, null);
        if (query != null) {
            try {
                if (query.getCount() > 0) {
                    query.moveToNext();
                    ThemeEntity parseThemeEntity = ThemeDbController.getInstance(this.mContext).parseThemeEntity(query);
                    query.close();
                    return parseThemeEntity;
                }
            } finally {
            }
        }
        if (query != null) {
            query.close();
        }
        return null;
    }

    public void insert(ThemeEntity themeEntity) {
        if (themeEntity == null) {
            return;
        }
        this.mResolver.insert(URI_THEME, themeEntity.translateToContentValues());
    }

    public void delete(ThemeEntity themeEntity) {
        if (themeEntity == null) {
            return;
        }
        this.mResolver.delete(URI_THEME, "id", new String[]{themeEntity.getName()});
    }

    public void clearTheme() {
        this.mResolver.delete(URI_THEME, null, null);
    }
}
