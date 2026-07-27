package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatInviteServerMembersResult;

/* JADX INFO: loaded from: classes4.dex */
public class bn extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.bt btVar = (com.netease.nimlib.qchat.d.c.bt) aVar;
            a(aVar, new QChatInviteServerMembersResult(btVar.a(), btVar.b(), btVar.c()));
        }
    }
}
