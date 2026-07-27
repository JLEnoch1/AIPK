package com.netease.nimlib.superteam.a;

import com.netease.nimlib.superteam.b.ae;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class w extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            ae aeVar = (ae) aVar;
            long jB = aeVar.b();
            ArrayList arrayList = new ArrayList();
            Iterator<com.netease.nimlib.push.packet.b.c> it = aeVar.a().iterator();
            while (it.hasNext()) {
                arrayList.add(com.netease.nimlib.superteam.c.a(it.next()));
            }
            com.netease.nimlib.log.c.b.a.c("ui", "sync my super team member size=" + arrayList.size() + ", response timetag=" + jB);
            if (arrayList.size() > 0) {
                com.netease.nimlib.v2.p.a.a((List<com.netease.nimlib.superteam.c>) arrayList, com.netease.nimlib.superteam.c.a.f16772a, false, false);
            }
            com.netease.nimlib.biz.l.t(jB);
        }
    }
}
