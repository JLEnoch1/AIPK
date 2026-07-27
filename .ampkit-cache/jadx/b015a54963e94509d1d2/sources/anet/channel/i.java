package anet.channel;

import anet.channel.SessionRequest;

/* JADX INFO: loaded from: classes.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Session f1602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ SessionRequest.a f1603b;

    i(SessionRequest.a aVar, Session session) {
        this.f1603b = aVar;
        this.f1602a = session;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            SessionRequest.a aVar = this.f1603b;
            SessionRequest.this.a(aVar.f1496c, this.f1602a.getConnType().getType(), anet.channel.util.i.a(SessionRequest.this.f1491a.f1488c), (SessionGetCallback) null, 0L);
        } catch (Exception unused) {
        }
    }
}
