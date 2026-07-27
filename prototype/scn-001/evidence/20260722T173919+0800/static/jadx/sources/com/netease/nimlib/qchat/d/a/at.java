package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetMembersFromServerRoleResult;

/* JADX INFO: loaded from: classes4.dex */
public class at extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetMembersFromServerRoleResult(((com.netease.nimlib.qchat.d.c.ba) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
