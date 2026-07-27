package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatAddMemberRoleResult;

/* JADX INFO: loaded from: classes4.dex */
public class d extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatAddMemberRoleResult(((com.netease.nimlib.qchat.d.c.f) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
