package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetServerRolesByAccidResult;

/* JADX INFO: loaded from: classes4.dex */
public class bg extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetServerRolesByAccidResult(((com.netease.nimlib.qchat.d.c.bm) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
