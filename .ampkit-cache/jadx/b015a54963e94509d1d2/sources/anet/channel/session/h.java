package anet.channel.session;

import anet.channel.statist.SessionStatistic;
import anet.channel.strategy.ConnEvent;
import anet.channel.strategy.StrategyCenter;
import anet.channel.util.ALog;

/* JADX INFO: loaded from: classes.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TnetSpdySession f1653a;

    h(TnetSpdySession tnetSpdySession) {
        this.f1653a = tnetSpdySession;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f1653a.y) {
            TnetSpdySession tnetSpdySession = this.f1653a;
            ALog.e("awcn.TnetSpdySession", "send msg time out!", tnetSpdySession.p, "pingUnRcv:", Boolean.valueOf(tnetSpdySession.y));
            try {
                this.f1653a.handleCallbacks(2048, null);
                SessionStatistic sessionStatistic = this.f1653a.q;
                if (sessionStatistic != null) {
                    sessionStatistic.closeReason = "ping time out";
                }
                ConnEvent connEvent = new ConnEvent();
                connEvent.isSuccess = false;
                connEvent.isAccs = this.f1653a.I;
                StrategyCenter.getInstance().notifyConnEvent(this.f1653a.d, this.f1653a.k, connEvent);
                this.f1653a.close(true);
            } catch (Exception unused) {
            }
        }
    }
}
