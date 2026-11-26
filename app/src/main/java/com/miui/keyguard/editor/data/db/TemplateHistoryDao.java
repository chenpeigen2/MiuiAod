package com.miui.keyguard.editor.data.db;

import androidx.room.Dao;
import com.miui.keyguard.editor.data.bean.TemplateHistoryConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TemplateHistoryDao.kt */
@Dao
@Metadata
/* loaded from: classes2.dex */
public interface TemplateHistoryDao {
    void addOrReplace(TemplateHistoryConfig templateHistoryConfig);

    void clear();

    void delete(long j);

    void delete(TemplateHistoryConfig templateHistoryConfig);

    void deleteAndUpdate(TemplateHistoryConfig templateHistoryConfig);

    void deleteCurrent();

    void deleteInValid();

    TemplateHistoryConfig getCurrent();

    int getHistoryCount();

    List getInvalidList();

    List getOldestHistory(int i);

    TemplateHistoryConfig query(long j);

    List queryAll();

    List queryAllSupport();

    /* compiled from: TemplateHistoryDao.kt */
    @Metadata
    public static final class DefaultImpls {
        public static void deleteAndUpdate(TemplateHistoryDao templateHistoryDao, TemplateHistoryConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            templateHistoryDao.deleteCurrent();
            templateHistoryDao.addOrReplace(config);
        }
    }
}
