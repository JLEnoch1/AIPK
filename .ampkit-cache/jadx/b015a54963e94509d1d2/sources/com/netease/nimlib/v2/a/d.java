package com.netease.nimlib.v2.a;

import com.netease.nimlib.biz.i;
import com.netease.nimlib.v2.a.c;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public class d extends c {
    private static final Random e = new Random();

    public d(c.a aVar) {
        super(aVar);
    }

    @Override // com.netease.nimlib.v2.a.c
    public long g() {
        long jPow = ((long) Math.pow(2.0d, this.f16839c.get())) * 1000;
        long jMin = jPow > 0 ? Math.min(jPow, 64000L) : 64000L;
        com.netease.nimlib.log.c.b.a.d("NetworkKeeperV2IM", String.format("getV2ReconnectDelay %s -> %s reconnectCounter %s", Long.valueOf(jPow), Long.valueOf(jMin), this.f16839c));
        if (i.a().f14853a != null) {
            long reconnectDelay = i.a().f14853a.getReconnectDelay(jMin);
            long jNextInt = reconnectDelay >= 1000 ? reconnectDelay : ((long) (e.nextInt(301) + 200)) + reconnectDelay;
            com.netease.nimlib.log.c.b.a.d("NetworkKeeperV2IM", String.format("getV2ReconnectDelay delayFromProvider %s -> %s", Long.valueOf(reconnectDelay), Long.valueOf(jNextInt)));
            jMin = jNextInt;
        }
        this.f16839c.incrementAndGet();
        return jMin;
    }
}
