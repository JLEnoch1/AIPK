package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatAddChannelRoleResult;

/* JADX INFO: loaded from: classes4.dex */
public class c extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatAddChannelRoleResult(((com.netease.nimlib.qchat.d.c.e) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
