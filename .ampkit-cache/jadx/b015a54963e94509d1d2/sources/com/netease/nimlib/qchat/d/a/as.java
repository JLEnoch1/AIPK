package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetMemberRolesResult;

/* JADX INFO: loaded from: classes4.dex */
public class as extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetMemberRolesResult(((com.netease.nimlib.qchat.d.c.az) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
