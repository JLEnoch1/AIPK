package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetExistingChannelCategoryBlackWhiteMembersResult;

/* JADX INFO: loaded from: classes4.dex */
public class al extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetExistingChannelCategoryBlackWhiteMembersResult(((com.netease.nimlib.qchat.d.c.as) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
