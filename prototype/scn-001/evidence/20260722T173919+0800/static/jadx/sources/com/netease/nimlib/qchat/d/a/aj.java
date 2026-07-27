package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetExistingAccidsInServerRoleResult;

/* JADX INFO: loaded from: classes4.dex */
public class aj extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetExistingAccidsInServerRoleResult(((com.netease.nimlib.qchat.d.c.aq) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
