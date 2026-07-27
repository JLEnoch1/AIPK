package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetCommentatorsResult;

/* JADX INFO: loaded from: classes4.dex */
public class ai extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.ap apVar = (com.netease.nimlib.qchat.d.c.ap) aVar;
            a(aVar, new QChatGetCommentatorsResult(apVar.a(), apVar.b(), apVar.c(), apVar.d()));
        }
    }
}
