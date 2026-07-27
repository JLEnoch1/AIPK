package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetUserPushConfigsResult;

/* JADX INFO: loaded from: classes4.dex */
public class bm extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetUserPushConfigsResult(((com.netease.nimlib.qchat.d.c.bs) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
