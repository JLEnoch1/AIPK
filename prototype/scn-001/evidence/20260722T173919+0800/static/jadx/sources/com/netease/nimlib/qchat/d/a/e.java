package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatAddMembersToServerRoleResult;

/* JADX INFO: loaded from: classes4.dex */
public class e extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.g gVar = (com.netease.nimlib.qchat.d.c.g) aVar;
            a(aVar, new QChatAddMembersToServerRoleResult(gVar.a(), gVar.b()));
        }
    }
}
