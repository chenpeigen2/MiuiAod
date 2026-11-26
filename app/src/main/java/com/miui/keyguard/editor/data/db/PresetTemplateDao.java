package com.miui.keyguard.editor.data.db;

import androidx.room.Dao;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PresetTemplateDao.kt */
@Dao
@Metadata
/* loaded from: classes2.dex */
public interface PresetTemplateDao {
    int count();

    int deleteAllData();

    void insertAll(List list);

    boolean needUpdate(String str);

    boolean support(String str);

    void updateAll(List list);

    /* compiled from: PresetTemplateDao.kt */
    @Metadata
    public static final class DefaultImpls {
        public static void updateAll(PresetTemplateDao presetTemplateDao, List list) {
            Intrinsics.checkNotNullParameter(list, "list");
            presetTemplateDao.deleteAllData();
            presetTemplateDao.insertAll(list);
        }
    }
}
