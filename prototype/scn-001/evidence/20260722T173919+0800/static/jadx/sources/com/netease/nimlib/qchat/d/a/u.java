package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetExistingChannelBlackWhiteMembersResult;

/* JADX INFO: loaded from: classes4.dex */
public class u extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetExistingChannelBlackWhiteMembersResult(((com.netease.nimlib.qchat.d.c.ab) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
