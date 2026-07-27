package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatCreateChannelResult;

/* JADX INFO: loaded from: classes4.dex */
public class m extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if ((aVar instanceof com.netease.nimlib.qchat.d.c.o) && (b(aVar) instanceof com.netease.nimlib.qchat.d.b.n)) {
            com.netease.nimlib.qchat.d.c.o oVar = (com.netease.nimlib.qchat.d.c.o) aVar;
            Object objJ = ((com.netease.nimlib.qchat.d.b.n) b(aVar)).j();
            com.netease.nimlib.i.l lVar = objJ instanceof com.netease.nimlib.i.l ? (com.netease.nimlib.i.l) objJ : null;
            if (!oVar.n()) {
                if (lVar != null) {
                    lVar.a(aVar.r()).o();
                }
            } else {
                com.netease.nimlib.qchat.model.g gVarA = com.netease.nimlib.qchat.model.g.a(oVar.a());
                if (lVar != null) {
                    lVar.a(aVar.r()).a(new QChatCreateChannelResult(gVarA)).o();
                }
            }
        }
    }
}
