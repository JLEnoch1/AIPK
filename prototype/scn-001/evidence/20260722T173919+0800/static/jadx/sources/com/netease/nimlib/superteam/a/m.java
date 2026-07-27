package com.netease.nimlib.superteam.a;

/* JADX INFO: loaded from: classes4.dex */
public class m extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.superteam.b bVarA = com.netease.nimlib.superteam.b.a(((com.netease.nimlib.superteam.b.p) aVar).a());
        bVarA.f(1);
        com.netease.nimlib.superteam.a.a(bVarA, com.netease.nimlib.superteam.c.a.f16772a);
        if (b(aVar).m()) {
            a(aVar, com.netease.nimlib.v2.p.a.b.a(bVarA));
        } else {
            a(aVar, null);
        }
    }
}
