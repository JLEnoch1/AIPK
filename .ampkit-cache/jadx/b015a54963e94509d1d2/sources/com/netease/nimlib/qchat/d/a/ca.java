package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatSearchMsgByPageResult;

/* JADX INFO: loaded from: classes4.dex */
public class ca extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.ct ctVar = (com.netease.nimlib.qchat.d.c.ct) aVar;
            a(aVar, new QChatSearchMsgByPageResult(ctVar.b(), ctVar.c(), ctVar.a(), ctVar.d()));
        }
    }
}
