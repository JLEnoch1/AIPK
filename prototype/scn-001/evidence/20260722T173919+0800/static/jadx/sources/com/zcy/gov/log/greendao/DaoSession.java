package com.zcy.gov.log.greendao;

import defpackage.a70;
import defpackage.m80;
import java.util.Map;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.c;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

/* JADX INFO: loaded from: classes5.dex */
public class DaoSession extends c {
    private final EventInfoDao eventInfoDao;
    private final a70 eventInfoDaoConfig;
    private final ExitInfoDao exitInfoDao;
    private final a70 exitInfoDaoConfig;
    private final InitInfoDao initInfoDao;
    private final a70 initInfoDaoConfig;
    private final PageInfoDao pageInfoDao;
    private final a70 pageInfoDaoConfig;
    private final PriorityConfigDao priorityConfigDao;
    private final a70 priorityConfigDaoConfig;

    public DaoSession(m80 m80Var, IdentityScopeType identityScopeType, Map<Class<? extends a<?, ?>>, a70> map) {
        super(m80Var);
        a70 a70VarClone = map.get(InitInfoDao.class).clone();
        this.initInfoDaoConfig = a70VarClone;
        a70VarClone.d(identityScopeType);
        a70 a70VarClone2 = map.get(ExitInfoDao.class).clone();
        this.exitInfoDaoConfig = a70VarClone2;
        a70VarClone2.d(identityScopeType);
        a70 a70VarClone3 = map.get(EventInfoDao.class).clone();
        this.eventInfoDaoConfig = a70VarClone3;
        a70VarClone3.d(identityScopeType);
        a70 a70VarClone4 = map.get(PageInfoDao.class).clone();
        this.pageInfoDaoConfig = a70VarClone4;
        a70VarClone4.d(identityScopeType);
        a70 a70VarClone5 = map.get(PriorityConfigDao.class).clone();
        this.priorityConfigDaoConfig = a70VarClone5;
        a70VarClone5.d(identityScopeType);
        InitInfoDao initInfoDao = new InitInfoDao(a70VarClone, this);
        this.initInfoDao = initInfoDao;
        ExitInfoDao exitInfoDao = new ExitInfoDao(a70VarClone2, this);
        this.exitInfoDao = exitInfoDao;
        EventInfoDao eventInfoDao = new EventInfoDao(a70VarClone3, this);
        this.eventInfoDao = eventInfoDao;
        PageInfoDao pageInfoDao = new PageInfoDao(a70VarClone4, this);
        this.pageInfoDao = pageInfoDao;
        PriorityConfigDao priorityConfigDao = new PriorityConfigDao(a70VarClone5, this);
        this.priorityConfigDao = priorityConfigDao;
        registerDao(InitInfo.class, initInfoDao);
        registerDao(ExitInfo.class, exitInfoDao);
        registerDao(EventInfo.class, eventInfoDao);
        registerDao(PageInfo.class, pageInfoDao);
        registerDao(PriorityConfig.class, priorityConfigDao);
    }

    public void clear() {
        this.initInfoDaoConfig.a();
        this.exitInfoDaoConfig.a();
        this.eventInfoDaoConfig.a();
        this.pageInfoDaoConfig.a();
        this.priorityConfigDaoConfig.a();
    }

    public EventInfoDao getEventInfoDao() {
        return this.eventInfoDao;
    }

    public ExitInfoDao getExitInfoDao() {
        return this.exitInfoDao;
    }

    public InitInfoDao getInitInfoDao() {
        return this.initInfoDao;
    }

    public PageInfoDao getPageInfoDao() {
        return this.pageInfoDao;
    }

    public PriorityConfigDao getPriorityConfigDao() {
        return this.priorityConfigDao;
    }
}
