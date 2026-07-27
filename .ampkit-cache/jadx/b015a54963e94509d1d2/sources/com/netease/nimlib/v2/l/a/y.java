package com.netease.nimlib.v2.l.a;

import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class y extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.v2.l.b.r rVar = (com.netease.nimlib.v2.l.b.r) b(aVar);
        com.netease.nimlib.v2.l.c.z zVar = (com.netease.nimlib.v2.l.c.z) aVar;
        List<V2NIMConversation> listE = com.netease.nimlib.v2.conversation.cache.a.a().e(zVar.a());
        ArrayList arrayList = new ArrayList();
        Iterator<V2NIMConversation> it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getConversationId());
        }
        com.netease.nimlib.v2.k.b.b(listE);
        com.netease.nimlib.v2.k.a.b(rVar.d(), arrayList);
        com.netease.nimlib.v2.conversation.cache.a.a().i();
        a(aVar, zVar.b());
    }
}
