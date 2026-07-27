package com.netease.nimlib.v2.l.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class g extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.v2.conversation.b.c cVarB = com.netease.nimlib.v2.conversation.cache.a.a().b(((com.netease.nimlib.v2.l.c.g) aVar).a());
        if (cVarB != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(cVarB);
            com.netease.nimlib.v2.k.b.b(arrayList);
            com.netease.nimlib.v2.conversation.cache.a.a().i();
        }
        a(aVar, null);
    }
}
