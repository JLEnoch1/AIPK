package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetChannelsResult;

/* JADX INFO: loaded from: classes4.dex */
public class ah extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetChannelsResult(((com.netease.nimlib.qchat.d.c.ao) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
