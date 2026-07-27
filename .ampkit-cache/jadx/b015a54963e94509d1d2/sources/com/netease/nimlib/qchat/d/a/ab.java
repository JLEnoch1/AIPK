package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetChannelCategoryMemberRolesResult;

/* JADX INFO: loaded from: classes4.dex */
public class ab extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetChannelCategoryMemberRolesResult(((com.netease.nimlib.qchat.d.c.ai) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
