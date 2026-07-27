package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.inner.sdk.result.QChatGetRTCChannelOnlineMembersResult;

/* JADX INFO: loaded from: classes4.dex */
public class bb extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetRTCChannelOnlineMembersResult(((com.netease.nimlib.qchat.d.c.bh) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
