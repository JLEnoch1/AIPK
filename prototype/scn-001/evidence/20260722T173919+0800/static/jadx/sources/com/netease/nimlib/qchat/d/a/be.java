package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetServerMembersByPageResult;

/* JADX INFO: loaded from: classes4.dex */
public class be extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.bk bkVar = (com.netease.nimlib.qchat.d.c.bk) aVar;
            a(aVar, new QChatGetServerMembersByPageResult(bkVar.b(), bkVar.c(), bkVar.a()));
        }
    }
}
