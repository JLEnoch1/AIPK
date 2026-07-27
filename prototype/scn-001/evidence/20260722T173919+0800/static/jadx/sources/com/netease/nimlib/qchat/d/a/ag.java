package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetChannelsInCategoryByPageResult;

/* JADX INFO: loaded from: classes4.dex */
public class ag extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.an anVar = (com.netease.nimlib.qchat.d.c.an) aVar;
            a(aVar, new QChatGetChannelsInCategoryByPageResult(anVar.b(), anVar.c(), anVar.a()));
        }
    }
}
