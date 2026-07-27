package com.netease.nimlib.biz.c.k;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class m extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.biz.e.l.s sVar = (com.netease.nimlib.biz.e.l.s) aVar;
            long jB = sVar.b();
            ArrayList arrayList = new ArrayList();
            Iterator<com.netease.nimlib.push.packet.b.c> it = sVar.a().iterator();
            while (it.hasNext()) {
                arrayList.add(com.netease.nimlib.team.f.a(it.next()));
            }
            com.netease.nimlib.log.c.b.a.c("ui", "sync my team member size=" + arrayList.size() + ", response timetag=" + jB);
            if (arrayList.size() > 0) {
                com.netease.nimlib.v2.p.a.a((List<com.netease.nimlib.team.f>) arrayList, false, false);
            }
            com.netease.nimlib.biz.l.s(jB);
        }
    }
}
