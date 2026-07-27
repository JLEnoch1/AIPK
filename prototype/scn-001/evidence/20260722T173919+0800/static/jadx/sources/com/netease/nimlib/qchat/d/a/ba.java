package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetQuickCommentsResult;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ba extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        List<com.netease.nimlib.qchat.model.r> listA = ((com.netease.nimlib.qchat.d.c.bg) aVar).a();
        HashMap map = new HashMap();
        for (com.netease.nimlib.qchat.model.r rVar : listA) {
            map.put(rVar.getMsgIdServer(), rVar);
        }
        a(aVar, new QChatGetQuickCommentsResult(map));
    }
}
