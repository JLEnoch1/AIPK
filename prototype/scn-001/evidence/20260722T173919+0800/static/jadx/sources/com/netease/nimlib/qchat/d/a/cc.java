package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.model.QChatMessageImpl;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.result.QChatSendMessageResult;

/* JADX INFO: loaded from: classes4.dex */
public class cc extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.qchat.d.b.cn cnVar = (com.netease.nimlib.qchat.d.b.cn) b(aVar);
        if (!aVar.n()) {
            a(aVar, null);
            if (cnVar != null) {
                QChatMessage qChatMessageD = cnVar.d();
                qChatMessageD.setStatus(MsgStatusEnum.fail);
                qChatMessageD.setServerStatus(-1);
                com.netease.nimlib.qchat.k.a(qChatMessageD);
                com.netease.nimlib.qchat.cache.a.a(qChatMessageD);
                return;
            }
            return;
        }
        QChatMessageImpl qChatMessageImplFromProperty = QChatMessageImpl.fromProperty(((com.netease.nimlib.qchat.d.c.cw) aVar).a());
        qChatMessageImplFromProperty.setStatus(MsgStatusEnum.success);
        try {
            QChatMessageImpl qChatMessageImpl = (QChatMessageImpl) cnVar.d();
            qChatMessageImplFromProperty.setChecked(qChatMessageImpl.isChecked());
            qChatMessageImplFromProperty.setLocalExtensionStr(qChatMessageImpl.getLocalExtensionStr());
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("QChatSendMessageResponseHandler", "processResponse", e);
        }
        com.netease.nimlib.qchat.k.a(qChatMessageImplFromProperty);
        com.netease.nimlib.qchat.cache.a.a(qChatMessageImplFromProperty);
        a(aVar, new QChatSendMessageResult(qChatMessageImplFromProperty));
    }
}
