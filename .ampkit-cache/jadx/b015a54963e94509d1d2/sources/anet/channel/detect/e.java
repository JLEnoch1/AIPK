package anet.channel.detect;

import anet.channel.AwcnConfig;
import anet.channel.strategy.IStrategyListener;
import anet.channel.strategy.l;
import anet.channel.util.ALog;

/* JADX INFO: loaded from: classes.dex */
class e implements IStrategyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f1541a;

    e(d dVar) {
        this.f1541a = dVar;
    }

    @Override // anet.channel.strategy.IStrategyListener
    public void onStrategyUpdated(l.d dVar) {
        l.c[] cVarArr;
        int i = 0;
        ALog.i("anet.HorseRaceDetector", "onStrategyUpdated", null, new Object[0]);
        if (!AwcnConfig.isHorseRaceEnable() || (cVarArr = dVar.f1727c) == null || cVarArr.length == 0) {
            return;
        }
        synchronized (this.f1541a.f1539a) {
            while (true) {
                l.c[] cVarArr2 = dVar.f1727c;
                if (i < cVarArr2.length) {
                    l.c cVar = cVarArr2[i];
                    this.f1541a.f1539a.put(cVar.f1723a, cVar);
                    i++;
                }
            }
        }
    }
}
