package com.netease.nimlib.v2.l.a;

import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.v2.l.b.a aVar2 = (com.netease.nimlib.v2.l.b.a) b(aVar);
        com.netease.nimlib.v2.l.c.a aVar3 = (com.netease.nimlib.v2.l.c.a) aVar;
        List<V2NIMConversation> listE = com.netease.nimlib.v2.conversation.cache.a.a().e(aVar3.a());
        com.netease.nimlib.v2.k.b.b(listE);
        com.netease.nimlib.v2.k.a.a(aVar2.d(), listE);
        com.netease.nimlib.v2.conversation.cache.a.a().i();
        a(aVar, aVar3.b());
    }
}
