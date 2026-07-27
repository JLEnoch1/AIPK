package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.d.c.ed;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateSystemNotificationResult;

/* JADX INFO: loaded from: classes4.dex */
public class dc extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatUpdateSystemNotificationResult(((ed) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
