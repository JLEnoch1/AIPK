package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetExistingServerRolesByAccidsResult;

/* JADX INFO: loaded from: classes4.dex */
public class ao extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetExistingServerRolesByAccidsResult(((com.netease.nimlib.qchat.d.c.av) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
