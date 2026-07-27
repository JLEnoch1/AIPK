package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.d.b.dj;

/* JADX INFO: loaded from: classes4.dex */
public class cu extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.qchat.model.t tVarD = ((dj) b(aVar)).d();
        tVarD.a(true);
        com.netease.nimlib.biz.l.a(tVarD);
        a(aVar, null);
    }
}
