package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.d.c.dn;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateChannelCategoryMemberRoleResult;

/* JADX INFO: loaded from: classes4.dex */
public class cp extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatUpdateChannelCategoryMemberRoleResult(((dn) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
