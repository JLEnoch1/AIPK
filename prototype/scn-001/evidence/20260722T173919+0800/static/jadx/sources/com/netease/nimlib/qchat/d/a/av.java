package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetMessageHistoryResult;

/* JADX INFO: loaded from: classes4.dex */
public class av extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetMessageHistoryResult(((com.netease.nimlib.qchat.d.c.bc) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
