package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetExistingAccidsOfMemberRolesResult;

/* JADX INFO: loaded from: classes4.dex */
public class ak extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetExistingAccidsOfMemberRolesResult(((com.netease.nimlib.qchat.d.c.ar) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
