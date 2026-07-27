package com.netease.nimlib.qchat.d.a;

/* JADX INFO: loaded from: classes4.dex */
public class cj extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.qchat.d.c.dd ddVar = (com.netease.nimlib.qchat.d.c.dd) aVar;
            com.netease.nimlib.biz.l.a(ddVar.b());
            com.netease.nimlib.qchat.model.t tVarA = ddVar.a();
            if (com.netease.nimlib.biz.l.d() == 0 && tVarA.f()) {
                return;
            }
            tVarA.a(true);
            com.netease.nimlib.biz.l.a(tVarA);
            com.netease.nimlib.qchat.k.a(tVarA);
        }
    }
}
