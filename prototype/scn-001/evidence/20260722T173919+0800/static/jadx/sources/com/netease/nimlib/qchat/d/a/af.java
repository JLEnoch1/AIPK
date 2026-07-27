package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetChannelsByPageResult;

/* JADX INFO: loaded from: classes4.dex */
public class af extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.am amVar = (com.netease.nimlib.qchat.d.c.am) aVar;
            a(aVar, new QChatGetChannelsByPageResult(amVar.b(), amVar.c(), amVar.a()));
        }
    }
}
