package defpackage;

import android.content.Context;
import com.zcy.gov.log.greendao.DaoMaster;
import com.zcy.gov.log.greendao.DaoSession;
import com.zcy.gov.log.greendao.EventInfo;
import com.zcy.gov.log.greendao.EventInfoDao;
import com.zcy.gov.log.greendao.ExitInfo;
import com.zcy.gov.log.greendao.ExitInfoDao;
import com.zcy.gov.log.greendao.InitInfo;
import com.zcy.gov.log.greendao.InitInfoDao;
import com.zcy.gov.log.greendao.PageInfo;
import com.zcy.gov.log.greendao.PageInfoDao;
import com.zcy.gov.log.greendao.PriorityConfig;
import com.zcy.gov.log.greendao.PriorityConfigDao;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class y60 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static y60 f28307b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DaoSession f28308a;

    public static y60 y() {
        if (f28307b == null) {
            synchronized (y60.class) {
                if (f28307b == null) {
                    f28307b = new y60();
                }
            }
        }
        return f28307b;
    }

    public List<PageInfo> A(int i, int i2) {
        return l().queryBuilder(PageInfo.class).m(i).k(i2).l();
    }

    public long B() {
        return l().queryBuilder(PageInfo.class).h();
    }

    public long C(int i) {
        return l().queryBuilder(PageInfo.class).o(PageInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).h();
    }

    public int D(String str, String str2) {
        PriorityConfig priorityConfig = (PriorityConfig) l().queryBuilder(PriorityConfig.class).o(l().queryBuilder(PriorityConfig.class).a(PriorityConfigDao.Properties.Type.a(str), PriorityConfigDao.Properties.Name.a(str2), new rd4[0]), new rd4[0]).n();
        if (priorityConfig == null) {
            oz1.a("LogHelper#DBHelper#", "getPriorityConfig ... type: " + str + " name:" + str2 + " new priority: -1");
            return -1;
        }
        oz1.a("LogHelper#DBHelper#", "getPriorityConfig ... type: " + str + " name:" + str2 + " new priority:" + priorityConfig.getPriority());
        return priorityConfig.getPriority().intValue();
    }

    public long E(int i) {
        long jH = l().queryBuilder(InitInfo.class).o(InitInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).h();
        long jH2 = l().queryBuilder(PageInfo.class).o(PageInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).h();
        return jH + jH2 + l().queryBuilder(EventInfo.class).o(EventInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).h() + l().queryBuilder(ExitInfo.class).o(ExitInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).h() + 0;
    }

    public void F(Context context) {
        this.f28308a = new DaoMaster(new d90(context, "zcy.android.log.db", null).getWritableDb()).newSession();
    }

    public void G(String str, int i) {
        List<InitInfo> listL = l().queryBuilder(InitInfo.class).o(InitInfoDao.Properties.LogType.a(str), new rd4[0]).l();
        if (listL != null && listL.size() > 0) {
            for (InitInfo initInfo : listL) {
                oz1.a("LogHelper#DBHelper#", "updatePriorityByLogType ... LogTypeInit... do update");
                initInfo.setPriority(Integer.valueOf(i));
                l().getInitInfoDao().update(initInfo);
            }
        }
        List<ExitInfo> listL2 = l().queryBuilder(ExitInfo.class).o(ExitInfoDao.Properties.LogType.a(str), new rd4[0]).l();
        if (listL2 != null && listL2.size() > 0) {
            for (ExitInfo exitInfo : listL2) {
                oz1.a("LogHelper#DBHelper#", "updatePriorityByLogType ... LogTypeExit... do update");
                exitInfo.setPriority(Integer.valueOf(i));
                l().getExitInfoDao().update(exitInfo);
            }
        }
        List<PageInfo> listL3 = l().queryBuilder(PageInfo.class).o(PageInfoDao.Properties.LogType.a(str), new rd4[0]).l();
        if (listL3 != null && listL3.size() > 0) {
            for (PageInfo pageInfo : listL3) {
                oz1.a("LogHelper#DBHelper#", "updatePriorityByLogType ... LogTypePageEnter or LogTypePageLeave... do update ");
                pageInfo.setPriority(Integer.valueOf(i));
                l().getPageInfoDao().update(pageInfo);
            }
        }
        List<EventInfo> listL4 = l().queryBuilder(EventInfo.class).o(EventInfoDao.Properties.LogType.a(str), new rd4[0]).l();
        if (listL4 == null || listL4.size() <= 0) {
            return;
        }
        for (EventInfo eventInfo : listL4) {
            oz1.a("LogHelper#DBHelper#", "updatePriorityByLogType ... LogTypePageCustomevent... do update ");
            eventInfo.setPriority(Integer.valueOf(i));
            l().getEventInfoDao().update(eventInfo);
        }
    }

    public void H(String str, int i) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length == 3) {
            List<EventInfo> listL = l().queryBuilder(EventInfo.class).o(l().queryBuilder(EventInfo.class).a(EventInfoDao.Properties.UtmCnt_b.a(strArrSplit[0]), EventInfoDao.Properties.UtmCnt_c.a(strArrSplit[1]), EventInfoDao.Properties.UtmCnt_d.a(strArrSplit[2])), new rd4[0]).l();
            if (listL == null || listL.size() <= 0) {
                return;
            }
            for (EventInfo eventInfo : listL) {
                oz1.a("LogHelper#DBHelper#", "updatePriorityByPosition ... (custom) do update ");
                eventInfo.setPriority(Integer.valueOf(i));
                l().getEventInfoDao().update(eventInfo);
            }
        }
    }

    public void I(int i, int i2) {
        List<InitInfo> listL = l().queryBuilder(InitInfo.class).o(InitInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).l();
        if (listL != null && listL.size() > 0) {
            for (InitInfo initInfo : listL) {
                oz1.a("LogHelper#DBHelper#", "updatePriorityByPriority ... (init) do update ");
                initInfo.setPriority(Integer.valueOf(i2));
                l().getInitInfoDao().update(initInfo);
            }
        }
        List<ExitInfo> listL2 = l().queryBuilder(ExitInfo.class).o(ExitInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).l();
        if (listL2 != null && listL2.size() > 0) {
            for (ExitInfo exitInfo : listL2) {
                oz1.a("LogHelper#DBHelper#", "updatePriorityByPriority ... (exit) do update ");
                exitInfo.setPriority(Integer.valueOf(i2));
                l().getExitInfoDao().update(exitInfo);
            }
        }
        List<PageInfo> listL3 = l().queryBuilder(PageInfo.class).o(PageInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).l();
        if (listL3 != null && listL3.size() > 0) {
            for (PageInfo pageInfo : listL3) {
                oz1.a("LogHelper#DBHelper#", "updatePriorityByPriority ... (page) do update ");
                pageInfo.setPriority(Integer.valueOf(i2));
                l().getPageInfoDao().update(pageInfo);
            }
        }
        List<EventInfo> listL4 = l().queryBuilder(EventInfo.class).o(EventInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).l();
        if (listL4 == null || listL4.size() <= 0) {
            return;
        }
        for (EventInfo eventInfo : listL4) {
            oz1.a("LogHelper#DBHelper#", "updatePriorityByPriority ... (custom) do update ");
            eventInfo.setPriority(Integer.valueOf(i2));
            l().getEventInfoDao().update(eventInfo);
        }
    }

    public void a(String str, String str2, int i) {
        PriorityConfig priorityConfig = new PriorityConfig(null, str, str2, Integer.valueOf(i));
        y().l().getPriorityConfigDao().save(priorityConfig);
        oz1.a("LogHelper#DBHelper#", "addPriorityConfig ... dbId: " + y().l().getPriorityConfigDao().getKey(priorityConfig).longValue());
    }

    public void b(int i) {
        List<InitInfo> listL = l().queryBuilder(InitInfo.class).o(InitInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).l();
        if (listL != null && listL.size() > 0) {
            for (InitInfo initInfo : listL) {
                oz1.a("LogHelper#DBHelper#", "clearInvalidRecord ... (init) do delete ");
                l().getInitInfoDao().delete(initInfo);
            }
        }
        List<ExitInfo> listL2 = l().queryBuilder(ExitInfo.class).o(ExitInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).l();
        if (listL2 != null && listL2.size() > 0) {
            for (ExitInfo exitInfo : listL2) {
                oz1.a("LogHelper#DBHelper#", "clearInvalidRecord ... (exit) do delete ");
                l().getExitInfoDao().delete(exitInfo);
            }
        }
        List<PageInfo> listL3 = l().queryBuilder(PageInfo.class).o(PageInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).l();
        if (listL3 != null && listL3.size() > 0) {
            for (PageInfo pageInfo : listL3) {
                oz1.a("LogHelper#DBHelper#", "clearInvalidRecord ... (page) do delete ");
                l().getPageInfoDao().delete(pageInfo);
            }
        }
        List<EventInfo> listL4 = l().queryBuilder(EventInfo.class).o(EventInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).l();
        if (listL4 == null || listL4.size() <= 0) {
            return;
        }
        for (EventInfo eventInfo : listL4) {
            oz1.a("LogHelper#DBHelper#", "clearInvalidRecord ... (custom) do delete ");
            l().getEventInfoDao().delete(eventInfo);
        }
    }

    public void c() {
        oz1.a("LogHelper#DBHelper#", "clearPriorityConfigs ... size: " + l().getPriorityConfigDao().count());
        l().getPriorityConfigDao().deleteAll();
        oz1.a("LogHelper#DBHelper#", "clearPriorityConfigs ... newSize: " + l().getPriorityConfigDao().count());
    }

    public void d(long j) {
        l().getEventInfoDao().deleteByKey(Long.valueOf(j));
    }

    public void e(List<EventInfo> list) {
        oz1.a("LogHelper#DBHelper#", "deleteEventInfoList ... size: " + list.size());
        for (int i = 0; i < list.size(); i++) {
            oz1.a("LogHelper#DBHelper#", "delete ... index:" + i);
            l().getEventInfoDao().delete(list.get(i));
        }
    }

    public void f(long j) {
        l().getExitInfoDao().deleteByKey(Long.valueOf(j));
    }

    public void g(List<ExitInfo> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        oz1.a("LogHelper#DBHelper#", "deleteExitInfoList ... size: " + list.size());
        for (int i = 0; i < list.size(); i++) {
            oz1.a("LogHelper#DBHelper#", "delete ... index:" + i);
            l().getExitInfoDao().delete(list.get(i));
        }
    }

    public void h(long j) {
        l().getInitInfoDao().deleteByKey(Long.valueOf(j));
    }

    public void i(List<InitInfo> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        oz1.a("LogHelper#DBHelper#", "deleteInitInfoList ... size: " + list.size());
        for (int i = 0; i < list.size(); i++) {
            oz1.a("LogHelper#DBHelper#", "delete ... index:" + i);
            l().getInitInfoDao().delete(list.get(i));
        }
    }

    public void j(long j) {
        l().getPageInfoDao().deleteByKey(Long.valueOf(j));
    }

    public void k(List<PageInfo> list) {
        oz1.a("LogHelper#DBHelper#", "deletePageInfoList ... ");
        for (PageInfo pageInfo : list) {
            oz1.a("LogHelper#DBHelper#", "delete  ... ");
            l().getPageInfoDao().delete(pageInfo);
        }
    }

    public DaoSession l() {
        return this.f28308a;
    }

    public EventInfo m(long j) {
        return (EventInfo) l().queryBuilder(EventInfo.class).o(EventInfoDao.Properties.Id.a(Long.valueOf(j)), new rd4[0]).n();
    }

    public List<EventInfo> n(int i, int i2) {
        return l().queryBuilder(EventInfo.class).m(i).k(i2).l();
    }

    public long o() {
        return l().queryBuilder(EventInfo.class).h();
    }

    public long p(int i) {
        return l().queryBuilder(EventInfo.class).o(EventInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).h();
    }

    public ExitInfo q(long j) {
        return (ExitInfo) l().queryBuilder(ExitInfo.class).o(ExitInfoDao.Properties.Id.a(Long.valueOf(j)), new rd4[0]).n();
    }

    public List<ExitInfo> r(int i, int i2) {
        return l().queryBuilder(ExitInfo.class).m(i).k(i2).l();
    }

    public long s() {
        return l().queryBuilder(ExitInfo.class).h();
    }

    public long t(int i) {
        return l().queryBuilder(ExitInfo.class).o(ExitInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).h();
    }

    public InitInfo u(long j) {
        return (InitInfo) l().queryBuilder(InitInfo.class).o(InitInfoDao.Properties.Id.a(Long.valueOf(j)), new rd4[0]).n();
    }

    public List<InitInfo> v(int i, int i2) {
        return l().queryBuilder(InitInfo.class).m(i).k(i2).l();
    }

    public long w() {
        return l().queryBuilder(InitInfo.class).h();
    }

    public long x(int i) {
        return l().queryBuilder(InitInfo.class).o(InitInfoDao.Properties.Priority.a(Integer.valueOf(i)), new rd4[0]).h();
    }

    public PageInfo z(long j) {
        return (PageInfo) l().queryBuilder(PageInfo.class).o(PageInfoDao.Properties.Id.a(Long.valueOf(j)), new rd4[0]).n();
    }
}
