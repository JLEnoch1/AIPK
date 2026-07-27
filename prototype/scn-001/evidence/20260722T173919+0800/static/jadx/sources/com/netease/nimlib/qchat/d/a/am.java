package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetExistingChannelCategoryBlackWhiteRolesResult;

/* JADX INFO: loaded from: classes4.dex */
public class am extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetExistingChannelCategoryBlackWhiteRolesResult(((com.netease.nimlib.qchat.d.c.at) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
