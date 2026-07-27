package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetExistingChannelRolesByServerRoleIdsResult;

/* JADX INFO: loaded from: classes4.dex */
public class an extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetExistingChannelRolesByServerRoleIdsResult(((com.netease.nimlib.qchat.d.c.au) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
