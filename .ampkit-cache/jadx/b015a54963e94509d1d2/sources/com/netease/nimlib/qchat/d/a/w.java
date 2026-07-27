package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetExistingChannelBlackWhiteRolesResult;

/* JADX INFO: loaded from: classes4.dex */
public class w extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetExistingChannelBlackWhiteRolesResult(((com.netease.nimlib.qchat.d.c.ad) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
