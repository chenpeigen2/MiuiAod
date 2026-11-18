package com.miui.aod.db;

import java.util.Map;
import org.greenrobot.greendao.AbstractDaoSession;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import org.greenrobot.greendao.internal.DaoConfig;

/* loaded from: classes.dex */
public class DaoSession extends AbstractDaoSession {
    public final HistoryEntityDao historyEntityDao;
    public final DaoConfig historyEntityDaoConfig;
    public final ThemeEntityDao themeEntityDao;
    public final DaoConfig themeEntityDaoConfig;

    public DaoSession(Database database, IdentityScopeType identityScopeType, Map map) {
        super(database);
        DaoConfig clone = ((DaoConfig) map.get(HistoryEntityDao.class)).clone();
        this.historyEntityDaoConfig = clone;
        clone.initIdentityScope(identityScopeType);
        DaoConfig clone2 = ((DaoConfig) map.get(ThemeEntityDao.class)).clone();
        this.themeEntityDaoConfig = clone2;
        clone2.initIdentityScope(identityScopeType);
        HistoryEntityDao historyEntityDao = new HistoryEntityDao(clone, this);
        this.historyEntityDao = historyEntityDao;
        ThemeEntityDao themeEntityDao = new ThemeEntityDao(clone2, this);
        this.themeEntityDao = themeEntityDao;
        registerDao(HistoryEntity.class, historyEntityDao);
        registerDao(ThemeEntity.class, themeEntityDao);
    }

    public HistoryEntityDao getHistoryEntityDao() {
        return this.historyEntityDao;
    }

    public ThemeEntityDao getThemeEntityDao() {
        return this.themeEntityDao;
    }
}
