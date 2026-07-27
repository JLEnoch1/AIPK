package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetChannelCategoryBlackWhiteRolesByPageResult;

/* JADX INFO: loaded from: classes4.dex */
public class aa extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.ah ahVar = (com.netease.nimlib.qchat.d.c.ah) aVar;
            a(aVar, new QChatGetChannelCategoryBlackWhiteRolesByPageResult(ahVar.b(), ahVar.c(), ahVar.a()));
        }
    }
}
