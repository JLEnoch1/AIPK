package com.netease.nimlib.biz.c.k;

/* JADX INFO: loaded from: classes4.dex */
public class i extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n() && aVar.r() != 808) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.biz.e.l.n nVar = (com.netease.nimlib.biz.e.l.n) aVar;
        com.netease.nimlib.team.c cVarA = com.netease.nimlib.team.c.a(nVar.a());
        cVarA.f(nVar.b() ? 1 : 0);
        com.netease.nimlib.team.b.a(cVarA);
        if (b(aVar).m()) {
            a(aVar, com.netease.nimlib.v2.p.a.b.a(cVarA), 200);
        } else {
            a(aVar, cVarA, aVar.r());
        }
    }
}
