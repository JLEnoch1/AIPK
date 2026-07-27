package com.netease.nimlib.biz.c.i;

import com.netease.nimlib.biz.e.j.v;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class g extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar instanceof v) {
            a((v) aVar);
        }
    }

    private void a(v vVar) {
        ArrayList<com.netease.nimlib.push.packet.b.c> arrayListA = vVar.a();
        if (arrayListA == null) {
            a(vVar, null);
            return;
        }
        ArrayList arrayList = new ArrayList(arrayListA.size());
        Iterator<com.netease.nimlib.push.packet.b.c> it = arrayListA.iterator();
        while (it.hasNext()) {
            arrayList.add(com.netease.nimlib.session.g.a(it.next(), false, false, a()));
        }
        a(vVar, arrayList);
    }
}
