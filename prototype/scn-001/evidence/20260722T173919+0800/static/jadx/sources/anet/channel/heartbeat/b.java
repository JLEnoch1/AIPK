package anet.channel.heartbeat;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.Session;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import com.umeng.analytics.pro.f;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class b implements IHeartbeat, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Session f1596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile long f1597b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f1598c = false;
    private long d = 0;

    b() {
    }

    private void a(long j) {
        try {
            this.f1597b = System.currentTimeMillis() + j;
            ThreadPoolExecutorFactory.submitScheduledTask(this, j + 50, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            ALog.e("awcn.DefaultHeartbeatImpl", "Submit heartbeat task failed.", this.f1596a.p, e, new Object[0]);
        }
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void reSchedule() {
        this.f1597b = System.currentTimeMillis() + this.d;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f1598c) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.f1597b - 1000) {
            a(this.f1597b - jCurrentTimeMillis);
            return;
        }
        if (GlobalAppRuntimeInfo.isAppBackground()) {
            Session session = this.f1596a;
            ALog.e("awcn.DefaultHeartbeatImpl", "close session in background", session.p, f.aC, session);
            this.f1596a.close(false);
        } else {
            if (ALog.isPrintLog(1)) {
                Session session2 = this.f1596a;
                ALog.d("awcn.DefaultHeartbeatImpl", "heartbeat", session2.p, f.aC, session2);
            }
            this.f1596a.ping(true);
            a(this.d);
        }
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void start(Session session) {
        if (session == null) {
            throw new NullPointerException("session is null");
        }
        this.f1596a = session;
        long heartbeat = session.getConnStrategy().getHeartbeat();
        this.d = heartbeat;
        if (heartbeat <= 0) {
            this.d = 45000L;
        }
        ALog.i("awcn.DefaultHeartbeatImpl", "heartbeat start", session.p, f.aC, session, "interval", Long.valueOf(this.d));
        a(this.d);
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void stop() {
        Session session = this.f1596a;
        if (session == null) {
            return;
        }
        ALog.i("awcn.DefaultHeartbeatImpl", "heartbeat stop", session.p, f.aC, session);
        this.f1598c = true;
    }
}
