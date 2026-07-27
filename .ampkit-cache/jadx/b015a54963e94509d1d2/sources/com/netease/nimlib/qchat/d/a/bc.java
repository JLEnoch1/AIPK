package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.inner.sdk.result.QChatGetRTCChannelInfoResult;

/* JADX INFO: loaded from: classes4.dex */
public class bc extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatGetRTCChannelInfoResult(((com.netease.nimlib.qchat.d.c.bi) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
