package com.netease.nimlib.v2.l.a;

import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationOperationResult;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.v2.l.c.e eVar = (com.netease.nimlib.v2.l.c.e) aVar;
        List<V2NIMConversationOperationResult> listB = eVar.b();
        List<V2NIMConversation> listE = com.netease.nimlib.v2.conversation.cache.a.a().e(eVar.a());
        if (com.netease.nimlib.o.f.d((Collection) listE)) {
            com.netease.nimlib.v2.k.b.b(listE);
            com.netease.nimlib.v2.conversation.cache.a.a().i();
        }
        a(aVar, listB);
    }
}
