package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.d.b.dl;
import com.netease.nimlib.qchat.d.c.du;
import com.netease.nimlib.qchat.model.QChatMessageImpl;
import com.netease.nimlib.sdk.qchat.result.QChatDeleteMessageResult;
import com.netease.nimlib.sdk.qchat.result.QChatRevokeMessageResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateMessageResult;

/* JADX INFO: loaded from: classes4.dex */
public class cw extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        Object qChatUpdateMessageResult;
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        dl dlVar = (dl) b(aVar);
        if (aVar instanceof du) {
            QChatMessageImpl qChatMessageImplFromProperty = QChatMessageImpl.fromProperty(((du) aVar).a());
            int iD = dlVar.d();
            if (iD == 1) {
                qChatUpdateMessageResult = new QChatRevokeMessageResult(qChatMessageImplFromProperty);
            } else if (iD == 2) {
                qChatUpdateMessageResult = new QChatDeleteMessageResult(qChatMessageImplFromProperty);
                com.netease.nimlib.qchat.d.a().b(qChatMessageImplFromProperty);
            } else {
                qChatUpdateMessageResult = new QChatUpdateMessageResult(qChatMessageImplFromProperty);
            }
            a(aVar, qChatUpdateMessageResult);
        }
    }
}
