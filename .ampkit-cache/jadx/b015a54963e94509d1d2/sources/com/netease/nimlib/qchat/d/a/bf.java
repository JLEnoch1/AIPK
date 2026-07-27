package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetServerMembersResult;

/* JADX INFO: loaded from: classes4.dex */
public class bf extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetServerMembersResult(((com.netease.nimlib.qchat.d.c.bl) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
