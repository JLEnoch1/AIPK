package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetServersResult;

/* JADX INFO: loaded from: classes4.dex */
public class bj extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetServersResult(((com.netease.nimlib.qchat.d.c.bp) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
