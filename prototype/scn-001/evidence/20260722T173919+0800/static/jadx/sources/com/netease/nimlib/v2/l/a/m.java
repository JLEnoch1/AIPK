package com.netease.nimlib.v2.l.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class m extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.v2.l.b.j jVar = (com.netease.nimlib.v2.l.b.j) b(aVar);
        String strD = jVar.d();
        com.netease.nimlib.v2.conversation.cache.a.a().b(strD, jVar.e());
        ArrayList arrayList = new ArrayList();
        arrayList.add(strD);
        com.netease.nimlib.v2.k.b.a(arrayList);
        com.netease.nimlib.v2.conversation.cache.a.a().i();
        a(aVar, null);
    }
}
