package com.netease.nimlib.biz.c;

import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.k;
import com.netease.nimlib.v2.l.c.u;

/* JADX INFO: loaded from: classes4.dex */
public class c extends b {
    public c(com.netease.nimlib.c.b.b bVar, h hVar) {
        super(e.a(true), bVar, hVar);
    }

    public static void b(com.netease.nimlib.push.packet.a aVar, com.netease.nimlib.push.packet.c.f fVar) {
        a.C0543a c0543a = new a.C0543a();
        c0543a.f14604a = aVar;
        c0543a.f14605b = fVar;
        if (com.netease.nimlib.ipc.a.b.a(aVar, fVar)) {
            c0543a.f14606c = com.netease.nimlib.ipc.a.b.c().a(aVar);
        }
        com.netease.nimlib.ipc.e.a(c0543a);
    }

    @Override // com.netease.nimlib.biz.c.b
    protected void a(com.netease.nimlib.push.packet.a aVar, com.netease.nimlib.push.packet.c.f fVar, int i) {
        if (this.f14395a.c(aVar) == null) {
            return;
        }
        super.a(aVar, fVar, i);
    }

    @Override // com.netease.nimlib.biz.c.b
    protected com.netease.nimlib.biz.e.a a(com.netease.nimlib.push.packet.a aVar, com.netease.nimlib.push.packet.c.f fVar) {
        com.netease.nimlib.biz.e.a aVarD = this.f14395a.d(aVar);
        if (k.b() || ((f) this.f14395a).f(aVar)) {
            int iM = aVar.m();
            if (com.netease.nimlib.c.n()) {
                if (!(aVarD instanceof u) || !aVar.e() || aVar.m() == 200) {
                    b(aVar, fVar);
                }
            } else if (!aVar.e() || (iM != 398 && iM != 399)) {
                b(aVar, fVar);
            }
        }
        return aVarD;
    }
}
