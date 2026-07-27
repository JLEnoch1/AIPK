package anet.channel.session;

import anet.channel.IAuth;
import anet.channel.heartbeat.IHeartbeat;
import anet.channel.statist.SessionStatistic;
import anet.channel.util.ALog;

/* JADX INFO: loaded from: classes.dex */
class i implements IAuth.AuthCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TnetSpdySession f1654a;

    i(TnetSpdySession tnetSpdySession) {
        this.f1654a = tnetSpdySession;
    }

    @Override // anet.channel.IAuth.AuthCallback
    public void onAuthFail(int i, String str) {
        this.f1654a.notifyStatus(5, null);
        SessionStatistic sessionStatistic = this.f1654a.q;
        if (sessionStatistic != null) {
            sessionStatistic.closeReason = "Accs_Auth_Fail:" + i;
            this.f1654a.q.errorCode = (long) i;
        }
        this.f1654a.close();
    }

    @Override // anet.channel.IAuth.AuthCallback
    public void onAuthSuccess() {
        this.f1654a.notifyStatus(4, null);
        this.f1654a.z = System.currentTimeMillis();
        TnetSpdySession tnetSpdySession = this.f1654a;
        IHeartbeat iHeartbeat = tnetSpdySession.D;
        if (iHeartbeat != null) {
            iHeartbeat.start(tnetSpdySession);
        }
        TnetSpdySession tnetSpdySession2 = this.f1654a;
        SessionStatistic sessionStatistic = tnetSpdySession2.q;
        sessionStatistic.ret = 1;
        ALog.d("awcn.TnetSpdySession", "spdyOnStreamResponse", tnetSpdySession2.p, "authTime", Long.valueOf(sessionStatistic.authTime));
        TnetSpdySession tnetSpdySession3 = this.f1654a;
        if (tnetSpdySession3.A > 0) {
            tnetSpdySession3.q.authTime = System.currentTimeMillis() - this.f1654a.A;
        }
    }
}
