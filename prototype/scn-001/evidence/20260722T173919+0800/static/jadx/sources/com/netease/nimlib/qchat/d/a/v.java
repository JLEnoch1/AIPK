package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetChannelBlackWhiteRolesByPageResult;

/* JADX INFO: loaded from: classes4.dex */
public class v extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.ac acVar = (com.netease.nimlib.qchat.d.c.ac) aVar;
            a(aVar, new QChatGetChannelBlackWhiteRolesByPageResult(acVar.b(), acVar.c(), acVar.a()));
        }
    }
}
