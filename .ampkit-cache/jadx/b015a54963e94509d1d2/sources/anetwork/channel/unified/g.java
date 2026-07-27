package anetwork.channel.unified;

import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.HttpUrl;
import com.netease.nimlib.sdk.SDKOptions;

/* JADX INFO: loaded from: classes.dex */
class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ SessionCenter f1858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ HttpUrl f1859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ RequestStatistic f1860c;
    final /* synthetic */ HttpUrl d;
    final /* synthetic */ boolean e;
    final /* synthetic */ e f;

    g(e eVar, SessionCenter sessionCenter, HttpUrl httpUrl, RequestStatistic requestStatistic, HttpUrl httpUrl2, boolean z) {
        this.f = eVar;
        this.f1858a = sessionCenter;
        this.f1859b = httpUrl;
        this.f1860c = requestStatistic;
        this.d = httpUrl2;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Session session = this.f1858a.get(this.f1859b, anet.channel.entity.c.f1577a, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
        this.f1860c.connWaitTime = System.currentTimeMillis() - jCurrentTimeMillis;
        this.f1860c.spdyRequestSend = session != null;
        Session sessionA = this.f.a(session, this.f1858a, this.d, this.e);
        e eVar = this.f;
        eVar.a(sessionA, eVar.f1851a.f1867a.a());
    }
}
