package anet.channel.session;

import anet.channel.RequestCb;
import anet.channel.request.Request;

/* JADX INFO: loaded from: classes.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Request f1647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d f1648b;

    e(d dVar, Request request) {
        this.f1648b = dVar;
        this.f1647a = request;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = b.a(this.f1647a, (RequestCb) null).f1643a;
        if (i > 0) {
            this.f1648b.notifyStatus(4, new anet.channel.entity.b(1));
        } else {
            this.f1648b.handleCallbacks(256, new anet.channel.entity.b(256, i, "Http connect fail"));
        }
    }
}
