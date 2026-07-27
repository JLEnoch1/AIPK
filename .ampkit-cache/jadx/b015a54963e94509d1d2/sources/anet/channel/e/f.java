package anet.channel.e;

import anet.channel.Session;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.EventCb;
import anet.channel.statist.Http3DetectStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;

/* JADX INFO: loaded from: classes.dex */
class f implements EventCb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ IConnStrategy f1568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ e f1569b;

    f(e eVar, IConnStrategy iConnStrategy) {
        this.f1569b = eVar;
        this.f1568a = iConnStrategy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    @Override // anet.channel.entity.EventCb
    public void onEvent(Session session, int i, anet.channel.entity.b bVar) {
        ?? r0 = i != 1 ? 0 : 1;
        a.f1560a.a(NetworkStatusHelper.getUniqueId(this.f1569b.f1567b), r0);
        session.close(false);
        Http3DetectStat http3DetectStat = new Http3DetectStat(a.f1561b, this.f1568a);
        http3DetectStat.ret = r0;
        AppMonitor.getInstance().commitStat(http3DetectStat);
    }
}
