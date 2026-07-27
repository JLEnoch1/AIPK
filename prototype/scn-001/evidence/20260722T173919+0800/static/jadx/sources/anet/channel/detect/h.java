package anet.channel.detect;

import anet.channel.Session;
import anet.channel.entity.EventCb;
import anet.channel.request.Request;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.HorseRaceStat;
import anet.channel.strategy.l;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class h implements EventCb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ HorseRaceStat f1544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f1545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f1546c;
    final /* synthetic */ l.e d;
    final /* synthetic */ TnetSpdySession e;
    final /* synthetic */ d f;

    h(d dVar, HorseRaceStat horseRaceStat, long j, String str, l.e eVar, TnetSpdySession tnetSpdySession) {
        this.f = dVar;
        this.f1544a = horseRaceStat;
        this.f1545b = j;
        this.f1546c = str;
        this.d = eVar;
        this.e = tnetSpdySession;
    }

    @Override // anet.channel.entity.EventCb
    public void onEvent(Session session, int i, anet.channel.entity.b bVar) {
        if (this.f1544a.connTime != 0) {
            return;
        }
        this.f1544a.connTime = System.currentTimeMillis() - this.f1545b;
        if (i != 1) {
            this.f1544a.connErrorCode = bVar.f1575b;
            synchronized (this.f1544a) {
                this.f1544a.notify();
            }
            return;
        }
        ALog.i("anet.HorseRaceDetector", "tnetSpdySession connect success", this.f1546c, new Object[0]);
        this.f1544a.connRet = 1;
        HttpUrl httpUrl = HttpUrl.parse(session.getHost() + this.d.f1730c);
        if (httpUrl == null) {
            return;
        }
        this.e.request(new Request.Builder().setUrl(httpUrl).setReadTimeout(this.d.f1729b.d).setRedirectEnable(false).setSeq(this.f1546c).build(), new i(this));
    }
}
