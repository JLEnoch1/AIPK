package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetChannelCategoryRolesResult;

/* JADX INFO: loaded from: classes4.dex */
public class ac extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetChannelCategoryRolesResult(((com.netease.nimlib.qchat.d.c.aj) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
