package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.model.QChatMessageImpl;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class bw extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n() && (aVar instanceof com.netease.nimlib.qchat.d.c.cg)) {
            ArrayList arrayList = new ArrayList(1);
            QChatMessageImpl qChatMessageImplA = ((com.netease.nimlib.qchat.d.c.cg) aVar).a();
            arrayList.add(qChatMessageImplA);
            com.netease.nimlib.qchat.i.a(arrayList, qChatMessageImplA.getFromNick());
        }
    }
}
