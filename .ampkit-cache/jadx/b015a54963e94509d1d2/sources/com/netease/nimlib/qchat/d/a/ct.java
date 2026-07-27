package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.d.c.dr;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateChannelRoleResult;

/* JADX INFO: loaded from: classes4.dex */
public class ct extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatUpdateChannelRoleResult(((dr) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
