package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.model.QChatSystemNotificationImpl;
import com.netease.nimlib.sdk.qchat.result.QChatSendSystemNotificationResult;
import com.netease.nimlib.sdk.qchat.result.QChatSendTypingEventResult;

/* JADX INFO: loaded from: classes4.dex */
public class cd extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.qchat.d.c.cx cxVar = (com.netease.nimlib.qchat.d.c.cx) aVar;
        QChatSystemNotificationImpl qChatSystemNotificationImplA = cxVar.a();
        if (qChatSystemNotificationImplA.getRawType() >= 101) {
            a(aVar, new QChatSendTypingEventResult(com.netease.nimlib.qchat.model.ad.a(qChatSystemNotificationImplA)));
        } else {
            a(aVar, new QChatSendSystemNotificationResult(cxVar.a()));
        }
    }
}
