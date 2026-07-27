package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetLastMessageOfChannelsResult;

/* JADX INFO: loaded from: classes4.dex */
public class ar extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetLastMessageOfChannelsResult(((com.netease.nimlib.qchat.d.c.ay) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
