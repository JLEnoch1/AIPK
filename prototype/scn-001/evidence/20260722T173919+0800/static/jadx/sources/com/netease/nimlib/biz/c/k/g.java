package com.netease.nimlib.biz.c.k;

/* JADX INFO: loaded from: classes4.dex */
public class g extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.team.c cVarA = com.netease.nimlib.team.c.a(((com.netease.nimlib.biz.e.l.l) aVar).a());
        cVarA.f(1);
        com.netease.nimlib.team.b.a(cVarA);
        if (b(aVar).m()) {
            a(aVar, com.netease.nimlib.v2.p.a.b.a(cVarA));
        } else {
            a(aVar, null);
        }
    }
}
