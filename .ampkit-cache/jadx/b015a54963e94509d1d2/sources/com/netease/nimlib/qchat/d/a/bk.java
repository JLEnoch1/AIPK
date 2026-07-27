package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetThreadMessagesResult;

/* JADX INFO: loaded from: classes4.dex */
public class bk extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.bq bqVar = (com.netease.nimlib.qchat.d.c.bq) aVar;
            a(aVar, new QChatGetThreadMessagesResult(bqVar.a(), bqVar.b(), bqVar.c()));
        }
    }
}
