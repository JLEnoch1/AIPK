package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetChannelCategoriesResult;

/* JADX INFO: loaded from: classes4.dex */
public class y extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetChannelCategoriesResult(((com.netease.nimlib.qchat.d.c.af) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
