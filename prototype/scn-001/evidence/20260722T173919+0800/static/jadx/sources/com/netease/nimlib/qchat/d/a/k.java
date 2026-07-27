package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatCheckPermissionsResult;

/* JADX INFO: loaded from: classes4.dex */
public class k extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatCheckPermissionsResult(((com.netease.nimlib.qchat.d.c.m) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
