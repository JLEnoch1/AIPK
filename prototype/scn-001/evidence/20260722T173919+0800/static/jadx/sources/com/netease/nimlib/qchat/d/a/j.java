package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatCheckPermissionResult;

/* JADX INFO: loaded from: classes4.dex */
public class j extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatCheckPermissionResult(((com.netease.nimlib.qchat.d.c.l) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
