package com.netease.nimlib.superteam.a;

/* JADX INFO: loaded from: classes4.dex */
public class t extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.biz.d.h.u uVar = (com.netease.nimlib.biz.d.h.u) b(aVar);
        if (aVar.n()) {
            com.netease.nimlib.push.packet.b.c cVarE = uVar.e();
            if (uVar.d()) {
                cVarE.a(3, com.netease.nimlib.e.b());
            }
            com.netease.nimlib.v2.p.a.a(cVarE, com.netease.nimlib.superteam.c.a.f16772a, true);
        }
        a(aVar, null);
    }
}
