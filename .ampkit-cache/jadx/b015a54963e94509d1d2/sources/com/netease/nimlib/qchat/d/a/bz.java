package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatRemoveMembersFromServerRoleResult;

/* JADX INFO: loaded from: classes4.dex */
public class bz extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.cq cqVar = (com.netease.nimlib.qchat.d.c.cq) aVar;
            a(aVar, new QChatRemoveMembersFromServerRoleResult(cqVar.a(), cqVar.b()));
        }
    }
}
