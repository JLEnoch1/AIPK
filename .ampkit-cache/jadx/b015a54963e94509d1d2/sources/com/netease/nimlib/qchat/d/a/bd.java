package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.inner.sdk.result.QChatGetRTCChannelTokenResult;

/* JADX INFO: loaded from: classes4.dex */
public class bd extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.bj bjVar = (com.netease.nimlib.qchat.d.c.bj) aVar;
            a(aVar, new QChatGetRTCChannelTokenResult(bjVar.a(), bjVar.b()));
        }
    }
}
