package anet.channel;

import anet.channel.SessionRequest;
import anet.channel.entity.EventCb;
import anet.channel.util.ALog;

/* JADX INFO: loaded from: classes.dex */
class f implements EventCb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ SessionRequest.IConnCb f1580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f1581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ SessionRequest f1582c;

    f(SessionRequest sessionRequest, SessionRequest.IConnCb iConnCb, long j) {
        this.f1582c = sessionRequest;
        this.f1580a = iConnCb;
        this.f1581b = j;
    }

    @Override // anet.channel.entity.EventCb
    public void onEvent(Session session, int i, anet.channel.entity.b bVar) {
        if (session == null) {
            return;
        }
        int i2 = bVar == null ? 0 : bVar.f1575b;
        String str = bVar == null ? "" : bVar.f1576c;
        if (i == 2) {
            ALog.d("awcn.SessionRequest", null, session.p, "Session", session, "EventType", Integer.valueOf(i), "Event", bVar);
            this.f1582c.a(session, i2, str);
            SessionRequest sessionRequest = this.f1582c;
            if (sessionRequest.f1492b.c(sessionRequest, session)) {
                this.f1580a.onDisConnect(session, this.f1581b, i);
                return;
            } else {
                this.f1580a.onFailed(session, this.f1581b, i, i2);
                return;
            }
        }
        if (i == 256) {
            ALog.d("awcn.SessionRequest", null, session.p, "Session", session, "EventType", Integer.valueOf(i), "Event", bVar);
            this.f1580a.onFailed(session, this.f1581b, i, i2);
        } else {
            if (i != 512) {
                return;
            }
            ALog.d("awcn.SessionRequest", null, session.p, "Session", session, "EventType", Integer.valueOf(i), "Event", bVar);
            this.f1582c.a(session, 0, (String) null);
            this.f1580a.onSuccess(session, this.f1581b);
        }
    }
}
