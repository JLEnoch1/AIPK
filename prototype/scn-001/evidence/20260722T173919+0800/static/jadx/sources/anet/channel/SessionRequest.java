package anet.channel;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.ConnType;
import anet.channel.entity.EventType;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.AlarmObject;
import anet.channel.statist.SessionConnStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpUrl;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
class SessionRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SessionCenter f1491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f1492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    SessionInfo f1493c;
    volatile Session e;
    private String i;
    private String j;
    private volatile Future k;
    volatile boolean d = false;
    volatile boolean f = false;
    HashMap<SessionGetCallback, c> g = new HashMap<>();
    SessionConnStat h = null;
    private Object l = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    interface IConnCb {
        void onDisConnect(Session session, long j, int i);

        void onFailed(Session session, long j, int i, int i2);

        void onSuccess(Session session, long j);
    }

    class a implements IConnCb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f1494a = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Context f1496c;
        private List<anet.channel.entity.a> d;
        private anet.channel.entity.a e;

        a(Context context, List<anet.channel.entity.a> list, anet.channel.entity.a aVar) {
            this.f1496c = context;
            this.d = list;
            this.e = aVar;
        }

        @Override // anet.channel.SessionRequest.IConnCb
        public void onDisConnect(Session session, long j, int i) {
            SessionInfo sessionInfo;
            boolean zIsAppBackground = GlobalAppRuntimeInfo.isAppBackground();
            ALog.d("awcn.SessionRequest", "Connect Disconnect", this.e.h(), com.umeng.analytics.pro.f.aC, session, Constants.KEY_HOST, SessionRequest.this.a(), "appIsBg", Boolean.valueOf(zIsAppBackground), "isHandleFinish", Boolean.valueOf(this.f1494a));
            SessionRequest sessionRequest = SessionRequest.this;
            sessionRequest.f1492b.b(sessionRequest, session);
            if (this.f1494a) {
                return;
            }
            this.f1494a = true;
            if (session.t) {
                if (zIsAppBackground && ((sessionInfo = SessionRequest.this.f1493c) == null || !sessionInfo.isAccs || AwcnConfig.isAccsSessionCreateForbiddenInBg())) {
                    ALog.e("awcn.SessionRequest", "[onDisConnect]app background, don't Recreate", this.e.h(), com.umeng.analytics.pro.f.aC, session);
                    return;
                }
                if (!NetworkStatusHelper.isConnected()) {
                    ALog.e("awcn.SessionRequest", "[onDisConnect]no network, don't Recreate", this.e.h(), com.umeng.analytics.pro.f.aC, session);
                    return;
                }
                try {
                    ALog.d("awcn.SessionRequest", "session disconnected, try to recreate session", this.e.h(), new Object[0]);
                    SessionInfo sessionInfo2 = SessionRequest.this.f1493c;
                    ThreadPoolExecutorFactory.submitScheduledTask(new i(this, session), (long) (Math.random() * ((double) ((sessionInfo2 == null || !sessionInfo2.isAccs) ? 10000 : AwcnConfig.getAccsReconnectionDelayPeriod()))), TimeUnit.MILLISECONDS);
                } catch (Exception unused) {
                }
            }
        }

        @Override // anet.channel.SessionRequest.IConnCb
        public void onFailed(Session session, long j, int i, int i2) {
            if (ALog.isPrintLog(1)) {
                ALog.d("awcn.SessionRequest", "Connect failed", this.e.h(), com.umeng.analytics.pro.f.aC, session, Constants.KEY_HOST, SessionRequest.this.a(), "isHandleFinish", Boolean.valueOf(this.f1494a));
            }
            if (SessionRequest.this.f) {
                SessionRequest.this.f = false;
                return;
            }
            if (this.f1494a) {
                return;
            }
            this.f1494a = true;
            SessionRequest sessionRequest = SessionRequest.this;
            sessionRequest.f1492b.b(sessionRequest, session);
            if (!session.u || !NetworkStatusHelper.isConnected() || this.d.isEmpty()) {
                SessionRequest.this.c();
                SessionRequest.this.a(session, i, i2);
                synchronized (SessionRequest.this.g) {
                    for (Map.Entry<SessionGetCallback, c> entry : SessionRequest.this.g.entrySet()) {
                        c value = entry.getValue();
                        if (value.f1500b.compareAndSet(false, true)) {
                            ThreadPoolExecutorFactory.removeScheduleTask(value);
                            entry.getKey().onSessionGetFail();
                        }
                    }
                    SessionRequest.this.g.clear();
                }
                return;
            }
            if (ALog.isPrintLog(1)) {
                ALog.d("awcn.SessionRequest", "use next connInfo to create session", this.e.h(), Constants.KEY_HOST, SessionRequest.this.a());
            }
            anet.channel.entity.a aVar = this.e;
            if (aVar.f1572b == aVar.f1573c && (i2 == -2003 || i2 == -2410)) {
                ListIterator<anet.channel.entity.a> listIterator = this.d.listIterator();
                while (listIterator.hasNext()) {
                    if (session.getIp().equals(listIterator.next().f1571a.getIp())) {
                        listIterator.remove();
                    }
                }
            }
            if (anet.channel.strategy.utils.c.b(session.getIp())) {
                ListIterator<anet.channel.entity.a> listIterator2 = this.d.listIterator();
                while (listIterator2.hasNext()) {
                    if (anet.channel.strategy.utils.c.b(listIterator2.next().f1571a.getIp())) {
                        listIterator2.remove();
                    }
                }
            }
            if (!this.d.isEmpty()) {
                anet.channel.entity.a aVarRemove = this.d.remove(0);
                SessionRequest sessionRequest2 = SessionRequest.this;
                Context context = this.f1496c;
                sessionRequest2.a(context, aVarRemove, sessionRequest2.new a(context, this.d, aVarRemove), aVarRemove.h());
                return;
            }
            SessionRequest.this.c();
            SessionRequest.this.a(session, i, i2);
            synchronized (SessionRequest.this.g) {
                for (Map.Entry<SessionGetCallback, c> entry2 : SessionRequest.this.g.entrySet()) {
                    c value2 = entry2.getValue();
                    if (value2.f1500b.compareAndSet(false, true)) {
                        ThreadPoolExecutorFactory.removeScheduleTask(value2);
                        entry2.getKey().onSessionGetFail();
                    }
                }
                SessionRequest.this.g.clear();
            }
        }

        @Override // anet.channel.SessionRequest.IConnCb
        public void onSuccess(Session session, long j) {
            ALog.d("awcn.SessionRequest", "Connect Success", this.e.h(), com.umeng.analytics.pro.f.aC, session, Constants.KEY_HOST, SessionRequest.this.a());
            try {
                if (SessionRequest.this.f) {
                    SessionRequest.this.f = false;
                    session.close(false);
                    return;
                }
                SessionRequest sessionRequest = SessionRequest.this;
                sessionRequest.f1492b.a(sessionRequest, session);
                SessionRequest.this.a(session);
                synchronized (SessionRequest.this.g) {
                    for (Map.Entry<SessionGetCallback, c> entry : SessionRequest.this.g.entrySet()) {
                        c value = entry.getValue();
                        if (value.f1500b.compareAndSet(false, true)) {
                            ThreadPoolExecutorFactory.removeScheduleTask(value);
                            entry.getKey().onSessionGetSuccess(session);
                        }
                    }
                    SessionRequest.this.g.clear();
                }
            } catch (Exception e) {
                ALog.e("awcn.SessionRequest", "[onSuccess]:", this.e.h(), e, new Object[0]);
            } finally {
                SessionRequest.this.c();
            }
        }
    }

    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f1497a;

        b(String str) {
            this.f1497a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SessionRequest.this.d) {
                ALog.e("awcn.SessionRequest", "Connecting timeout!!! reset status!", this.f1497a, new Object[0]);
                SessionConnStat sessionConnStat = SessionRequest.this.h;
                sessionConnStat.ret = 2;
                sessionConnStat.totalTime = System.currentTimeMillis() - SessionRequest.this.h.start;
                if (SessionRequest.this.e != null) {
                    SessionRequest.this.e.u = false;
                    SessionRequest.this.e.close();
                    SessionRequest sessionRequest = SessionRequest.this;
                    sessionRequest.h.syncValueFromSession(sessionRequest.e);
                }
                AppMonitor.getInstance().commitStat(SessionRequest.this.h);
                SessionRequest.this.a(false);
            }
        }
    }

    protected class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SessionGetCallback f1499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        AtomicBoolean f1500b = new AtomicBoolean(false);

        protected c(SessionGetCallback sessionGetCallback) {
            this.f1499a = null;
            this.f1499a = sessionGetCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1500b.compareAndSet(false, true)) {
                ALog.e("awcn.SessionRequest", "get session timeout", null, new Object[0]);
                synchronized (SessionRequest.this.g) {
                    SessionRequest.this.g.remove(this.f1499a);
                }
                this.f1499a.onSessionGetFail();
            }
        }
    }

    SessionRequest(String str, SessionCenter sessionCenter) {
        this.i = str;
        String strSubstring = str.substring(str.indexOf(HttpConstant.SCHEME_SPLIT) + 3);
        this.j = strSubstring;
        this.f1491a = sessionCenter;
        this.f1493c = sessionCenter.g.b(strSubstring);
        this.f1492b = sessionCenter.e;
    }

    protected synchronized void b(Context context, int i, String str, SessionGetCallback sessionGetCallback, long j) {
        Session sessionA = this.f1492b.a(this, i);
        if (sessionA != null) {
            ALog.d("awcn.SessionRequest", "Available Session exist!!!", str, new Object[0]);
            sessionGetCallback.onSessionGetSuccess(sessionA);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = anet.channel.util.i.a(null);
        }
        ALog.d("awcn.SessionRequest", "SessionRequest start", str, Constants.KEY_HOST, this.i, "type", Integer.valueOf(i));
        if (this.d) {
            ALog.d("awcn.SessionRequest", "session connecting", str, Constants.KEY_HOST, a());
            if (b() == i) {
                c cVar = new c(sessionGetCallback);
                synchronized (this.g) {
                    this.g.put(sessionGetCallback, cVar);
                }
                ThreadPoolExecutorFactory.submitScheduledTask(cVar, j, TimeUnit.MILLISECONDS);
            } else {
                sessionGetCallback.onSessionGetFail();
            }
            return;
        }
        a(true);
        this.k = ThreadPoolExecutorFactory.submitScheduledTask(new b(str), 45L, TimeUnit.SECONDS);
        SessionConnStat sessionConnStat = new SessionConnStat();
        this.h = sessionConnStat;
        sessionConnStat.start = System.currentTimeMillis();
        if (!NetworkStatusHelper.isConnected()) {
            if (ALog.isPrintLog(1)) {
                ALog.d("awcn.SessionRequest", "network is not available, can't create session", str, "isConnected", Boolean.valueOf(NetworkStatusHelper.isConnected()));
            }
            c();
            throw new RuntimeException("no network");
        }
        List<IConnStrategy> listA = a(i, str);
        if (listA.isEmpty()) {
            ALog.i("awcn.SessionRequest", "no avalible strategy, can't create session", str, Constants.KEY_HOST, this.i, "type", Integer.valueOf(i));
            c();
            throw new NoAvailStrategyException("no avalible strategy");
        }
        List<anet.channel.entity.a> listA2 = a(listA, str);
        try {
            anet.channel.entity.a aVarRemove = listA2.remove(0);
            a(context, aVarRemove, new a(context, listA2, aVarRemove), aVarRemove.h());
            c cVar2 = new c(sessionGetCallback);
            synchronized (this.g) {
                this.g.put(sessionGetCallback, cVar2);
            }
            ThreadPoolExecutorFactory.submitScheduledTask(cVar2, j, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
            c();
        }
        return;
    }

    void c() {
        a(false);
        synchronized (this.l) {
            this.l.notifyAll();
        }
    }

    protected String a() {
        return this.i;
    }

    void a(boolean z) {
        this.d = z;
        if (z) {
            return;
        }
        if (this.k != null) {
            this.k.cancel(true);
            this.k = null;
        }
        this.e = null;
    }

    private void c(Session session, int i, String str) {
        SessionInfo sessionInfo = this.f1493c;
        if (sessionInfo == null || !sessionInfo.isAccs) {
            return;
        }
        ALog.e("awcn.SessionRequest", "sendConnectInfoToAccsByCallBack", null, new Object[0]);
        Intent intent = new Intent("com.taobao.ACCS_CONNECT_INFO");
        intent.putExtra("command", 103);
        intent.putExtra(Constants.KEY_HOST, session.getHost());
        intent.putExtra(Constants.KEY_CENTER_HOST, true);
        boolean zIsAvailable = session.isAvailable();
        if (!zIsAvailable) {
            intent.putExtra("errorCode", i);
            intent.putExtra(Constants.KEY_ERROR_DETAIL, str);
        }
        intent.putExtra(Constants.KEY_CONNECT_AVAILABLE, zIsAvailable);
        intent.putExtra(Constants.KEY_TYPE_INAPP, true);
        this.f1491a.h.notifyListener(intent);
    }

    protected synchronized void a(Context context, int i, String str, SessionGetCallback sessionGetCallback, long j) {
        Session sessionA = this.f1492b.a(this, i);
        if (sessionA != null) {
            ALog.d("awcn.SessionRequest", "Available Session exist!!!", str, new Object[0]);
            if (sessionGetCallback != null) {
                sessionGetCallback.onSessionGetSuccess(sessionA);
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = anet.channel.util.i.a(null);
        }
        ALog.d("awcn.SessionRequest", "SessionRequest start", str, Constants.KEY_HOST, this.i, "type", Integer.valueOf(i));
        if (this.d) {
            ALog.d("awcn.SessionRequest", "session connecting", str, Constants.KEY_HOST, a());
            if (sessionGetCallback != null) {
                if (b() == i) {
                    c cVar = new c(sessionGetCallback);
                    synchronized (this.g) {
                        this.g.put(sessionGetCallback, cVar);
                    }
                    ThreadPoolExecutorFactory.submitScheduledTask(cVar, j, TimeUnit.MILLISECONDS);
                } else {
                    sessionGetCallback.onSessionGetFail();
                }
            }
            return;
        }
        a(true);
        this.k = ThreadPoolExecutorFactory.submitScheduledTask(new b(str), 45L, TimeUnit.SECONDS);
        SessionConnStat sessionConnStat = new SessionConnStat();
        this.h = sessionConnStat;
        sessionConnStat.start = System.currentTimeMillis();
        if (!NetworkStatusHelper.isConnected()) {
            if (ALog.isPrintLog(1)) {
                ALog.d("awcn.SessionRequest", "network is not available, can't create session", str, "isConnected", Boolean.valueOf(NetworkStatusHelper.isConnected()));
            }
            c();
            throw new RuntimeException("no network");
        }
        List<IConnStrategy> listA = a(i, str);
        if (!listA.isEmpty()) {
            List<anet.channel.entity.a> listA2 = a(listA, str);
            try {
                anet.channel.entity.a aVarRemove = listA2.remove(0);
                a(context, aVarRemove, new a(context, listA2, aVarRemove), aVarRemove.h());
                if (sessionGetCallback != null) {
                    c cVar2 = new c(sessionGetCallback);
                    synchronized (this.g) {
                        this.g.put(sessionGetCallback, cVar2);
                    }
                    ThreadPoolExecutorFactory.submitScheduledTask(cVar2, j, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable unused) {
                c();
            }
            return;
        }
        ALog.i("awcn.SessionRequest", "no avalible strategy, can't create session", str, Constants.KEY_HOST, this.i, "type", Integer.valueOf(i));
        c();
        throw new NoAvailStrategyException("no avalible strategy");
    }

    protected void b(boolean z) {
        ALog.d("awcn.SessionRequest", "closeSessions", this.f1491a.f1488c, Constants.KEY_HOST, this.i, "autoCreate", Boolean.valueOf(z));
        if (!z && this.e != null) {
            this.e.u = false;
            this.e.close(false);
        }
        List<Session> listA = this.f1492b.a(this);
        if (listA != null) {
            for (Session session : listA) {
                if (session != null) {
                    session.close(z);
                }
            }
        }
    }

    void a(Session session) {
        AlarmObject alarmObject = new AlarmObject();
        alarmObject.module = "networkPrefer";
        alarmObject.modulePoint = bt.bn;
        alarmObject.arg = this.i;
        alarmObject.isSuccess = true;
        AppMonitor.getInstance().commitAlarm(alarmObject);
        this.h.syncValueFromSession(session);
        SessionConnStat sessionConnStat = this.h;
        sessionConnStat.ret = 1;
        sessionConnStat.totalTime = System.currentTimeMillis() - this.h.start;
        AppMonitor.getInstance().commitStat(this.h);
    }

    protected int b() {
        Session session = this.e;
        if (session != null) {
            return session.j.getType();
        }
        return -1;
    }

    private void b(Session session, int i, String str) {
        SessionInfo sessionInfo;
        Context context = GlobalAppRuntimeInfo.getContext();
        if (context == null || (sessionInfo = this.f1493c) == null || !sessionInfo.isAccs) {
            return;
        }
        ALog.e("awcn.SessionRequest", "sendConnectInfoToAccsByService", null, new Object[0]);
        try {
            Intent intent = new Intent(Constants.ACTION_RECEIVE);
            intent.setPackage(context.getPackageName());
            intent.setClassName(context, "com.taobao.accs.data.MsgDistributeService");
            intent.putExtra("command", 103);
            intent.putExtra(Constants.KEY_HOST, session.getHost());
            intent.putExtra(Constants.KEY_CENTER_HOST, true);
            boolean zIsAvailable = session.isAvailable();
            if (!zIsAvailable) {
                intent.putExtra("errorCode", i);
                intent.putExtra(Constants.KEY_ERROR_DETAIL, str);
            }
            intent.putExtra(Constants.KEY_CONNECT_AVAILABLE, zIsAvailable);
            intent.putExtra(Constants.KEY_TYPE_INAPP, true);
            if (Build.VERSION.SDK_INT >= 26) {
                context.bindService(intent, new h(this, intent, context), 1);
            } else {
                context.startService(intent);
            }
        } catch (Throwable th) {
            ALog.e("awcn.SessionRequest", "sendConnectInfoToAccsByService", null, th, new Object[0]);
        }
    }

    void a(Session session, int i, int i2) {
        if (256 != i || i2 == -2613 || i2 == -2601) {
            return;
        }
        AlarmObject alarmObject = new AlarmObject();
        alarmObject.module = "networkPrefer";
        alarmObject.modulePoint = bt.bn;
        alarmObject.arg = this.i;
        alarmObject.errorCode = String.valueOf(i2);
        alarmObject.isSuccess = false;
        AppMonitor.getInstance().commitAlarm(alarmObject);
        SessionConnStat sessionConnStat = this.h;
        sessionConnStat.ret = 0;
        sessionConnStat.appendErrorTrace(i2);
        this.h.errorCode = String.valueOf(i2);
        this.h.totalTime = System.currentTimeMillis() - this.h.start;
        this.h.syncValueFromSession(session);
        AppMonitor.getInstance().commitStat(this.h);
    }

    private List<IConnStrategy> a(int i, String str) {
        List<IConnStrategy> connStrategyListByHost = Collections.EMPTY_LIST;
        try {
            HttpUrl httpUrl = HttpUrl.parse(a());
            if (httpUrl == null) {
                return connStrategyListByHost;
            }
            connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(httpUrl.host());
            if (!connStrategyListByHost.isEmpty()) {
                boolean zEqualsIgnoreCase = "https".equalsIgnoreCase(httpUrl.scheme());
                boolean zB = anet.channel.util.c.b();
                ListIterator<IConnStrategy> listIterator = connStrategyListByHost.listIterator();
                while (listIterator.hasNext()) {
                    IConnStrategy next = listIterator.next();
                    ConnType connTypeValueOf = ConnType.valueOf(next.getProtocol());
                    if (connTypeValueOf != null) {
                        if (connTypeValueOf.isSSL() == zEqualsIgnoreCase && (i == anet.channel.entity.c.f1579c || connTypeValueOf.getType() == i)) {
                            if (zB && anet.channel.strategy.utils.c.b(next.getIp())) {
                                listIterator.remove();
                            }
                        }
                        listIterator.remove();
                    }
                }
            }
            if (ALog.isPrintLog(1)) {
                ALog.d("awcn.SessionRequest", "[getAvailStrategy]", str, "strategies", connStrategyListByHost);
            }
        } catch (Throwable th) {
            ALog.e("awcn.SessionRequest", "", str, th, new Object[0]);
        }
        return connStrategyListByHost;
    }

    private List<anet.channel.entity.a> a(List<IConnStrategy> list, String str) {
        if (list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            IConnStrategy iConnStrategy = list.get(i2);
            int retryTimes = iConnStrategy.getRetryTimes();
            for (int i3 = 0; i3 <= retryTimes; i3++) {
                i++;
                anet.channel.entity.a aVar = new anet.channel.entity.a(a(), str + HXBridgeUtil.UNDERLINE_STR + i, iConnStrategy);
                aVar.f1572b = i3;
                aVar.f1573c = retryTimes;
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, anet.channel.entity.a aVar, IConnCb iConnCb, String str) {
        ConnType connTypeC = aVar.c();
        if (context != null && !connTypeC.isHttpType()) {
            TnetSpdySession tnetSpdySession = new TnetSpdySession(context, aVar);
            tnetSpdySession.initConfig(this.f1491a.d);
            tnetSpdySession.initSessionInfo(this.f1493c);
            tnetSpdySession.setTnetPublicKey(this.f1491a.g.c(this.j));
            this.e = tnetSpdySession;
        } else {
            this.e = new anet.channel.session.d(context, aVar);
        }
        ALog.i("awcn.SessionRequest", "create connection...", str, "Host", a(), "Type", aVar.c(), "IP", aVar.a(), "Port", Integer.valueOf(aVar.b()), "heartbeat", Integer.valueOf(aVar.g()), com.umeng.analytics.pro.f.aC, this.e);
        a(this.e, iConnCb, System.currentTimeMillis());
        this.e.connect();
        SessionConnStat sessionConnStat = this.h;
        sessionConnStat.retryTimes++;
        sessionConnStat.startConnect = System.currentTimeMillis();
        SessionConnStat sessionConnStat2 = this.h;
        if (sessionConnStat2.retryTimes == 0) {
            sessionConnStat2.putExtra("firstIp", aVar.a());
        }
    }

    private void a(Session session, IConnCb iConnCb, long j) {
        if (iConnCb == null) {
            return;
        }
        session.registerEventcb(EventType.ALL, new f(this, iConnCb, j));
        session.registerEventcb(1792, new g(this, session));
    }

    protected void a(String str) {
        ALog.d("awcn.SessionRequest", "reCreateSession", str, Constants.KEY_HOST, this.i);
        b(true);
    }

    protected void a(long j) throws InterruptedException, TimeoutException {
        ALog.d("awcn.SessionRequest", "[await]", null, "timeoutMs", Long.valueOf(j));
        if (j <= 0) {
            return;
        }
        synchronized (this.l) {
            long jCurrentTimeMillis = System.currentTimeMillis() + j;
            while (this.d) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 >= jCurrentTimeMillis) {
                    break;
                } else {
                    this.l.wait(jCurrentTimeMillis - jCurrentTimeMillis2);
                }
            }
            if (this.d) {
                throw new TimeoutException();
            }
        }
    }

    void a(Session session, int i, String str) {
        if (AwcnConfig.isSendConnectInfoByService()) {
            b(session, i, str);
        }
        c(session, i, str);
    }
}
