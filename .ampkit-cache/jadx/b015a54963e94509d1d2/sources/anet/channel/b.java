package anet.channel;

import anet.channel.entity.EventCb;
import anet.channel.util.ALog;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f1510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ anet.channel.entity.b f1511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Session f1512c;

    b(Session session, int i, anet.channel.entity.b bVar) {
        this.f1512c = session;
        this.f1510a = i;
        this.f1511b = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Map<EventCb, Integer> map = this.f1512c.f1483b;
            if (map != null) {
                for (EventCb eventCb : map.keySet()) {
                    if (eventCb != null) {
                        int iIntValue = this.f1512c.f1483b.get(eventCb).intValue();
                        int i = this.f1510a;
                        if ((iIntValue & i) != 0) {
                            try {
                                eventCb.onEvent(this.f1512c, i, this.f1511b);
                            } catch (Exception e) {
                                ALog.e("awcn.Session", e.toString(), this.f1512c.p, new Object[0]);
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            ALog.e("awcn.Session", "handleCallbacks", this.f1512c.p, e2, new Object[0]);
        }
    }
}
