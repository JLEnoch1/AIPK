package com.netease.nimlib.biz.c.k;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class q extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar instanceof com.netease.nimlib.biz.e.l.r) {
            a((com.netease.nimlib.biz.e.l.r) aVar);
        }
    }

    private void a(com.netease.nimlib.biz.e.l.r rVar) {
        ArrayList<com.netease.nimlib.push.packet.b.c> arrayListA = rVar.a();
        if (arrayListA != null && !arrayListA.isEmpty()) {
            ArrayList arrayList = new ArrayList(arrayListA.size());
            Iterator<com.netease.nimlib.push.packet.b.c> it = arrayListA.iterator();
            while (it.hasNext()) {
                arrayList.add(com.netease.nimlib.session.g.a(it.next(), false, false, a()));
            }
            a(rVar, arrayList);
            return;
        }
        a(rVar, new ArrayList());
    }
}
