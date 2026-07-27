package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatCreateServerResult;

/* JADX INFO: loaded from: classes4.dex */
public class n extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if ((aVar instanceof com.netease.nimlib.qchat.d.c.p) && (b(aVar) instanceof com.netease.nimlib.qchat.d.b.o)) {
            com.netease.nimlib.qchat.d.c.p pVar = (com.netease.nimlib.qchat.d.c.p) aVar;
            Object objJ = ((com.netease.nimlib.qchat.d.b.o) b(aVar)).j();
            com.netease.nimlib.i.l lVar = objJ instanceof com.netease.nimlib.i.l ? (com.netease.nimlib.i.l) objJ : null;
            if (!pVar.n()) {
                if (lVar != null) {
                    lVar.a(aVar.r()).o();
                }
            } else {
                com.netease.nimlib.qchat.model.x xVarA = com.netease.nimlib.qchat.model.x.a(pVar.a());
                if (lVar != null) {
                    lVar.a(aVar.r()).a(new QChatCreateServerResult(xVarA)).o();
                }
            }
        }
    }
}
