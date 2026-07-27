package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatCreateChannelCategoryResult;

/* JADX INFO: loaded from: classes4.dex */
public class l extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatCreateChannelCategoryResult(((com.netease.nimlib.qchat.d.c.n) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
