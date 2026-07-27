package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.model.QChatMessageImpl;

/* JADX INFO: loaded from: classes4.dex */
public class bu extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n() && (aVar instanceof com.netease.nimlib.qchat.d.c.ce)) {
            com.netease.nimlib.qchat.d.c.ce ceVar = (com.netease.nimlib.qchat.d.c.ce) aVar;
            QChatMessageImpl qChatMessageImplA = ceVar.a();
            if (qChatMessageImplA != null) {
                int serverStatus = qChatMessageImplA.getServerStatus();
                if (serverStatus == 1) {
                    com.netease.nimlib.qchat.k.a(new com.netease.nimlib.qchat.b.c(ceVar.b(), qChatMessageImplA));
                    return;
                } else if (serverStatus == 2) {
                    com.netease.nimlib.qchat.d.a().b(qChatMessageImplA);
                    com.netease.nimlib.qchat.k.a(new com.netease.nimlib.qchat.b.b(ceVar.b(), qChatMessageImplA));
                    return;
                }
            }
            com.netease.nimlib.qchat.k.a(new com.netease.nimlib.qchat.b.d(ceVar.b(), qChatMessageImplA));
        }
    }
}
