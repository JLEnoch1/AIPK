package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.d.c.ec;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateServerRoleResult;

/* JADX INFO: loaded from: classes4.dex */
public class da extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatUpdateServerRoleResult(((ec) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
