package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.d.c.dz;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateServerMemberInfoResult;

/* JADX INFO: loaded from: classes4.dex */
public class cy extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatUpdateServerMemberInfoResult(com.netease.nimlib.qchat.model.y.b(((dz) aVar).a())));
        } else {
            a(aVar, null);
        }
    }
}
