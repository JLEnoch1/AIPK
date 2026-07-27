package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.d.c.dv;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateMyMemberInfoResult;

/* JADX INFO: loaded from: classes4.dex */
public class cx extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatUpdateMyMemberInfoResult(com.netease.nimlib.qchat.model.y.b(((dv) aVar).a())));
        } else {
            a(aVar, null);
        }
    }
}
