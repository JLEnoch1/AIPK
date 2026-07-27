package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetChannelRolesResult;

/* JADX INFO: loaded from: classes4.dex */
public class ae extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetChannelRolesResult(((com.netease.nimlib.qchat.d.c.al) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
