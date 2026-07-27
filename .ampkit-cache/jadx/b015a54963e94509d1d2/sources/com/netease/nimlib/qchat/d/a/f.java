package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatApplyServerJoinResult;

/* JADX INFO: loaded from: classes4.dex */
public class f extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatApplyServerJoinResult(((com.netease.nimlib.qchat.d.c.h) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
