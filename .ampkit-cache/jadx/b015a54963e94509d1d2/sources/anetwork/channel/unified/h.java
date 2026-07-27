package anetwork.channel.unified;

import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.SessionGetCallback;
import anet.channel.request.Request;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class h implements SessionGetCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ RequestStatistic f1861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f1862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Request f1863c;
    final /* synthetic */ SessionCenter d;
    final /* synthetic */ HttpUrl e;
    final /* synthetic */ boolean f;
    final /* synthetic */ e g;

    h(e eVar, RequestStatistic requestStatistic, long j, Request request, SessionCenter sessionCenter, HttpUrl httpUrl, boolean z) {
        this.g = eVar;
        this.f1861a = requestStatistic;
        this.f1862b = j;
        this.f1863c = request;
        this.d = sessionCenter;
        this.e = httpUrl;
        this.f = z;
    }

    @Override // anet.channel.SessionGetCallback
    public void onSessionGetFail() {
        ALog.e(e.TAG, "onSessionGetFail", this.g.f1851a.f1869c, "url", this.f1861a.url);
        this.f1861a.connWaitTime = System.currentTimeMillis() - this.f1862b;
        e eVar = this.g;
        eVar.a(eVar.a(null, this.d, this.e, this.f), this.f1863c);
    }

    @Override // anet.channel.SessionGetCallback
    public void onSessionGetSuccess(Session session) {
        ALog.i(e.TAG, "onSessionGetSuccess", this.g.f1851a.f1869c, "Session", session);
        this.f1861a.connWaitTime = System.currentTimeMillis() - this.f1862b;
        this.f1861a.spdyRequestSend = true;
        this.g.a(session, this.f1863c);
    }
}
