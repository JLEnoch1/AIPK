package com.netease.nimlib.v2.l.a;

import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversationGroup;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class i extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.v2.l.c.i iVar = (com.netease.nimlib.v2.l.c.i) aVar;
        com.netease.nimlib.v2.conversation.b.b bVarB = iVar.b();
        List<V2NIMConversation> listE = com.netease.nimlib.v2.conversation.cache.a.a().e(iVar.a());
        V2NIMConversationGroup group = bVarB.getGroup();
        com.netease.nimlib.v2.k.a.a(group);
        com.netease.nimlib.v2.k.b.b(listE);
        com.netease.nimlib.v2.k.a.a(group.getGroupId(), listE);
        a(aVar, bVarB);
    }
}
