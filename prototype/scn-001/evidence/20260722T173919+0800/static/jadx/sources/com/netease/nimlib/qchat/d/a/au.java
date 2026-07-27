package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetMentionedMeMessagesResult;

/* JADX INFO: loaded from: classes4.dex */
public class au extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.bb bbVar = (com.netease.nimlib.qchat.d.c.bb) aVar;
            a(aVar, new QChatGetMentionedMeMessagesResult(bbVar.b(), bbVar.c(), bbVar.d()));
        }
    }
}
