package anet.channel.session;

import anet.channel.RequestCb;
import anet.channel.request.Request;
import anet.channel.statist.RequestStatistic;

/* JADX INFO: loaded from: classes.dex */
class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Request f1649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ RequestCb f1650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ RequestStatistic f1651c;
    final /* synthetic */ d d;

    f(d dVar, Request request, RequestCb requestCb, RequestStatistic requestStatistic) {
        this.d = dVar;
        this.f1649a = request;
        this.f1650b = requestCb;
        this.f1651c = requestStatistic;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1649a.f1624a.sendBeforeTime = System.currentTimeMillis() - this.f1649a.f1624a.reqStart;
        b.a(this.f1649a, new g(this));
    }
}
