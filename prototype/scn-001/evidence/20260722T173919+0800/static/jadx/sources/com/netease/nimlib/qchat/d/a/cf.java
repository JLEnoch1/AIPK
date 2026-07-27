package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatServerMarkReadResult;

/* JADX INFO: loaded from: classes4.dex */
public class cf extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else if (aVar instanceof com.netease.nimlib.qchat.d.c.cz) {
            com.netease.nimlib.qchat.d.c.cz czVar = (com.netease.nimlib.qchat.d.c.cz) aVar;
            a(aVar, new QChatServerMarkReadResult(czVar.a(), czVar.b(), czVar.c()));
            com.netease.nimlib.qchat.d.a().a(czVar.a(), czVar.c());
        }
    }
}
