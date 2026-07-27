package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatAddChannelCategoryMemberRoleResult;

/* JADX INFO: loaded from: classes4.dex */
public class a extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatAddChannelCategoryMemberRoleResult(((com.netease.nimlib.qchat.d.c.c) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
