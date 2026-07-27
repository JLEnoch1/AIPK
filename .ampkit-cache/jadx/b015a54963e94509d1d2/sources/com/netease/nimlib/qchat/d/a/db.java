package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.d.c.eb;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateServerRolePrioritiesResult;

/* JADX INFO: loaded from: classes4.dex */
public class db extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatUpdateServerRolePrioritiesResult(((eb) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
