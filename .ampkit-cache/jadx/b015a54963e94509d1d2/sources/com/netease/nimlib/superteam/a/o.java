package com.netease.nimlib.superteam.a;

/* JADX INFO: loaded from: classes4.dex */
public class o extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.biz.d.a aVarB = b(aVar);
        if (!aVar.n() && aVar.r() != 808) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.superteam.b.r rVar = (com.netease.nimlib.superteam.b.r) aVar;
        com.netease.nimlib.superteam.b bVarA = com.netease.nimlib.superteam.b.a(rVar.a());
        bVarA.f(rVar.b() ? 1 : 0);
        com.netease.nimlib.superteam.a.a(bVarA, com.netease.nimlib.superteam.c.a.f16772a);
        if (aVarB.m()) {
            a(aVar, com.netease.nimlib.v2.p.a.b.a(bVarA), 200);
        } else {
            a(aVar, bVarA, aVar.r());
        }
    }
}
