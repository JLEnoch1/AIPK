package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.d.c.dq;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateChannelResult;

/* JADX INFO: loaded from: classes4.dex */
public class cs extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatUpdateChannelResult(com.netease.nimlib.qchat.model.g.a(((dq) aVar).a())));
        } else {
            a(aVar, null);
        }
    }
}
