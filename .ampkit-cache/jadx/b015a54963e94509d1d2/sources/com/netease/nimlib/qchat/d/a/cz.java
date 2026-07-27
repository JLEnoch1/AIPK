package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.d.c.ea;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateServerResult;

/* JADX INFO: loaded from: classes4.dex */
public class cz extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatUpdateServerResult(com.netease.nimlib.qchat.model.x.a(((ea) aVar).a())));
        } else {
            a(aVar, null);
        }
    }
}
