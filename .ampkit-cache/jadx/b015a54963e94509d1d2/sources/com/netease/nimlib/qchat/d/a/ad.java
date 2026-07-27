package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetChannelMembersByPageResult;

/* JADX INFO: loaded from: classes4.dex */
public class ad extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.ak akVar = (com.netease.nimlib.qchat.d.c.ak) aVar;
            a(aVar, new QChatGetChannelMembersByPageResult(akVar.b(), akVar.c(), akVar.a()));
        }
    }
}
