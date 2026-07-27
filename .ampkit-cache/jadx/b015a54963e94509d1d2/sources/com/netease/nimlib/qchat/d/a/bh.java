package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetServerRolesResult;

/* JADX INFO: loaded from: classes4.dex */
public class bh extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.bn bnVar = (com.netease.nimlib.qchat.d.c.bn) aVar;
            a(aVar, new QChatGetServerRolesResult(bnVar.a(), bnVar.b()));
        }
    }
}
