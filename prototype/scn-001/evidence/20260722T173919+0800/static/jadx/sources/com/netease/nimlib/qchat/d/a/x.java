package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetChannelCategoriesByPageResult;

/* JADX INFO: loaded from: classes4.dex */
public class x extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.ae aeVar = (com.netease.nimlib.qchat.d.c.ae) aVar;
            a(aVar, new QChatGetChannelCategoriesByPageResult(aeVar.b(), aeVar.c(), aeVar.a()));
        }
    }
}
