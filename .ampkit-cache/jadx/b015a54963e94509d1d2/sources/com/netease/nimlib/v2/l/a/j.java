package com.netease.nimlib.v2.l.a;

import com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper;

/* JADX INFO: loaded from: classes4.dex */
public class j extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.v2.conversation.b.c cVarA = ((com.netease.nimlib.v2.l.c.j) aVar).a();
        V2ConversationDBHelper.getInstance().completeData(cVarA);
        com.netease.nimlib.v2.conversation.cache.a.a().a(cVarA);
        com.netease.nimlib.v2.k.b.a(cVarA);
        a(aVar, cVarA);
    }
}
