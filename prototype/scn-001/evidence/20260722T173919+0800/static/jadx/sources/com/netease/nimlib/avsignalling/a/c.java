package com.netease.nimlib.avsignalling.a;

import com.netease.nimlib.avsignalling.e.k;
import com.netease.nimlib.biz.c.i;

/* JADX INFO: loaded from: classes4.dex */
public class c extends i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            if (aVar.q() == 5) {
                k kVar = (k) b(aVar);
                com.netease.nimlib.avsignalling.c.a.a().a(kVar.d());
                com.netease.nimlib.log.c.b.a.d("SignallingHelper", "leave channel  , channel id = " + kVar.d());
            } else if (aVar.q() == 3) {
                com.netease.nimlib.avsignalling.e.d dVar = (com.netease.nimlib.avsignalling.e.d) b(aVar);
                com.netease.nimlib.avsignalling.c.a.a().a(dVar.d());
                com.netease.nimlib.log.c.b.a.d("SignallingHelper", "close channel  , channel id = " + dVar.d());
            }
        }
        a(aVar, null);
    }
}
