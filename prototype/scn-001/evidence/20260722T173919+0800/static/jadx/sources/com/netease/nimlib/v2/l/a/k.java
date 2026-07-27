package com.netease.nimlib.v2.l.a;

import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class k extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        String strD = ((com.netease.nimlib.v2.l.b.h) b(aVar)).d();
        List<V2NIMConversation> listA = com.netease.nimlib.v2.conversation.cache.a.a().a(strD, ((com.netease.nimlib.v2.l.c.k) aVar).a());
        com.netease.nimlib.v2.k.a.a(strD);
        if (com.netease.nimlib.o.f.d((Collection) listA)) {
            com.netease.nimlib.v2.k.b.b(listA);
        }
        a(aVar, null);
    }
}
