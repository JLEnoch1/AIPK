package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetChannelBlackWhiteMembersByPageResult;

/* JADX INFO: loaded from: classes4.dex */
public class t extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.aa aaVar = (com.netease.nimlib.qchat.d.c.aa) aVar;
            a(aVar, new QChatGetChannelBlackWhiteMembersByPageResult(aaVar.b(), aaVar.c(), aaVar.a()));
        }
    }
}
