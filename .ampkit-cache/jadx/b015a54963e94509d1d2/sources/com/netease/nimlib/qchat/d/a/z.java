package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetChannelCategoryBlackWhiteMembersByPageResult;

/* JADX INFO: loaded from: classes4.dex */
public class z extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.ag agVar = (com.netease.nimlib.qchat.d.c.ag) aVar;
            a(aVar, new QChatGetChannelCategoryBlackWhiteMembersByPageResult(agVar.b(), agVar.c(), agVar.a()));
        }
    }
}
